package com.example.imagesliderdialog_assingment;

import android.app.Dialog;
import android.content.Context;
import android.os.Handler;
import android.widget.ImageView;

public class ImageSlider {

    private Dialog dialog;
    private ImageView imgSlider;

    private int[] images;
    private int delay;
    private boolean repeat;

    private int currentIndex = 0;

    Handler handler = new Handler();

    public ImageSlider(Context context,
                             int[] images,
                             int delay,
                             boolean repeat) {

        this.images = images;
        this.delay = delay;
        this.repeat = repeat;

        dialog = new Dialog(context);
        dialog.setContentView(R.layout.image_slider);

        imgSlider = dialog.findViewById(R.id.imgSlider);
    }

    public void show() {
        dialog.show();
        startSlider();
    }

    private void startSlider() {

        imgSlider.setImageResource(images[currentIndex]);

        handler.postDelayed(new Runnable() {
            @Override
            public void run() {

                currentIndex++;

                if(currentIndex < images.length) {

                    imgSlider.setImageResource(images[currentIndex]);
                    handler.postDelayed(this, delay);

                }
                else if(repeat) {

                    currentIndex = 0;
                    imgSlider.setImageResource(images[currentIndex]);
                    handler.postDelayed(this, delay);
                }
            }
        }, delay);
    }
}