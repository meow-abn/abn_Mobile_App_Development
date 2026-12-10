package com.example.practical_1_2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;


public class MainActivity extends AppCompatActivity {

    Button b1;
    TextView output;
    EditText t1, t2;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        t1 = findViewById(R.id.word1);
        t2 = findViewById(R.id.word2);
        b1 = findViewById(R.id.CheckButton);
        output = findViewById(R.id.result);

        b1.setOnClickListener(v ->{
            String word1 = t1.getText().toString().toLowerCase();
            String word2 = t2.getText().toString().toLowerCase();

            if(word1.equals(word2)){
                output.setText("Words are same");
            }
            else{
                output.setText("Words are not same");
            }
        });



    }
}