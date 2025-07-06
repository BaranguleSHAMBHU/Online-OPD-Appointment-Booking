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

public class userlist extends AppCompatActivity implements selectListener{

    RecyclerView recyclerView;
    DatabaseReference database;
    TextView noappoint;
    ArrayList<DocInfo> list;

    String docname,patname,cat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getSupportActionBar().hide();
        super.onCreate(savedInstanceState);
        FirebaseApp.initializeApp(userlist.this);
        setContentView(R.layout.activity_userlist);
        docname = getIntent().getStringExtra("username");
        patname = getIntent().getStringExtra("patname");
        cat = getIntent().getStringExtra("cat");
        noappoint = findViewById(R.id.noappoint);

        database = FirebaseDatabase.getInstance().getReference("inclinic/"+patname+"/"+"doc");
        recyclerView = findViewById(R.id.userList);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        list = new ArrayList<DocInfo>();
        MyAdapter myAdapter;
            myAdapter = new MyAdapter(this,list,this,cat);
            recyclerView.setAdapter(myAdapter);
            database.addValueEventListener(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {
                    if (snapshot.exists()) {
                        noappoint.setVisibility(View.INVISIBLE);
                        for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                            DocInfo user = dataSnapshot.getValue(DocInfo.class);
                            list.add(user);
                        }
                        myAdapter.notifyDataSetChanged();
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
    public void onItemClicked(DocInfo doc,int position) {
        new AlertDialog.Builder(userlist.this)
                .setTitle("Cancel Appointment")
                .setMessage("Are you sure you want to cancel the appointment")
                .setIcon(R.drawable.deletejpeg)
                .setCancelable(false)
                .setNegativeButton(android.R.string.no, null)
                .setPositiveButton(android.R.string.yes, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        DatabaseReference db1 = FirebaseDatabase.getInstance().getReference("inclinic/"+patname+"/"+"doc");
                        db1.child(list.get(position).getUsername()).removeValue();
                        DatabaseReference db2 = FirebaseDatabase.getInstance().getReference("inclinic/"+patname+"/"+"consult");
                        db2.child(list.get(position).getUsername()).removeValue();
                        DatabaseReference db3 = FirebaseDatabase.getInstance().getReference("inclinic/"+list.get(position).getUsername());
                        db3.child(patname).removeValue();
                        Intent intent = new Intent(userlist.this,com.example.megaproject.userlist.class);
                        intent.putExtra("patname",patname);
                        intent.putExtra("cat","list");
                        startActivity(intent);
                        finish();
                    }
                }).create().show();
    }

}