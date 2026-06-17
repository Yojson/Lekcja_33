package com.example.lekcja_33.;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity
{
    private static final int BASE_PRICE_PER_DAY = 120;
    private static final int BREAKFAST_PRICE_PER_DAY = 30;
    private static final int GUIDE_PRICE = 150;
    private static final int BUS_PRICE = 100;
    private static final int PLANE_PRICE = 500;

    private EditText edit_text_days;

    private RadioGroup radio_group_transport;

    private CheckBox check_box_breakfast;
    private CheckBox check_box_guide;

    private Button button_calculate;
    private Button button_reset;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initialize_views();

        button_calculate.setOnClickListener(view -> calculate_trip_cost());

        button_reset.setOnClickListener(view -> reset_form());
    }

    private void initialize_views()
    {
        edit_text_days = findViewById(R.id.edit_text_days);

        radio_group_transport = findViewById(R.id.radio_group_transport);

        check_box_breakfast = findViewById(R.id.check_box_breakfast);
        check_box_guide = findViewById(R.id.check_box_guide);

        button_calculate = findViewById(R.id.button_calculate);
        button_reset = findViewById(R.id.button_reset);
    }

    private void calculate_trip_cost()
    {
        String days_text = edit_text_days.getText().toString().trim();

        if (days_text.isEmpty())
        {
            Toast.makeText(
                    this,
                    "Wprowadź liczbę dni!",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        int number_of_days = Integer.parseInt(days_text);

        if (number_of_days < 1 || number_of_days > 30)
        {
            Toast.makeText(
                    this,
                    "Liczba dni musi być z zakresu 1-30",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        int selected_transport_id =
                radio_group_transport.getCheckedRadioButtonId();

        if (selected_transport_id == -1)
        {
            Toast.makeText(
                    this,
                    "Wybierz rodzaj transportu!",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        int base_cost =
                number_of_days * BASE_PRICE_PER_DAY;

        int transport_cost = 0;

        String transport_name = "";

        if (selected_transport_id == R.id.radio_own)
        {
            transport_name = "Dojazd własny";
            transport_cost = 0;
        }
        else if (selected_transport_id == R.id.radio_bus)
        {
            transport_name = "Autokar";
            transport_cost = BUS_PRICE;
        }
        else if (selected_transport_id == R.id.radio_plane)
        {
            transport_name = "Samolot";
            transport_cost = PLANE_PRICE;
        }

        int guide_cost = 0;

        if (check_box_guide.isChecked())
        {
            guide_cost = GUIDE_PRICE;
        }

        int breakfast_cost = 0;

        if (check_box_breakfast.isChecked())
        {
            breakfast_cost =
                    number_of_days * BREAKFAST_PRICE_PER_DAY;
        }

        int total_cost =
                base_cost +
                        transport_cost +
                        guide_cost +
                        breakfast_cost;

        show_summary_dialog(
                number_of_days,
                base_cost,
                transport_name,
                transport_cost,
                guide_cost,
                breakfast_cost,
                total_cost
        );
    }

    private void show_summary_dialog(
            int number_of_days,
            int base_cost,
            String transport_name,
            int transport_cost,
            int guide_cost,
            int breakfast_cost,
            int total_cost
    )
    {
        StringBuilder summary = new StringBuilder();

        summary.append("Liczba dni: ")
                .append(number_of_days)
                .append("\n");

        summary.append("Koszt bazowy: ")
                .append(base_cost)
                .append(" zł\n");

        summary.append("Transport: ")
                .append(transport_name)
                .append(" (+")
                .append(transport_cost)
                .append(" zł)\n");

        if (guide_cost > 0)
        {
            summary.append("Przewodnik: (+")
                    .append(guide_cost)
                    .append(" zł)\n");
        }

        if (breakfast_cost > 0)
        {
            summary.append("Śniadania: (+")
                    .append(breakfast_cost)
                    .append(" zł)\n");
        }

        summary.append("\n");
        summary.append("──────────────────\n");
        summary.append("ŁĄCZNIE: ")
                .append(total_cost)
                .append(" zł");

        AlertDialog.Builder builder =
                new AlertDialog.Builder(this);

        builder.setTitle("Podsumowanie wycieczki");

        builder.setMessage(summary.toString());

        builder.setPositiveButton(
                "OK",
                (dialog, which) -> dialog.dismiss()
        );

        builder.show();
    }

    private void reset_form()
    {
        edit_text_days.setText("");

        radio_group_transport.clearCheck();

        check_box_breakfast.setChecked(false);
        check_box_guide.setChecked(false);

        Toast.makeText(
                this,
                "Formularz został wyczyszczony",
                Toast.LENGTH_SHORT
        ).show();
    }
}