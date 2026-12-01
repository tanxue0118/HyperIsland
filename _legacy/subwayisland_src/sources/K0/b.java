package K0;

import android.app.NotificationManager;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static boolean a(NotificationManager notificationManager) {
        return notificationManager.areNotificationsEnabled();
    }

    public static int b(NotificationManager notificationManager) {
        return notificationManager.getImportance();
    }
}
