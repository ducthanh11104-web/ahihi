package com.example.myapplication;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;

import java.util.ArrayList;

public class MainActivity6 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main6);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        BarChart barChart = findViewById(R.id.barChart);

        // Dữ liệu cột
        ArrayList<BarEntry> entries = new ArrayList<>();
        entries.add(new BarEntry(0, 9));
        entries.add(new BarEntry(1, 8));
        entries.add(new BarEntry(2, 9));
        entries.add(new BarEntry(3, 12));
        entries.add(new BarEntry(4, 15));

        BarDataSet dataSet = new BarDataSet(entries, "Điểm");
        dataSet.setColor(Color.parseColor("#2196F3"));

        BarData data = new BarData(dataSet);
        barChart.setData(data);

        // Làm đẹp
        barChart.getDescription().setText(" ");
        barChart.animateY(1500);
    }
    public void Dangxuat(View v){
        Intent Dangxuat = new Intent(MainActivity6.this, MainActivity4.class);
        startActivity(Dangxuat);
    }
    public void Lich(View v) {
        Intent Lich = new Intent(MainActivity6.this, MainActivity7.class);
        startActivity(Lich);
    }
    public void VeTrangchinh(View v){
        Intent VeTrangchinh = new Intent(MainActivity6.this, MainActivity.class);
        startActivity(VeTrangchinh);
    }
}