package com.example.p02;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {


    TextView myTextView;

    Button myButton;

    ImageButton imageButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        myTextView = findViewById(R.id.textView2);
        myButton = findViewById(R.id.button2);
        imageButton = findViewById(R.id.imageButton2);
        myButton.setOnClickListener(oMyButton);
    }

    View.OnClickListener oMyButton = new View.OnClickListener(){
    @Override
    public void onClick(View v){

        myTextView.setText("Все ок!!!!!!");
        imageButton.setVisibility(View.VISIBLE);
    }
    };
}


