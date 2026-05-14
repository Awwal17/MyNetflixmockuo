package com.example.myapplication.adapters;

import android.content.Context;
import android.graphics.drawable.Icon;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageSwitcher;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.models.Workers;

import java.io.ObjectInputStream;
import java.util.List;

public class ItemListAdapter extends RecyclerView.Adapter<ItemListAdapter.ViewHolder> {
    private final List<Workers> details;
    private final Context context;
    public ItemListAdapter(Context context, List<Workers> details){
        this.context = context;
        this.details = details;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.custom_herolist_item,parent,false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.profileImage.setImageResource(details.get(position).getImage());
        holder.name.setText(details.get(position).getName());
        holder.age.setText(details.get(position).getAge());
        holder.occupation.setText(details.get(position).getOccupation());
        holder.ethnicity.setText(details.get(position).getEthnicity());
    }

    @Override
    public int getItemCount() {
        return details.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        private final TextView name, age, occupation;
        private final Button ethnicity;
        public ImageView profileImage;
        //public ImageView imageView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.nameText);
            age = itemView.findViewById(R.id.ageText);
            occupation = itemView.findViewById(R.id.jobText);
            ethnicity = itemView.findViewById(R.id.ethnicBtn);
            profileImage = itemView.findViewById(R.id.profileImage);

        }
    }
}
