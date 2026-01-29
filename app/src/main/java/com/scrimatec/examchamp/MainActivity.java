package com.scrimatec.examchamp;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;

public class MainActivity extends AppCompatActivity {

    private EditText editTextTempA, editTextTempB;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textTempGapResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextTempA = findViewById(R.id.editTextTempA);
        editTextTempB = findViewById(R.id.editTextTempB);
        btnCalculate = findViewById(R.id.btnCalculateTempGap);
        btnCopy = findViewById(R.id.btnCopyTempGap);
        btnShare = findViewById(R.id.btnShareTempGap);
        btnReset = findViewById(R.id.btnResetTempGap);
        resultCard = findViewById(R.id.resultCardTempGap);
        textTempGapResult = findViewById(R.id.textTempGapResult);

        resultCard.setVisibility(View.VISIBLE);
        textTempGapResult.setText("Temperature difference will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateTempGap();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateTempGap() {
        String tempAStr = editTextTempA.getText().toString().trim();
        String tempBStr = editTextTempB.getText().toString().trim();

        if (tempAStr.isEmpty() || tempBStr.isEmpty()) {
            Toast.makeText(this, "Enter both temperature values.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double tempA = Double.parseDouble(tempAStr);
            double tempB = Double.parseDouble(tempBStr);

            double diff = Math.abs(tempA - tempB);

            resultText = "Temperature difference: " + String.format("%.2f", diff) +
                    "\nA: " + String.format("%.2f", tempA) +
                    "\nB: " + String.format("%.2f", tempB);
            textTempGapResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("TempGap Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextTempA.setText("");
        editTextTempB.setText("");
        resultText = "";
        textTempGapResult.setText("Temperature difference will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}