package com.jmd.smart_school.utils;

import android.app.Application;
import android.net.Uri;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

public class ContentProviderUtil {
    private static byte[] uriToByteArray(Uri uri, Application application) {
        try {
            // Open an InputStream from the Uri
            InputStream inputStream = application.getContentResolver().openInputStream(uri);

            // Use a ByteArrayOutputStream to hold the data
            ByteArrayOutputStream byteBuffer = new ByteArrayOutputStream();

            int bufferSize = 1024;
            byte[] buffer = new byte[bufferSize];

            int len;
            while ((len = inputStream.read(buffer)) != -1) {
                byteBuffer.write(buffer, 0, len);
            }

            return byteBuffer.toByteArray();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String saveImageToInternalStorage(Uri uri, Application application) {
        try {
            // 1. Create a unique filename
            String fileName = "student_photo_" + System.currentTimeMillis() + ".jpg";

            // 2. Correctly use the java.io.File class
            File file = new File(application.getFilesDir(), fileName);

            // 3. Copy data from the URI to the file
            try (InputStream inputStream = application.getContentResolver().openInputStream(uri);
                 FileOutputStream outputStream = new FileOutputStream(file)) {

                byte[] buffer = new byte[1024];
                int length;
                while ((length = inputStream.read(buffer)) > 0) {
                    outputStream.write(buffer, 0, length);
                }
            }

            // 4. Return the absolute path correctly
            return file.getAbsolutePath(); // Changed from file.application.getAbsolutePath()

        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
