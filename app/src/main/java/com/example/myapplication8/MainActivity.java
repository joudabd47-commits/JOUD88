package com.example.myapplication8;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    public class Cars {
        private String carName;
        private String carPrice;
        private String carModel;
        private String datePay;

        public Cars() {

        }

        public Cars(String carName, String carPrice, String carModel, String datePay) {
            this.carName = carName;
            this.carPrice = carPrice;
            this.carModel = carModel;
            this.datePay = datePay;
        }

        public String getCarName() { return carName; }
        public String getCarPrice() { return carPrice; }
        public String getCarModel() { return carModel; }
        public String getDatePay() { return datePay; }

        public void setCarName(String carName) { this.carName = carName; }
        public void setCarPrice(String carPrice) { this.carPrice = carPrice; }
        public void setCarModel(String carModel) { this.carModel = carModel; }
        public void setDatePay(String datePay) { this.datePay = datePay; }
    }

}