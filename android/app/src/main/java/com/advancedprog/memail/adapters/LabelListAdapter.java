package com.advancedprog.memail.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.advancedprog.memail.R;
import com.advancedprog.memail.model.entity.Label;

import java.util.List;

public class LabelListAdapter  extends RecyclerView.Adapter<LabelListAdapter.LabelViewHolder>{
    private List<Label> labels;

    public LabelListAdapter(List<Label> labels) {
        this.labels = labels;
    }

    @NonNull
    @Override
    public LabelListAdapter.LabelViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.label_item, parent, false);
        return new LabelListAdapter.LabelViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull LabelListAdapter.LabelViewHolder holder, int position) {
        Label label = labels.get(position);
        holder.labelName.setText(String.valueOf(label.getName()));
    }

    @Override
    public int getItemCount() {
        return labels != null ? labels.size() : 0;
    }

    public static class LabelViewHolder extends RecyclerView.ViewHolder {
        TextView labelName;

        public LabelViewHolder(@NonNull View itemView) {
            super(itemView);
            labelName = itemView.findViewById(R.id.labelName);
        }
    }

    public void setLabels(List<Label> labels) {
        this.labels = labels;
        notifyDataSetChanged();
    }

}