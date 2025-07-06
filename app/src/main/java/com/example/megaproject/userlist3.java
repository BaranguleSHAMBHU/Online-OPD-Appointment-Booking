package com.example.megaproject;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.webkit.MimeTypeMap;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.github.dhaval2404.imagepicker.ImagePicker;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.example.megaproject.User;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;


import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;

public class userlist3 extends AppCompatActivity implements ConsultationListener{

    RecyclerView recyclerView;
    DatabaseReference database;
    DatabaseReference db;

    ArrayList<ConsultationHistory> list;

    ActivityResultLauncher<Intent> imagePickLauncher;

    TextView noappoint;

    String docname,patname,email;;

    DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReference("consultationsImages");


    Uri selectedImageUri;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getSupportActionBar().hide();
        super.onCreate(savedInstanceState);
        FirebaseApp.initializeApp(userlist3.this);
        setContentView(R.layout.activity_userlist3);

        imagePickLauncher =  registerForActivityResult(new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == Activity.RESULT_OK){
                        Intent data = result.getData();
                        if (data!= null && data.getData()!=null){
                            selectedImageUri = data.getData();
                            if (selectedImageUri!=null){
                                FirebaseStorage.getInstance().getReference().child("consultation").child(docname+patname).putFile(selectedImageUri)
                                        .addOnCompleteListener(task -> {
                                            db = FirebaseDatabase.getInstance().getReference("DocInfo");
                                            db.child(docname).get().addOnCompleteListener(new OnCompleteListener<DataSnapshot>() {
                                                @Override
                                                public void onComplete(@NonNull Task<DataSnapshot> task) {
                                                    if (task.isSuccessful()){
                                                        DataSnapshot data = task.getResult();
                                                        email = String.valueOf(data.child("emailaddress").getValue());
                                                        Calendar calendar = Calendar.getInstance();
                                                        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MM-yyyy");
                                                        String date = simpleDateFormat.format(calendar.getTime());

                                                        ConsaltImage image = new ConsaltImage(selectedImageUri.toString(),docname,email,date);
                                                        databaseReference.child(patname).child(docname).setValue(image);
                                                        Toast.makeText(userlist3.this,"Consultation uploaded successfully",Toast.LENGTH_SHORT).show();

                                                        db = FirebaseDatabase.getInstance().getReference("history");
                                                        db.child(docname).child(patname).removeValue();
                                                        Intent intent = new Intent(userlist3.this, userlist3.class);
                                                        intent.putExtra("username", docname);
                                                        startActivity(intent);
                                                        finish();
                                                    }
                                                }
                                            });
                                        });
                            }
                        }
                    }
                });

        docname = getIntent().getStringExtra("username");

        noappoint = findViewById(R.id.noappoint);

        database = FirebaseDatabase.getInstance().getReference("history/"+docname);
        recyclerView = findViewById(R.id.userList3);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        list = new ArrayList<ConsultationHistory>();
        MyAdapter4 myAdapter4;
        myAdapter4 = new MyAdapter4(this,list,this);
        recyclerView.setAdapter(myAdapter4);
        database.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if(snapshot.exists()){
                    noappoint.setVisibility(View.INVISIBLE);
                    for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                        ConsultationHistory user = dataSnapshot.getValue(ConsultationHistory.class);
                        list.add(user);
                    }
                    myAdapter4.notifyDataSetChanged();
                }else{
                    noappoint.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
    }

    @Override
    public void onItemClicked(ConsultationHistory pat, int position) {
        patname = pat.getFirstName();
        ImagePicker.with(this).cropSquare().compress(712).maxResultSize(712,712)
                .createIntent(new Function1<Intent, Unit>() {
                    @Override
                    public Unit invoke(Intent intent) {
                        imagePickLauncher.launch(intent);
                        return null;
                    }
                });
    }
}