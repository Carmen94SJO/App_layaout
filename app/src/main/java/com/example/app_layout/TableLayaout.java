package com.example.app_layout;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class TableLayaout extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_table_layaout);
        Button botonframe = findViewById(R.id.button6);
        botonframe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(TableLayaout.this, LinearActivity.class);
                startActivity(intent);
            }
        });


        Button botoncolor1 = findViewById(R.id.button4);
        Button botoncolor2 = findViewById(R.id.button5);

// Cambiar color al hacer click en botoncolor1
        botoncolor1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                View mainLayout = findViewById(R.id.main);
                // Color definido en colors.xml
                mainLayout.setBackgroundColor(ContextCompat.getColor(TableLayaout.this, R.color.color1));
            }
        });

// Cambiar color al hacer click en botoncolor2
        botoncolor2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                View mainLayout = findViewById(R.id.main);
                mainLayout.setBackgroundColor(ContextCompat.getColor(TableLayaout.this, R.color.color2));
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
