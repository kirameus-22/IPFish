package com.example.ipfish;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.ipfish.databinding.ActivityWeatherBinding;

public class WeatherActivity extends AppCompatActivity {

    private ActivityWeatherBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityWeatherBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnBackWeather.setOnClickListener(v -> finish());

        // 1. Солнце
        binding.btnSunny.setOnClickListener(v -> {
            binding.tvWeatherAdvice.setText("☀️ В жару рыба уходит на глубину. Лучше ловить рано утром или на закате.");
            binding.tvWeatherAdvice.setTextColor(getResources().getColor(android.R.color.holo_orange_dark));
            binding.tvFishAdvice.setText("Карась, Карп, Лещ. Они предпочитают теплую воду и ищут прохладу на глубине.");
            binding.tvTackleAdvice.setText("Кукуруза, опарыш, тонкая леска и поплавок. Ищи тень у берега.");

            binding.tvRating.setText("Рейтинг клёва: ⭐⭐⭐ (3/5)");
            binding.tvBestTime.setText("Лучшее время: Рассвет (с 4 до 7 утра)");
        });

        // 2. Дождь
        binding.btnRainy.setOnClickListener(v -> {
            binding.tvWeatherAdvice.setText("🌧 В дождь клёв отличный! Рыба активна, выходит на мелководье.");
            binding.tvWeatherAdvice.setTextColor(getResources().getColor(android.R.color.holo_blue_dark));
            binding.tvFishAdvice.setText("Щука, Окунь, Судак. Хищники обожают пасмурную погоду и дождь.");
            binding.tvTackleAdvice.setText("Червь, блесна, дождевик и сапоги. Отличное время для хищника!");

            binding.tvRating.setText("Рейтинг клёва: ⭐⭐⭐⭐⭐ (5/5)");
            binding.tvBestTime.setText("Лучшее время: Весь день");
        });

        // 3. Гроза
        binding.btnStormy.setOnClickListener(v -> {
            binding.tvWeatherAdvice.setText("⛈ Перед грозой клёв затихает. Рыба прячется, лучше переждать.");
            binding.tvWeatherAdvice.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
            binding.tvFishAdvice.setText("Активности почти нет. Возможен выход Сома после грозы.");
            binding.tvTackleAdvice.setText("Лучше остаться дома. Если ловите — сидите в укрытии, гроза опасна с удочкой!");

            binding.tvRating.setText("Рейтинг клёва: ⭐ (1/5)");
            binding.tvBestTime.setText("Лучшее время: После грозы");
        });

        // 4. Пасмурно
        binding.btnCloudy.setOnClickListener(v -> {
            binding.tvWeatherAdvice.setText("☁️ В пасмурную погоду рыба клюёт стабильно в течение всего дня.");
            binding.tvWeatherAdvice.setTextColor(getResources().getColor(android.R.color.darker_gray));
            binding.tvFishAdvice.setText("Плотва, Лещ, Окунь. Отличное время для мирной рыбы.");
            binding.tvTackleAdvice.setText("Универсальный набор: спиннинг, воблеры, живцы. Идеальный день!");

            binding.tvRating.setText("Рейтинг клёва: ⭐⭐⭐⭐ (4/5)");
            binding.tvBestTime.setText("Лучшее время: В течение всего дня");
        });
    }
}