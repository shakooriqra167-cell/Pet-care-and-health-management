package com.example.pethealthandcaremanagementapp;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.Executors;

public class PetTipsApiActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pet_tips_api);

        TextView tvResult = findViewById(R.id.tvApiResult);
        SharedPreferences prefs = getSharedPreferences("pawcare_sync", MODE_PRIVATE);
        tvResult.setText(prefs.getString("last_api_data", "Loading..."));

        Executors.newSingleThreadExecutor().execute(() -> {
            try {
                URL url = new URL("https://jsonplaceholder.typicode.com/posts/1");
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");
                BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                StringBuilder sb = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    sb.append(line);
                }
                reader.close();

                String data = sb.toString();
                prefs.edit().putString("last_api_data", data).apply();
                runOnUiThread(() -> tvResult.setText(data));
            } catch (Exception e) {
                runOnUiThread(() -> tvResult.setText("Offline mode: showing cached data.\n" + prefs.getString("last_api_data", "No cached data yet.")));
            }
        });
    }
}