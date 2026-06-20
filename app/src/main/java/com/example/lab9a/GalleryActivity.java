package com.example.lab9a;

import android.content.Intent;
import android.os.Bundle;
import android.os.Environment;
import android.widget.AdapterView;
import android.widget.GridView;

import androidx.appcompat.app.AppCompatActivity;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class GalleryActivity extends AppCompatActivity {

    private GridView gridView;
    private ArrayList<String> imagePaths;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gallery);

        gridView = findViewById(R.id.gridView);
        imagePaths = new ArrayList<>();

        loadImages();

        ImageAdapter adapter = new ImageAdapter(this, imagePaths);
        gridView.setAdapter(adapter);

        gridView.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent = new Intent(
                    GalleryActivity.this,
                    ImageViewActivity.class
            );

            intent.putExtra("imagePath", imagePaths.get(position));
            startActivity(intent);
        });
    }

    private void loadImages() {

        File picturesDir = Environment.getExternalStoragePublicDirectory(
                Environment.DIRECTORY_PICTURES
        );

        File[] files = picturesDir.listFiles();

        if (files != null) {

            Arrays.sort(files, Collections.reverseOrder());

            for (File file : files) {

                String name = file.getName().toLowerCase();

                if (name.endsWith(".jpg")
                        || name.endsWith(".jpeg")
                        || name.endsWith(".png")) {

                    imagePaths.add(file.getAbsolutePath());
                }
            }
        }
    }
}

