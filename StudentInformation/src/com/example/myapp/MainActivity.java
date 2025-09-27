package com.example.student;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import android.app.Activity;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        final EditText editText1 = (EditText) findViewById(R.id.editText_name);
        final EditText editText2 = (EditText) findViewById(R.id.editText_roll);
        final EditText editText3 = (EditText) findViewById(R.id.editText_class_study);
        final EditText editText4 = (EditText) findViewById(R.id.editText_dept);
        final EditText editText5 = (EditText) findViewById(R.id.editText_college);
        final TextView result = (TextView) findViewById(R.id.textView_result);

        Button add = (Button) findViewById(R.id.button_add);
        Button clear = (Button) findViewById(R.id.button_clear);

        // Add Button Logic
        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = editText1.getText().toString();
                String roll = editText2.getText().toString();
                String classJoin = editText3.getText().toString();
                String dept = editText4.getText().toString();
                String college = editText5.getText().toString();

                String details = "Name: " + name
                        + "\nRoll No: " + roll
                        + "\nClass: " + classJoin
                        + "\nDepartment: " + dept
                        + "\nCollege: " + college;

                result.setText(details);
            }
        });

        // Clear Button Logic
        clear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                editText1.setText("");
                editText2.setText("");
                editText3.setText("");
                editText4.setText("");
                editText5.setText("");
                result.setText("");
            }
        });
    }
}
