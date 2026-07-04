package com.jmd.smart_school.activity;

import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.jmd.smart_school.R;

import java.util.ArrayList;
import java.util.List;

public class UploadActivity extends AppCompatActivity {

    private ProgressBar progressBar;
    private TextView tvStatus;

    // Handler for updating UI (Main Thread)
    private Handler mainHandler;

    // Background thread for uploading images
    private HandlerThread uploadThread;

    // Handler attached to UploadThread
    private Handler uploadHandler;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mainHandler = new Handler(Looper.getMainLooper());

        uploadThread = new HandlerThread("ImageUploadThread");

        uploadThread.start();

        uploadHandler = new Handler(uploadThread.getLooper());

        List<String> images = new ArrayList<>();
        images.add("image1.jpg");
        images.add("image2.jpg");
        images.add("image3.jpg");
        images.add("image4.jpg");
        images.add("image5.jpg");

        uploadImages(images);
    }

    private void uploadImages(List<String> images) {

        /**
         * Runnable uploadTask = new Runnable() {
         *     @Override
         *     public void run() {
         * <p>
         *         int totalImages = images.size();
         * <p>
         *         for (int i = 0; i < totalImages; i++) {
         * <p>
         *             String image = images.get(i);
         * <p>
         *             uploadImageToServer(image);
         * <p>
         *         }
         *     }
         * };
         *
         * uploadHandler.post(uploadTask);
         */


        uploadHandler.post(() -> {

            int totalImages = images.size();

            for (int i = 0; i < totalImages; i++) {

                String image = images.get(i);

                uploadImageToServer(image);

                int progress = ((i + 1) * 100) / totalImages;

                int uploaded = i + 1;

                // Update UI on Main Thread
                mainHandler.post(() -> {

                    progressBar.setProgress(progress);

                    tvStatus.setText(
                            "Uploaded "
                                    + uploaded
                                    + " / "
                                    + totalImages
                                    + " images"
                    );

                });

            }

            // Upload finished
            mainHandler.post(() -> {

                Toast.makeText(
                        UploadActivity.this,
                        "All Images Uploaded Successfully",
                        Toast.LENGTH_LONG
                ).show();

            });

        });

    }

    // Simulate network upload
    private void uploadImageToServer(String image) {

        try {

            Log.d("UPLOAD", "Uploading : " + image);

            Thread.sleep(3000); // simulate upload time

            Log.d("UPLOAD", image + " uploaded successfully");

        } catch (InterruptedException e) {
            e.printStackTrace();
        }

    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        uploadThread.quitSafely();
    }
}