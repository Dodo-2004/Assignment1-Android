package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;

import com.example.myapplication.databinding.ActivityMainBinding;

// 1. إضافة الـ Interface للمركز الرئيسي عشان يستقبل البيانات
public class MainActivity extends AppCompatActivity implements Fragment2.OnDataPassListener {

    private ActivityMainBinding binding;
    private int currentFragment = 1;
    private String name;

    // تعريف الشاشة الثانية هنا عشان نقدر نستخدم دالتها
    private Fragment2 fragment2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        Fragment1 fragment1 = Fragment1.newInstance(null, null);
        fragment2 = Fragment2.newInstance(null, null);

        getSupportFragmentManager()
                .beginTransaction()
                .add(R.id.fragment_container, fragment1)
                .commit();

        binding.buttonContinue.setOnClickListener(view -> {
            if (currentFragment == 1) {
                getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragment_container, fragment2)
                        .addToBackStack(null)
                        .commit();
                currentFragment = 2;
            } else if (currentFragment == 2) {
                // التأكد إن المستخدم كتب اسمه
                if (!TextUtils.isEmpty(Fragment2.fragment2Binding.editText.getText().toString())) {
                    // إرسال الاسم عبر الجسر (Interface) بدل رسالة الـ Toast القديمة
                    fragment2.sendName();
                } else {
                    Toast.makeText(
                                    getApplicationContext(),
                                    "Enter name!",
                                    Toast.LENGTH_SHORT)
                            .show();
                }
            }
        });
    }

    // 2. دالة الاستقبال اللي بتستلم الاسم وبتفتح الشاشة الثالثة
    @Override
    public void onDataPass(String name) {
        this.name = name;

        // تجهيز الشاشة الثالثة مع تمرير الاسم
        Fragment3 fragment3 = Fragment3.newInstance(name);

        // الانتقال للشاشة الثالثة
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment3)
                .addToBackStack(null)
                .commit();

        currentFragment = 3;

        // إخفاء زر MainActivity الأساسي لأن الشاشة الثالثة عندها زرها الخاص
        binding.buttonContinue.setVisibility(View.GONE);
    }
}