package ro.ase.dam.lab12;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.StringRes;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

import ro.ase.dam.R;

public class Lab12Activity extends AppCompatActivity {

    private AparatFotoDao dao;
    private ArrayAdapter<AparatFoto> adapter;
    private final List<AparatFoto> lista = new ArrayList<>();
    private EditText etText;
    private EditText etMin;
    private EditText etMax;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lab12);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main_CodirlaSorin), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        dao = AppDatabase.getInstance(this).aparatFotoDao();
        if (dao.count() == 0) {
            dao.insert(new AparatFoto("Canon", 24, true));
            dao.insert(new AparatFoto("Nikon", 20, true));
            dao.insert(new AparatFoto("Sony", 12, false));
            dao.insert(new AparatFoto("Canon", 8, false));
            dao.insert(new AparatFoto("Fujifilm", 26, true));
            dao.insert(new AparatFoto("Samsung", 16, false));
        }

        etText = findViewById(R.id.etText_CodirlaSorin);
        etMin = findViewById(R.id.etMin_CodirlaSorin);
        etMax = findViewById(R.id.etMax_CodirlaSorin);

        ListView lv = findViewById(R.id.lvAparate_CodirlaSorin);
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, lista);
        lv.setAdapter(adapter);
        afiseaza(dao.getAll());

        Button btnToate = findViewById(R.id.btnToate_CodirlaSorin);
        Button btnDenumire = findViewById(R.id.btnDenumire_CodirlaSorin);
        Button btnRezolutie = findViewById(R.id.btnRezolutie_CodirlaSorin);
        Button btnAdauga = findViewById(R.id.btnAdauga_CodirlaSorin);
        Button btnSterge = findViewById(R.id.btnSterge_CodirlaSorin);
        Button btnCreste = findViewById(R.id.btnCreste_CodirlaSorin);

        // 1. Inserare
        btnAdauga.setOnClickListener(v -> {
            String denumire = etText.getText().toString().trim();
            Integer rezolutie = numar(etMin);
            if (denumire.isEmpty() || rezolutie == null) {
                mesaj(R.string.lab12_eroare_adauga);
                return;
            }
            dao.insert(new AparatFoto(denumire, rezolutie, false));
            Toast.makeText(this, getString(R.string.lab12_toast_adaugat, denumire), Toast.LENGTH_SHORT).show();
            afiseaza(dao.getAll());
        });

        // 2. Toate
        btnToate.setOnClickListener(v -> afiseaza(dao.getAll()));

        // 3. Egalitate String
        btnDenumire.setOnClickListener(v -> {
            String denumire = etText.getText().toString().trim();
            if (denumire.isEmpty()) {
                mesaj(R.string.lab12_eroare_denumire);
                return;
            }
            afiseaza(dao.getByDenumire(denumire));
        });

        // 4. Interval de intregi
        btnRezolutie.setOnClickListener(v -> {
            Integer min = numar(etMin);
            Integer max = numar(etMax);
            if (min == null || max == null) {
                mesaj(R.string.lab12_eroare_interval);
                return;
            }
            afiseaza(dao.getByRezolutie(min, max));
        });

        // 5. Stergere sub prag
        btnSterge.setOnClickListener(v -> {
            Integer prag = numar(etMin);
            if (prag == null) {
                mesaj(R.string.lab12_eroare_prag);
                return;
            }
            int sterse = dao.deleteByRezolutie(prag);
            Toast.makeText(this, getString(R.string.lab12_toast_sterse, sterse), Toast.LENGTH_SHORT).show();
            afiseaza(dao.getAll());
        });

        // 6. +1 pentru denumirile care incep cu litera
        btnCreste.setOnClickListener(v -> {
            String litera = etText.getText().toString().trim();
            if (litera.isEmpty()) {
                mesaj(R.string.lab12_eroare_litera);
                return;
            }
            int n = dao.cresteRezolutie(litera.substring(0, 1));
            Toast.makeText(this, getString(R.string.lab12_toast_modificate, n), Toast.LENGTH_SHORT).show();
            afiseaza(dao.getAll());
        });
    }

    private void afiseaza(List<AparatFoto> rezultat) {
        lista.clear();
        lista.addAll(rezultat);
        adapter.notifyDataSetChanged();
    }

    private Integer numar(EditText et) {
        try {
            return Integer.parseInt(et.getText().toString().trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private void mesaj(@StringRes int idText) {
        Toast.makeText(this, idText, Toast.LENGTH_SHORT).show();
    }
}