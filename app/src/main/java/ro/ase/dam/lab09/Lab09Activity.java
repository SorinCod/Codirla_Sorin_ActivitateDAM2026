package ro.ase.dam.lab09;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import ro.ase.dam.R;
import ro.ase.dam.lab07.Lab07Activity;

public class Lab09Activity extends AppCompatActivity {

    private static final String URL_APARATE = "https://mp91caa17475ec3c0aeb.free.beeceptor.com/aparate";

    private final List<Aparat> listaAparate = new ArrayList<>();
    private ArrayAdapter<Aparat> adapter;

    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lab09);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ListView lvAparate = findViewById(R.id.lvAparateLab09);
        lvAparate.setEmptyView(findViewById(R.id.tvListaGoalaLab09));
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listaAparate);
        lvAparate.setAdapter(adapter);

        Button btnIncarca = findViewById(R.id.btnIncarcaLab09);
        btnIncarca.setOnClickListener(v -> {
            btnIncarca.setEnabled(false);

            executor.execute(() -> {
                try {
                    String json = Lab07Activity.downloadText(URL_APARATE);
                    List<Aparat> aparate = parsareJson(json);

                    handler.post(() -> {
                        listaAparate.clear();
                        listaAparate.addAll(aparate);
                        adapter.notifyDataSetChanged();
                        Toast.makeText(this, getString(R.string.lab09_toast_incarcate, aparate.size()),
                                Toast.LENGTH_SHORT).show();
                        btnIncarca.setEnabled(true);
                    });
                } catch (Exception e) {
                    handler.post(() -> {
                        Toast.makeText(this, getString(R.string.lab09_eroare, e.getMessage()),
                                Toast.LENGTH_LONG).show();
                        btnIncarca.setEnabled(true);
                    });
                }
            });
        });
    }

    public static List<Aparat> parsareJson(String json) throws JSONException {
        List<Aparat> lista = new ArrayList<>();
        JSONArray array = new JSONArray(json);
        for (int i = 0; i < array.length(); i++) {
            JSONObject obj = array.getJSONObject(i);
            String marca = obj.getString("marca");
            int rezolutie = obj.getInt("rezolutieMP");
            double pret = obj.getDouble("pret");
            boolean stabilizare = obj.getBoolean("stabilizare");
            lista.add(new Aparat(marca, rezolutie, pret, stabilizare));
        }
        return lista;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}