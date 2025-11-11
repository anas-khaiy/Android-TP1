package com.example.tp1_hellotoast;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {


    private Button countBtn,toastBtn;
    private TextView countTxt;

    private int count=0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        countBtn=findViewById(R.id.countBtn);
        toastBtn=findViewById(R.id.toastBtn);
        countTxt=findViewById(R.id.countTxt);

        countBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                countFunction();
            }
        });


        toastBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Toast.makeText(MainActivity.this, "Bonjour !", Toast.LENGTH_SHORT).show();

            }
        });

    }


    public void countFunction()
    {
        count++;
        countTxt.setText(""+count);
    }
}