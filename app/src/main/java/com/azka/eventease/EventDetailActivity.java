package com.azka.eventease;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.appbar.MaterialToolbar;

public class EventDetailActivity extends AppCompatActivity {
    public static final String EXTRA_EVENT_ID = "eventease.event_id";
    private Event event;
    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_event_detail);
        event = EventData.get(this, getIntent().getIntExtra(EXTRA_EVENT_ID, 0));
        MaterialToolbar toolbar = findViewById(R.id.detailToolbar);
        toolbar.setNavigationOnClickListener(v -> finish());
        ((ImageView) findViewById(R.id.detailBanner)).setImageResource(EventData.imageFor(event.id));
        ((TextView) findViewById(R.id.detailTitle)).setText(event.name);
        ((TextView) findViewById(R.id.detailDate)).setText(getString(R.string.event_date_time, event.date, event.time));
        ((TextView) findViewById(R.id.detailVenue)).setText(event.venue);
        ((TextView) findViewById(R.id.detailOrganiser)).setText(event.organiser);
        ((TextView) findViewById(R.id.detailSeats)).setText(getString(R.string.seats_available, event.seats));
        ((TextView) findViewById(R.id.detailDescription)).setText(event.description);
        ((TextView) findViewById(R.id.detailRules)).setText(event.rules);
        findViewById(R.id.registerNowButton).setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            intent.putExtra(MainActivity.EXTRA_TAB, R.id.nav_register);
            intent.putExtra(MainActivity.EXTRA_EVENT_ID, event.id);
            startActivity(intent);
        });
        findViewById(R.id.callOrganiserButton).setOnClickListener(v ->
                startActivity(new Intent(Intent.ACTION_DIAL, Uri.parse(getString(R.string.tel_prefix) + event.phone))));
        findViewById(R.id.eventPageButton).setOnClickListener(v ->
                startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(event.website))));
        findViewById(R.id.shareEventButton).setOnClickListener(v -> {
            Intent share = new Intent(Intent.ACTION_SEND);
            share.setType(getString(R.string.share_mime_type));
            share.putExtra(Intent.EXTRA_TEXT, getString(R.string.share_event_text, event.name, event.date, event.venue));
            startActivity(Intent.createChooser(share, getString(R.string.share_title)));
        });
    }
}
