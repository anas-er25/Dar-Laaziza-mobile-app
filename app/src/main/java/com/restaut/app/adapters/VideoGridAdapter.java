package com.restaut.app.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.restaut.app.R;
import com.restaut.app.models.Video;

import java.util.List;

public class VideoGridAdapter extends BaseAdapter {

    private Context context;
    private List<Video> videos;

    public VideoGridAdapter(Context context, List<Video> videos) {
        this.context = context;
        this.videos = videos;
    }

    @Override
    public int getCount() {
        return videos.size();
    }

    @Override
    public Object getItem(int position) {
        return videos.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_video, parent, false);
        }

        Video video = videos.get(position);

        ImageView thumbnail = convertView.findViewById(R.id.videoThumbnail);
        TextView title = convertView.findViewById(R.id.videoTitle);
        ImageView playIcon = convertView.findViewById(R.id.playIcon);

        title.setText(video.getTitle());

        // Charger l'image avec Glide
        Glide.with(context)
                .load(video.getThumbnailUrl())
                .placeholder(R.drawable.tajine_poulet)
                .error(R.drawable.tajine_poulet)
                .into(thumbnail);

        return convertView;
    }
}