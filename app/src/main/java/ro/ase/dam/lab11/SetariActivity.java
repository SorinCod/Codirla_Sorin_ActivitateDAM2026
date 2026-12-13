package ro.ase.dam.lab11;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import ro.ase.dam.R;

public class SetariActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lab11_setari);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Spinner spCuloare = findViewById(R.id.spCuloare);
        EditText etDimensiune = findViewById(R.id.etDimensiune);
        TextView tvPrevizualizare = findViewById(R.id.tvPrevizualizare);
        Button btnSalveazaSetari = findViewById(R.id.btnSalveazaSetari);

        spCuloare.setSelection(SetariText.getIndexCuloare(this));
        etDimensiune.setText(String.valueOf(SetariText.getDimensiune(this)));
        SetariText.aplica(this, tvPrevizualizare);

        btnSalveazaSetari.setOnClickListener(v -> {
            int dimensiune;
            try {
                dimensiune = Integer.parseInt(etDimensiune.getText().toString().trim());
            } catch (NumberFormatException e) {
                etDimensiune.setError(getString(R.string.lab11_eroare_dimensiune));
                return;
            }
            if (dimensiune < 10 || dimensiune > 40) {
                etDimensiune.setError(getString(R.string.lab11_eroare_dimensiune));
                return;
            }

            int indexCuloare = spCuloare.getSelectedItemPosition();
            SetariText.salveaza(this, indexCuloare, dimensiune);

            Toast.makeText(this, R.string.lab11_toast_setari, Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}