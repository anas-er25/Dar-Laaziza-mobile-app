package com.restaut.app.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

import com.restaut.app.R;

public class VideoDialogFragment extends DialogFragment {

    private static final String ARG_VIDEO_URL = "video_url";
    private WebView webView;

    public static VideoDialogFragment newInstance(String videoUrl) {
        VideoDialogFragment fragment = new VideoDialogFragment();
        Bundle args = new Bundle();
        args.putString(ARG_VIDEO_URL, videoUrl);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.dialog_video, container, false);

        webView = view.findViewById(R.id.videoWebView);
        setupWebView();

        return view;
    }

    private void setupWebView() {
        String videoUrl = getArguments().getString(ARG_VIDEO_URL);

        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.setWebChromeClient(new WebChromeClient());
        webView.setWebViewClient(new WebViewClient());

        // HTML pour intégrer la vidéo YouTube
        String html = "<!DOCTYPE html>" +
                "<html>" +
                "<body style='margin:0;padding:0;'>" +
                "<iframe width='100%' height='100%' src='" + videoUrl +
                "' frameborder='0' allow='accelerometer; autoplay; encrypted-media; gyroscope; picture-in-picture' allowfullscreen></iframe>" +
                "</body>" +
                "</html>";

        webView.loadData(html, "text/html", "utf-8");
    }

    @Override
    public void onStart() {
        super.onStart();
        if (getDialog() != null) {
            int width = ViewGroup.LayoutParams.MATCH_PARENT;
            int height = ViewGroup.LayoutParams.MATCH_PARENT;
            getDialog().getWindow().setLayout(width, height);
        }
    }

    @Override
    public void onDestroyView() {
        if (webView != null) {
            webView.destroy();
        }
        super.onDestroyView();
    }
}