package com.jmd.smart_school.ui.activity;

import android.net.Uri;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.jmd.smart_school.R;
import com.jmd.smart_school.databinding.ActivityAddStudentBinding;
import com.jmd.smart_school.databinding.LayoutProgressDialogBinding;
import com.jmd.smart_school.pojo.GuardianPojo;
import com.jmd.smart_school.pojo.StudentPojo;
import com.jmd.smart_school.utils.ContentProviderUtil;
import com.jmd.smart_school.view_model.StudentViewModel;

public class AddStudentActivity extends AppCompatActivity {
    private ActivityAddStudentBinding binding;
    private StudentViewModel studentViewModel;
    private AlertDialog progressDialog;
    private Uri iamgeUri;

    private final ActivityResultLauncher<PickVisualMediaRequest> pickMedia =
            registerForActivityResult(new ActivityResultContracts.PickVisualMedia(), uri -> {
                if (uri != null) {
                    // Success! The user picked an image.
                    // Just set it to your ImageView for now.
                    iamgeUri = uri;
                    binding.imgProfile.setImageTintList(null);

                    // 2. Set the image
                    binding.imgProfile.setImageURI(uri);
                    binding.imgProfile.setPadding(0, 0, 0, 0); // Remove any padding

                    // 3. Optional: Ensure it fills the frame
                    binding.imgProfile.setScaleType(ImageView.ScaleType.CENTER_CROP);
                } else {
                    // User closed the picker without selecting anything
                    iamgeUri = null;
                }
            });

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


        initialization();

        setUpUiListeners();

        setUpDropdownMenus();

        onButtonClicks();

        observeViewModel();
    }

    private void setUpUiListeners() {

        binding.cbSameAddress.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                String address = binding.etResidentialAddress.getText().toString().trim();
                if (address.isEmpty()) {
                    Toast.makeText(this, "Please enter the residential address first.", Toast.LENGTH_SHORT).show();
                    binding.cbSameAddress.setChecked(false);
                    return;
                }
                binding.etGuardianAddress.setText(address);

                binding.etGuardianAddress.setEnabled(false);
                binding.guardianAddressLayout.setEnabled(false);
            } else {
                binding.etGuardianAddress.setEnabled(true);
                binding.guardianAddressLayout.setEnabled(true);
            }
        });
    }

    private void setUpDropdownMenus() {
        String[] classes = new String[]{"Class 1", "Class 2", "Class 3", "Class 4", "Class 5", "Class 6", "Class 7", "Class 8", "Class 9", "Class 10"};
        String[] status = new String[]{"Active", "Inactive"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_dropdown_item_1line,
                classes
        );

        binding.etClass.setAdapter(adapter);

        ArrayAdapter<String> statusAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_dropdown_item_1line,
                status
        );

        binding.etStatus.setAdapter(statusAdapter);
    }

    private void observeViewModel() {
        studentViewModel.getValidationError().observe(this, errorMessage -> {
            Toast.makeText(this, errorMessage, Toast.LENGTH_SHORT).show();
        });


        studentViewModel.getIsLoading().observe(this, loading -> {

            if (loading) {

                if (progressDialog == null) {
                    progressDialog = new MaterialAlertDialogBuilder(this)
                            .setView(R.layout.layout_progress_dialog)
                            .setCancelable(false)
                            .create();
                }
                progressDialog.show();
            } else {
                if (progressDialog != null && progressDialog.isShowing()) {
                    progressDialog.dismiss();
                }
            }

        });

        studentViewModel.getErrorMessage().observe(this, message -> {

            Toast.makeText(this,
                    message,
                    Toast.LENGTH_SHORT).show();

        });

        studentViewModel.getSuccessMessage().observe(this, message -> {

            Toast.makeText(this,
                    message,
                    Toast.LENGTH_SHORT).show();

        });


        studentViewModel.getDuplicateError().observe(this, message -> {

            Toast.makeText(this,
                    message,
                    Toast.LENGTH_SHORT).show();

        });


        studentViewModel.getIsInsertSuccess().observe(AddStudentActivity.this, new androidx.lifecycle.Observer<Boolean>() {
            @Override
            public void onChanged(Boolean isSuccess) {
                if (isSuccess != null && isSuccess) {
                    finish();
                }
            }
        });

    }

    private void initialization() {
        studentViewModel = new ViewModelProvider(this).get(StudentViewModel.class);
    }

    private void onButtonClicks() {
        binding.btnSaveStudent.setOnClickListener(v -> {

            insertData();

        });

        binding.btnEdit.setOnClickListener(v -> {
            pickMedia.launch(new PickVisualMediaRequest.Builder()
                    .setMediaType(ActivityResultContracts.PickVisualMedia.ImageOnly.INSTANCE)
                    .build());
        });
    }

    private void insertData() {
        StudentPojo studentPojo = new StudentPojo(
                binding.etFullName.getText().toString().trim(),
                binding.etPhoneNumber.getText().toString().trim(),
                binding.etAadharNumber.getText().toString().trim(),
                binding.etClass.getText().toString().trim(),
                binding.etResidentialAddress.getText().toString().trim(),
                binding.etStatus.getText().toString().trim(),
                iamgeUri == null ? "" : ContentProviderUtil.saveImageToInternalStorage(iamgeUri, getApplication())
        );

        GuardianPojo guardianPojo = new GuardianPojo(
                binding.etGuardianName.getText().toString().trim(),
                binding.etGuardianPhoneNumber.getText().toString().trim(),
                binding.etGuardianAddress.getText().toString().trim()
        );

        studentViewModel.insertStudentAndGuardian(studentPojo, guardianPojo);

    }
}