package com.example.lab9a;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ImageViewActivity extends AppCompatActivity {

    private String imagePath;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_image_view);

        ImageView fullImageView = findViewById(R.id.fullImageView);
        TextView imageTimestamp = findViewById(R.id.imageTimestamp);
        Button deleteButton = findViewById(R.id.deleteButton);

        imagePath = getIntent().getStringExtra("imagePath");

        if (imagePath == null || imagePath.isEmpty()) {
            Toast.makeText(this, "Image not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        File imageFile = new File(imagePath);

        Glide.with(this)
                .load(imageFile)
                .into(fullImageView);

        String date = new SimpleDateFormat(
                "dd/MM/yyyy HH:mm",
                Locale.getDefault()
        ).format(new Date(imageFile.lastModified()));

        imageTimestamp.setText("Taken on: " + date);

        deleteButton.setOnClickListener(v -> showDeleteDialog());
    }

    private void showDeleteDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Delete Image")
                .setMessage("Are you sure you want to delete this image?")
                .setPositiveButton("Delete", (dialog, which) -> deleteImage())
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void deleteImage() {
        File file = new File(imagePath);

        if (file.exists() && file.delete()) {

            Toast.makeText(
                    this,
                    "Image deleted",
                    Toast.LENGTH_SHORT
            ).show();

            Intent intent = new Intent(
                    this,
                    GalleryActivity.class
            );

            intent.addFlags(
                    Intent.FLAG_ACTIVITY_CLEAR_TOP
            );

            startActivity(intent);
            finish();

        } else {

            Toast.makeText(
                    this,
                    "Unable to delete image",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }
}
