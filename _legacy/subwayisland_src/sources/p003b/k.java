package p003b;

import A0.n;
import K0.c;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import p002a1.a;
import p011e.b;
import p011e.d;
import p011e.g;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f2294a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f2295b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f2296c = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f2297d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient LinkedHashMap f2298e = new LinkedHashMap();
    public final LinkedHashMap f = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bundle f2299g = new Bundle();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ l f2300h;

    public k(l lVar) {
        this.f2300h = lVar;
    }

    public final boolean a(int i2, int i3, Intent intent) {
        String str = (String) this.f2294a.get(Integer.valueOf(i2));
        if (str == null) {
            return false;
        }
        d dVar = (d) this.f2298e.get(str);
        if ((dVar != null ? dVar.f2502a : null) != null) {
            ArrayList arrayList = this.f2297d;
            if (arrayList.contains(str)) {
                dVar.f2502a.b(dVar.f2503b.j(intent, i3));
                arrayList.remove(str);
                return true;
            }
        }
        this.f.remove(str);
        this.f2299g.putParcelable(str, new b(intent, i3));
        return true;
    }

    public final void b(int i2, n nVar) {
        l lVar = this.f2300h;
        i.e(lVar, "context");
        Bundle bundleExtra = null;
        n nVar2 = ((Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", "android.permission.POST_NOTIFICATIONS")) ? lVar.checkPermission("android.permission.POST_NOTIFICATIONS", Process.myPid(), Process.myUid()) : K0.b.a(new c(lVar).f1299a) ? 0 : -1) == 0 ? new n(17, false) : null;
        if (nVar2 != null) {
            new Handler(Looper.getMainLooper()).post(new j(this, i2, nVar2));
            return;
        }
        Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", new String[]{"android.permission.POST_NOTIFICATIONS"});
        i.d(intentPutExtra, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
        if (intentPutExtra.getExtras() != null) {
            Bundle extras = intentPutExtra.getExtras();
            i.b(extras);
            if (extras.getClassLoader() == null) {
                intentPutExtra.setExtrasClassLoader(lVar.getClassLoader());
            }
        }
        if (intentPutExtra.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            bundleExtra = intentPutExtra.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            intentPutExtra.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        }
        Bundle bundle = bundleExtra;
        if (!"androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intentPutExtra.getAction())) {
            if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(intentPutExtra.getAction())) {
                lVar.startActivityForResult(intentPutExtra, i2, bundle);
                return;
            }
            g gVar = (g) intentPutExtra.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                i.b(gVar);
                lVar.startIntentSenderForResult(gVar.f2507d, i2, gVar.f2508e, gVar.f, gVar.f2509g, 0, bundle);
                return;
            } catch (IntentSender.SendIntentException e2) {
                new Handler(Looper.getMainLooper()).post(new a(this, i2, e2, 1));
                return;
            }
        }
        String[] stringArrayExtra = intentPutExtra.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        if (stringArrayExtra == null) {
            stringArrayExtra = new String[0];
        }
        HashSet hashSet = new HashSet();
        for (int i3 = 0; i3 < stringArrayExtra.length; i3++) {
            if (TextUtils.isEmpty(stringArrayExtra[i3])) {
                throw new IllegalArgumentException("Permission request for permissions " + Arrays.toString(stringArrayExtra) + " must not contain null or empty values");
            }
            if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(stringArrayExtra[i3], "android.permission.POST_NOTIFICATIONS")) {
                hashSet.add(Integer.valueOf(i3));
            }
        }
        int size = hashSet.size();
        String[] strArr = size > 0 ? new String[stringArrayExtra.length - size] : stringArrayExtra;
        if (size > 0) {
            if (size == stringArrayExtra.length) {
                return;
            }
            int i4 = 0;
            for (int i5 = 0; i5 < stringArrayExtra.length; i5++) {
                if (!hashSet.contains(Integer.valueOf(i5))) {
                    strArr[i4] = stringArrayExtra[i5];
                    i4++;
                }
            }
        }
        K0.a.b(lVar, stringArrayExtra, i2);
    }
}
