package com.jmd.smart_school.activity;

import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.service.controls.templates.ControlButton;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import com.jmd.smart_school.R;
import com.jmd.smart_school.databinding.ActivityAddStudentBinding;
import com.jmd.smart_school.pojo.GuardianPojo;
import com.jmd.smart_school.pojo.StudentPojo;
import com.jmd.smart_school.view_model.StudentViewModel;

public class AddStudentActivity extends AppCompatActivity {
    private ActivityAddStudentBinding binding;
    private StudentViewModel studentViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityAddStudentBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.addStudentActivity, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initialformality();

        onButtonClicks();

        observeViewModel();
    }

    private void observeViewModel() {
        studentViewModel.getValidationError().observe(this, errorMessage -> {
            Toast.makeText(this, errorMessage, Toast.LENGTH_SHORT).show();
        });
    }

    private void initialformality() {
        studentViewModel =new ViewModelProvider(this)
                .get(StudentViewModel.class);;
    }

    private void onButtonClicks() {
        binding.btnSaveStudent.setOnClickListener(v -> {
            StudentPojo studentPojo = new StudentPojo(
                    binding.etFullName.getText().toString().trim(),
                    binding.etPhoneNumber.getText().toString().trim(),
                    binding.etAadharNumber.getText().toString().trim(),
                    binding.etClass.getText().toString().trim(),
                    binding.etResidentialAddress.getText().toString().trim()
            );

            GuardianPojo guardianPojo = new GuardianPojo(
                    binding.etGuardianName.getText().toString().trim(),
                    binding.etGuardianPhoneNumber.getText().toString().trim(),
                    binding.etGuardianAddress.getText().toString().trim()
            );

            studentViewModel.insertStudent(studentPojo, guardianPojo);

        });
    }
}