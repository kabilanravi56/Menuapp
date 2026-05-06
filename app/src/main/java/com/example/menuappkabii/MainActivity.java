package com.example.menuappkabii;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView txtResult;
    Button btnAction;

    String selectedOption = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtResult = findViewById(R.id.txtResult);
        btnAction = findViewById(R.id.btnAction);

        btnAction.setOnClickListener(v -> {

            if(selectedOption.equals("new")) {

                txtResult.setText("Creating new file.");
            }

            else if(selectedOption.equals("open")) {

                txtResult.setText("opening a file.");
            }

            else {

                txtResult.setText("Select Menu Option");
            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        getMenuInflater().inflate(R.menu.menu_main, menu);

        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        if(item.getItemId() == R.id.menu_new) {

            selectedOption = "new";

            Toast.makeText(this,
                    "new Selected",
                    Toast.LENGTH_SHORT).show();

            return true;
        }

        else if(item.getItemId() == R.id.menu_open) {

            selectedOption = "open";

            Toast.makeText(this,
                    "open Selected",
                    Toast.LENGTH_SHORT).show();

            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
