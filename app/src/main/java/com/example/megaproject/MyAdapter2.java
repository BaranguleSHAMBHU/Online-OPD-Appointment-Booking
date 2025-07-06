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

public class MyAdapter2 extends RecyclerView.Adapter<MyAdapter2.MyViewHolder2> {

    Context context;

    ArrayList<inclinic> list;

    private PatListener select;

    public MyAdapter2(Context context, ArrayList<inclinic> list,PatListener select) {
        this.context = context;
        this.list = list;
        this.select = select;
    }

    @NonNull
    @Override
    public MyViewHolder2 onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item,parent,false);
        return  new MyViewHolder2(v);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder2 holder, int position) {
        inclinic pat = list.get(position);
        if (pat.getCat().equals("video")){
            holder.btnconsult.setVisibility(View.VISIBLE);
        }else{
            holder.btnconsult.setVisibility(View.INVISIBLE);
        }
        holder.patname.setText(pat.getFirstName());
        holder.patemail.setText(pat.getEmail());
        holder.patcat.setText(pat.getCat()+" consultation");
        holder.patdate.setText(pat.getDate());
        holder.pattime.setText(pat.getTime());
        holder.btnconsult.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                select.onItemClicked(list.get(position),position);
            }
        });
        holder.btnset.setOnClickListener(new View.OnClickListener() {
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

    public static class MyViewHolder2  extends RecyclerView.ViewHolder{

        TextView patname, patemail, pattime, patcat, patdate;
        Button btnconsult, btnset;

        public MyViewHolder2(@NonNull View itemView) {
            super(itemView);

            patname = itemView.findViewById(R.id.patname);
            patemail = itemView.findViewById(R.id.patemail);
            patcat = itemView.findViewById(R.id.patcat);
            patdate = itemView.findViewById(R.id.patdate);
            pattime = itemView.findViewById(R.id.pattime);
            btnconsult = itemView.findViewById(R.id.btnconsult);
            btnset = itemView.findViewById(R.id.btnreminder);
        }
    }

}
