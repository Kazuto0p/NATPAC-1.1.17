package com.natpac.myapp;

import android.content.Context;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class CustomAdapter extends ArrayAdapter<String> {
    private final List<String> items;
    private final LayoutInflater inflater;
    private boolean isDeleteMode;
    private SparseBooleanArray checkedItems;

    public CustomAdapter(Context context, List<String> items, boolean isDeleteMode) {
        super(context, R.layout.list_item_with_checkbox, items);
        this.items = items;
        this.inflater = LayoutInflater.from(context);
        this.isDeleteMode = isDeleteMode;
        this.checkedItems = new SparseBooleanArray();
    }

    public void setDeleteMode(boolean isDeleteMode) {
        this.isDeleteMode = isDeleteMode;
        notifyDataSetChanged();
    }

    public SparseBooleanArray getCheckedItems() {
        return checkedItems;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.list_item_with_checkbox, parent, false);
            holder = new ViewHolder();
            holder.checkBox = convertView.findViewById(R.id.check_box);
            holder.textView = convertView.findViewById(R.id.text_view);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.textView.setText(items.get(position));
        holder.checkBox.setChecked(checkedItems.get(position, false));
        holder.checkBox.setVisibility(isDeleteMode ? View.VISIBLE : View.GONE);

        holder.checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            checkedItems.put(position, isChecked);
        });

        return convertView;
    }

    static class ViewHolder {
        CheckBox checkBox;
        TextView textView;
    }
}
