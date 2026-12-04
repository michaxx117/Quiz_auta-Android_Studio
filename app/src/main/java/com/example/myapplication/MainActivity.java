package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    protected static ArrayList<Integer> lista;
    private Button dalej;
    private TextView textView;
    RadioGroup radioGroup;
    RadioButton radioButtonA, radioButtonB, radioButtonC, radioButtonD;
    ArrayList<Pytanie> pytania;
    int aktualnePytanie = 0;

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

        textView = findViewById(R.id.textView);
        dalej = findViewById(R.id.button);
        radioGroup = findViewById(R.id.radioGroup);
        radioButtonA = findViewById(R.id.radioButton);
        radioButtonB = findViewById(R.id.radioButton2);
        radioButtonC = findViewById(R.id.radioButton3);
        radioButtonD = findViewById(R.id.radioButton4);
        RadioButton radioButton[] = new RadioButton[]{
                radioButtonA, radioButtonB, radioButtonC, radioButtonD
        };
        pytania = new ArrayList<>();
        pytania.add(
                new Pytanie("Na jakim systemie operacyjnym jest zbudowany android", "Windows", "Linux", "Mac", "od zera", 1)
        );
        pytania.add(
                new Pytanie("Ktore wersje systemu android byly reklamowane najczescien", "Warzywem", "Owocem", "Ciasteczkiem", "Pluszakiem", 2)
        );
        pytania.add(
                new Pytanie("System android nie moze byc napisana w jezyku ", "Cotlin", "Java", "Flutter", "Swift", 3)
        );
        wypelnijWidokPytaniem(0);
        dalej.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        if (aktualnePytanie == pytania.size()-1){
                            return;
                        }
                        aktualnePytanie++;
                        wypelnijWidokPytaniem(aktualnePytanie);
                    }
                }
        );
    }
    private void wypelnijWidokPytaniem(int ktorePytanie){
        Pytanie pytanie = pytania.get(ktorePytanie);
        textView.setText(pytanie.getTrescPytania());
        radioButtonA.setText(pytanie.getOdpowiedzi()[0]);
        radioButtonB.setText(pytanie.getOdpowiedzi()[1]);
        radioButtonC.setText(pytanie.getOdpowiedzi()[2]);
        radioButtonD.setText(pytanie.getOdpowiedzi()[3]);

    }
}