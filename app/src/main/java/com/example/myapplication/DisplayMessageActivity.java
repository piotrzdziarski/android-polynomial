package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DisplayMessageActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_display_message);
        Intent intent = getIntent();
        Chart chart = findViewById(R.id.chart);
        String at = intent.getStringExtra("a");
        double a = chart.a = Double.parseDouble(at);
        String bt = intent.getStringExtra("b");
        double b = chart.b = Double.parseDouble(bt);
        String ct = intent.getStringExtra("c");
        double c = chart.c = Double.parseDouble(ct);
        if (a - (int)a == 0) at = at.substring(0, at.length() - 2);
        if (b - (int)b == 0) bt = bt.substring(0, bt.length() - 2);
        if (c - (int)c == 0) ct = ct.substring(0, ct.length() - 2);
        char bSign = '+';
        if (bt.charAt(0) == '-') { bSign = '-'; bt = bt.substring(1); };
        char cSign = '+';
        if (ct.charAt(0) == '-') { cSign = '-'; ct = ct.substring(1); };
        TextView formula = findViewById(R.id.formula);
        String formulaText = at + "x² ";
        if (b != 0) formulaText += bSign + " " + bt + "x ";
        if (c != 0) formulaText += cSign + " " + ct;
        formula.setText(formulaText);

        String solutionText = "Delta ujemna.\nBrak rozwiązań.";
        double d = chart.d = b * b - 4 * a * c, x1, x2;
        if (d == 0) {
            x1 = -b / (2 * a);
            solutionText = "Delta równa zero.\nJedno rozwiązanie x = " + x1;
        }
        else if (d > 0) {
            double dsqrt = Math.sqrt(d);
            x1 = (-b + dsqrt) / (2 * a);
            x2 = (-b - dsqrt) / (2 * a);
            String x1t = Double.toString(x1);
            if (x1 - (int)x1 == 0) x1t = x1t.substring(0, x1t.length() - 2);
            String x2t = Double.toString(x2);
            if (x2 - (int)x2 == 0) x2t = x2t.substring(0, x2t.length() - 2);
            solutionText = "x₁ = " + x1t + "\nx₂ = " + x2t;
        }
        TextView solution = findViewById(R.id.solution);
        solution.setText(solutionText);
    }

    public void back(View view) {
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
    }
}
