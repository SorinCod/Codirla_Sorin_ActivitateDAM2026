package ro.ase.dam.lab05;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioGroup;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Calendar;
import java.util.Date;

import ro.ase.dam.R;
import ro.ase.dam.lab04.TipAparat;

public class AdaugaAparatActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_adauga_aparat);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText etMarca = findViewById(R.id.etMarca);
        EditText etRezolutie = findViewById(R.id.etRezolutie);
        CheckBox cbStabilizare = findViewById(R.id.cbStabilizare);
        RadioGroup rgTip = findViewById(R.id.rgTip);
        DatePicker dpGarantie = findViewById(R.id.dpGarantie);
        Button btnSalveaza = findViewById(R.id.btnSalveaza);

        btnSalveaza.setOnClickListener(v -> {
            String marca = etMarca.getText().toString().trim();
            if (marca.isEmpty()) {
                etMarca.setError(getString(R.string.lab05_eroare_camp_gol));
                return;
            }

            int rezolutie;
            try {
                rezolutie = Integer.parseInt(etRezolutie.getText().toString().trim());
            } catch (NumberFormatException e) {
                etRezolutie.setError(getString(R.string.lab05_eroare_rezolutie));
                return;
            }
            if (rezolutie <= 0) {
                etRezolutie.setError(getString(R.string.lab05_eroare_rezolutie));
                return;
            }

            boolean stabilizare = cbStabilizare.isChecked();

            TipAparat tip;
            int idBifat = rgTip.getCheckedRadioButtonId();
            if (idBifat == R.id.rbMirrorless) {
                tip = TipAparat.MIRRORLESS;
            } else if (idBifat == R.id.rbCompact) {
                tip = TipAparat.COMPACT;
            } else {
                tip = TipAparat.DSLR;
            }

            Calendar calendar = Calendar.getInstance();
            calendar.set(dpGarantie.getYear(), dpGarantie.getMonth(), dpGarantie.getDayOfMonth(), 0, 0, 0);
            Date dataGarantie = calendar.getTime();

            AparatFoto aparat = new AparatFoto(marca, rezolutie, stabilizare, tip, dataGarantie);

            Bundle bundle = new Bundle();
            bundle.putParcelable("aparat", aparat);
            Intent rezultat = new Intent();
            rezultat.putExtras(bundle);
            setResult(RESULT_OK, rezultat);
            finish();
        });
    }
}