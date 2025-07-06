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
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.storage.FirebaseStorage;

public class patndashboard extends AppCompatActivity {

    Button appointment,profile,patnappointments,startcall,logout,download;
    String cat1,cat2;

    ImageView patpick;
    DatabaseReference db;

    String username;
    public static  final  String SHARED_PREF = "sharedPrefs";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getSupportActionBar().hide();
        setContentView(R.layout.activity_patndashboard);

        String num = getIntent().getStringExtra("us");
        cat1 = "inclinic";
        cat2 = "video";
        String pat="patient";

        appointment = (Button) findViewById(R.id.offfline);
        logout = findViewById(R.id.logout);

        profile = (Button) findViewById(R.id.profile);
        patnappointments =(Button)findViewById(R.id.patnappointments);
        startcall = findViewById(R.id.startcall);
        download = findViewById(R.id.btndonwloadconsult);
        patpick = findViewById(R.id.patpick);
        db = FirebaseDatabase.getInstance().getReference("inclinic");
        Intent intent1 = getIntent();
        username = intent1.getStringExtra("patname");

        FirebaseStorage.getInstance().getReference().child("profilepics").child(username).getDownloadUrl()
                .addOnCompleteListener(task1 -> {
                    if (task1.isSuccessful()){
                        Uri uri = task1.getResult();
                        Glide.with(patndashboard.this).load(uri).apply(RequestOptions.circleCropTransform()).into(patpick);
                    }
                });

        appointment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(patndashboard.this,doctorList.class);
                intent.putExtra("patname",username);
                startActivity(intent);
            }
        });

        profile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(patndashboard.this, patientProf.class);
                intent.putExtra("patname",username);
                startActivity(intent);
            }
        });
        patnappointments.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(patndashboard.this,userlist.class);
                i.putExtra("patname",username);
                i.putExtra("cat","list");
                startActivity(i);
            }
        });
        startcall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(patndashboard.this, patientcon.class);
                intent.putExtra("patname",username);
                startActivity(intent);
            }
        });

        logout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SharedPreferences sharedPreferences = getSharedPreferences(SHARED_PREF,MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString("name","");
                editor.putString("category","");
                editor.apply();

                FirebaseDatabase.getInstance().getReference("UserInfo").child(username).child("FCMtoken").removeValue();

                Intent intent = new Intent(patndashboard.this, patnlogin1.class);
                startActivity(intent);
                finish();
            }
        });

        download.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(patndashboard.this, userlist4.class);
                intent.putExtra("patname",username);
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
                FirebaseDatabase.getInstance().getReference("UserInfo").child(username).child("FCMtoken").setValue(token);
            }
        });
    }
}