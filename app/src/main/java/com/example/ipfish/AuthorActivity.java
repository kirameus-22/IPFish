package com.example.ipfish;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.ipfish.databinding.ActivityAuthorBinding;

public class AuthorActivity extends AppCompatActivity {
    private ActivityAuthorBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAuthorBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Кнопка Назад (теперь она привязана к LinearLayout)
        binding.btnBackAuthor.setOnClickListener(v -> finish());
    }
}