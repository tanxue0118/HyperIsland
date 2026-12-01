package com.subwayisland.core;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import p000a.a;
import p016g1.AbstractC0135i;
import p016g1.D;
import p016g1.I;
import p016g1.n;
import p016g1.p;
import p016g1.u;
import p016g1.x;
import p025j1.l;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class LiveIslandReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        p pVarA;
        Object objK;
        i.e(context, "context");
        i.e(intent, "intent");
        if (i.a(intent.getAction(), "com.subwayisland.action.NAV_STATE") && (pVarA = n.a(intent)) != null) {
            Context applicationContext = context.getApplicationContext();
            try {
                D d2 = D.f2571a;
                D.a(applicationContext);
                x xVar = x.f2711a;
                i.b(applicationContext);
                x.a(applicationContext);
                p pVarD = xVar.d(pVarA);
                Integer numA = u.f2705a.a(pVarD);
                if (numA != null && !numA.equals(pVarD.f2679i)) {
                    pVarD = p.a(pVarD, null, null, null, null, null, null, null, numA, null, null, null, null, null, null, null, null, false, 0L, null, null, null, 4194047);
                }
                AbstractC0135i.c(applicationContext, pVarD);
                objK = l.f3281a;
            } catch (Throwable th) {
                objK = a.k(th);
            }
            Throwable thA = p025j1.i.a(objK);
            if (thA != null) {
                boolean z2 = I.f2592a;
                I.b("LIVE-06", "recv|fail|".concat(thA.getClass().getSimpleName()), thA);
            }
        }
    }
}
