package com.example.tarea3p11;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

public class ImageAdapter extends BaseAdapter {
    Context context;
    String[] imageNames;
    int[] imageResIds;
    LayoutInflater inflater;

    public ImageAdapter(Context context, String[] names, int[] resIds) {
        this.context = context;
        this.imageNames = names;
        this.imageResIds = resIds;
        inflater = LayoutInflater.from(context);
    }

    @Override public int getCount() { return imageNames.length; }
    @Override public Object getItem(int position) { return imageNames[position]; }
    @Override public long getItemId(int position) { return position; }

    static class ViewHolder {
        ImageView ivImage;
        TextView tvImageName;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.item_image, parent, false);
            holder = new ViewHolder();
            holder.ivImage = convertView.findViewById(R.id.ivImage);
            holder.tvImageName = convertView.findViewById(R.id.tvImageName);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        holder.ivImage.setImageResource(imageResIds[position]);
        holder.tvImageName.setText(imageNames[position]);
        return convertView;
    }
}
