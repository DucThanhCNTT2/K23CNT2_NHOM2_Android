package com.example.bai2;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

public class MainActivity extends AppCompatActivity {

    EditText edtName, edtHeight, edtWeight;
    TextView tvBMI, tvKetLuan;
    Button btnTinh;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtName = findViewById(R.id.edtName);
        edtHeight = findViewById(R.id.edtHeight);
        edtWeight = findViewById(R.id.edtWeight);
        tvBMI = findViewById(R.id.tvBMI);
        tvKetLuan = findViewById(R.id.tvKetLuan);
        btnTinh = findViewById(R.id.btnTinh);

        btnTinh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = edtName.getText().toString();
                String hStr = edtHeight.getText().toString();
                String wStr = edtWeight.getText().toString();

                if (name.isEmpty() || hStr.isEmpty() || wStr.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Vui lòng nhập đầy đủ thông tin!", Toast.LENGTH_SHORT).show();
                    return;
                }

                double h = Double.parseDouble(hStr);
                double w = Double.parseDouble(wStr);
                double bmi = w / (h * h);

                String ketLuan;
                if (bmi < 18) ketLuan = "Người gầy";
                else if (bmi < 25) ketLuan = "Người bình thường";
                else if (bmi < 30) ketLuan = "Người béo phì độ I";
                else if (bmi < 35) ketLuan = "Người béo phì độ II";
                else ketLuan = "Người béo phì độ III";

                tvBMI.setText(String.format("BMI: %.1f", bmi));
                tvKetLuan.setText(name + " - " + ketLuan);
            }
        });
    }
}
