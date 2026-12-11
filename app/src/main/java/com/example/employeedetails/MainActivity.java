
package com.example.employeedetails;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    private ListView employeeListView;
    private ProgressBar progressBar;

    private ArrayList<Employee> employeeList;
    private EmployeeAdapter employeeAdapter;

    private static final String JSON_URL =
            "https://aamras.com/dummy/EmployeeDetails.json";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        employeeListView = findViewById(R.id.employeeListView);
        progressBar = findViewById(R.id.progressBar);

        employeeList = new ArrayList<>();

        employeeAdapter = new EmployeeAdapter(
                this, employeeList
        );

        employeeListView.setAdapter(employeeAdapter);

        fetchEmployees();
        employeeListView.setOnItemClickListener((parent, view, position, id) -> {

            Employee selectedEmployee = employeeList.get(position);

            Intent intent = new Intent(MainActivity.this, EmployeeDetailActivity.class);

            intent.putExtra("name", selectedEmployee.getName());
            intent.putExtra("age", selectedEmployee.getAge());
            intent.putExtra("salary", selectedEmployee.getSalary());

            startActivity(intent);
        });
    }

    private void fetchEmployees() {

        progressBar.setVisibility(ProgressBar.VISIBLE);

        new Thread(() -> {

            HttpURLConnection connection = null;

            try {
                URL url = new URL(JSON_URL);

                connection = (HttpURLConnection) url.openConnection();

                connection.setRequestMethod("GET");
                connection.setConnectTimeout(15000);
                connection.setReadTimeout(15000);

                int responseCode = connection.getResponseCode();

                if (responseCode == HttpURLConnection.HTTP_OK) {

                    BufferedReader reader = new BufferedReader(
                            new InputStreamReader(
                                    connection.getInputStream()
                            )
                    );

                    StringBuilder response = new StringBuilder();
                    String line;

                    while ((line = reader.readLine()) != null) {
                        response.append(line);
                    }

                    reader.close();

                    JSONObject jsonObject =
                            new JSONObject(response.toString());

                    JSONArray employees =
                            jsonObject.getJSONArray("employees");

                    for (int i = 0; i < employees.length(); i++) {

                        JSONObject employeeObject =
                                employees.getJSONObject(i);

                        String name =
                                employeeObject.getString("name");

                        int age =
                                employeeObject.getInt("age");

                        int salary =
                                employeeObject.getInt("salary");

                        Employee employee =
                                new Employee(name, age, salary);

                        employeeList.add(employee);
                    }

                    runOnUiThread(() -> {
                        employeeAdapter.notifyDataSetChanged();
                        progressBar.setVisibility(ProgressBar.GONE);
                    });

                } else {
                    throw new Exception(
                            "Server Error: " + responseCode
                    );
                }

            } catch (Exception e) {

                e.printStackTrace();

                runOnUiThread(() -> {
                    progressBar.setVisibility(ProgressBar.GONE);

                    Toast.makeText(
                            MainActivity.this,
                            "Failed to load employees: " + e.getMessage(),
                            Toast.LENGTH_LONG
                    ).show();
                });

            } finally {
                if (connection != null) {
                    connection.disconnect();
                }
            }

        }).start();
    }
}
