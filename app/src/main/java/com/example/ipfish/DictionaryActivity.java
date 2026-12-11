package com.example.ipfish;

import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.ipfish.databinding.ActivityDictionaryBinding;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DictionaryActivity extends AppCompatActivity {

    private ActivityDictionaryBinding binding;

    // Используем класс для удобной сортировки
    public static class TermEntry {
        String term;
        String definition;
        public TermEntry(String term, String definition) {
            this.term = term;
            this.definition = definition;
        }
    }

    private List<TermEntry> allTerms = new ArrayList<>();
    private String currentFilterLetter = "Все";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDictionaryBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnBackDict.setOnClickListener(v -> finish());

        initData();
        setupLetterButtons(); // Создаем кнопки с буквами
        renderList("Все");    // Показываем все термины изначально
    }

    private void initData() {
        allTerms.add(new TermEntry("Квок", "Инструмент для ловли сома, создающий звук, приманивающий хищника."));
        allTerms.add(new TermEntry("Блесна", "Искусственная металлическая приманка, имитирующая движение рыбки."));
        allTerms.add(new TermEntry("Фидер", "Донная снасть с кормушкой для прикармливания рыбы в точке ловли."));
        allTerms.add(new TermEntry("Мормышка", "Маленькая тяжелая приманка с крючком для зимней ловли."));
        allTerms.add(new TermEntry("Подсак", "Сетчатый сачок на ручке для подхвата пойманной рыбы из воды."));
        allTerms.add(new TermEntry("Поводок", "Тонкий кусок лески между основной леской и крючком для защиты от обрывов."));
        allTerms.add(new TermEntry("Коряжник", "Затопленные деревья на дне водоема — излюбленное место хищника."));
        allTerms.add(new TermEntry("Грузило", "Свинцовый грузик для погружения приманки на нужную глубину."));
        allTerms.add(new TermEntry("Поплавок", "Индикатор поклевки, показывающий момент, когда рыба берет наживку."));
        allTerms.add(new TermEntry("Жерлица", "Снасть для зимней ловли хищника, катушка с леской над лункой."));
        allTerms.add(new TermEntry("Спиннинг", "Удилище с катушкой и кольцами для заброса и проводки приманок."));
        allTerms.add(new TermEntry("Воблер", "Твердая приманка из пластика или дерева, имитирующая рыбку."));
        allTerms.add(new TermEntry("Джиг", "Ступенчатая проводка приманки у дна (от англ. jig)."));
        allTerms.add(new TermEntry("Балансир", "Зимняя блесна особой формы, качающаяся при проводке."));
        allTerms.add(new TermEntry("Бойл", "Шарик из питательной смеси для привлечения рыбы."));
        allTerms.add(new TermEntry("Твистер", "Мягкая силиконовая приманка с активной игрой."));
        allTerms.add(new TermEntry("Вертлюжок", "Металлическое колечко с вертлюгом для предотвращения закручивания лески."));
        allTerms.add(new TermEntry("Карабин", "Застежка для быстрой смены приманок."));
        allTerms.add(new TermEntry("Крючок", "Крючок с изогнутым цевьем для ловли на силикон."));
        allTerms.add(new TermEntry("Поппер", "Поверхностная приманка, создающая булькающие звуки."));
        allTerms.add(new TermEntry("Нимфа", "Личинка насекомых, имитация для ловли нахлыстом."));
        allTerms.add(new TermEntry("Стример", "Пучок меха или перьев на крючке для ловли хищника."));
        allTerms.add(new TermEntry("Отводной", "Оснастка с грузом на конце и приманкой на отводе выше."));
        allTerms.add(new TermEntry("Яма", "Глубокое место в водоеме, где рыба зимует."));
        allTerms.add(new TermEntry("Бровка", "Перепад глубин, где часто кормится рыба."));
        allTerms.add(new TermEntry("Прикормка", "Смесь для привлечения рыбы к месту ловли."));
        allTerms.add(new TermEntry("Наживка", "То, что насаживается на крючок (червь, насекомое)."));
        allTerms.add(new TermEntry("Насадка", "То же, что и наживка, но чаще растительного происхождения."));
        allTerms.add(new TermEntry("Мотыль", "Личинка комара-толкунца, популярная зимняя наживка."));
        allTerms.add(new TermEntry("Опарыш", "Личинка мясной мухи, используется как наживка."));
        allTerms.add(new TermEntry("Живцы", "Мелкие рыбки для ловли хищника."));
        allTerms.add(new TermEntry("Махалка", "Поплавочная удочка без катушки, с глухой оснасткой."));
        allTerms.add(new TermEntry("Балалайка", "Короткая зимняя удочка с катушкой."));
        allTerms.add(new TermEntry("Кивок", "Гибкий сторожок на кончике удилища для сигнала о поклевке."));
        allTerms.add(new TermEntry("Лунка", "Отверстие во льду для ловли рыбы."));
        allTerms.add(new TermEntry("Пешня", "Тяжелый молоток для пробивания лунок во льду."));
        allTerms.add(new TermEntry("Крокодил", "Крупная щука или сом (сленг)."));
        allTerms.add(new TermEntry("Поклевка", "Момент, когда рыба берет приманку."));
        allTerms.add(new TermEntry("Сход", "Сход рыбы с крючка во время вываживания."));
        allTerms.add(new TermEntry("Зевник", "Инструмент для безопасного извлечения крючка из пасти рыбы."));

        // Сортируем по алфавиту
        Collections.sort(allTerms, (a, b) -> a.term.compareToIgnoreCase(b.term));
    }

    private void setupLetterButtons() {
        // Получаем уникальные первые буквы
        List<String> letters = new ArrayList<>();
        letters.add("Все");
        for (TermEntry entry : allTerms) {
            String firstLetter = String.valueOf(entry.term.charAt(0)).toUpperCase();
            if (!letters.contains(firstLetter)) {
                letters.add(firstLetter);
            }
        }

        // Создаем кнопки для каждой буквы
        for (String letter : letters) {
            Button btn = new Button(this);
            btn.setText(letter);
            btn.setTextSize(14f);

            // Делаем кнопки компактными
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            params.setMargins(4, 0, 4, 0);
            btn.setLayoutParams(params);
            btn.setPadding(16, 0, 16, 0);
            btn.setMinWidth(0);
            btn.setMinimumWidth(0);

            btn.setOnClickListener(v -> {
                currentFilterLetter = letter;
                renderList(letter);
            });

            binding.letterContainer.addView(btn);
        }
    }

    private void renderList(String filterLetter) {
        binding.dictionaryContainer.removeAllViews(); // Очищаем экран

        for (TermEntry entry : allTerms) {
            // Если выбрано "Все" или первая буква совпадает с фильтром
            if (filterLetter.equals("Все") ||
                    String.valueOf(entry.term.charAt(0)).equalsIgnoreCase(filterLetter)) {
                addDictionaryItem(entry.term, entry.definition);
            }
        }
    }

    private void addDictionaryItem(String term, String definition) {
        LinearLayout container = new LinearLayout(this);
        container.setOrientation(LinearLayout.VERTICAL);
        container.setPadding(16, 16, 16, 16);
        container.setBackgroundResource(android.R.drawable.editbox_background_normal);

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(0, 0, 0, 16);
        container.setLayoutParams(params);

        TextView tvTerm = new TextView(this);
        tvTerm.setText(term);
        tvTerm.setTextSize(18f);
        tvTerm.setTextColor(getResources().getColor(android.R.color.black));
        tvTerm.setTypeface(null, Typeface.BOLD);
        container.addView(tvTerm);

        TextView tvDef = new TextView(this);
        tvDef.setText(definition);
        tvDef.setTextSize(16f);
        tvDef.setTextColor(0xFF333333);
        tvDef.setPadding(0, 12, 0, 0);
        tvDef.setVisibility(View.GONE);
        container.addView(tvDef);

        container.setOnClickListener(v -> {
            if (tvDef.getVisibility() == View.GONE) {
                tvDef.setVisibility(View.VISIBLE);
            } else {
                tvDef.setVisibility(View.GONE);
            }
        });

        binding.dictionaryContainer.addView(container);
    }
}