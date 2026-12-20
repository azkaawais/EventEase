package com.azka.eventease;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.google.android.material.appbar.MaterialToolbar;

public class ConfirmationActivity extends AppCompatActivity {
    public static final String EXTRA_NAME = "registration.name";
    public static final String EXTRA_ROLL = "registration.roll";
    public static final String EXTRA_EMAIL = "registration.email";
    public static final String EXTRA_PHONE = "registration.phone";
    public static final String EXTRA_GENDER = "registration.gender";
    public static final String EXTRA_DEPARTMENT = "registration.department";
    public static final String EXTRA_EVENT = "registration.event";
    public static final String EXTRA_TYPE = "registration.type";
    public static final String EXTRA_LUNCH = "registration.lunch";
    public static final String EXTRA_NUMBER = "registration.number";
    private String registeredEvent, registrationNumber;

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_confirmation);
        MaterialToolbar toolbar = findViewById(R.id.confirmToolbar);
        toolbar.setNavigationOnClickListener(v -> finish());
        Bundle data = getIntent().getExtras();
        if (data == null) { finish(); return; }
        set(R.id.confirmName, R.string.summary_name, data.getString(EXTRA_NAME));
        set(R.id.confirmRoll, R.string.summary_roll, data.getString(EXTRA_ROLL));
        set(R.id.confirmEmail, R.string.summary_email, data.getString(EXTRA_EMAIL));
        set(R.id.confirmPhone, R.string.summary_phone, data.getString(EXTRA_PHONE));
        set(R.id.confirmGender, R.string.summary_gender, data.getString(EXTRA_GENDER));
        set(R.id.confirmDepartment, R.string.summary_department, data.getString(EXTRA_DEPARTMENT));
        set(R.id.confirmEvent, R.string.summary_event, data.getString(EXTRA_EVENT));
        set(R.id.confirmType, R.string.summary_type, data.getString(EXTRA_TYPE));
        set(R.id.confirmLunch, R.string.summary_lunch, getString(data.getBoolean(EXTRA_LUNCH) ? R.string.yes : R.string.no));
        registeredEvent = data.getString(EXTRA_EVENT);
        registrationNumber = data.getString(EXTRA_NUMBER);
        ((TextView) findViewById(R.id.registrationNumber)).setText(registrationNumber);
        findViewById(R.id.doneButton).setOnClickListener(v -> finish());
        if (Build.VERSION.SDK_INT >= 33 && ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS}, 2026);
        } else NotificationHelper.showRegistration(this, registeredEvent, registrationNumber);
    }

    @Override public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] results) {
        super.onRequestPermissionsResult(requestCode, permissions, results);
        if (requestCode == 2026 && results.length > 0 && results[0] == PackageManager.PERMISSION_GRANTED)
            NotificationHelper.showRegistration(this, registeredEvent, registrationNumber);
    }

    private void set(int viewId, int labelId, String value) {
        ((TextView) findViewById(viewId)).setText(getString(labelId, value == null ? getString(R.string.not_provided) : value));
    }
}
