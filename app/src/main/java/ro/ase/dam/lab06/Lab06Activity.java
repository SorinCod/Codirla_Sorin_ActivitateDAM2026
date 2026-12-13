package ro.ase.dam.lab06;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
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
import ro.ase.dam.lab05.AparatFoto;

public class Lab06Activity extends AppCompatActivity {

    private final ArrayList<AparatFoto> listaAparate = new ArrayList<>();
    private AparatAdapter adapter;
    private ActivityResultLauncher<Intent> launcherFormular;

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
        adapter = new AparatAdapter(this, listaAparate);
        lvAparate.setAdapter(adapter);

        launcherFormular = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        Bundle bundle = result.getData().getExtras();
                        if (bundle == null) {
                            return;
                        }
                        AparatFoto primit = BundleCompat.getParcelable(bundle, "aparat", AparatFoto.class);
                        int pozitie = bundle.getInt("pozitie", -1);
                        if (primit == null) {
                            return;
                        }

                        if (pozitie == -1) {
                            listaAparate.add(primit);
                            Toast.makeText(this, getString(R.string.lab05_toast_adaugat, primit.getMarca()),
                                    Toast.LENGTH_SHORT).show();
                        } else {
                            AparatFoto existent = listaAparate.get(pozitie);
                            existent.setMarca(primit.getMarca());
                            existent.setRezolutieMP(primit.getRezolutieMP());
                            existent.setStabilizare(primit.isStabilizare());
                            existent.setTip(primit.getTip());
                            existent.setDataExpirareGarantie(primit.getDataExpirareGarantie());
                            Toast.makeText(this, getString(R.string.lab06_toast_modificat, existent.getMarca()),
                                    Toast.LENGTH_SHORT).show();
                        }
                        adapter.notifyDataSetChanged();
                    }
                });

        Button btnAdaugaNou = findViewById(R.id.btnAdaugaNou);
        btnAdaugaNou.setOnClickListener(v ->
                launcherFormular.launch(new Intent(this, FormularAparatActivity.class)));

        lvAparate.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent = new Intent(this, FormularAparatActivity.class);
            intent.putExtra("aparat", (Parcelable) listaAparate.get(position));
            intent.putExtra("pozitie", position);
            launcherFormular.launch(intent);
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