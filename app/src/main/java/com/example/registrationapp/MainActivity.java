package com.example.registrationapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText etName;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        tvResult = findViewById(R.id.tvResult);
    }

    // --- 1. Menu  ---
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    // --- 2. Menu --
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        String name = etName.getText().toString();

        if(id == R.id.menu_add){
            tvResult.setText(getString(R.string.added_format, name));
            Toast.makeText(this, getString(R.string.add_toast_format, name), Toast.LENGTH_SHORT).show();
            return true;
        }
        else if(id == R.id.menu_edit){
            tvResult.setText(getString(R.string.edited_format, name));
            Toast.makeText(this, R.string.edit_clicked, Toast.LENGTH_SHORT).show();
            return true;
        }
        else if(id == R.id.menu_delete){
            tvResult.setText(getString(R.string.deleted_format, name));
            etName.setText("");
            Toast.makeText(this, R.string.delete_clicked, Toast.LENGTH_SHORT).show();
            return true;
        }
        else if(id == R.id.menu_view){
            Toast.makeText(this, R.string.view_clicked, Toast.LENGTH_SHORT).show();
            return true;
        }
        else if(id == R.id.menu_search){
            Toast.makeText(this, R.string.search_clicked, Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
