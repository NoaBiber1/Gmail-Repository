package com.advancedprog.memail.view.adapters;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;

import com.advancedprog.memail.R;

//this adapter will be used to make a spinner's first item text gray, to resemble EditText hint
public class HintAdapter extends ArrayAdapter<String> {
    private final int grayHint ;
    private final int black;

    public HintAdapter(Context context, String[] items) {
        super(context, android.R.layout.simple_spinner_item, items);

        this.grayHint = ContextCompat.getColor(context, R.color.gray_hint);
        this.black = ContextCompat.getColor(context, R.color.black);
    }

    @NonNull
    @Override
    public View getView(int position, View convertView, @NonNull ViewGroup parent) {
        View v = super.getView(position, convertView, parent);

        return this.paint(position, v);
    }

    @Override
    public View getDropDownView(int position, View convertView, @NonNull ViewGroup parent) {
        View v = super.getDropDownView(position, convertView, parent);

        return this.paint(position, v);
    }

    @Override
    public boolean isEnabled(int position) {
        int firstItem = 0;

        return position != firstItem;
    }

    //paints the spinner item's text gray if its the first, black otherwise
    private View paint(int position, View v) {
        int firstItem = 0;
        TextView item = (TextView) v;

        //first item's text will be colored as an hint
        if(position == firstItem) {
            item.setTextColor(this.grayHint);
        } else { //otherwise text is black
            item.setTextColor(this.black);
        }

        return v;
    }
}
