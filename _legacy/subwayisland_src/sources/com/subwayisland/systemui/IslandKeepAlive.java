package com.subwayisland.systemui;

import C.AbstractC0026n;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.service.notification.StatusBarNotification;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p000a.a;
import p016g1.I;
import p025j1.h;
import p025j1.l;
import p028k1.w;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class IslandKeepAlive {
    private static final long MAX_KEEP_MS = 7200000;
    private static final long SELF_TEST_KEEP_MS = 90000;
    private static final long STALE_MS = 9000;
    private static final long TICK_MS = 4000;
    private static Handler handler;
    private static volatile NotificationManager nm;
    private static volatile boolean postFailed;
    public static final IslandKeepAlive INSTANCE = new IslandKeepAlive();
    private static final HashMap<String, Slot> slots = new HashMap<>();
    public static final int $stable = 8;

    public static final class Slot {
        private final long bornAt;
        private final int id;
        private final long maxKeepMs;
        private Notification notification;
        private final String pkg;
        private long seenAt;
        private final String tag;

        public Slot(String str, String str2, int i2, long j2, long j3, Notification notification, long j4) {
            i.e(str, "pkg");
            i.e(notification, "notification");
            this.pkg = str;
            this.tag = str2;
            this.id = i2;
            this.bornAt = j2;
            this.maxKeepMs = j3;
            this.notification = notification;
            this.seenAt = j4;
        }

        public final long getBornAt() {
            return this.bornAt;
        }

        public final int getId() {
            return this.id;
        }

        public final long getMaxKeepMs() {
            return this.maxKeepMs;
        }

        public final Notification getNotification() {
            return this.notification;
        }

        public final String getPkg() {
            return this.pkg;
        }

        public final long getSeenAt() {
            return this.seenAt;
        }

        public final String getTag() {
            return this.tag;
        }

        public final void setNotification(Notification notification) {
            i.e(notification, "<set-?>");
            this.notification = notification;
        }

        public final void setSeenAt(long j2) {
            this.seenAt = j2;
        }
    }

    private IslandKeepAlive() {
    }

    private final void cancelSelfTest(Slot slot) {
        Object objK;
        NotificationManager notificationManager = nm;
        if (notificationManager == null) {
            return;
        }
        try {
            Class cls = Integer.TYPE;
            NotificationManager.class.getMethod("cancelNotificationWithTag", String.class, String.class, cls, cls).invoke(notificationManager, slot.getPkg(), slot.getTag(), Integer.valueOf(slot.getId()), 0);
            boolean z2 = I.f2592a;
            I.d("KEEP-06", "cancel_selftest|id=" + slot.getId());
            objK = l.f3281a;
        } catch (Throwable th) {
            objK = a.k(th);
        }
        Throwable thA = p025j1.i.a(objK);
        if (thA != null) {
            boolean z3 = I.f2592a;
            AbstractC0026n.n("cancel_selftest|fail|", thA.getMessage(), "KEEP-06");
        }
    }

    private final boolean repost(Slot slot, boolean z2) {
        Object objK;
        NotificationManager notificationManager = nm;
        if (notificationManager == null) {
            return false;
        }
        String str = slot.getPkg() + "|" + slot.getId();
        try {
            notificationManager.notifyAsPackage(slot.getPkg(), slot.getTag(), slot.getId(), slot.getNotification());
            objK = Boolean.TRUE;
        } catch (Throwable th) {
            objK = a.k(th);
        }
        Throwable thA = p025j1.i.a(objK);
        if (thA != null) {
            if (!postFailed) {
                postFailed = true;
                boolean z3 = I.f2592a;
                I.b("KEEP-02", "repost|fail|pkg=" + slot.getPkg() + "|id=" + slot.getId(), thA);
            }
            objK = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) objK).booleanValue();
        if (zBooleanValue) {
            slot.setSeenAt(System.currentTimeMillis());
            boolean z4 = I.f2592a;
            I.a("KEEP-03", "repost|pkg=" + slot.getPkg() + "|id=" + slot.getId() + "|force=" + z2 + "|key=" + str);
        }
        return zBooleanValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void tick() {
        try {
            if (nm == null) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator<Map.Entry<String, Slot>> it = slots.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, Slot> next = it.next();
                i.d(next, "next(...)");
                Map.Entry<String, Slot> entry = next;
                String key = entry.getKey();
                i.d(key, "component1(...)");
                String str = key;
                Slot value = entry.getValue();
                i.d(value, "component2(...)");
                Slot slot = value;
                Bundle bundle = slot.getNotification().extras;
                if (bundle != null) {
                    boolean z2 = true;
                    if (bundle.containsKey("miui.focus.param")) {
                        if (jCurrentTimeMillis - slot.getBornAt() > slot.getMaxKeepMs()) {
                            it.remove();
                            Bundle bundle2 = slot.getNotification().extras;
                            if (bundle2 == null || !bundle2.getBoolean("subwayisland.live")) {
                                z2 = false;
                            }
                            if (i.a(slot.getPkg(), "com.subwayisland") && !z2) {
                                cancelSelfTest(slot);
                            }
                            boolean z3 = I.f2592a;
                            I.a("KEEP-04", "drop|too_long|key=" + str + "|limit=" + slot.getMaxKeepMs());
                        } else if (jCurrentTimeMillis - slot.getSeenAt() >= STALE_MS) {
                            repost(slot, false);
                        }
                    }
                }
                it.remove();
                boolean z4 = I.f2592a;
                I.a("KEEP-04", "drop|no_param|key=" + str);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void attach(Context context) {
        Object objK;
        i.e(context, "ctx");
        if (nm != null) {
            return;
        }
        try {
            Object systemService = context.getSystemService("notification");
            i.c(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            objK = (NotificationManager) systemService;
        } catch (Throwable th) {
            objK = a.k(th);
        }
        if (objK instanceof h) {
            objK = null;
        }
        nm = (NotificationManager) objK;
        final Handler handler2 = new Handler(Looper.getMainLooper());
        handler = handler2;
        handler2.postDelayed(new Runnable() { // from class: com.subwayisland.systemui.IslandKeepAlive.attach.2
            @Override // java.lang.Runnable
            public void run() {
                Object objK2;
                try {
                    IslandKeepAlive.INSTANCE.tick();
                    objK2 = l.f3281a;
                } catch (Throwable th2) {
                    objK2 = a.k(th2);
                }
                Throwable thA = p025j1.i.a(objK2);
                if (thA != null) {
                    boolean z2 = I.f2592a;
                    AbstractC0026n.n("tick|fail|", thA.getMessage(), "KEEP-05");
                }
                handler2.postDelayed(this, IslandKeepAlive.TICK_MS);
            }
        }, TICK_MS);
        boolean z2 = I.f2592a;
        I.a("KEEP-01", "attached|nm=" + (nm != null));
    }

    public final synchronized void track(StatusBarNotification statusBarNotification, Notification notification) {
        try {
            i.e(notification, "n");
            if (statusBarNotification == null) {
                return;
            }
            String key = statusBarNotification.getKey();
            if (key == null) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            HashMap<String, Slot> map = slots;
            Slot slot = map.get(key);
            if (slot == null) {
                Bundle bundle = notification.extras;
                boolean z2 = false;
                boolean z3 = bundle != null && bundle.getBoolean("subwayisland.live");
                if (i.a(statusBarNotification.getPackageName(), "com.subwayisland") && !z3) {
                    z2 = true;
                }
                String packageName = statusBarNotification.getPackageName();
                i.d(packageName, "getPackageName(...)");
                map.put(key, new Slot(packageName, statusBarNotification.getTag(), statusBarNotification.getId(), jCurrentTimeMillis, z2 ? SELF_TEST_KEEP_MS : MAX_KEEP_MS, notification, jCurrentTimeMillis));
                repost((Slot) w.C(map, key), true);
            } else {
                slot.setNotification(notification);
                slot.setSeenAt(jCurrentTimeMillis);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void untrack(String str) {
        if (str != null) {
            slots.remove(str);
        }
    }
}
