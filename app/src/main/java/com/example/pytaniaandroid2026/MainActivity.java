package com.example.pytaniaandroid2026;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {
    Button buttonDodaj;
    ImageView imageViewZdjecie;
    RadioButton radioButton, radioButton2, radioButton3;
    TextView textViewTrescZdjecia;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);



    }

}