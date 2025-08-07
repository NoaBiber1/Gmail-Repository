package com.advancedprog.memail.adapters;

import static androidx.core.content.ContextCompat.startActivity;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import java.text.SimpleDateFormat;
import java.util.Locale;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.advancedprog.memail.R;
import com.advancedprog.memail.model.entity.EnhancedMail;
import com.advancedprog.memail.model.entity.Mail;
import com.advancedprog.memail.model.entity.Token;
import com.advancedprog.memail.view.MailWindowActivity;
import com.advancedprog.memail.view.activities.MailListActivity;
import com.advancedprog.memail.viewmodel.MailViewModel;

import java.util.List;

public class MailListAdapter extends RecyclerView.Adapter<MailListAdapter.MailViewHolder> {

    private Context context;
    private List<EnhancedMail> mails;
    private Mail query;
    private final Token token;
    private MailViewModel mvm;

    public MailListAdapter(Context context, List<EnhancedMail> mails, Mail query, Token token, MailViewModel mvm) {
        this.context = context;
        this.mails = mails;
        this.query = query;
        this.token = token;
        this.mvm = mvm;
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
        EnhancedMail mail = mails.get(position);
        holder.itemView.setOnClickListener(v -> {
            Intent i = new Intent(context, MailWindowActivity.class);
            i.putExtra("token", token);
            i.putExtra("mail", mail);
            startActivity(context, i, null);
        });
        holder.senderName.setText(mail.getSenderName());
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm", Locale.getDefault());
        holder.mailTime.setText(sdf.format(mail.getTime()));
        holder.mailTitle.setText(mail.getTitle());
        holder.mailContent.setText(mail.getContent());
        holder.favorite.setOnClickListener(v -> {
            if(mail.getIsFavorite()) {
                holder.favorite.setImageResource(R.drawable.baseline_unfavorite_24);
                mvm.unmarkAsFavorite(token, mail.getId());
            } else {
                holder.favorite.setImageResource(R.drawable.baseline_favorite_24);
                mvm.markAsFavorite(token, mail.getId());
            }
        });
        holder.delete.setOnClickListener(v -> {
            mvm.deleteMail(token, mail.getId());
            mvm.getAllMails(token, query);
        });
        holder.markUnread.setOnClickListener(v -> mvm.setReadStatus(token, mail));
        holder.spam.setOnClickListener(v -> {
            if(mail.getIsSpam()) {
                mvm.unmarkAsSpam(token, mail.getId());
            } else {
                mvm.markAsSpam(token, mail.getId());
            }
            mvm.getAllMails(token, query);
        });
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
        ImageButton favorite;
        ImageButton delete;
        ImageButton markUnread;
        ImageButton spam;

        public MailViewHolder(@NonNull View itemView) {
            super(itemView);
            senderName = itemView.findViewById(R.id.senderName);
            mailTime = itemView.findViewById(R.id.mailTime);
            mailTitle = itemView.findViewById(R.id.mailTitle);
            mailContent = itemView.findViewById(R.id.mailContent);
            favorite = itemView.findViewById(R.id.item_favorite);
            delete = itemView.findViewById(R.id.item_delete);
            markUnread = itemView.findViewById(R.id.item_unread);
            spam = itemView.findViewById(R.id.item_spam);
        }
    }

    public void setMails(List<EnhancedMail> newMails) {
        this.mails = newMails;
        notifyDataSetChanged();
    }
}