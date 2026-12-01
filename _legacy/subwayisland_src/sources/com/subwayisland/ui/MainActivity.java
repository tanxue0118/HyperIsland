package com.subwayisland.ui;

import A0.n;
import A0.o;
import C.AbstractC0026n;
import C.C0005c0;
import C.C0006d;
import C.C0029o0;
import D1.a;
import D1.f;
import D1.m;
import M.g;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import android.widget.Toast;
import androidx.lifecycle.EnumC0121n;
import androidx.lifecycle.EnumC0122o;
import androidx.lifecycle.r;
import androidx.lifecycle.t;
import androidx.lifecycle.v;
import com.subwayisland.core.MapNotifyListener;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.NoSuchElementException;
import p003b.j;
import p003b.k;
import p003b.l;
import p011e.e;
import p016g1.AbstractC0127a;
import p016g1.AbstractC0135i;
import p016g1.B;
import p016g1.C0128b;
import p016g1.H;
import p016g1.I;
import p019h1.D;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class MainActivity extends l {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final /* synthetic */ int f2398A = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public SharedPreferences f2399w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f2400x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final C0029o0 f2401y = C0006d.E(Boolean.FALSE, C0005c0.f448i);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final o f2402z;

    public MainActivity() {
        Number number;
        int iIntValue;
        LinkedHashMap linkedHashMap;
        final n nVar = new n(18, false);
        final g gVar = new g(this);
        final k kVar = this.f2309l;
        i.e(kVar, "registry");
        final String str = "activity_rq#" + this.f2308k.getAndIncrement();
        i.e(str, "key");
        v vVar = this.f2302d;
        if (vVar.f2266c.compareTo(EnumC0122o.f2258g) >= 0) {
            throw new IllegalStateException(("LifecycleOwner " + this + " is attempting to register while current state is " + vVar.f2266c + ". LifecycleOwners must call register before they are STARTED.").toString());
        }
        LinkedHashMap linkedHashMap2 = kVar.f2295b;
        if (((Integer) linkedHashMap2.get(str)) == null) {
            Iterator it = ((a) D1.i.W(new f(p011e.f.f2506e, new m(1, 1)))).iterator();
            do {
                if (!it.hasNext()) {
                    throw new NoSuchElementException("Sequence contains no element matching the predicate.");
                }
                number = (Number) it.next();
                iIntValue = number.intValue();
                linkedHashMap = kVar.f2294a;
            } while (linkedHashMap.containsKey(Integer.valueOf(iIntValue)));
            int iIntValue2 = number.intValue();
            linkedHashMap.put(Integer.valueOf(iIntValue2), str);
            linkedHashMap2.put(str, Integer.valueOf(iIntValue2));
        }
        LinkedHashMap linkedHashMap3 = kVar.f2296c;
        e eVar = (e) linkedHashMap3.get(str);
        eVar = eVar == null ? new e(vVar) : eVar;
        r rVar = new r() { // from class: e.c
            @Override // androidx.lifecycle.r
            public final void d(t tVar, EnumC0121n enumC0121n) {
                Object objA;
                Integer num;
                Object objA2;
                k kVar2 = kVar;
                i.e(kVar2, "this$0");
                String str2 = str;
                g gVar2 = gVar;
                n nVar2 = nVar;
                EnumC0121n enumC0121n2 = EnumC0121n.ON_START;
                LinkedHashMap linkedHashMap4 = kVar2.f2298e;
                LinkedHashMap linkedHashMap5 = kVar2.f;
                Bundle bundle = kVar2.f2299g;
                if (enumC0121n2 == enumC0121n) {
                    linkedHashMap4.put(str2, new d(gVar2, nVar2));
                    if (linkedHashMap5.containsKey(str2)) {
                        Object obj = linkedHashMap5.get(str2);
                        linkedHashMap5.remove(str2);
                        gVar2.b(obj);
                    }
                    if (Build.VERSION.SDK_INT >= 34) {
                        objA2 = O0.a.a(bundle, str2, b.class);
                    } else {
                        Parcelable parcelable = bundle.getParcelable(str2);
                        objA2 = b.class.isInstance(parcelable) ? parcelable : null;
                    }
                    b bVar = (b) objA2;
                    if (bVar != null) {
                        bundle.remove(str2);
                        gVar2.b(nVar2.j(bVar.f2498e, bVar.f2497d));
                        return;
                    }
                    return;
                }
                if (EnumC0121n.ON_STOP == enumC0121n) {
                    linkedHashMap4.remove(str2);
                    return;
                }
                if (EnumC0121n.ON_DESTROY == enumC0121n) {
                    if (!kVar2.f2297d.contains(str2) && (num = (Integer) kVar2.f2295b.remove(str2)) != null) {
                        kVar2.f2294a.remove(num);
                    }
                    linkedHashMap4.remove(str2);
                    if (linkedHashMap5.containsKey(str2)) {
                        Log.w("ActivityResultRegistry", "Dropping pending result for request " + str2 + ": " + linkedHashMap5.get(str2));
                        linkedHashMap5.remove(str2);
                    }
                    if (bundle.containsKey(str2)) {
                        if (Build.VERSION.SDK_INT >= 34) {
                            objA = O0.a.a(bundle, str2, b.class);
                        } else {
                            Parcelable parcelable2 = bundle.getParcelable(str2);
                            objA = b.class.isInstance(parcelable2) ? parcelable2 : null;
                        }
                        Log.w("ActivityResultRegistry", "Dropping pending result for request " + str2 + ": " + ((b) objA));
                        bundle.remove(str2);
                    }
                    LinkedHashMap linkedHashMap6 = kVar2.f2296c;
                    e eVar2 = (e) linkedHashMap6.get(str2);
                    if (eVar2 != null) {
                        ArrayList arrayList = eVar2.f2505b;
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            eVar2.f2504a.f((r) it2.next());
                        }
                        arrayList.clear();
                        linkedHashMap6.remove(str2);
                    }
                }
            }
        };
        eVar.f2504a.a(rVar);
        eVar.f2505b.add(rVar);
        linkedHashMap3.put(str, eVar);
        this.f2402z = new o(kVar, str, nVar);
    }

    public static final void g(MainActivity mainActivity, boolean z2) throws Exception {
        mainActivity.f2400x = z2;
        if (Build.VERSION.SDK_INT < 33 || mainActivity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
            mainActivity.h(z2);
            return;
        }
        o oVar = mainActivity.f2402z;
        k kVar = (k) oVar.f40a;
        LinkedHashMap linkedHashMap = kVar.f2295b;
        String str = (String) oVar.f41b;
        Object obj = linkedHashMap.get(str);
        n nVar = (n) oVar.f42c;
        if (obj == null) {
            throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + nVar + " and input android.permission.POST_NOTIFICATIONS. You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
        }
        int iIntValue = ((Number) obj).intValue();
        ArrayList arrayList = kVar.f2297d;
        arrayList.add(str);
        try {
            kVar.b(iIntValue, nVar);
        } catch (Exception e2) {
            arrayList.remove(str);
            throw e2;
        }
    }

    public final void h(boolean z2) {
        MainActivity mainActivity;
        Object objK;
        String strConcat;
        Notification notificationA;
        List list = B.f2567a;
        try {
            Object systemService = getSystemService("notification");
            i.c(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            NotificationManager notificationManager = (NotificationManager) systemService;
            if (notificationManager.getNotificationChannel("subway_island_selftest") == null) {
                NotificationChannel notificationChannel = new NotificationChannel("subway_island_selftest", "地铁岛自测", 3);
                notificationChannel.setDescription("调试用：模拟一次地铁 / 公交导航");
                notificationChannel.setShowBadge(false);
                notificationChannel.enableVibration(false);
                notificationChannel.setSound(null, null);
                notificationManager.createNotificationChannel(notificationChannel);
            }
        } catch (Throwable th) {
            p000a.a.k(th);
        }
        int i2 = z2 ? 20002 : 20001;
        try {
            Object systemService2 = getSystemService("notification");
            i.c(systemService2, "null cannot be cast to non-null type android.app.NotificationManager");
            NotificationManager notificationManager2 = (NotificationManager) systemService2;
            notificationManager2.cancel(20001);
            notificationManager2.cancel(20002);
            AbstractC0135i.a("selftest", this);
            try {
                if (z2) {
                    H h2 = H.f2591e;
                    List list2 = B.f2568b;
                    notificationA = B.a(this, h2, "123路", "中山北路", "外滩", 3, 5, 8, null, null, list2, list2.indexOf("中山北路"), null, null);
                } else {
                    H h3 = H.f2590d;
                    List list3 = B.f2567a;
                    notificationA = B.a(this, h3, "1号线", "陕西南路", "莘庄", 6, 8, 12, "2号线", "人民广场", list3, list3.indexOf("陕西南路"), 320, 4);
                }
                int i3 = i2;
                notificationManager2.notify(i3, notificationA);
                boolean z3 = I.f2592a;
                I.d("SELF-01", "post|ok|id=" + i3 + "|mode=" + (z2 ? "bus" : "subway"));
                mainActivity = this;
                try {
                    B.f2569c.postDelayed(new j(mainActivity, i3), 90000L);
                    objK = null;
                } catch (Throwable th2) {
                    th = th2;
                    objK = p000a.a.k(th);
                }
            } catch (Throwable th3) {
                th = th3;
                mainActivity = this;
            }
        } catch (Throwable th4) {
            th = th4;
            mainActivity = this;
        }
        Throwable thA = p025j1.i.a(objK);
        if (thA != null) {
            boolean z4 = I.f2592a;
            I.b("SELF-02", "post|fail|".concat(thA.getClass().getSimpleName()), thA);
            objK = thA.getClass().getSimpleName() + ": " + thA.getMessage();
        }
        String str = (String) objK;
        if (str != null) {
            strConcat = "发送失败：".concat(str);
        } else {
            strConcat = z2 ? "已发出公交模拟导航，注意状态栏与岛" : "已发出地铁模拟导航，注意状态栏与岛";
        }
        mainActivity.i(strConcat);
    }

    public final void i(String str) {
        Toast.makeText(this, str, 0).show();
    }

    @Override // p003b.l, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Object objK;
        int i2 = 1;
        super.onCreate(bundle);
        SharedPreferences sharedPreferences = getSharedPreferences("subway_island", 0);
        this.f2399w = sharedPreferences;
        List list = C0128b.f2601a;
        if (sharedPreferences == null) {
            i.i("prefs");
            throw null;
        }
        try {
            C0128b.a(sharedPreferences);
        } catch (Throwable th) {
            p000a.a.k(th);
        }
        C0128b.f2611l = System.currentTimeMillis();
        if (AbstractC0127a.f2596a == null) {
            AbstractC0127a.f2596a = new File(getFilesDir(), "app.log");
        }
        List list2 = B.f2567a;
        try {
            Object systemService = getSystemService("notification");
            i.c(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            NotificationManager notificationManager = (NotificationManager) systemService;
            StatusBarNotification[] activeNotifications = notificationManager.getActiveNotifications();
            if (activeNotifications != null) {
                for (StatusBarNotification statusBarNotification : activeNotifications) {
                    if (i.a(statusBarNotification.getPackageName(), "com.subwayisland") && (statusBarNotification.getId() == 20001 || statusBarNotification.getId() == 20002)) {
                        notificationManager.cancel(statusBarNotification.getTag(), statusBarNotification.getId());
                        boolean z2 = I.f2592a;
                        I.d("SELF-05", "clear_stale|id=" + statusBarNotification.getId());
                    }
                }
                objK = p025j1.l.f3281a;
                Throwable thA = p025j1.i.a(objK);
                if (thA != null) {
                    boolean z3 = I.f2592a;
                    AbstractC0026n.n("clear_stale|fail|", thA.getMessage(), "SELF-05");
                }
            }
        } catch (Throwable th2) {
            objK = p000a.a.k(th2);
        }
        AbstractC0135i.b(this);
        C0029o0 c0029o0 = this.f2401y;
        int i3 = MapNotifyListener.f2391h;
        c0029o0.setValue(Boolean.valueOf(AbstractC0127a.j(this)));
        I.d("UI-01", "main|open|v=0.10.1");
        p006c.a.a(this, new K.a(91295143, new D(this, this, i2), true));
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        int i2 = MapNotifyListener.f2391h;
        this.f2401y.setValue(Boolean.valueOf(AbstractC0127a.j(this)));
    }
}
