package com.example.myapplication;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class AboutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        ImageView appLogo = findViewById(R.id.appLogo);
        Button contactButton = findViewById(R.id.contactButton);
        Button shareButton = findViewById(R.id.shareButton);
        RatingBar ratingBar = findViewById(R.id.ratingBar);

        // Set the app logo, name, and version
        appLogo.setImageResource(R.drawable.logo_app); // Replace with your app logo

        // Contact button logic
        contactButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent emailIntent = new Intent(Intent.ACTION_SENDTO, Uri.fromParts(
                        "mailto", "bshara.karkaby@gmail.com", null));
                emailIntent.putExtra(Intent.EXTRA_SUBJECT, "Contact Us");
                startActivity(Intent.createChooser(emailIntent, "Send email..."));
            }
        });

        // Share button logic
        shareButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("text/plain");
                shareIntent.putExtra(Intent.EXTRA_TEXT, "Check out this cool app: My Application!");
                startActivity(Intent.createChooser(shareIntent, "Share via"));
            }
        });


    }
}
