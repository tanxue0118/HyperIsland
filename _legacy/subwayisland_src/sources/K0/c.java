package K0;

import android.app.NotificationManager;
import android.content.Context;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NotificationManager f1299a;

    static {
        new HashSet();
    }

    public c(Context context) {
        this.f1299a = (NotificationManager) context.getSystemService("notification");
    }
}
