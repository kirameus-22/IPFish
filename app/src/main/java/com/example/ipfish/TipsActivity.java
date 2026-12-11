package com.example.ipfish;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.example.ipfish.databinding.ActivityTipsBinding;
import java.util.Random;

public class TipsActivity extends AppCompatActivity {

    private ActivityTipsBinding binding;
    private final String[] tips = {
            "💡 В дождь клюёт лучше всего на червя.",
            "💡 Ранняя зорька — лучшее время для ловли щуки.",
            "💡 Кукуруза — отличная наживка для карпа.",
            "💡 Зимой рыба уходит на глубину.",
            "💡 Перед грозой клёв обычно затихает.",
            "💡 На мелководье ищи окуня у камыша.",
            "💡 Не шуми на берегу, рыба боится вибраций.",
            "💡 Для сома лучше выбирать ночное время.",
            "💡 Смени наживку, если нет поклёвок 30 минут.",
            "💡 Лещ любит прикормку с запахом ванили."
    };
    private Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityTipsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        showRandomTip();
        binding.btnNextTip.setOnClickListener(v -> showRandomTip());
        binding.btnBackTips.setOnClickListener(v -> finish());
    }

    private void showRandomTip() {
        int index = random.nextInt(tips.length);
        binding.tvBigTip.setText(tips[index]);
    }
}