package com.example.d308;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.app.NotificationManager;
import android.app.NotificationChannel;
import android.os.Build;
import androidx.core.app.NotificationCompat;

public class AlertReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        String vacationTitle = intent.getStringExtra("vacationTitle");
        String alertType = intent.getStringExtra("alertType");

        // Creating a Notification
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, "vacationChannel")
                .setSmallIcon(R.drawable.notification_icon)
                .setContentTitle(vacationTitle)
                .setContentText(alertType)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT);

        NotificationManager notificationManager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);

        // Unique ID for channel
        String channelId = "vacationChannel";

        // Creating a NotificationChannel for Android 8 and later.
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(channelId, "Vacation Channel", NotificationManager.IMPORTANCE_DEFAULT);
            notificationManager.createNotificationChannel(channel);
        }

        // Unique ID for notification
        notificationManager.notify(vacationTitle.hashCode(), builder.build());
    }
}
