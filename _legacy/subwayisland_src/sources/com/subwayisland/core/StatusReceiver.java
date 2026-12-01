package com.subwayisland.core;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Process;
import java.io.File;
import java.util.List;
import p000a.a;
import p016g1.AbstractC0127a;
import p016g1.C0128b;
import p016g1.I;
import p025j1.h;
import p033n.AbstractC0274s;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class StatusReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Object objK;
        Object objK2;
        String stringExtra;
        boolean zBooleanValue = true;
        i.e(context, "context");
        i.e(intent, "intent");
        if (i.a(intent.getAction(), "com.subwayisland.STATUS")) {
            if (Build.VERSION.SDK_INT >= 34) {
                try {
                    objK = Integer.valueOf(getSentFromUid());
                } catch (Throwable th) {
                    objK = a.k(th);
                }
                if (objK instanceof h) {
                    objK = -1;
                }
                int iIntValue = ((Number) objK).intValue();
                if (iIntValue >= 0 && iIntValue != 1000 && iIntValue != Process.myUid()) {
                    try {
                        String[] packagesForUid = context.getPackageManager().getPackagesForUid(iIntValue);
                        if (packagesForUid == null) {
                            zBooleanValue = false;
                            break;
                        }
                        int length = packagesForUid.length;
                        int i2 = 0;
                        while (true) {
                            if (i2 >= length) {
                                zBooleanValue = false;
                                break;
                            }
                            String str = packagesForUid[i2];
                            List list = C0128b.f2601a;
                            if (C0128b.c(str)) {
                                break;
                            } else {
                                i2++;
                            }
                        }
                        objK2 = Boolean.valueOf(zBooleanValue);
                    } catch (Throwable th2) {
                        objK2 = a.k(th2);
                    }
                    Object obj = Boolean.FALSE;
                    if (objK2 instanceof h) {
                        objK2 = obj;
                    }
                    zBooleanValue = ((Boolean) objK2).booleanValue();
                }
            }
            if (zBooleanValue && (stringExtra = intent.getStringExtra("stage")) != null) {
                String stringExtra2 = intent.getStringExtra("detail");
                if (stringExtra2 == null) {
                    stringExtra2 = "";
                }
                long longExtra = intent.getLongExtra("at", System.currentTimeMillis());
                if (stringExtra.equals("xlog")) {
                    if (E1.i.o0(stringExtra2)) {
                        return;
                    }
                    synchronized (AbstractC0127a.f2598c) {
                        try {
                            File file = new File(context.getFilesDir(), "cross.log");
                            AbstractC0274s.d(file, E1.i.C0(stringExtra2).toString() + "\n");
                            if (file.length() > 524288) {
                                AbstractC0274s.p(file, E1.i.C0(AbstractC0127a.m(AbstractC0274s.m(file))).toString() + "\n");
                            }
                        } catch (Throwable th3) {
                            a.k(th3);
                        }
                    }
                    return;
                }
                if (stringExtra.equals("map_loaded")) {
                    String strY0 = E1.i.y0(E1.i.w0(stringExtra2, "pkg=", ""), '|');
                    List list2 = C0128b.f2601a;
                    if (C0128b.c(strY0)) {
                        try {
                            context.getSharedPreferences("status", 0).edit().putLong("map_at_".concat(strY0), longExtra).putString("map_detail_".concat(strY0), stringExtra2).apply();
                        } catch (Throwable th4) {
                            a.k(th4);
                        }
                    }
                    boolean z2 = I.f2592a;
                    I.d("STA-06", "map|".concat(stringExtra2));
                    return;
                }
                if (stringExtra.equals("map_parse")) {
                    String strY1 = E1.i.y0(E1.i.w0(stringExtra2, "pkg=", ""), '|');
                    List list3 = C0128b.f2601a;
                    if (C0128b.c(strY1)) {
                        try {
                            context.getSharedPreferences("status", 0).edit().putString("map_parse_".concat(strY1), stringExtra2).putLong("map_parse_at_".concat(strY1), longExtra).putLong("map_at_".concat(strY1), longExtra).apply();
                        } catch (Throwable th5) {
                            a.k(th5);
                        }
                    }
                    boolean z3 = I.f2592a;
                    I.d("STA-07", "parse|".concat(stringExtra2));
                    return;
                }
                if (stringExtra.equals("navi_direct")) {
                    String strY2 = E1.i.y0(E1.i.w0(stringExtra2, "pkg=", ""), '|');
                    List list4 = C0128b.f2601a;
                    if (C0128b.c(strY2)) {
                        try {
                            context.getSharedPreferences("status", 0).edit().putString("map_navi_".concat(strY2), stringExtra2).putLong("map_navi_at_".concat(strY2), longExtra).putLong("map_at_".concat(strY2), longExtra).apply();
                        } catch (Throwable th6) {
                            a.k(th6);
                        }
                    }
                    boolean z4 = I.f2592a;
                    I.d("STA-08", "navi|".concat(stringExtra2));
                    return;
                }
                if (stringExtra.equals("screen_harvest")) {
                    String strY3 = E1.i.y0(E1.i.w0(stringExtra2, "pkg=", ""), '|');
                    List list5 = C0128b.f2601a;
                    if (C0128b.c(strY3)) {
                        try {
                            context.getSharedPreferences("status", 0).edit().putString("map_screen_".concat(strY3), stringExtra2).putLong("map_screen_at_".concat(strY3), longExtra).putLong("map_at_".concat(strY3), longExtra).apply();
                        } catch (Throwable th7) {
                            a.k(th7);
                        }
                    }
                    boolean z5 = I.f2592a;
                    I.d("STA-09", "screen|".concat(stringExtra2));
                    return;
                }
                try {
                    context.getSharedPreferences("status", 0).edit().putString("stage", stringExtra).putString("detail", stringExtra2).putLong("at", longExtra).putInt("proto", intent.getIntExtra("proto", 0)).apply();
                } catch (Throwable th8) {
                    a.k(th8);
                }
                boolean z6 = I.f2592a;
                I.d("STA-03", "recv|" + stringExtra + "|" + stringExtra2);
            }
        }
    }
}
