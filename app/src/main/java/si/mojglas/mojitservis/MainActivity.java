package si.mojglas.mojitservis;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ImageView imgComputer, imgPhone, imgPrinter;
    TextView txtComputer, txtPhone, txtPrinter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        imgComputer = findViewById(R.id.imgComputer);
        imgPhone = findViewById(R.id.imgPhone);
        imgPrinter = findViewById(R.id.imgPrinter);

        txtComputer = findViewById(R.id.txtComputer);
        txtPhone = findViewById(R.id.txtPhone);
        txtPrinter = findViewById(R.id.txtPrinter);

        imgComputer.setOnClickListener(v ->
                openReservation("Računalnik"));

        txtComputer.setOnClickListener(v ->
                openReservation("Računalnik"));

        imgPhone.setOnClickListener(v ->
                openReservation("Telefon"));

        txtPhone.setOnClickListener(v ->
                openReservation("Telefon"));

        imgPrinter.setOnClickListener(v ->
                openReservation("Tiskalnik"));

        txtPrinter.setOnClickListener(v ->
                openReservation("Tiskalnik"));
    }

    private void openReservation(String device) {

        Intent intent = new Intent(
                MainActivity.this,
                RezervacijaActivity.class
        );

        intent.putExtra("NAPRAVA", device);

        startActivity(intent);
    }
}