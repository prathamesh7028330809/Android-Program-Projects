package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class Setcontact extends AppCompatActivity {
    EditText E1,E2;
    Button b1;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_setcontact);

        SharedPreferences sh = getSharedPreferences("MySharedPref", MODE_APPEND);
        String Mobileno = sh.getString("Mobileno", "");

        E2=(EditText)findViewById(R.id.editTextmob);
        b1=(Button)findViewById(R.id.buttonsave);


        if(Mobileno.isEmpty()==false)
        {
            E2.setText(Mobileno);
        }

        b1.setOnClickListener(new View.OnClickListener()  {
            @Override
            public void onClick(View view) {

                SharedPreferences sharedPreferences = getSharedPreferences("MySharedPref",MODE_PRIVATE);
                SharedPreferences.Editor myEdit = sharedPreferences.edit();
                 myEdit.putString("Mobileno", E2.getText().toString());
                myEdit.commit();
            }
        });

    }
}