package com.example.imagesliderdialog_assingment;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        int[] imageIds = {
                R.drawable.img_1,
                R.drawable.img_2,
                R.drawable.img_3
        };

        ImageSlider imageSliderDialog =
                new ImageSlider(
                        this,
                        imageIds,
                        2000,
                        true
                );

        imageSliderDialog.show();
    }
}