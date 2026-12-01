package p027k0;

import C.C0033q0;
import C.G0;
import C.Y;
import F1.AbstractC0077y;
import F1.C0059f;
import F1.InterfaceC0058e;
import K1.d;
import android.view.View;
import androidx.lifecycle.EnumC0121n;
import androidx.lifecycle.r;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import p025j1.l;
import w1.t;

/* JADX INFO: loaded from: classes.dex */
public final class Y0 implements r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f3462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0033q0 f3463e;
    public final /* synthetic */ G0 f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ t f3464g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f3465h;

    public Y0(d dVar, C0033q0 c0033q0, G0 g0, t tVar, View view) {
        this.f3462d = dVar;
        this.f3463e = c0033q0;
        this.f = g0;
        this.f3464g = tVar;
        this.f3465h = view;
    }

    @Override // androidx.lifecycle.r
    public final void d(androidx.lifecycle.t tVar, EnumC0121n enumC0121n) throws IllegalAccessException, InvocationTargetException {
        boolean z2;
        int i2 = U0.f3437a[enumC0121n.ordinal()];
        InterfaceC0058e interfaceC0058eT = null;
        if (i2 == 1) {
            AbstractC0077y.o(this.f3462d, null, 4, new X0(this.f3464g, this.f, tVar, this, this.f3465h, null), 1);
            return;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                if (i2 != 4) {
                    return;
                }
                this.f.s();
                return;
            } else {
                G0 g0 = this.f;
                synchronized (g0.f308b) {
                    g0.f322q = true;
                }
                return;
            }
        }
        C0033q0 c0033q0 = this.f3463e;
        if (c0033q0 != null) {
            Y y2 = (Y) c0033q0.f;
            synchronized (y2.f431a) {
                try {
                    synchronized (y2.f431a) {
                        z2 = y2.f434d;
                    }
                    if (!z2) {
                        ArrayList arrayList = y2.f432b;
                        y2.f432b = y2.f433c;
                        y2.f433c = arrayList;
                        y2.f434d = true;
                        int size = arrayList.size();
                        for (int i3 = 0; i3 < size; i3++) {
                            ((p035n1.d) arrayList.get(i3)).e(l.f3281a);
                        }
                        arrayList.clear();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        G0 g2 = this.f;
        synchronized (g2.f308b) {
            if (g2.f322q) {
                g2.f322q = false;
                interfaceC0058eT = g2.t();
            }
        }
        if (interfaceC0058eT != null) {
            ((C0059f) interfaceC0058eT).e(l.f3281a);
        }
    }
}
