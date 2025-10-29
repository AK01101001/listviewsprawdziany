package com.example.kartak;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

import android.annotation.SuppressLint;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import com.example.kartak.databinding.ActivityMainBinding;

import java.util.ArrayList;
import java.util.Date;

public class MainActivity extends AppCompatActivity {

    ArrayAdapter<Sprawdzian> adapter;
    ArrayAdapter<String> subjectsAdapter;
    ArrayList<Sprawdzian> sprawdziany;
    String[] subjects;
    ActivityMainBinding binding;
    int doNapisania;
    Date date;
    private static final String CHANNEL_ID = "example_channel_id";
    PendingIntent pendingIntent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        super.onCreate(savedInstanceState);
        setContentView(view);
        sprawdziany = new ArrayList<>();
        subjects = new String[]{"Math", "Phisic", "Musik"};
        adapter = new ArrayAdapter<Sprawdzian>(this, android.R.layout.simple_list_item_1,sprawdziany);
        subjectsAdapter = new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1,subjects);
        binding.list.setAdapter(adapter);
        binding.subj.setAdapter(subjectsAdapter);
        binding.list.setOnItemClickListener((adapterView, view1, i, l) -> Clicked(i));
        CountDoNapisania();
        Show();
        binding.add.setOnClickListener(view1 -> Add());
        createNotificationChannel();

    }
    private void createNotificationChannel() {
        // Notification channels are required for API 26+
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            CharSequence name = "Example Channel";
            String description = "This channel is used for example notifications.";
            int importance = NotificationManager.IMPORTANCE_DEFAULT;

            NotificationChannel channel = new NotificationChannel(CHANNEL_ID, name, importance);
            channel.setDescription(description);

            NotificationManager notificationManager = getSystemService(NotificationManager.class);
            notificationManager.createNotificationChannel(channel);
            // Create an explicit intent for an Activity in your app
            Intent intent = new Intent(this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            pendingIntent = PendingIntent.getActivity(
                    this, 0, intent, PendingIntent.FLAG_IMMUTABLE
            );
        }
    }
    private void showNotification(int i) {


        // Build the notification
        @SuppressLint("ResourceAsColor") NotificationCompat.Builder builder = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_launcher_background) // make sure this icon exists in res/drawable
                .setContentTitle("check")
                .setContentText("This is your sample notification.")
                .setColor(R.color.purple_200)
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setContentIntent(pendingIntent)
                .setAutoCancel(true);

        // Show the notification
        NotificationManagerCompat notificationManager = NotificationManagerCompat.from(this);
        notificationManager.notify(1001+i, builder.build());
    }
    private void Add() {
        if (!binding.subj.getSelectedItem().toString().equals("")&&!binding.day.getText().toString().equals("")&&!binding.month.getText().toString().equals("")&&!binding.year.getText().toString().equals(""))
        {


            //sprawdziany.add(new Sprawdzian(binding.subj.getSelectedItem().toString(),Integer.parseInt(binding.day.getText().toString()) ,Integer.parseInt(binding.month.getText().toString()) ,Integer.parseInt(binding.year.getText().toString()) ));
            date = new Date(Integer.parseInt(binding.year.getText().toString()),Integer.parseInt(binding.month.getText().toString()),Integer.parseInt(binding.day.getText().toString()));

            sprawdziany.add(new Sprawdzian(binding.subj.getSelectedItem().toString() ,date));
            Toast.makeText(this, date.toString(), Toast.LENGTH_SHORT).show();
        }
        doNapisania++;
        Show();
    }

    private void Clicked(int i) {
        sprawdziany.get(i).napisany = !sprawdziany.get(i).napisany;
        CountDoNapisania();
        Show();
        showNotification(i);
    }

    private void Show() {

        binding.number.setText("Liczba sprawdzianów do napisania: "+String.valueOf(doNapisania));
        adapter.notifyDataSetChanged();
    }

    private void CountDoNapisania() {
        doNapisania=0;
        for (Sprawdzian sprawdzian: sprawdziany) {
            if (!sprawdzian.napisany)
            {
                doNapisania++;
            }
        }
    }
}