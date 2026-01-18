package com.example.avoda07;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    int num;
    private Button btn;
    private ImageView IV;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

    }

    public void clickme(View view) {
        IV = findViewById(R.id.IV);
        btn = findViewById(R.id.btn);
        num = (int)(Math.random()*3-1+1)+1;
        if(num==1) {
            IV.setImageResource(R.drawable.mazda);
            btn.setText("the number of the image is: " + num);
        }
        else if(num==2){
            IV.setImageResource(R.drawable.yellowcar);
            btn.setText("the number of the image is: "+num);
        }
        else if(num==3){
            IV.setImageResource(R.drawable.ferrrari);
            btn.setText("the number of the image is: "+num);

        }
    }
}