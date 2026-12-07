package ro.ase.dam.lab07;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import ro.ase.dam.R;

public class Lab07Activity extends AppCompatActivity {

    private static final String URL_TEXT = "https://jsonplaceholder.typicode.com/todos/1";
    private static final String URL_IMAGINE = "https://picsum.photos/400";

    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lab07);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextView tvText = findViewById(R.id.tvText);
        ImageView ivImagine = findViewById(R.id.ivImagine);
        Button btnIncarca = findViewById(R.id.btnIncarca);

        btnIncarca.setOnClickListener(v -> {
            tvText.setText(R.string.lab07_se_incarca);
            btnIncarca.setEnabled(false);

            executor.execute(() -> {
                try {
                    String text = downloadText(URL_TEXT);
                    Bitmap imagine = downloadImage(URL_IMAGINE);

                    handler.post(() -> {
                        tvText.setText(text);
                        ivImagine.setImageBitmap(imagine);
                        btnIncarca.setEnabled(true);
                    });
                } catch (Exception e) {
                    e.printStackTrace();
                    handler.post(() -> {
                        tvText.setText(R.string.lab07_text_initial);
                        btnIncarca.setEnabled(true);
                        Toast.makeText(this, getString(R.string.lab07_eroare, e.getMessage()),
                                Toast.LENGTH_LONG).show();
                    });
                }
            });
        });
    }

    public static String downloadText(String urlString) throws Exception {
        URL url = new URL(urlString);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setConnectTimeout(5000);
        try {
            Scanner scanner = new Scanner(conn.getInputStream()).useDelimiter("\\A");
            return scanner.hasNext() ? scanner.next() : "";
        } finally {
            conn.disconnect();
        }
    }

    public static Bitmap downloadImage(String urlString) throws Exception {
        URL url = new URL(urlString);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setConnectTimeout(5000);
        try {
            return BitmapFactory.decodeStream(conn.getInputStream());
        } finally {
            conn.disconnect();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}