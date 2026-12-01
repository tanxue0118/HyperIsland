package com.subwayisland.core;

import C.AbstractC0026n;
import E1.i;
import E1.p;
import android.app.Notification;
import android.content.Context;
import android.os.Bundle;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import com.subwayisland.map.RemoteViewsText;
import java.util.List;
import p000a.a;
import p016g1.AbstractC0135i;
import p016g1.C0128b;
import p016g1.D;
import p016g1.I;
import p016g1.o;
import p016g1.u;
import p016g1.x;
import p025j1.h;
import p025j1.l;

/* JADX INFO: loaded from: classes.dex */
public final class MapNotifyListener extends NotificationListenerService {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f2391h = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2392d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f2393e = "";
    public String f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f2394g;

    public static void b(String str, Notification notification) {
        Object objK;
        Object objK2;
        CharSequence charSequence;
        CharSequence charSequence2;
        try {
            Bundle bundle = notification.extras;
            objK = (bundle == null || (charSequence2 = bundle.getCharSequence("android.title")) == null) ? null : charSequence2.toString();
        } catch (Throwable th) {
            objK = a.k(th);
        }
        if (objK instanceof h) {
            objK = null;
        }
        String str2 = (String) objK;
        if (str2 == null) {
            str2 = "";
        }
        try {
            Bundle bundle2 = notification.extras;
            objK2 = (bundle2 == null || (charSequence = bundle2.getCharSequence("android.text")) == null) ? null : charSequence.toString();
        } catch (Throwable th2) {
            objK2 = a.k(th2);
        }
        String str3 = (String) (objK2 instanceof h ? null : objK2);
        String str4 = str3 != null ? str3 : "";
        if (i.o0(str2) && i.o0(str4)) {
            return;
        }
        D d2 = D.f2571a;
        String strZ0 = i.z0(str2, 30);
        String strZ1 = i.z0(p.b0(str4, '\n'), 60);
        StringBuilder sbI = AbstractC0026n.i("pkg=", str, "|not_navi|by=listener|title=", strZ0, "|card=");
        sbI.append(strZ1);
        D.f("map_parse", sbI.toString());
    }

    public final Context a(String str) {
        Object objK;
        try {
            objK = createPackageContext(str, 6);
        } catch (Throwable th) {
            objK = a.k(th);
        }
        Throwable thA = p025j1.i.a(objK);
        if (thA != null) {
            boolean z2 = I.f2592a;
            I.a("LSN-06", "ctx|fail|pkg=" + str + "|" + thA.getClass().getSimpleName());
            objK = null;
        }
        return (Context) objK;
    }

    public final void c(String str, p016g1.p pVar) {
        StringBuilder sb = new StringBuilder();
        String str2 = pVar.f2673b;
        sb.append(str2);
        sb.append("|");
        String str3 = pVar.f2674c;
        sb.append(str3);
        sb.append("|");
        Integer num = pVar.f2676e;
        sb.append(num);
        sb.append("|");
        Integer num2 = pVar.f2692v;
        sb.append(num2);
        String string = sb.toString();
        if (w1.i.a(string, this.f)) {
            return;
        }
        this.f = string;
        if (System.currentTimeMillis() - this.f2394g < 800) {
            return;
        }
        this.f2394g = System.currentTimeMillis();
        boolean z2 = I.f2592a;
        List list = pVar.f2691u;
        int size = list.size();
        StringBuilder sbI = AbstractC0026n.i("state|pkg=", str, "|line=", str2, "|next=");
        sbI.append(str3);
        sbI.append("|remain=");
        sbI.append(num);
        sbI.append("|stations=");
        sbI.append(size);
        sbI.append("|idx=");
        sbI.append(num2);
        sbI.append("|src=");
        sbI.append(pVar.f2690t);
        I.d("LSN-05", sbI.toString());
        D d2 = D.f2571a;
        int size2 = list.size();
        StringBuilder sbI2 = AbstractC0026n.i("pkg=", str, "|by=listener|line=", str2, "|next=");
        sbI2.append(str3);
        sbI2.append("|remain=");
        sbI2.append(num);
        sbI2.append("|total=");
        sbI2.append(pVar.f2678h);
        sbI2.append("|stations=");
        sbI2.append(size2);
        sbI2.append("|idx=");
        sbI2.append(num2);
        D.f("map_parse", sbI2.toString());
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onListenerConnected() {
        boolean z2 = I.f2592a;
        I.d("LSN-01", "connected|pkg=" + getPackageName());
        D d2 = D.f2571a;
        D.a(this);
        AbstractC0135i.b(this);
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onListenerDisconnected() {
        I.d("LSN-02", "disconnected");
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onNotificationPosted(StatusBarNotification statusBarNotification) {
        String packageName;
        Object objK;
        p016g1.p pVarD;
        if (statusBarNotification == null || (packageName = statusBarNotification.getPackageName()) == null) {
            return;
        }
        List list = C0128b.f2601a;
        if (C0128b.c(packageName)) {
            C0128b.d(false);
            if (C0128b.f2602b && C0128b.f2608i) {
                D d2 = D.f2571a;
                D.a(this);
                Notification notification = statusBarNotification.getNotification();
                if (notification == null) {
                    return;
                }
                try {
                    o oVar = o.f2647a;
                    p016g1.p pVarE = o.e(packageName, notification, 8, "listener");
                    if (pVarE == null || pVarE.f2674c == null) {
                        String strExtract = RemoteViewsText.INSTANCE.extract(a(packageName), notification);
                        if (!i.o0(strExtract) && (pVarD = oVar.d(packageName, notification, "listener", strExtract)) != null) {
                            pVarE = pVarE == null ? pVarD : pVarD.c(pVarE);
                        }
                    }
                    if (pVarE != null) {
                        p016g1.p pVarD2 = x.f2711a.d(pVarE);
                        if (pVarD2.g()) {
                            this.f2392d = statusBarNotification.getId();
                            this.f2393e = packageName;
                            Integer numA = u.f2705a.a(pVarD2);
                            if (numA != null && !numA.equals(pVarD2.f2679i)) {
                                pVarD2 = p016g1.p.a(pVarD2, null, null, null, null, null, null, null, numA, null, null, null, null, null, null, null, null, false, 0L, null, null, null, 4194047);
                            }
                            AbstractC0135i.c(this, pVarD2);
                            c(packageName, pVarD2);
                        } else {
                            if (pVarD2.f2688r) {
                                AbstractC0135i.a("listener_terminal", this);
                            }
                            b(packageName, notification);
                        }
                    }
                    objK = l.f3281a;
                } catch (Throwable th) {
                    objK = a.k(th);
                }
                Throwable thA = p025j1.i.a(objK);
                if (thA != null) {
                    boolean z2 = I.f2592a;
                    I.b("LSN-03", "post|fail|pkg=".concat(packageName), thA);
                }
            }
        }
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onNotificationRemoved(StatusBarNotification statusBarNotification) {
        if (statusBarNotification != null && w1.i.a(statusBarNotification.getPackageName(), this.f2393e) && statusBarNotification.getId() == this.f2392d) {
            boolean z2 = I.f2592a;
            I.d("LSN-04", "removed|pkg=" + statusBarNotification.getPackageName() + "|id=" + statusBarNotification.getId());
            u uVar = u.f2705a;
            String packageName = statusBarNotification.getPackageName();
            w1.i.d(packageName, "getPackageName(...)");
            synchronized (uVar) {
                u.f2706b.remove(packageName);
            }
            AbstractC0135i.a("notif_removed", this);
        }
    }
}
