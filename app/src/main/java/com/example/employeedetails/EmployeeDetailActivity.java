package com.example.employeedetails;

import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class EmployeeDetailActivity extends AppCompatActivity {

    private TextView nameText;
    private TextView ageText;
    private TextView salaryText;
    private Button backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_employee_detail);

        nameText = findViewById(R.id.detailName);
        ageText = findViewById(R.id.detailAge);
        salaryText = findViewById(R.id.detailSalary);

        String name = getIntent().getStringExtra("name");
        int age = getIntent().getIntExtra("age", 0);
        int salary = getIntent().getIntExtra("salary", 0);

        nameText.setText("Name: " + name);
        ageText.setText("Age: " + age);
        salaryText.setText("Salary: ₹" + salary);

        backButton = findViewById(R.id.backButton);

        backButton.setOnClickListener(v -> {
            finish();
        });
    }
}