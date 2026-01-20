package com.example.todolistapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddTaskActivity extends AppCompatActivity {

    EditText etNewTask;
    Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_task);

        etNewTask = findViewById(R.id.etNewTask);
        btnSave = findViewById(R.id.btnSave);

        btnSave.setOnClickListener(v -> {
            String task = etNewTask.getText().toString();

            if (task.isEmpty()) {
                Toast.makeText(this, "Tugas tidak boleh kosong", Toast.LENGTH_SHORT).show();
            } else {
                Intent result = new Intent();
                result.putExtra("task", task);
                setResult(RESULT_OK, result);
                finish();
            }
        });
    }
}
