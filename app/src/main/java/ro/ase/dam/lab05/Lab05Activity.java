package ro.ase.dam.lab05;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.os.BundleCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

import ro.ase.dam.R;

public class Lab05Activity extends AppCompatActivity {

    private final ArrayList<AparatFoto> listaAparate = new ArrayList<>();
    private ArrayAdapter<AparatFoto> adapter;
    private ActivityResultLauncher<Intent> launcherAdaugare;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lab05);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ListView lvAparate = findViewById(R.id.lvAparate);
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listaAparate);
        lvAparate.setAdapter(adapter);

        launcherAdaugare = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        Bundle bundle = result.getData().getExtras();
                        if (bundle != null) {
                            AparatFoto aparat = BundleCompat.getParcelable(bundle, "aparat", AparatFoto.class);
                            if (aparat != null) {
                                listaAparate.add(aparat);
                                adapter.notifyDataSetChanged();
                                Toast.makeText(this, getString(R.string.lab05_toast_adaugat, aparat.toString()),
                                        Toast.LENGTH_SHORT).show();
                            }
                        }
                    }
                });

        Button btnAdaugaNou = findViewById(R.id.btnAdaugaNou);
        btnAdaugaNou.setOnClickListener(v ->
                launcherAdaugare.launch(new Intent(this, AdaugaAparatActivity.class)));

        lvAparate.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent = new Intent(this, DetaliiAparatActivity.class);
            intent.putExtra("aparat", (Parcelable) listaAparate.get(position));
            startActivity(intent);
        });

        lvAparate.setOnItemLongClickListener((parent, view, position, id) -> {
            new AlertDialog.Builder(this)
                    .setTitle(R.string.lab05_dialog_titlu)
                    .setMessage(R.string.lab05_dialog_mesaj)
                    .setPositiveButton(R.string.lab05_da, (dialog, which) -> {
                        listaAparate.remove(position);
                        adapter.notifyDataSetChanged();
                        Toast.makeText(this, R.string.lab05_toast_sters, Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton(R.string.lab05_nu, null)
                    .show();
            return true;
        });
    }
}