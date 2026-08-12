package cs.akjan.rvdemo1;

import android.os.Bundle;


import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        String data[] = {
                "New Zealand", "Australia", "United States", "Kazakhstan", "United Kingdom",
                "Germany", "France", "Italy", "Spain", "Netherlands",
                "Sweden", "Norway", "Denmark", "Finland", "Switzerland",
                "Japan", "China", "India", "South Korea", "Singapore",
                "Indonesia", "Argentina", "Mexico", "Chile", "Colombia",
                "South Africa", "Taiwan", "Kenya", "Nigeria", "Morocco"
        };
        recyclerView = findViewById(R.id.rv_main);
        RVAdapter adapter = new RVAdapter(data);
        recyclerView.setLayoutManager(new LinearLayoutManager(
                getApplicationContext()
        ));
        recyclerView.setAdapter(adapter);
    }
}
