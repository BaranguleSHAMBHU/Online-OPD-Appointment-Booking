package com.example.megaproject;

import android.content.Context;
import android.content.Intent;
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

public class MyAdapter3 extends RecyclerView.Adapter<MyAdapter3.MyViewHolder3> {

    Context context;

    ArrayList<meethelper> list;

    ConsultListener select;


    public MyAdapter3(Context context, ArrayList<meethelper> list,ConsultListener select) {
        this.context = context;
        this.list = list;
        this.select = select;
    }

    @NonNull
    @Override
    public MyViewHolder3 onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.activity_patientconcultation,parent,false);
        return  new MyViewHolder3(v);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder3 holder, int position) {
        meethelper pat = list.get(position);
        holder.docname.setText(pat.getDocname());
        holder.meetlink.setText(pat.getLink());
        holder.btnstart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                select.onItemClick(list.get(position),position);
            }
        });

    }

    @Override
    public int getItemCount() {

        return list.size();
    }

    public static class MyViewHolder3  extends RecyclerView.ViewHolder{

        TextView docname, meetlink;
        Button btnstart;

        public MyViewHolder3(@NonNull View itemView) {
            super(itemView);

            docname = itemView.findViewById(R.id.consultdocname);
            meetlink = itemView.findViewById(R.id.link);
            btnstart = itemView.findViewById(R.id.btnstart);
        }
    }

}
