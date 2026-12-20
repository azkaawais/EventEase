package com.azka.eventease;

public final class Event {
    public final int id;
    public final String name, date, time, venue, organiser, phone, website, description, rules, seats;
    public Event(int id, String name, String date, String time, String venue, String organiser,
                 String phone, String website, String description, String rules, String seats) {
        this.id = id; this.name = name; this.date = date; this.time = time; this.venue = venue;
        this.organiser = organiser; this.phone = phone; this.website = website;
        this.description = description; this.rules = rules; this.seats = seats;
    }
}
