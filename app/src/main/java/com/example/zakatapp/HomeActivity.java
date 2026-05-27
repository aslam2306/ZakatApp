package com.example.zakatapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class HomeActivity extends AppCompatActivity {

    Toolbar myToolbar;

    EditText editTextWeight, editTextGoldPrice;
    RadioGroup radioGroupGoldType;
    TextView textViewNoteContent;
    Button buttonCalculate;

    LinearLayout layoutResult;
    TextView textTotalValue, textNetWeight, textZakatPayableValue, textZakatPayable;

    double thresholdX = 85.0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);

        myToolbar = findViewById(R.id.my_toolbar);
        setSupportActionBar(myToolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(R.string.app_name);
        }

        editTextWeight = findViewById(R.id.editTextWeight);
        editTextGoldPrice = findViewById(R.id.editTextGoldPrice);
        radioGroupGoldType = findViewById(R.id.radioGroupGoldType);
        textViewNoteContent = findViewById(R.id.textViewNoteContent);
        buttonCalculate = findViewById(R.id.buttonCalculate);

        layoutResult = findViewById(R.id.layoutResult);
        textTotalValue = findViewById(R.id.textTotalValue);
        textZakatPayableValue = findViewById(R.id.textZakatPayableValue);
        textZakatPayable = findViewById(R.id.textZakatPayable);

        radioGroupGoldType.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if (checkedId == R.id.radioKeep) {
                    thresholdX = 85.0;
                    textViewNoteContent.setText("Note: Threshold is 85 grams.");
                } else if (checkedId == R.id.radioWear) {
                    thresholdX = 200.0;
                    textViewNoteContent.setText("Note: Threshold is 200 grams.");
                }
            }
        });

        buttonCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateZakat();
            }
        });
    }

    private void calculateZakat() {
        String weightStr = editTextWeight.getText().toString().trim();
        String priceStr = editTextGoldPrice.getText().toString().trim();

        if (weightStr.isEmpty() || priceStr.isEmpty() || radioGroupGoldType.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this, "Please complete all inputs", Toast.LENGTH_SHORT).show();
            return;
        }

        double weight = Double.parseDouble(weightStr);
        double pricePerGram = Double.parseDouble(priceStr);


        double totalGoldValue = weight * pricePerGram;


        double netWeightForZakat = weight - thresholdX;

        double zakatPayableValue = 0.0;
        double totalZakat = 0.0;

        if (netWeightForZakat > 0) {
            zakatPayableValue = netWeightForZakat * pricePerGram;
            totalZakat = zakatPayableValue * 0.025;

        } else {
            zakatPayableValue = 0.0;
            totalZakat = 0.0;

        }

        textTotalValue.setText(String.format("Total Gold Value: RM %.2f", totalGoldValue));
        textZakatPayableValue.setText(String.format("Zakat Payable: RM %.2f", zakatPayableValue));
        textZakatPayable.setText(String.format("Total Zakat (2.5%%): RM %.2f", totalZakat));

        layoutResult.setVisibility(View.VISIBLE);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.item_share){
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, "Please use my application - https://t.co/app");
            startActivity(Intent.createChooser(shareIntent, null));
            return true;
        } else if (item.getItemId() == R.id.item_about){
            Intent aboutIntent = new Intent(this, AboutActivity.class);
            startActivity(aboutIntent);
            return true;
        } else if (item.getItemId() == R.id.item_help){
            Intent aboutIntent = new Intent(this, HelpActivity.class);
            startActivity(aboutIntent);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }


}