package com.advancedprog.memail.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import java.text.SimpleDateFormat;
import java.util.Locale;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.advancedprog.memail.R;
import com.advancedprog.memail.model.entity.Mail;

import java.util.List;

public class MailListAdapter extends RecyclerView.Adapter<MailListAdapter.MailViewHolder> {

    private List<Mail> mails;

    public MailListAdapter(List<Mail> mails) {
        this.mails = mails;
    }

    @NonNull
    @Override
    public MailViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.mail_item, parent, false);
        return new MailViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull MailViewHolder holder, int position) {
        Mail mail = mails.get(position);
        holder.senderName.setText(String.valueOf(mail.getSender()));
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm", Locale.getDefault());
        holder.mailTime.setText(sdf.format(mail.getTime()));
        holder.mailTitle.setText(mail.getTitle());
        holder.mailContent.setText(mail.getContent());
    }

    @Override
    public int getItemCount() {
        return mails != null ? mails.size() : 0;
    }

    public static class MailViewHolder extends RecyclerView.ViewHolder {
        TextView senderName;
        TextView mailTime;
        TextView mailTitle;
        TextView mailContent;

        public MailViewHolder(@NonNull View itemView) {
            super(itemView);
            senderName = itemView.findViewById(R.id.senderName);
            mailTime = itemView.findViewById(R.id.mailTime);
            mailTitle = itemView.findViewById(R.id.mailTitle);
            mailContent = itemView.findViewById(R.id.mailContent);
        }
    }

    public void setMails(List<Mail> newMails) {
        this.mails = newMails;
        notifyDataSetChanged();
    }
}