package com.example.rrr;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class MainActivity extends AppCompatActivity {
    int count = 1;
    TextView textColor;
    TextView textInt;
    Button button;

    @SuppressLint("CutPasteId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        textColor = findViewById(R.id.textViewColor);
        textInt = findViewById(R.id.textViewCounter);
        button = findViewById(R.id.ButtonCount);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        button.setOnClickListener(new View.OnClickListener() {
            @SuppressLint({"ResourceAsColor", "SetTextI18n"})
            @Override
            public void onClick(View view) {
                count++;
                if (count == 2){
                    textColor.setText("Оранжевый");
                    textColor.setTextColor(ContextCompat.getColor(view.getContext(), R.color.orange));
                }
                else if (count == 3){
                    textColor.setText("Жёлтый");
                    textColor.setTextColor(Color.YELLOW);
                }
                else if (count == 4){
                    textColor.setText("Зелёный");
                    textColor.setTextColor(Color.GREEN);
                }
                else if (count == 5){
                    textColor.setText("Голубой");
                    textColor.setTextColor(ContextCompat.getColor(view.getContext(), R.color.light_blue));
                }
                else if (count == 6){
                    textColor.setText("Синий");
                    textColor.setTextColor(Color.BLUE);
                }
                else if (count == 7){
                    textColor.setText("Фиолетовый");
                    textColor.setTextColor(ContextCompat.getColor(view.getContext(), R.color.purple));
                }
                else{
                    count = 1;
                    textColor.setText("Красный");
                    textColor.setTextColor(Color.RED);
                }
                textInt.setText("" + count);
            }
        });
    }

}