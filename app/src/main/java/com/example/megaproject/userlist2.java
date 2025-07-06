package com.example.megaproject;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.AlarmManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.example.megaproject.User;


import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Calendar;

import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;

public class userlist2 extends AppCompatActivity implements PatListener{

    RecyclerView recyclerView;
    DatabaseReference database;
    DatabaseReference db;

    ArrayList<inclinic> list;

    TextView noappoint;

    String docname,patname;

    AlarmManager alarmManager;

    Calendar calendar;

    PendingIntent pendingIntent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getSupportActionBar().hide();
        super.onCreate(savedInstanceState);
        FirebaseApp.initializeApp(userlist2.this);
        setContentView(R.layout.activity_userlist2);
        createNotificationChannel();

        docname = getIntent().getStringExtra("username");
        patname = getIntent().getStringExtra("patname");

        noappoint = findViewById(R.id.noappoint);


        database = FirebaseDatabase.getInstance().getReference("inclinic/"+docname);
        recyclerView = findViewById(R.id.userList2);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
            list = new ArrayList<inclinic>();
            MyAdapter2 myAdapter2;
            myAdapter2 = new MyAdapter2(this,list,this);
            recyclerView.setAdapter(myAdapter2);
            database.addValueEventListener(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {
                    if(snapshot.exists()){
                        noappoint.setVisibility(View.INVISIBLE);
                        for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                            inclinic user = dataSnapshot.getValue(inclinic.class);
                            list.add(user);
                        }
                        myAdapter2.notifyDataSetChanged();
                    }else{
                        noappoint.setVisibility(View.VISIBLE);
                    }
                }

                @Override
                public void onCancelled(@NonNull DatabaseError error) {

                }
            });
    }


    public void onItemClicked(inclinic pat,int position) {
        Intent intent = new Intent(userlist2.this,com.example.megaproject.consultation.class);
        intent.putExtra("patname",list.get(position).getFirstName());
        intent.putExtra("username",docname);
        startActivity(intent);
        finish();
    }

    public void onItemClick(inclinic pat,int position) {
        String pattime = pat.getTime();
        String hours = pattime.substring(0,2).trim();
        String min = pattime.substring(5,7).trim();

        int hoursOfDay = Integer.parseInt(hours);
        int minute = Integer.parseInt(min);
        minute -= 10;
        if (minute<0){
            hoursOfDay -=1;
            minute += 60;
        }
        calendar = Calendar.getInstance();
        calendar.set(Calendar.HOUR_OF_DAY, hoursOfDay);
        calendar.set(Calendar.MINUTE, minute);
        calendar.set(Calendar.SECOND,0);
        calendar.set(Calendar.MILLISECOND,0);
        setAlarm();
    }

    private void createNotificationChannel() {
        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.O){
            CharSequence name = "doctorxRemainderChannel";
            String desciption = "Channel for doctor appointment";
            int importance = NotificationManager.IMPORTANCE_HIGH;
            NotificationChannel channel = new NotificationChannel("doctorx",name,importance);
            channel.setDescription(desciption);

            NotificationManager notificationManager = getSystemService(NotificationManager.class);
            notificationManager.createNotificationChannel(channel);
        }
    }

    private void setAlarm() {
        alarmManager = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
        Intent intent = new Intent(this,DoctorNotificationReceiver.class);
        pendingIntent = PendingIntent.getBroadcast(this,0,intent,0);
        alarmManager.setInexactRepeating(AlarmManager.RTC_WAKEUP, calendar.getTimeInMillis(),
                AlarmManager.INTERVAL_DAY,pendingIntent);
        Toast.makeText(userlist2.this,"Reminder set successfully",Toast.LENGTH_SHORT).show();
    }

}