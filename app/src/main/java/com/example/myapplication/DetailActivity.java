package com.example.myapplication;


import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        ImageView detailImage = findViewById(R.id.detailImage);
        TextView detailName = findViewById(R.id.detailName);
        TextView detailPrice = findViewById(R.id.detailPrice);
        TextView detailColor = findViewById(R.id.detailColor);
        TextView detailModel = findViewById(R.id.detailModel);

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            detailImage.setImageResource(extras.getInt("carPhoto"));
            detailName.setText("Brand: " + extras.getString("carName"));
            detailPrice.setText("Price: " + extras.getString("carPrice"));
            detailColor.setText("Color: " + extras.getString("carColor"));
            detailModel.setText("Model: " + extras.getString("carModel"));
        }
    }
}
