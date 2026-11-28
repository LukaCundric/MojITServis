package si.mojglas.mojitservis;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class RezervacijaActivity extends AppCompatActivity {

    TextView txtDeviceTitle;

    EditText edtName, edtEmail, edtPhone, edtProblem;

    Spinner spnService;

    Button btnDate, btnTime, btnConfirm;

    RadioGroup rgContact;

    String device;
    String service = "";
    String contact = "";

    String selectedDate = "";
    String selectedTime = "";

    boolean dateSelected = false;
    boolean timeSelected = false;

    Calendar selectedCalendar = Calendar.getInstance();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rezervacija);
        txtDeviceTitle = findViewById(R.id.txtDeviceTitle);

        edtName = findViewById(R.id.edtName);
        edtEmail = findViewById(R.id.edtEmail);
        edtPhone = findViewById(R.id.edtPhone);
        edtProblem = findViewById(R.id.edtProblem);

        spnService = findViewById(R.id.spnService);

        btnDate = findViewById(R.id.btnDate);
        btnTime = findViewById(R.id.btnTime);
        btnConfirm = findViewById(R.id.btnConfirm);

        rgContact = findViewById(R.id.rgContact);

        device = getIntent().getStringExtra("NAPRAVA");

        if (device == null) {
            device = "Naprava";
        }

        txtDeviceTitle.setText("‹  Rezervacija • " + device);
        txtDeviceTitle.setOnClickListener(v -> finish());

        ArrayAdapter<CharSequence> adapter =
                ArrayAdapter.createFromResource(
                        this,
                        R.array.service_types,
                        android.R.layout.simple_spinner_item
                );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spnService.setAdapter(adapter);

        spnService.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {

                    @Override
                    public void onItemSelected(
                            AdapterView<?> parent,
                            View view,
                            int position,
                            long id) {

                        service = parent.getItemAtPosition(position).toString();
                    }

                    @Override
                    public void onNothingSelected(
                            AdapterView<?> parent) {

                        service = "";
                    }
                }
        );

        btnDate.setOnClickListener(v -> showDatePicker());

        btnTime.setOnClickListener(v -> showTimePicker());

        rgContact.setOnCheckedChangeListener((group, checkedId) -> {

            if (checkedId == R.id.rbEmail) {
                contact = "E-pošta";
            } else if (checkedId == R.id.rbCall) {
                contact = "Telefonski klic";
            } else if (checkedId == R.id.rbSms) {
                contact = "SMS";
            }

            if (!contact.isEmpty()) {
                Toast.makeText(
                        this,
                        "Izbran način kontakta: " + contact,
                        Toast.LENGTH_SHORT
                ).show();
            }
        });

        btnConfirm.setOnClickListener(v -> confirmReservation());
    }

    private void showDatePicker() {

        Calendar today = Calendar.getInstance();

        DatePickerDialog dialog = new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> {

                    selectedCalendar.set(
                            year, month, dayOfMonth
                    );

                    selectedDate = String.format(
                            Locale.getDefault(),
                            "%02d.%02d.%04d",
                            dayOfMonth,
                            month + 1,
                            year
                    );

                    dateSelected = true;

                    btnDate.setText("Datum: " + selectedDate);
                },
                today.get(Calendar.YEAR),
                today.get(Calendar.MONTH),
                today.get(Calendar.DAY_OF_MONTH)
        );

        dialog.getDatePicker().setMinDate(
                today.getTimeInMillis()
        );

        dialog.show();
    }

    private void showTimePicker() {

        Calendar now = Calendar.getInstance();

        TimePickerDialog dialog = new TimePickerDialog(
                this,
                (view, hour, minute) -> {

                    selectedTime = String.format(
                            Locale.getDefault(),
                            "%02d:%02d",
                            hour,
                            minute
                    );

                    timeSelected = true;

                    btnTime.setText("Ura: " + selectedTime);
                },
                now.get(Calendar.HOUR_OF_DAY),
                now.get(Calendar.MINUTE),
                true
        );

        dialog.show();
    }

    private boolean validateForm() {

        String name = edtName.getText().toString().trim();
        String email = edtEmail.getText().toString().trim();
        String phone = edtPhone.getText().toString().trim();
        String problem = edtProblem.getText().toString().trim();

        if (name.isEmpty()) {
            edtName.setError(getString(R.string.enter_name));
            edtName.requestFocus();
            return false;
        }

        if (email.isEmpty() ||
                !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {

            edtEmail.setError(getString(R.string.enter_valid_email));
            edtEmail.requestFocus();
            return false;
        }

        if (phone.isEmpty()) {
            edtPhone.setError(getString(R.string.enter_phone));
            edtPhone.requestFocus();
            return false;
        }

        if (problem.isEmpty()) {
            edtProblem.setError(getString(R.string.enter_problem));
            edtProblem.requestFocus();
            return false;
        }

        if (!dateSelected) {
            Toast.makeText(
                    this,
                    "Izberite datum rezervacije!",
                    Toast.LENGTH_SHORT
            ).show();
            return false;
        }

        if (!timeSelected) {
            Toast.makeText(
                    this,
                    "Izberite uro rezervacije!",
                    Toast.LENGTH_SHORT
            ).show();
            return false;
        }

        if (rgContact.getCheckedRadioButtonId() == -1) {
            Toast.makeText(
                    this,
                    "Izberite način kontakta!",
                    Toast.LENGTH_SHORT
            ).show();
            return false;
        }

        Calendar today = Calendar.getInstance();

        Calendar appointment = (Calendar) selectedCalendar.clone();

        today.set(
                Calendar.HOUR_OF_DAY, 0
        );
        today.set(
                Calendar.MINUTE, 0
        );
        today.set(
                Calendar.SECOND, 0
        );
        today.set(
                Calendar.MILLISECOND, 0
        );

        if (appointment.before(today)) {
            Toast.makeText(
                    this,
                    "Datum ne sme biti v preteklosti!",
                    Toast.LENGTH_SHORT
            ).show();
            return false;
        }

        return true;
    }

    private void confirmReservation() {

        if (!validateForm()) {
            return;
        }

        String summary =
                "Naprava: " + device +
                        "\nVrsta posega: " + service +
                        "\nIme: " + edtName.getText().toString() +
                        "\nDatum: " + selectedDate +
                        "\nUra: " + selectedTime +
                        "\nKontakt: " + contact;

        new AlertDialog.Builder(this)
                .setTitle("Potrditev zahtevka")
                .setMessage(summary + "\n\nŽelite potrditi rezervacijo?")
                .setPositiveButton("POTRDI", (dialog, which) -> {

                    Toast.makeText(
                            this,
                            getString(R.string.success_message),
                            Toast.LENGTH_LONG
                    ).show();

                    finish();
                })
                .setNegativeButton("PREKLIČI", (dialog, which) -> {

                    dialog.dismiss();

                })
                .show();
    }
}