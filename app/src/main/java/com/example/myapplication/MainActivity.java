package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    public int age = 0;
    public SeekBar seekBar;
    public TextView textView;
    public String type = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        textView = findViewById(R.id.textView4);
        seekBar = findViewById(R.id.seekBar2);

        seekBar.setMax(18);
        seekBar.setProgress(0);
        textView.setText("0");

        ListView list = findViewById(R.id.listView);

        ArrayList<String> items = new ArrayList<>();
        items.add("Pies");
        items.add("Kot");
        items.add("Świnka morska");

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.select_dialog_singlechoice, items);

        list.setAdapter(adapter);
        list.setChoiceMode(AbsListView.CHOICE_MODE_SINGLE);
        list.setOnItemClickListener((parent, view, position, id) -> {
            int newMax;
            switch (position) {
                case 0:
                    newMax = 18;
                    type = "Pies";
                    break;

                case 1:
                    newMax = 20;
                    type = "Kot";
                    break;

                case 2:
                    newMax = 9;
                    type = "Świnka morska";
                    break;

                default: {
                    newMax = 18;
                }
            }

            seekBar.setMax(newMax);
            seekBar.setProgress(seekBar.getProgress() > newMax ? newMax : 0);

            textView.setText(String.valueOf(seekBar.getProgress()));
        });

        seekBar.setMax(0);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                textView.setText(String.valueOf(progress));
                age = progress;
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });

        Button button = findViewById(R.id.button);
        button.setOnClickListener((v) -> {
            EditText name = findViewById(R.id.editTextText);
            EditText goal = findViewById(R.id.editTextText2);
            EditText time = findViewById(R.id.editTextTime);

             new AlertDialog.Builder(this)
                     .setTitle("Zapisana wizyta")
                     .setMessage(name.getText().toString()+", "+type+", "+age+", "+goal.getText().toString()+", "+time.getText().toString())
                     .setPositiveButton("OK", (dialog, i) -> {
                         dialog.dismiss();
                     })
                     .show();
        });
    }
}