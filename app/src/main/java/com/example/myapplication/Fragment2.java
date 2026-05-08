package com.example.myapplication;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.myapplication.databinding.Fragment2Binding;

public class Fragment2 extends Fragment {

    public static Fragment2Binding fragment2Binding;

    // 1. إنشاء الجسر (Interface) اللي طلبه المهندس
    public interface OnDataPassListener {
        void onDataPass(String name);
    }

    // متغير يمثل "ساعي البريد"
    private OnDataPassListener dataPasser;

    public Fragment2() {
        // Required empty public constructor
    }

    public static Fragment2 newInstance(String param1, String param2) {
        Fragment2 fragment = new Fragment2();
        Bundle args = new Bundle();
        fragment.setArguments(args);
        return fragment;
    }

    // 2. تفعيل الجسر وربطه بالمركز الرئيسي لما تفتح الشاشة
    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        // التأكد إن الشاشة الرئيسية (MainActivity) جاهزة تستقبل البيانات
        if (context instanceof OnDataPassListener) {
            dataPasser = (OnDataPassListener) context;
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        fragment2Binding = Fragment2Binding.inflate(inflater, container, false);
        return fragment2Binding.getRoot();
    }

    // 3. دالة بتمسك الاسم وبتبعته عبر الجسر
    public void sendName() {
        // بنقرأ الاسم من خانة الإدخال
        String name = fragment2Binding.editText.getText().toString();
        // بنبعته عبر الجسر للمركز الرئيسي
        if (dataPasser != null) {
            dataPasser.onDataPass(name);
        }
    }
}