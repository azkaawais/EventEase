package com.azka.eventease;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class AboutFragment extends Fragment {
    @Nullable @Override public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, @Nullable Bundle state) {
        View root = inflater.inflate(R.layout.fragment_about, parent, false);
        root.findViewById(R.id.aboutWebsiteButton).setOnClickListener(v ->
                startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(getString(R.string.college_website)))));
        root.findViewById(R.id.aboutShareButton).setOnClickListener(v -> {
            Intent share = new Intent(Intent.ACTION_SEND);
            share.setType(getString(R.string.share_mime_type));
            share.putExtra(Intent.EXTRA_TEXT, getString(R.string.share_app_text));
            startActivity(Intent.createChooser(share, getString(R.string.share_title)));
        });
        return root;
    }
}
