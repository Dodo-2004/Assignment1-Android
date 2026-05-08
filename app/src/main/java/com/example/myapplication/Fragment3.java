package com.example.myapplication;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;

public class Fragment3 extends Fragment {

    // متغير عشان نحفظ فيه اسم المستخدم
    private static final String ARG_NAME = "user_name";
    private String userName;

    public Fragment3() {
        // Required empty public constructor
    }

    // هاي الدالة رح نستخدمها عشان ننشئ الشاشة ونبعتلها الاسم
    public static Fragment3 newInstance(String name) {
        Fragment3 fragment = new Fragment3();
        Bundle args = new Bundle();
        args.putString(ARG_NAME, name);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            // استقبال الاسم
            userName = getArguments().getString(ARG_NAME);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // ربط ملف التصميم بالكود
        View view = inflater.inflate(R.layout.fragment_3, container, false);

        // تعريف العناصر الموجودة في التصميم
        TextView textViewName = view.findViewById(R.id.textViewName);
        CheckBox checkBoxConfirm = view.findViewById(R.id.checkBoxConfirm);
        Button buttonFinish = view.findViewById(R.id.buttonFinish);

        // عرض اسم المستخدم على الشاشة
        if (userName != null && !userName.isEmpty()) {
            textViewName.setText("Welcome, " + userName + "!");
        }

        // برمجة مربع الصح (Interface Listener)
        checkBoxConfirm.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                // إذا حط صح: فعّل الزر وغير النص
                buttonFinish.setEnabled(true);
                buttonFinish.setText("FINISH");
            } else {
                // إذا شال الصح: عطل الزر ورجع النص القديم
                buttonFinish.setEnabled(false);
                buttonFinish.setText("CONTINUE");
            }
        });

        return view;
    }
}