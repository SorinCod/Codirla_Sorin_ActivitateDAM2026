package ro.ase.dam;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import ro.ase.dam.lab02.Lab02Activity;
import ro.ase.dam.lab03.ViewsActivity;
import ro.ase.dam.lab04.Lab04Activity;
import ro.ase.dam.lab05.Lab05Activity;
import ro.ase.dam.lab06.Lab06Activity;
import ro.ase.dam.lab07.Lab07Activity;
import ro.ase.dam.lab09.Lab09Activity;
import ro.ase.dam.lab11.Lab11Activity;
import ro.ase.dam.lab12.Lab12Activity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btnLab02 = findViewById(R.id.btnLab02);
        btnLab02.setOnClickListener(view ->
                startActivity(new Intent(this, Lab02Activity.class)));

        Button btnLab03 = findViewById(R.id.btnLab03);
        btnLab03.setOnClickListener(view ->
                startActivity(new Intent(this, ViewsActivity.class)));

        Button btnLab04 = findViewById(R.id.btnLab04);
        btnLab04.setOnClickListener(view ->
                startActivity(new Intent(this, Lab04Activity.class)));

        Button btnLab05 = findViewById(R.id.btnLab05);
        btnLab05.setOnClickListener(view ->
                startActivity(new Intent(this, Lab05Activity.class)));

        Button btnLab06 = findViewById(R.id.btnLab06);
        btnLab06.setOnClickListener(view ->
                startActivity(new Intent(this, Lab06Activity.class)));

        Button btnLab07 = findViewById(R.id.btnLab07);
        btnLab07.setOnClickListener(view ->
                startActivity(new Intent(this, Lab07Activity.class)));

        Button btnLab09 = findViewById(R.id.btnLab09);
        btnLab09.setOnClickListener(view ->
                startActivity(new Intent(this, Lab09Activity.class)));

        Button btnLab11 = findViewById(R.id.btnLab11);
        btnLab11.setOnClickListener(view ->
                startActivity(new Intent(this, Lab11Activity.class)));

        Button btnLab12 = findViewById(R.id.btnLab12);
        btnLab12.setOnClickListener(view ->
                startActivity(new Intent(this, Lab12Activity.class)));
    }
}