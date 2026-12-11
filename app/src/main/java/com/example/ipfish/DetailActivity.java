package com.example.ipfish;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.ipfish.databinding.ActivityDetailBinding;

public class DetailActivity extends AppCompatActivity {

    private ActivityDetailBinding binding;
    private SharedPreferences prefs;
    private int fishId;
    private boolean isFavorite;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        prefs = getSharedPreferences("FishPrefs", Context.MODE_PRIVATE);

        fishId = getIntent().getIntExtra("FISH_ID", 0);
        String fishName = getIntent().getStringExtra("FISH_NAME");
        String fishLatin = getIntent().getStringExtra("FISH_LATIN");
        String fishDesc = getIntent().getStringExtra("FISH_DESC");
        String fishHabitat = getIntent().getStringExtra("FISH_HABITAT");
        String fishDepth = getIntent().getStringExtra("FISH_DEPTH");
        String fishTackle = getIntent().getStringExtra("FISH_TACKLE");
        String fishFood = getIntent().getStringExtra("FISH_FOOD");
        String fishFeature = getIntent().getStringExtra("FISH_FEATURE");
        int fishImage = getIntent().getIntExtra("FISH_IMAGE", 0);
        String fishMaxSize = getIntent().getStringExtra("FISH_MAX_SIZE");
        String fishUsualSize = getIntent().getStringExtra("FISH_USUAL_SIZE");

        binding.tvDetailSize.setText("Обычный размер: " + fishUsualSize + "\nМаксимальный: " + fishMaxSize);

        binding.tvDetailName.setText(fishName);
        binding.tvDetailLatin.setText(fishLatin);
        binding.tvDetailDesc.setText(fishDesc);
        binding.tvDetailHabitat.setText(fishHabitat);
        binding.tvDetailDepth.setText(fishDepth);
        binding.tvDetailTackle.setText(fishTackle);
        binding.tvDetailFood.setText(fishFood);
        binding.tvDetailFeature.setText(fishFeature);
        binding.imgDetailFish.setImageResource(fishImage);

        isFavorite = prefs.getBoolean("fav_" + fishId, false);
        updateStarIcon();

        binding.imgDetailFavorite.setOnClickListener(v -> {
            isFavorite = !isFavorite;
            prefs.edit().putBoolean("fav_" + fishId, isFavorite).apply();
            updateStarIcon();

            if (isFavorite) {
                showTopToast("⭐ Добавлено в избранное");
            } else {
                showTopToast("Удалено из избранного");
            }
        });

        binding.btnBack.setOnClickListener(v -> finish());
    }

    private void updateStarIcon() {
        if (isFavorite) {
            binding.imgDetailFavorite.setImageResource(R.drawable.ic_star_filled);
        } else {
            binding.imgDetailFavorite.setImageResource(R.drawable.ic_star_empty);
        }
    }

    private void showTopToast(String message) {
        android.widget.Toast toast = new android.widget.Toast(this);
        android.view.View view = getLayoutInflater().inflate(R.layout.custom_toast, null);

        android.widget.TextView text = view.findViewById(R.id.toast_text);
        text.setText(message);

        toast.setView(view);
        toast.setDuration(android.widget.Toast.LENGTH_SHORT);
        toast.setGravity(android.view.Gravity.TOP, 0, 150);
        toast.show();

        new android.os.Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                toast.cancel();
            }
        }, 800);
    }
}