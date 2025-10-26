package com.example.myapplication;

import android.os.Bundle;
import android.view.View;

import android.content.Intent;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity5 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main5);
        Button btDK = findViewById(R.id.btDK);
        btDK.setOnClickListener(BolangnghechuyenMH);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    View.OnClickListener BolangnghechuyenMH = new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            Intent DangKy = new Intent(MainActivity5.this, MainActivity4.class);
            startActivity(DangKy);
        }
    };

    public void DangNhap(View v) {
        Intent DangNhap = new Intent(MainActivity5.this, MainActivity.class);
        startActivity(DangNhap);
    }

}