package com.example.megaproject;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MyAdapter5 extends RecyclerView.Adapter<MyAdapter5.MyViewHolder5> {

    Context context;

    ArrayList<ConsaltImage> list;

    private PatientHistoryListener select;
    public MyAdapter5(Context context, ArrayList<ConsaltImage> list,PatientHistoryListener select) {
        this.context = context;
        this.list = list;
        this.select = select;
    }

    @NonNull
    @Override
    public MyViewHolder5 onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.activity_pathistory,parent,false);
        return  new MyViewHolder5(v);
    }

    @SuppressLint("RecyclerView")
    @Override
    public void onBindViewHolder(@NonNull MyViewHolder5 holder, int position) {
        ConsaltImage doc = list.get(position);
        holder.doctorname.setText(doc.getDocname());
        holder.doctoremail.setText(doc.getEmail());
        holder.doctordate.setText(doc.getDate());

        holder.download.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                select.onItemClicked(list.get(position),position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class MyViewHolder5 extends RecyclerView.ViewHolder{

        TextView doctorname, doctoremail, doctordate, doctortime;
        Button download;

        public MyViewHolder5(@NonNull View itemView) {
            super(itemView);
            doctorname = itemView.findViewById(R.id.doctorname);
            doctoremail = itemView.findViewById(R.id.doctoremail);
            download = itemView.findViewById(R.id.btndownload);
            doctordate = itemView.findViewById(R.id.doctdate);
        }
    }

}

