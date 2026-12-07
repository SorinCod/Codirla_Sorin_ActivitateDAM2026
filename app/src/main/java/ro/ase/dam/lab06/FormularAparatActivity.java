package ro.ase.dam.lab06;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.IntentCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Calendar;
import java.util.Date;

import ro.ase.dam.R;
import ro.ase.dam.lab04.TipAparat;
import ro.ase.dam.lab05.AparatFoto;

public class FormularAparatActivity extends AppCompatActivity {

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

        TextView tvTitlu = findViewById(R.id.tvTitluAdaugare);
        EditText etMarca = findViewById(R.id.etMarca);
        EditText etRezolutie = findViewById(R.id.etRezolutie);
        CheckBox cbStabilizare = findViewById(R.id.cbStabilizare);
        RadioGroup rgTip = findViewById(R.id.rgTip);
        DatePicker dpGarantie = findViewById(R.id.dpGarantie);
        Button btnSalveaza = findViewById(R.id.btnSalveaza);

        AparatFoto deModificat = IntentCompat.getParcelableExtra(getIntent(), "aparat", AparatFoto.class);
        int pozitie = getIntent().getIntExtra("pozitie", -1);

        if (deModificat != null) {
            tvTitlu.setText(R.string.lab06_titlu_modificare);
            etMarca.setText(deModificat.getMarca());
            etRezolutie.setText(String.valueOf(deModificat.getRezolutieMP()));
            cbStabilizare.setChecked(deModificat.isStabilizare());

            if (deModificat.getTip() == TipAparat.MIRRORLESS) {
                rgTip.check(R.id.rbMirrorless);
            } else if (deModificat.getTip() == TipAparat.COMPACT) {
                rgTip.check(R.id.rbCompact);
            } else {
                rgTip.check(R.id.rbDslr);
            }

            Calendar c = Calendar.getInstance();
            c.setTime(deModificat.getDataExpirareGarantie());
            dpGarantie.updateDate(c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH));
        }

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
            bundle.putInt("pozitie", pozitie);
            Intent rezultat = new Intent();
            rezultat.putExtras(bundle);
            setResult(RESULT_OK, rezultat);
            finish();
        });
    }
}