package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void sendMessage(View view) {
        EditText a = findViewById(R.id.a), b = findViewById(R.id.b), c = findViewById(R.id.c);
        String at = a.getText().toString(), bt = b.getText().toString(), ct = c.getText().toString();
        if (at.length() == 0 || bt.length() == 0 || ct.length() == 0) return;
        double ad, bd, cd;
        try {
            ad = Double.parseDouble(at);
            bd = Double.parseDouble(bt);
            cd = Double.parseDouble(ct);
        } catch (NumberFormatException e) {
            return;
        }
        if (ad == 0) return;
        Intent intent = new Intent(this, DisplayMessageActivity.class);
        intent.putExtra("a", Double.toString(ad));
        intent.putExtra("b", Double.toString(bd));
        intent.putExtra("c", Double.toString(cd));
        startActivity(intent);
    }
}