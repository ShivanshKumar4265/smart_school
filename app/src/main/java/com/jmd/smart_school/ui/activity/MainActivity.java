package com.jmd.smart_school.ui.activity;

import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.jmd.smart_school.R;
import com.jmd.smart_school.databinding.ActivityMainBinding;
import com.jmd.smart_school.ui.fragment.AttendanceFragment;
import com.jmd.smart_school.ui.fragment.DashboardFragment;
import com.jmd.smart_school.ui.fragment.StudentFragment;
import com.jmd.smart_school.ui.fragment.TimeTableFragment;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, 0);
            return insets;
        });

        handleBottomNavigation(savedInstanceState);
    }

    private void handleBottomNavigation(Bundle savedInstanceState) {
        binding.bottomNavigation.setOnItemSelectedListener(item -> {
            Fragment selectedFragment = null;
            int itemId = item.getItemId();
            Log.d("[stalker]", "Item ID: " + itemId);
            // 3. Match the clicked item ID with your menu XML IDs
            if (itemId == R.id.menu_dashboard) {
                selectedFragment = new DashboardFragment();
            } else if (itemId == R.id.menu_students) {
                selectedFragment = new StudentFragment();
            } else if (itemId == R.id.menu_attendance) {
                selectedFragment = new AttendanceFragment();
            } else if (itemId == R.id.menu_timetable) {
                selectedFragment = new TimeTableFragment();
            }

            if (selectedFragment != null) {
                getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragment_container, selectedFragment)
                        .commit();
                return true; // Return true to highlight the clicked item
            }
            return false;
        });

        if (savedInstanceState == null) {
            binding.bottomNavigation.setSelectedItemId(R.id.menu_dashboard);
        }
    }
}