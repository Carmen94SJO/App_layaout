package com.example.app_layout;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class LinearActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_linear);

        Button botonFrame = findViewById(R.id.btnFrame);
        Button botonTable = findViewById(R.id.btnTable);
        Button botonConstraint = findViewById(R.id.btnConstraint);

        botonFrame.setOnClickListener(v -> {
            Intent intent = new Intent(LinearActivity.this, MainActivity.class);
            startActivity(intent);
        });

        botonTable.setOnClickListener(v -> {
            Intent intent = new Intent(LinearActivity.this, TableLayaout.class);
            startActivity(intent);
        });

        botonConstraint.setOnClickListener(v -> {
            Intent intent = new Intent(LinearActivity.this, ConstraitActivity.class);
            startActivity(intent);
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
