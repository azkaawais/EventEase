package com.azka.eventease;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {
    public static final String EXTRA_TAB = "eventease.tab";
    public static final String EXTRA_EVENT_ID = "eventease.event_id";
    private BottomNavigationView bottomNavigation;
    private int selectedEventId = 0;

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_main);
        MaterialToolbar toolbar = findViewById(R.id.topAppBar);
        setSupportActionBar(toolbar);
        bottomNavigation = findViewById(R.id.bottomNavigation);
        BottomNavigationView.OnItemSelectedListener navigationListener = item -> {
            if (item.getItemId() == R.id.nav_events) showFragment(new EventsFragment());
            else if (item.getItemId() == R.id.nav_register) showRegister();
            else if (item.getItemId() == R.id.nav_about) showFragment(new AboutFragment());
            else return false;
            return true;
        };
        if (state == null) {
            bottomNavigation.setOnItemSelectedListener(navigationListener);
            selectFromIntent(getIntent());
        } else {
            selectedEventId = state.getInt(EXTRA_EVENT_ID, 0);
            int selectedTab = state.getInt(EXTRA_TAB, R.id.nav_events);
            bottomNavigation.setSelectedItemId(selectedTab);
            if (getSupportFragmentManager().findFragmentById(R.id.fragmentContainer) == null) {
                if (selectedTab == R.id.nav_register) showRegister();
                else if (selectedTab == R.id.nav_about) showFragment(new AboutFragment());
                else showFragment(new EventsFragment());
            }
            bottomNavigation.setOnItemSelectedListener(navigationListener);
        }
    }

    @Override protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        selectFromIntent(intent);
    }

    private void selectFromIntent(Intent intent) {
        selectedEventId = intent.getIntExtra(EXTRA_EVENT_ID, 0);
        bottomNavigation.setSelectedItemId(intent.getIntExtra(EXTRA_TAB, R.id.nav_events));
    }

    private void showRegister() { showFragment(RegisterFragment.newInstance(selectedEventId)); }
    private void showFragment(Fragment fragment) {
        getSupportFragmentManager().beginTransaction().replace(R.id.fragmentContainer, fragment).commit();
    }

    public void clearRegistrationForm() {
        Fragment current = getSupportFragmentManager().findFragmentById(R.id.fragmentContainer);
        if (current instanceof RegisterFragment) ((RegisterFragment) current).confirmClear();
        else new AlertDialog.Builder(this).setTitle(R.string.clear_form_title)
                .setMessage(R.string.clear_form_open_message).setNegativeButton(R.string.cancel, null)
                .setPositiveButton(R.string.open_register, (dialog, which) -> bottomNavigation.setSelectedItemId(R.id.nav_register)).show();
    }

    @Override public boolean onCreateOptionsMenu(Menu menu) { getMenuInflater().inflate(R.menu.main_menu, menu); return true; }
    @Override public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.menu_help) {
            new AlertDialog.Builder(this).setTitle(R.string.help_title).setMessage(R.string.help_body)
                    .setPositiveButton(R.string.got_it, null).show();
            return true;
        }
        if (item.getItemId() == R.id.menu_clear_form) { clearRegistrationForm(); return true; }
        if (item.getItemId() == R.id.menu_about) { bottomNavigation.setSelectedItemId(R.id.nav_about); return true; }
        return super.onOptionsItemSelected(item);
    }
    @Override protected void onSaveInstanceState(@NonNull Bundle out) {
        out.putInt(EXTRA_EVENT_ID, selectedEventId);
        out.putInt(EXTRA_TAB, bottomNavigation.getSelectedItemId());
        super.onSaveInstanceState(out);
    }
}
