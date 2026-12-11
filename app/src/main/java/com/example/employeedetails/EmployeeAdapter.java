package com.example.employeedetails;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class EmployeeAdapter extends ArrayAdapter<Employee> {

    public EmployeeAdapter(Context context, ArrayList<Employee> employees) {
        super(context, android.R.layout.simple_list_item_2, employees);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        View view = convertView;

        if (view == null) {
            LayoutInflater inflater = LayoutInflater.from(getContext());

            view = inflater.inflate(
                    android.R.layout.simple_list_item_2,
                    parent,
                    false
            );
        }

        Employee employee = getItem(position);

        TextView nameText = view.findViewById(android.R.id.text1);
        TextView detailsText = view.findViewById(android.R.id.text2);

        if (employee != null) {
            nameText.setText(employee.getName());

            detailsText.setText(
                    "Age: " + employee.getAge()
                            + " | Salary: ₹" + employee.getSalary()
            );
        }

        return view;
    }
}
