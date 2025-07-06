package com.example.megaproject;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.storage.FirebaseStorage;

public class doctdashboard extends AppCompatActivity {


    Button myprofile,myappointm,logout,upload;
    ImageView docprof;
    String username;
    public static  final  String SHARED_PREF = "sharedPrefs";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getSupportActionBar().hide();
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctdashboard);
        myprofile = (Button) findViewById(R.id.myprofile);
        myappointm = (Button) findViewById(R.id.myappoint);
        logout = (Button) findViewById(R.id.logout);
        upload = findViewById(R.id.doctorupload);
        docprof = findViewById(R.id.docprof);

        Intent intent1 = getIntent();
        username = intent1.getStringExtra("username");
        FirebaseStorage.getInstance().getReference().child("profilepics").child(username).getDownloadUrl()
                .addOnCompleteListener(task1 -> {
                    if (task1.isSuccessful()){
                        Uri uri = task1.getResult();
                        Glide.with(doctdashboard.this).load(uri).apply(RequestOptions.circleCropTransform()).into(docprof);
                    }
                });

        myprofile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(doctdashboard.this,doctprofile.class);
                intent.putExtra("username",username);
                startActivity(intent);
            }
        });
        myappointm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(doctdashboard.this,userlist2.class);
                intent.putExtra("username",username);
                startActivity(intent);
            }
        });
        logout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences sharedPreferences = getSharedPreferences(SHARED_PREF,MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString("name","");
                editor.putString("category","");
                editor.apply();

                FirebaseDatabase.getInstance().getReference("DocInfo").child(username).child("FCMtoken").removeValue();
                Intent intent = new Intent(doctdashboard.this,Doctlogin.class);
                startActivity(intent);
                finish();
            }
        });

        upload.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(doctdashboard.this,userlist3.class);
                intent.putExtra("username",username);
                startActivity(intent);
            }
        });


        getFCMToken();
    }

    private void getFCMToken() {
        FirebaseMessaging.getInstance().getToken().addOnCompleteListener(new OnCompleteListener<String>() {
            @Override
            public void onComplete(@NonNull Task<String> task) {
                String token = task.getResult();
                FirebaseDatabase.getInstance().getReference("DocInfo").child(username).child("FCMtoken").setValue(token);
            }
        });
    }
}