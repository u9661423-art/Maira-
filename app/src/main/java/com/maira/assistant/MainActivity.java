package com.maira.assistant;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends Activity {
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(40,40,40,40);

        TextView title = new TextView(this);
        title.setText("Maira");
        title.setTextSize(34);
        title.setTextColor(Color.rgb(80,55,190));
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        TextView info = new TextView(this);
        info.setText("\nYour Maira assistant APK is ready.\n\nVoice and assistant features can be added in later builds.");
        info.setTextSize(18);
        info.setGravity(Gravity.CENTER);
        root.addView(info);

        Button button = new Button(this);
        button.setText("Start Maira");
        button.setOnClickListener(v -> Toast.makeText(this, "Maira started", Toast.LENGTH_SHORT).show());
        root.addView(button);

        setContentView(root);
    }
}