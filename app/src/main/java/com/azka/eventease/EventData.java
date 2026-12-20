package com.azka.eventease;

import android.content.Context;

public final class EventData {
    private EventData() {}
    public static Event get(Context context, int id) {
        String[][] values = {
                context.getResources().getStringArray(R.array.event_names),
                context.getResources().getStringArray(R.array.event_dates),
                context.getResources().getStringArray(R.array.event_times),
                context.getResources().getStringArray(R.array.event_venues),
                context.getResources().getStringArray(R.array.event_organisers),
                context.getResources().getStringArray(R.array.event_phones),
                context.getResources().getStringArray(R.array.event_websites),
                context.getResources().getStringArray(R.array.event_descriptions),
                context.getResources().getStringArray(R.array.event_rules),
                context.getResources().getStringArray(R.array.event_seats)
        };
        int index = Math.max(0, Math.min(id, values[0].length - 1));
        return new Event(index, values[0][index], values[1][index], values[2][index], values[3][index],
                values[4][index], values[5][index], values[6][index], values[7][index], values[8][index], values[9][index]);
    }
    public static int imageFor(int id) {
        int[] images = { R.drawable.event_tech, R.drawable.event_sports, R.drawable.event_career, R.drawable.event_culture };
        return images[Math.max(0, Math.min(id, images.length - 1))];
    }
    public static int count(Context context) { return context.getResources().getStringArray(R.array.event_names).length; }
}
