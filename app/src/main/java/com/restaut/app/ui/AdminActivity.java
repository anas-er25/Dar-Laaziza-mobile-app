package com.restaut.app.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.restaut.app.R;
import com.restaut.app.adapters.VideoGridAdapter;
import com.restaut.app.models.Video;

import java.util.ArrayList;
import java.util.List;

public class AdminActivity extends AppCompatActivity {

    private GridView videoGrid;
    private List<Video> videos;
    private VideoGridAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        initViews();
        setupVideos();
        setupClickListeners();
    }

    private void initViews() {
        videoGrid = findViewById(R.id.adminVideoGrid);
    }

    private void setupVideos() {
        videos = getSampleVideos();
        adapter = new VideoGridAdapter(this, videos);
        videoGrid.setAdapter(adapter);
    }

    private List<Video> getSampleVideos() {
        List<Video> videoList = new ArrayList<>();

        videoList.add(new Video(
                "Préparation Tajine",
                "https://img.youtube.com/vi/4nfZcqiFJ_c/mqdefault.jpg",
                "https://www.youtube.com/embed/4nfZcqiFJ_c"
        ));

        videoList.add(new Video(
                "Couscous Traditionnel",
                "https://img.youtube.com/vi/sxuonmIjCdc/mqdefault.jpg",
                "https://www.youtube.com/embed/sxuonmIjCdc"
        ));

        videoList.add(new Video(
                "Pastilla Marocaine",
                "https://img.youtube.com/vi/uozPyK50kCM/mqdefault.jpg",
                "https://www.youtube.com/embed/uozPyK50kCM"
        ));

        videoList.add(new Video(
                "Harira Soupe",
                "https://img.youtube.com/vi/jz3Su2zr8j8/mqdefault.jpg",
                "https://www.youtube.com/embed/jz3Su2zr8j8"
        ));

        videoList.add(new Video(
                "Méchoui d'Agneau",
                "https://img.youtube.com/vi/vvoh7HUlIYA/mqdefault.jpg",
                "https://www.youtube.com/embed/vvoh7HUlIYA"
        ));

        videoList.add(new Video(
                "Thé à la Menthe",
                "https://img.youtube.com/vi/r_pXdTx2VZI/mqdefault.jpg",
                "https://www.youtube.com/embed/r_pXdTx2VZI"
        ));

        return videoList;
    }

    private void setupClickListeners() {
        videoGrid.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Video video = videos.get(position);
                openVideoDialog(video);
            }
        });
    }

    private void openVideoDialog(Video video) {
        VideoDialogFragment dialog = VideoDialogFragment.newInstance(video.getVideoUrl());
        dialog.show(getSupportFragmentManager(), "VideoDialogFragment");
    }
}