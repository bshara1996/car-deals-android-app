package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ListView myList;
    String[] carsNames = {"Alfa Romeo", "Volkswagen", "BMW", "Mercedes"};
    int[] carPhotos = {R.drawable.alfaromeo, R.drawable.volkswagen, R.drawable.bmw, R.drawable.mercedes};
    String[] carPrices = {"$40,000", "$30,000", "$50,000", "$60,000"};
    String[] carColors = {"Red", "Blue", "Black", "White"};
    String[] carModels = {"Giulia", "Golf", "X5", "A-Class"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        myList = findViewById(R.id.myList);
        MyCars carAdapter = new MyCars();
        myList.setAdapter(carAdapter);

        myList.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Intent intent = new Intent(MainActivity.this, DetailActivity.class);
                intent.putExtra("carName", carsNames[position]);
                intent.putExtra("carPhoto", carPhotos[position]);
                intent.putExtra("carPrice", carPrices[position]);
                intent.putExtra("carColor", carColors[position]);
                intent.putExtra("carModel", carModels[position]);
                startActivity(intent);
            }
        });

        // About button logic
        Button aboutButton = findViewById(R.id.aboutButton);
        aboutButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, AboutActivity.class);
                startActivity(intent);
            }
        });
    }

    class MyCars extends BaseAdapter {
        @Override
        public int getCount() {
            return carsNames.length;
        }

        @Override
        public Object getItem(int position) {
            return carsNames[position];
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            LayoutInflater layoutInflater = getLayoutInflater();
            View myRow = layoutInflater.inflate(R.layout.myrow, null);

            ImageView carImage = myRow.findViewById(R.id.carImage);
            TextView carName = myRow.findViewById(R.id.carName);

            carImage.setImageResource(carPhotos[position]);
            carName.setText(carsNames[position]);

            return myRow;
        }
    }
}
