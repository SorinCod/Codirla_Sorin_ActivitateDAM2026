package ro.ase.dam.lab05;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.IntentCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import ro.ase.dam.R;

public class DetaliiAparatActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detalii_aparat);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextView tvDetaliiAparat = findViewById(R.id.tvDetaliiAparat);
        AparatFoto aparat = IntentCompat.getParcelableExtra(getIntent(), "aparat", AparatFoto.class);
        if (aparat != null) {
            tvDetaliiAparat.setText(aparat.toString());
        }

        Button btnInapoi = findViewById(R.id.btnInapoi);
        btnInapoi.setOnClickListener(v -> finish());
    }
}