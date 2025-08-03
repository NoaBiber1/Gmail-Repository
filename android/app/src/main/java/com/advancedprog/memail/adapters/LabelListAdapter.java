package com.advancedprog.memail.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.advancedprog.memail.R;
import com.advancedprog.memail.model.entity.LabelMenuItem;

import java.util.ArrayList;
import java.util.List;

public class LabelListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private List<LabelMenuItem> items = new ArrayList<>();

    private static final int TYPE_FIXED_FOLDER = LabelMenuItem.TYPE_FIXED_FOLDER;
    private static final int TYPE_USER_LABEL = LabelMenuItem.TYPE_USER_LABEL;

    private OnLabelClickListener listener;

    public interface OnLabelClickListener {
        void onLabelClick(LabelMenuItem item);
    }

    public void setOnLabelClickListener(OnLabelClickListener listener) {
        this.listener = listener;
    }

    public void setItems(List<LabelMenuItem> items) {
        this.items = items;
        notifyDataSetChanged();
    }

    @Override
    public int getItemViewType(int position) {
        return items.get(position).getType();
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == TYPE_FIXED_FOLDER) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.menu_fixed_folder_item, parent, false);
            return new FixedFolderViewHolder(view);
        } else {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.menu_user_label_item, parent, false);
            return new UserLabelViewHolder(view);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        LabelMenuItem item = items.get(position);
        if (holder instanceof FixedFolderViewHolder) {
            ((FixedFolderViewHolder) holder).bind(item);
            holder.itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onLabelClick(item);
                }
            });
        } else if (holder instanceof UserLabelViewHolder) {
            ((UserLabelViewHolder) holder).bind(item);
            holder.itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onLabelClick(item);
                }
            });
        }
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class FixedFolderViewHolder extends RecyclerView.ViewHolder {
        TextView name;

        public FixedFolderViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.folderName);
        }

        void bind(LabelMenuItem item) {
            name.setText(item.getName());
        }
    }

    static class UserLabelViewHolder extends RecyclerView.ViewHolder {
        TextView labelName;

        public UserLabelViewHolder(@NonNull View itemView) {
            super(itemView);
            labelName = itemView.findViewById(R.id.labelName);
        }

        void bind(LabelMenuItem item) {
            labelName.setText(item.getName());
        }
    }
}