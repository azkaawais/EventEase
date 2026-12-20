package com.azka.eventease;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Locale;

public class RegisterFragment extends Fragment {
    private static final String STATE_NAME = "form.name", STATE_ROLL = "form.roll", STATE_EMAIL = "form.email";
    private static final String STATE_PHONE = "form.phone", STATE_GENDER = "form.gender", STATE_DEPT = "form.department";
    private static final String STATE_EVENT = "form.event", STATE_TYPE = "form.type", STATE_LUNCH = "form.lunch", STATE_AGREE = "form.agree";
    private TextInputLayout nameLayout, rollLayout, emailLayout, phoneLayout;
    private TextInputEditText nameField, rollField, emailField, phoneField;
    private RadioGroup genderGroup, participationGroup;
    private Spinner departmentSpinner, eventSpinner;
    private CheckBox lunchCheck, agreeCheck;

    public static RegisterFragment newInstance(int eventId) {
        RegisterFragment fragment = new RegisterFragment();
        Bundle args = new Bundle(); args.putInt(MainActivity.EXTRA_EVENT_ID, eventId); fragment.setArguments(args);
        return fragment;
    }

    @Nullable @Override public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, @Nullable Bundle state) {
        View root = inflater.inflate(R.layout.fragment_register, parent, false);
        nameLayout = root.findViewById(R.id.nameLayout); rollLayout = root.findViewById(R.id.rollLayout);
        emailLayout = root.findViewById(R.id.emailLayout); phoneLayout = root.findViewById(R.id.phoneLayout);
        nameField = root.findViewById(R.id.inputName); rollField = root.findViewById(R.id.inputRoll);
        emailField = root.findViewById(R.id.inputEmail); phoneField = root.findViewById(R.id.inputPhone);
        genderGroup = root.findViewById(R.id.genderGroup); participationGroup = root.findViewById(R.id.participationGroup);
        departmentSpinner = root.findViewById(R.id.departmentSpinner); eventSpinner = root.findViewById(R.id.eventSpinner);
        lunchCheck = root.findViewById(R.id.lunchCheck); agreeCheck = root.findViewById(R.id.agreeCheck);
        ArrayAdapter<CharSequence> departments = ArrayAdapter.createFromResource(requireContext(), R.array.departments, android.R.layout.simple_spinner_item);
        departments.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item); departmentSpinner.setAdapter(departments);
        ArrayAdapter<CharSequence> events = ArrayAdapter.createFromResource(requireContext(), R.array.event_names, android.R.layout.simple_spinner_item);
        events.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item); eventSpinner.setAdapter(events);
        if (state != null) restoreForm(state);
        else if (getArguments() != null) eventSpinner.setSelection(getArguments().getInt(MainActivity.EXTRA_EVENT_ID, 0));
        root.findViewById(R.id.submitRegistrationButton).setOnClickListener(v -> submit());
        root.findViewById(R.id.resetRegistrationButton).setOnClickListener(v -> confirmClear());
        return root;
    }

    private void submit() {
        clearErrors();
        String name = text(nameField), roll = text(rollField), email = text(emailField), phone = text(phoneField);
        boolean valid = true;
        if (name.length() < 3) { nameLayout.setError(getString(R.string.error_name)); valid = false; }
        if (roll.isEmpty()) { rollLayout.setError(getString(R.string.error_roll)); valid = false; }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) { emailLayout.setError(getString(R.string.error_email)); valid = false; }
        if (!phone.matches("03[0-9]{9}")) { phoneLayout.setError(getString(R.string.error_phone)); valid = false; }
        int genderId = genderGroup.getCheckedRadioButtonId();
        if (genderId == -1) { Toast.makeText(requireContext(), R.string.error_gender, Toast.LENGTH_SHORT).show(); valid = false; }
        if (participationGroup.getCheckedRadioButtonId() == -1) { Toast.makeText(requireContext(), R.string.error_participation, Toast.LENGTH_SHORT).show(); valid = false; }
        if (!agreeCheck.isChecked()) { agreeCheck.setError(getString(R.string.error_agreement)); valid = false; }
        if (!valid) return;

        String gender = ((RadioButton) requireView().findViewById(genderId)).getText().toString();
        String type = ((RadioButton) requireView().findViewById(participationGroup.getCheckedRadioButtonId())).getText().toString();
        int eventId = eventSpinner.getSelectedItemPosition();
        Event event = EventData.get(requireContext(), eventId);
        String number = String.format(Locale.US, getString(R.string.registration_id_format), (System.currentTimeMillis() % 9000) + 1000);
        Intent confirmation = new Intent(requireContext(), ConfirmationActivity.class);
        confirmation.putExtra(ConfirmationActivity.EXTRA_NAME, name);
        confirmation.putExtra(ConfirmationActivity.EXTRA_ROLL, roll);
        confirmation.putExtra(ConfirmationActivity.EXTRA_EMAIL, email);
        confirmation.putExtra(ConfirmationActivity.EXTRA_PHONE, phone);
        confirmation.putExtra(ConfirmationActivity.EXTRA_GENDER, gender);
        confirmation.putExtra(ConfirmationActivity.EXTRA_DEPARTMENT, departmentSpinner.getSelectedItem().toString());
        confirmation.putExtra(ConfirmationActivity.EXTRA_EVENT, event.name);
        confirmation.putExtra(ConfirmationActivity.EXTRA_TYPE, type);
        confirmation.putExtra(ConfirmationActivity.EXTRA_LUNCH, lunchCheck.isChecked());
        confirmation.putExtra(ConfirmationActivity.EXTRA_NUMBER, number);
        startActivity(confirmation);
    }

    private String text(TextInputEditText field) { return field.getText() == null ? "" : field.getText().toString().trim(); }
    private void clearErrors() { nameLayout.setError(null); rollLayout.setError(null); emailLayout.setError(null); phoneLayout.setError(null); agreeCheck.setError(null); }
    public void confirmClear() {
        new AlertDialog.Builder(requireContext()).setTitle(R.string.clear_form_title).setMessage(R.string.clear_form_message)
                .setNegativeButton(R.string.cancel, null).setPositiveButton(R.string.clear_form_action, (dialog, which) -> clearForm()).show();
    }
    private void clearForm() {
        nameField.setText(""); rollField.setText(""); emailField.setText(""); phoneField.setText("");
        genderGroup.clearCheck(); participationGroup.clearCheck(); departmentSpinner.setSelection(0); eventSpinner.setSelection(0);
        lunchCheck.setChecked(false); agreeCheck.setChecked(false); clearErrors();
    }

    @Override public void onSaveInstanceState(@NonNull Bundle out) {
        out.putString(STATE_NAME, text(nameField)); out.putString(STATE_ROLL, text(rollField));
        out.putString(STATE_EMAIL, text(emailField)); out.putString(STATE_PHONE, text(phoneField));
        out.putInt(STATE_GENDER, genderGroup.getCheckedRadioButtonId());
        out.putInt(STATE_DEPT, departmentSpinner.getSelectedItemPosition()); out.putInt(STATE_EVENT, eventSpinner.getSelectedItemPosition());
        out.putInt(STATE_TYPE, participationGroup.getCheckedRadioButtonId());
        out.putBoolean(STATE_LUNCH, lunchCheck.isChecked()); out.putBoolean(STATE_AGREE, agreeCheck.isChecked());
        super.onSaveInstanceState(out);
    }

    private void restoreForm(Bundle state) {
        nameField.setText(state.getString(STATE_NAME, "")); rollField.setText(state.getString(STATE_ROLL, ""));
        emailField.setText(state.getString(STATE_EMAIL, "")); phoneField.setText(state.getString(STATE_PHONE, ""));
        int gender = state.getInt(STATE_GENDER, -1); if (gender != -1) genderGroup.check(gender);
        int type = state.getInt(STATE_TYPE, -1); if (type != -1) participationGroup.check(type);
        departmentSpinner.setSelection(state.getInt(STATE_DEPT, 0)); eventSpinner.setSelection(state.getInt(STATE_EVENT, 0));
        lunchCheck.setChecked(state.getBoolean(STATE_LUNCH)); agreeCheck.setChecked(state.getBoolean(STATE_AGREE));
    }
}
