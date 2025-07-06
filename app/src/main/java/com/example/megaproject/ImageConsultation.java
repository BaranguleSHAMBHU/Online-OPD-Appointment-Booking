package com.example.megaproject;

import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.storage.FirebaseStorage;

public class ImageConsultation extends AppCompatActivity {

    String docname,patname;

    ImageView image;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getSupportActionBar().hide();
        setContentView(R.layout.activity_image_consultation);
        patname = getIntent().getStringExtra("patname");
        docname = getIntent().getStringExtra("username");
        image = findViewById(R.id.imageView14);
        FirebaseStorage.getInstance().getReference()
                .child("consultation")
                .child(docname + patname)
                .getDownloadUrl()
                .addOnCompleteListener(task1 -> {
                    if (task1.isSuccessful()) {
                        Uri uri = task1.getResult();
                        Log.d("MyTag", "Image URL: " + uri.toString());
                        Glide.with(ImageConsultation.this)
                                .load(uri)
                                .into(image);
                    } else {
                        Log.e("MyTag", "Failed to fetch image URL", task1.getException());
                    }
                })
                .addOnFailureListener(e -> {
                    Log.e("MyTag", "Error loading image", e);
                });

    }
}
