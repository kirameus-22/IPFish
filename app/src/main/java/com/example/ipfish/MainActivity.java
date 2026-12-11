package com.example.ipfish;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.ipfish.databinding.ActivityMainBinding;
import com.example.ipfish.model.Fish;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private List<Fish> fishList;
    private FishAdapter adapter;
    private SharedPreferences prefs;
    private boolean showOnlyFavorites = false;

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
            "💡 Лещ любит прикормку с запахом ванили.",
            "💡 Используй тонкую леску для осторожной рыбы.",
            "💡 В жару рыба стоит ближе к поверхности.",
            "💡 Осенью щука активно питается у берега.",
            "💡 Проверяй остроту крючка перед рыбалкой.",
            "💡 Тесто с чесноком привлекает плотву.",
            "💡 Для ловли карпа используй волосяную оснастку.",
            "💡 Крупный окунь предпочитает глубокие места с корягами.",
            "💡 На реке всегда ищи обратные течения (затишки).",
            "💡 Перед рыбалкой проверь прогноз погоды и давление.",
            "💡 Если долго нет клёва, попробуй сменить место.",
            "💡 Форель лучше всего ловить на быстринах и перекатах.",
            "💡 Используй разные цвета блесен, пока не найдешь рабочий.",
            "💡 В полнолуние ночная рыба клюёт хуже.",
            "💡 Насаживай червя так, чтобы кончик оставался свободным.",
            "💡 Не выбрасывай мусор на берегу — оставь природу чистой!",
            "💡 Судак часто стоит за перепадами глубин.",
            "💡 Используй кормушку (фидер) для ловли леща на течении.",
            "💡 Осторожная рыба лучше клюет на естественные наживки.",
            "💡 Утром вода холоднее — рыба активнее.",
            "💡 Отпускай мелкую рыбу, чтобы она выросла в трофей."
    };

    private Handler handler;
    private Runnable runnable;
    private Random random;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        prefs = getSharedPreferences("FishPrefs", Context.MODE_PRIVATE);
        random = new Random();
        handler = new Handler(Looper.getMainLooper());

        fishList = new ArrayList<>();

        // 1. Щука
        fishList.add(new Fish(1, "Щука", "Pike", "Esox lucius", "Речной хищник, ведет оседлый образ жизни. Тело вытянутое, похоже на торпеду. Окрас пятнистый, что помогает ей маскироваться в зарослях.", "Реки: Волга, Дон, Обь, Енисей, Амур. Водоемы: озера и водохранилища с зарослями.", "1-3 метра, у берега в засаде.", "Блесна (колебалки, вертушки), живцы, воблеры, джеркбейты.", "Мелкая рыба (плотва, окунь), лягушки, крупные насекомые.", "Любит укрытия и охотится из засады. Факт: щука может жить до 30 лет и вырастать до 1.5 метров в длину.", "до 1.5 м и 25 кг", "40-70 см и 1-3 кг", R.drawable.pike, isFav(1)));
        // 2. Окунь
        fishList.add(new Fish(2, "Окунь", "Perch", "Perca fluviatilis", "Полосатый хищник, часто сбивается в стаи. Имеет яркие красные плавники и темные полосы на боках.", "Реки: Волга, Днепр, Кама, Ока. Водоемы: озера, пруды, карьеры.", "2-5 метров, любит коряги и ямы.", "Мелкие блесны, червь, малек, твистеры.", "Мелкая рыба, беспозвоночные, личинки.", "Очень прожорлив и активен. Факт: крупные окуни (горбачи) предпочитают охотиться в одиночку.", "до 50 см и 5 кг", "15-25 см и 150-300 г", R.drawable.perch, isFav(2)));
        // 3. Карп
        fishList.add(new Fish(3, "Карп", "Carp", "Cyprinus carpio", "Крупная мирная рыба, очень осторожная и умная. Имеет два уса на верхней губе. Тело покрыто крупной золотистой чешуей.", "Реки: Кубань, Дон, Волга. Водоемы: пруды, озера с илистым дном.", "2-6 метров, часто у дна.", "Кукуруза, бойлы, тесто, картофель, специальные прикормки.", "Растительность, донные корма, моллюски.", "Сильный боец, оказывает упорное сопротивление. Факт: карпы способны различать цвета и запоминать лица людей.", "до 1.2 м и 30 кг", "40-60 см и 2-5 кг", R.drawable.carp, isFav(3)));
        // 4. Сом
        fishList.add(new Fish(4, "Сом", "Catfish", "Silurus glanis", "Гигант пресных вод, ведет ночной образ жизни. Имеет огромную пасть с множеством мелких зубов и длинные усы.", "Реки: Волга, Дон, Урал, Кубань. Водоемы: крупные глубокие водохранилища.", "До 10-20 метров (глубокие ямы).", "Квок (специальная снасть), крупные живцы, лягушки, пучки червей.", "Рыба, раки, лягушки, иногда мелкие птицы.", "Оседлая рыба. Факт: сомы могут охотиться на мелких собак и водоплавающих птиц, подходя к берегу.", "до 3 м и 100+ кг", "1-1.5 м и 10-20 кг", R.drawable.catfish, isFav(4)));
        // 5. Судак
        fishList.add(new Fish(5, "Судак", "Zander", "Sander lucioperca", "Ценный хищник, имеет клыкастую пасть. Тело удлиненное, серо-зеленое с темными поперечными полосами.", "Реки: Волга, Дон, Днепр, Кама. Водоемы: чистые озера и водохранилища с прохладной водой.", "3-8 метров, любит твердое дно (песок, камни).", "Джиг, воблеры, живцы, троллинг.", "В основном мелкая рыба (стайная), беспозвоночные.", "Боится яркого света и держится на глубине днем. Факт: у судака светящиеся глаза из-за особого отражающего слоя.", "до 1.2 м и 18 кг", "40-60 см и 1-3 кг", R.drawable.zander, isFav(5)));
        // 6. Лещ
        fishList.add(new Fish(6, "Лещ", "Bream", "Abramis brama", "Стайная донная рыба, имеет высокое тело, сжатое с боков. Во взрослом возрасте горб становится более заметным.", "Реки: Волга, Ока, Кама, Дон. Водоемы: крупные озера и водохранилища с медленным течением.", "У дна, 2-6 метров.", "Фидер, поплавочная удочка, прикормка (обязательно).", "Личинки, моллюски, водоросли, зерна.", "Мирная и очень осторожная рыба. Факт: старые лещи могут менять пол (самки становятся самцами).", "до 70 см и 6 кг", "25-40 см и 500 г - 1.5 кг", R.drawable.bream, isFav(6)));
        // 7. Форель
        fishList.add(new Fish(7, "Форель", "Trout", "Salmo trutta", "Красивая рыба из семейства лососевых, любит холодную воду. Имеет темные пятна на теле и яркую окраску.", "Реки: горные реки Кавказа, Урала, Сибири (например, Кубань, Терек). Водоемы: холодные чистые озера.", "1-3 метра (перекаты, ямы, укрытия).", "Мушки (нахлыст), мелкие блесны, червь, опарыш.", "Насекомые, мелкая рыба, икра.", "Очень пуглива и осторожна. Факт: форель чувствует запах хищника за километры и предпочитает чистую воду.", "до 1 м и 15 кг", "25-40 см и 500 г - 1 кг", R.drawable.trout, isFav(7)));
        // 8. Плотва
        fishList.add(new Fish(8, "Плотва", "Roach", "Rutilus rutilus", "Очень распространенная стайная рыба. Имеет серебристое тело и красноватые плавники.", "Реки: почти все реки России (Волга, Ока, Дон, Обь). Водоемы: любые озера и пруды.", "1-4 метра, у берега.", "Поплавок, опарыш, тесто, мотыль.", "Водоросли, личинки насекомых, мелкие моллюски.", "Активна в любое время года. Факт: плотва выдерживает очень грязную воду и может адаптироваться к любым условиям.", "до 50 см и 2-3 кг", "15-20 см и 100-200 г", R.drawable.roach, isFav(8)));
        // 9. Карась
        fishList.add(new Fish(9, "Карась", "Crucian", "Carassius", "Неприхотливая рыба, часто живет в заболоченных прудах. Имеет высокое тело и длинный спинной плавник.", "Водоемы: пруды, болота, мелкие зарастающие озера. В реках встречается редко (только в заливах).", "0.5-2 метра.", "Поплавок, червь, хлеб, тесто с чесноком.", "Растительность, планктон, личинки.", "Выносливая рыба. Факт: карась может закапываться в ил и выживать, когда водоем промерзает до дна.", "до 50 см и 3 кг", "15-25 см и 200-500 г", R.drawable.crucian, isFav(9)));
        // 10. Толстолобик
        fishList.add(new Fish(10, "Толстолобик", "Silver Carp", "Hypophthalmichthys", "Крупная мирная рыба, которая питается фитопланктоном. Имеет большую голову и низко посаженные глаза.", "Реки: Волга, Амур, Кубань. Водоемы: крупные водохранилища и теплые пруды.", "1-5 метров, ближе к поверхности.", "Технопланктон, специальные смеси.", "Фитопланктон, водоросли.", "Ночью может выпрыгивать из воды. Факт: толстолобика специально запускают для очистки водоемов от водорослей.", "до 1.5 м и 50 кг", "50-70 см и 5-10 кг", R.drawable.silvercarp, isFav(10)));
        // 11. Осетр
        fishList.add(new Fish(11, "Осетр", "Sturgeon", "Acipenser", "Реликтовая рыба, символ богатства. Имеет костяные жучки на теле вместо чешуи и заостренный нос.", "Реки: Волга, Дон, Обь, Енисей, Лена. Водоемы: глубокие речные ямы.", "Глубокие ямы, 10+ метров.", "Донка, специфические снасти, червь, рыба.", "Донные беспозвоночные, моллюски, мелкая рыба.", "Живет очень долго. Факт: осетры почти не изменились за 100 млн лет, это современники динозавров.", "до 6 м и 800 кг (белуга)", "1-2 м и 10-30 кг", R.drawable.sturgeon, isFav(11)));
        // 12. Угорь
        fishList.add(new Fish(12, "Угорь", "Eel", "Anguilla anguilla", "Змеевидная рыба, очень скользкая. Чешуя мелкая, покрыта толстым слоем слизи.", "Реки: впадающие в Балтийское и Северное моря (Нева, Неман). Водоемы: озера, соединенные с морем.", "Дно, норы, коряги.", "Донка, червь, кусочки рыбы.", "Мелкая рыба, падаль, раки.", "Загадочная рыба. Факт: угри плывут нереститься в Саргассово море через Атлантический океан.", "до 2 м и 6 кг", "50-100 см и 1-2 кг", R.drawable.eel, isFav(12)));
        // 13. Язь
        fishList.add(new Fish(13, "Язь", "Ide", "Leuciscus idus", "Крупная стайная рыба, внешне похожа на плотву, но крупнее. Любит чистую прохладную воду.", "Реки: Волга, Дон, Урал, Обь, Иртыш. Водоемы: проточные озера.", "2-5 метров, на течении.", "Поплавок, спиннинг (мелкие блесны), червь, кузнечик.", "Насекомые, водоросли, мелкая рыба.", "Осторожен. Факт: молодой язь называется 'подъязком' и часто держится в стаях с плотвой.", "до 90 см и 8 кг", "30-50 см и 1-2 кг", R.drawable.ide, isFav(13)));
        // 14. Ерш
        fishList.add(new Fish(14, "Ерш", "Ruffe", "Gymnocephalus cernuus", "Небольшая донная рыба с колючими плавниками. Часто мешает ловить другую рыбу, объедая наживку.", "Реки: Волга, Ока, Днепр, Дон. Водоемы: озера, пруды с песчаным или илистым дном.", "У самого дна, 1-4 метра.", "Поплавок, мормышка, червь, мотыль.", "Личинки, беспозвоночные, мелкая икра.", "Очень прожорлив. Факт: ерш может съесть икру других рыб, нанося вред рыбному хозяйству.", "до 25 см и 400 г", "10-15 см и 50-100 г", R.drawable.ruffe, isFav(14)));
        // 15. Голавль
        fishList.add(new Fish(15, "Голавль", "Chub", "Squalius cephalus", "Сильная и красивая рыба, любит перекаты и быстрое течение. Питается с поверхности воды.", "Реки: Дон, Волга, Кубань, Урал, быстрые реки Кавказа.", "1-3 метра (перекаты).", "Спиннинг (мелкие воблеры), поплавок, майский жук, кузнечик.", "Насекомые (падающие в воду), лягушки, мелкая рыба.", "Очень осторожен. Факт: голавль может выпрыгивать из воды, чтобы схватить насекомое с ветки.", "до 80 см и 8 кг", "30-50 см и 1-2 кг", R.drawable.chub, isFav(15)));
        // 16. Жерех
        fishList.add(new Fish(16, "Жерех", "Asp", "Leuciscus aspius", "Хищник, который охотится стаями, загоняя малька на поверхность (устраивает 'котлы').", "Реки: Волга, Дон, Кама, Ока (крупные реки с течением).", "У поверхности, на быстринах.", "Спиннинг (кастмастеры, мелкие блесны), живцы.", "Мелкая рыба.", "Очень быстрый. Факт: удар жереха о воду при охоте слышен за сотни метров.", "до 1 м и 12 кг", "40-60 см и 2-4 кг", R.drawable.asp, isFav(16)));
        // 17. Налим
        fishList.add(new Fish(17, "Налим", "Burbot", "Lota lota", "Единственный пресноводный представитель семейства тресковых. Активизируется только в холодной воде.", "Реки: Обь, Енисей, Лена, Волга (в северных районах). Водоемы: холодные глубокие озера.", "У дна, глубокие ямы (5+ метров).", "Донка, живцы, кусочки рыбы, червь.", "Мелкая рыба, беспозвоночные.", "Любит холод. Факт: налим активно питается зимой, а летом в жару впадает в спячку.", "до 1 м и 25 кг", "40-60 см и 2-5 кг", R.drawable.burbot, isFav(17)));
        // 18. Хариус
        fishList.add(new Fish(18, "Хариус", "Grayling", "Thymallus thymallus", "Красивая рыба с высоким спинным плавником. Обитает в очень чистой холодной воде.", "Реки: горные реки Урала, Сибири, Алтая (Бия, Катунь).", "1-2 метра (быстрое течение).", "Нахлыст, поплавок, мелкие блесны, насекомые.", "Насекомые, мелкие ракообразные.", "Индикатор чистой воды. Факт: хариус не выживает в загрязненной воде.", "до 60 см и 3 кг", "25-40 см и 300-800 г", R.drawable.grayling, isFav(18)));

        binding.recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        setupAdapter(fishList);

        binding.btnAuthor.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, AuthorActivity.class));
        });

        binding.btnFilter.setOnClickListener(v -> {
            showOnlyFavorites = !showOnlyFavorites;
            filterList();
        });

        binding.btnWeather.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, WeatherActivity.class));
        });

        binding.btnDictionary.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, DictionaryActivity.class));
        });

        binding.searchInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterList();
            }
            @Override
            public void afterTextChanged(Editable s) {}
        });

        startTipsTimer();
    }

    private void setupAdapter(List<Fish> listToShow) {
        adapter = new FishAdapter(listToShow, new FishAdapter.OnFishClickListener() {
            @Override
            public void onFishClick(Fish fish) {
                Intent intent = new Intent(MainActivity.this, DetailActivity.class);
                intent.putExtra("FISH_ID", fish.getId());
                intent.putExtra("FISH_NAME", fish.getName());
                intent.putExtra("FISH_LATIN", fish.getEnglishName() + " / " + fish.getLatinName());
                intent.putExtra("FISH_DESC", fish.getDescription());
                intent.putExtra("FISH_HABITAT", fish.getHabitat());
                intent.putExtra("FISH_DEPTH", fish.getDepth());
                intent.putExtra("FISH_TACKLE", fish.getTackle());
                intent.putExtra("FISH_FOOD", fish.getFood());
                intent.putExtra("FISH_FEATURE", fish.getFeature());
                intent.putExtra("FISH_MAX_SIZE", fish.getMaxSize());
                intent.putExtra("FISH_USUAL_SIZE", fish.getUsualSize());
                intent.putExtra("FISH_IMAGE", fish.getImageResId());
                startActivity(intent);
            }

            @Override
            public void onFavoriteClick(Fish fish, int position) {
                boolean newState = !fish.isFavorite();
                fish.setFavorite(newState);
                prefs.edit().putBoolean("fav_" + fish.getId(), newState).apply();

                if (newState) {
                    showTopToast("⭐ Добавлено в избранное");
                } else {
                    showTopToast("Удалено из избранного");
                }

                if (showOnlyFavorites && !newState) {
                    filterList();
                } else {
                    adapter.notifyItemChanged(position);
                }
            }
        });
        binding.recyclerView.setAdapter(adapter);
    }

    private void filterList() {
        String query = binding.searchInput.getText().toString().toLowerCase().trim();
        List<Fish> filteredList = new ArrayList<>();

        for (Fish fish : fishList) {
            boolean matchesSearch = fish.getName().toLowerCase().contains(query) ||
                    fish.getEnglishName().toLowerCase().contains(query) ||
                    fish.getLatinName().toLowerCase().contains(query);

            boolean matchesFavorite = !showOnlyFavorites || fish.isFavorite();

            if (matchesSearch && matchesFavorite) {
                filteredList.add(fish);
            }
        }

        if (showOnlyFavorites) {
            binding.tvFilterText.setText("Показать всех рыб");
        } else {
            binding.tvFilterText.setText("Показать только избранные");
        }

        if (adapter != null && binding.recyclerView.getLayoutManager() != null) {
            int scrollPosition = ((GridLayoutManager) binding.recyclerView.getLayoutManager()).findFirstCompletelyVisibleItemPosition();
            setupAdapter(filteredList);
            if (scrollPosition != RecyclerView.NO_POSITION) {
                binding.recyclerView.scrollToPosition(scrollPosition);
            }
        } else {
            setupAdapter(filteredList);
        }
    }

    private void startTipsTimer() {
        showRandomTip();
        runnable = new Runnable() {
            @Override
            public void run() {
                showRandomTip();
                handler.postDelayed(this, 10000);
            }
        };
        handler.postDelayed(runnable, 10000);
    }

    private void showRandomTip() {
        int index = random.nextInt(tips.length);
        binding.tvTip.setText(tips[index]);
    }

    private boolean isFav(int id) {
        return prefs.getBoolean("fav_" + id, false);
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
        }, 1000);
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (!showOnlyFavorites) {
            for (Fish f : fishList) {
                f.setFavorite(isFav(f.getId()));
            }
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            } else {
                filterList();
            }
        } else {
            filterList();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (handler != null && runnable != null) {
            handler.removeCallbacks(runnable);
        }
    }
}