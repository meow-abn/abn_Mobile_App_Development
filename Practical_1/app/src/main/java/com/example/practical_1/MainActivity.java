package com.example.practical_1;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText name;
    Button b1;
    TextView sub;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        name = findViewById(R.id.name_textbox);
        b1 = findViewById(R.id.submit);
        sub = findViewById(R.id.result);
        EdgeToEdge.enable(this);


        b1.setOnClickListener(v -> {
            String n = name.getText().toString();
            sub.setText("Hello " + n);
        });


    }
}