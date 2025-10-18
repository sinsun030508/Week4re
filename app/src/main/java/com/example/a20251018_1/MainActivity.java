package com.example.a20251018_1;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;


import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.databinding.DataBindingUtil;

import com.example.a20251018_1.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
    //  레이아웃 정보 관리를 위한 변수;
    private ActivityMainBinding myBinding;//데이터 레이아웃에서 컴포트할때

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        //setContentView(R.layout.activity_main);
        //레이아웃을 actvivy에 설정
        //myBinding 초기화
        //myBinding = ActivityMainBinding.inflate(getLayoutInflater());
        myBinding = DataBindingUtil.setContentView(this, R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        myBinding.container.setVisibility(View.VISIBLE);
        myBinding.container2.setVisibility(View.INVISIBLE);

        myBinding.button.setOnClickListener(v -> {

            // 온클릭 시  계산 시작
            // 스레드 만들어서 별도로 계산한다.
            // new Thread(() -> {
            //Thread thread = new Thread(() -> {
            Log.i("MainActivity", "스레드 시작");


            new Thread(() -> {
                int sum = 0;
                int i = 1;
                Handler handler = new Handler();
                handler.post(() -> {
                    myBinding.container.setVisibility(View.VISIBLE);
                    myBinding.container2.setVisibility(View.INVISIBLE);
                });
                while (true) {
                    int finalI = i;
                    handler = new Handler();
                    handler.post(() -> {
                        myBinding.progressBar.setProgress(finalI * 100);
                        String temp = String.valueOf(finalI * 100);
                        myBinding.textView2.setText(temp);
                    });
                    sum += i++;
                    try {
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }

                    //UI 스레드를 손댈 떼는 handler.post를 통해서 받아라
                    //myBinding.progressBar.setProgress(i * 100);
                    //myBinding.textView.setText(String.valueOf(i * 100 + "+"));
                    if (i % 2000 == 0) Log.i("MainActivity", "i = " + i);
                    sum += i++;
                    if (i > 1000) break;
                }//end of while
                //계산 결과를 UI 스레드에 전달해야 한다.
                int fanalSum = sum;
                handler.post(() -> {
                    myBinding.textView3.setText(String.valueOf(fanalSum));
                    myBinding.container.setVisibility(View.VISIBLE);
                    myBinding.container2.setVisibility(View.INVISIBLE);
                });
            }).start();

        });
        // 텍
    }
}