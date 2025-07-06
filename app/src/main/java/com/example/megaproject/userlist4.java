package com.example.megaproject;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.google.firebase.FirebaseApp;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.example.megaproject.User;


import java.util.ArrayList;

public class userlist4 extends AppCompatActivity implements PatientHistoryListener{

    RecyclerView recyclerView;
    DatabaseReference database;
    TextView noappoint;
    ArrayList<ConsaltImage> list;

    String docname,patname,cat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getSupportActionBar().hide();
        super.onCreate(savedInstanceState);
        FirebaseApp.initializeApp(userlist4.this);
        setContentView(R.layout.activity_userlist4);
        patname = getIntent().getStringExtra("patname");
        cat = getIntent().getStringExtra("cat");
        noappoint = findViewById(R.id.noappoint);

        database = FirebaseDatabase.getInstance().getReference("consultationsImages/"+patname);
        recyclerView = findViewById(R.id.userlist4);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        list = new ArrayList<ConsaltImage>();
        MyAdapter5 myAdapter5;
        myAdapter5 = new MyAdapter5(this,list,this);
        recyclerView.setAdapter(myAdapter5);
        database.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    noappoint.setVisibility(View.INVISIBLE);
                    for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                        ConsaltImage user = dataSnapshot.getValue(ConsaltImage.class);
                        list.add(user);
                    }
                    myAdapter5.notifyDataSetChanged();
                }
                else{
                    noappoint.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

    }
    public void onItemClicked(ConsaltImage pat,int position) {
        Intent intent = new Intent(userlist4.this,ImageConsultation.class);
        intent.putExtra("patname",patname);
        intent.putExtra("username",pat.getDocname());
        startActivity(intent);
    }

}