package com.applycool.foody;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    private EditText editTextHourlyRate, editTextDuration;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textMeetingCostResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextHourlyRate = findViewById(R.id.editTextHourlyRate);
        editTextDuration = findViewById(R.id.editTextDuration);
        btnCalculate = findViewById(R.id.btnCalculateMeetingCost);
        btnCopy = findViewById(R.id.btnCopyMeetingCost);
        btnShare = findViewById(R.id.btnShareMeetingCost);
        btnReset = findViewById(R.id.btnResetMeetingCost);
        resultCard = findViewById(R.id.resultCardMeetingCost);
        textMeetingCostResult = findViewById(R.id.textMeetingCostResult);

        resultCard.setVisibility(View.VISIBLE);
        textMeetingCostResult.setText("Meeting cost will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateMeetingCost();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateMeetingCost() {
        String rateStr = editTextHourlyRate.getText().toString().trim();
        String durationStr = editTextDuration.getText().toString().trim();

        if (rateStr.isEmpty() || durationStr.isEmpty()) {
            Toast.makeText(this, "Enter hourly rate and duration.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double rate = Double.parseDouble(rateStr);
            double duration = Double.parseDouble(durationStr);

            if (rate <= 0 || duration <= 0) {
                resultText = "Rate and duration must be greater than zero.";
                btnCopy.setVisibility(View.GONE);
                btnShare.setVisibility(View.GONE);
            } else {
                double cost = rate * duration;
                resultText = "Meeting Cost: " + String.format("%.2f", cost);
                btnCopy.setVisibility(View.VISIBLE);
                btnShare.setVisibility(View.VISIBLE);
            }

            textMeetingCostResult.setText(resultText);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid input! Use numbers only.", Toast.LENGTH_SHORT).show();
            textMeetingCostResult.setText("Meeting cost will appear here.");
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("MeetingCost Result", resultText);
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
        editTextHourlyRate.setText("");
        editTextDuration.setText("");
        resultText = "";
        textMeetingCostResult.setText("Meeting cost will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}