package com.azka.eventease;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class EventsFragment extends Fragment {
    @Nullable @Override public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, @Nullable Bundle state) {
        View root = inflater.inflate(R.layout.fragment_events, parent, false);
        LinearLayout list = root.findViewById(R.id.eventList);
        for (int i = 0; i < EventData.count(requireContext()); i++) {
            Event event = EventData.get(requireContext(), i);
            View card = inflater.inflate(R.layout.item_event_card, list, false);
            ((ImageView) card.findViewById(R.id.eventBanner)).setImageResource(EventData.imageFor(i));
            ((TextView) card.findViewById(R.id.eventTitle)).setText(event.name);
            ((TextView) card.findViewById(R.id.eventDate)).setText(getString(R.string.event_date_time, event.date, event.time));
            ((TextView) card.findViewById(R.id.eventVenue)).setText(event.venue);
            Button details = card.findViewById(R.id.eventDetailsButton);
            details.setOnClickListener(v -> {
                Intent intent = new Intent(requireContext(), EventDetailActivity.class);
                intent.putExtra(EventDetailActivity.EXTRA_EVENT_ID, event.id);
                startActivity(intent);
            });
            list.addView(card);
        }
        root.findViewById(R.id.openRegistrationButton).setOnClickListener(v -> {
            Intent intent = new Intent(requireContext(), MainActivity.class);
            intent.putExtra(MainActivity.EXTRA_TAB, R.id.nav_register);
            startActivity(intent);
        });
        return root;
    }
}
