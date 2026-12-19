package com.example.mob1_ass2_deema_al_maqadma;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.mob1_ass2_deema_al_maqadma.adapter.AndroidVersionAdapter;
import android.os.Bundle;
import android.widget.Button;
import com.example.mob1_ass2_deema_al_maqadma.model.AndroidVersion;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private AndroidVersionAdapter adapter;
    private List<AndroidVersion> versionList;
    private boolean isSortedAlphabetically = false;
    private Button btnSort;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        btnSort = findViewById(R.id.btnSort);

        // 1. استخدام LinearLayoutManager لتنظيم العناصر رأسياً
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // 2. تعبئة قائمة الإصدارات الـ 12
        populateVersionsData();

        // 3. ربط الـ Adapter
        adapter = new AndroidVersionAdapter(this, versionList);
        recyclerView.setAdapter(adapter);

        // 4. برمجة زر الترتيب المتقدم (Advanced Task)
        btnSort.setOnClickListener(v -> toggleSort());
    }

    private void populateVersionsData() {
        versionList = new ArrayList<>();
        versionList.add(new AndroidVersion(R.drawable.donut, "Donut", "1.6"));
        versionList.add(new AndroidVersion(R.drawable.eclair, "Éclair", "2.0 – 2.1"));
        versionList.add(new AndroidVersion(R.drawable.froyo, "Froyo", "2.2 – 2.2.3"));
        versionList.add(new AndroidVersion(R.drawable.gingerbread, "Gingerbread", "2.3 – 2.3.7"));
        versionList.add(new AndroidVersion(R.drawable.honeycomb, "Honeycomb", "3.0 – 3.2.6"));
        versionList.add(new AndroidVersion(R.drawable.icecream, "Ice Cream Sandwich", "4.0 – 4.0.4"));
        versionList.add(new AndroidVersion(R.drawable.jellybean, "Jelly Bean", "4.1 – 4.3.1"));
        versionList.add(new AndroidVersion(R.drawable.kitkat, "KitKat", "4.4 – 4.4.4"));
        versionList.add(new AndroidVersion(R.drawable.lollipop, "Lollipop", "5.0 – 5.1.1"));
        versionList.add(new AndroidVersion(R.drawable.marshmallow, "Marshmallow", "6.0 – 6.0.1"));
        versionList.add(new AndroidVersion(R.drawable.nougat, "Nougat", "7.0 – 7.1.2"));
        versionList.add(new AndroidVersion(R.drawable.oreo, "Oreo", "8.0 – 8.1"));
    }

    private void toggleSort() {
        if (!isSortedAlphabetically) {
            // ترتيب أبجدي حسب الاسم الكودي
            versionList.sort((o1, o2) -> o1.getCodeName().compareToIgnoreCase(o2.getCodeName()));
            btnSort.setText(R.string.sort_default);
            isSortedAlphabetically = true;
        } else {
            // إعادة الترتيب حسب تسلسل الإصدار التاريخي الأصلي
            populateVersionsData();
            btnSort.setText(R.string.sort_alphabetical);
            isSortedAlphabetically = false;
        }
        adapter.updateData(versionList);
    }
}