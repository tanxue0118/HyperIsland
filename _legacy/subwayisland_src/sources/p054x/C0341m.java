package p054x;

import java.util.ArrayList;
import p000a.a;
import p004b0.c;
import p018h0.j;
import p028k1.m;
import p033n.AbstractC0278w;
import p045s0.C;
import p045s0.C0321a;
import p045s0.C0325e;
import p045s0.l;
import p045s0.o;
import p047t0.v;
import p052w.g;

/* JADX INFO: renamed from: x.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0341m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f5318b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f5319c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C f5320d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5321e = -1;

    public C0341m(long j2, g gVar, g gVar2) {
        this.f5317a = j2;
        this.f5318b = gVar;
        this.f5319c = gVar2;
    }

    public final long a(C0344p c0344p, boolean z2) {
        C c2;
        C0343o c0343o = c0344p.f5330a;
        long j2 = this.f5317a;
        if (!z2 || c0343o.f5329c == j2) {
            C0343o c0343o2 = c0344p.f5331b;
            if ((!z2 && c0343o2.f5329c != j2) || c() == null || (c2 = (C) this.f5319c.d()) == null) {
                return 9205357640488583168L;
            }
            int iS = c.s(z2 ? c0343o.f5328b : c0343o2.f5328b, 0, b(c2));
            int iE = c2.e(iS);
            l lVar = c2.f4713b;
            if (iE >= lVar.f) {
                return 9205357640488583168L;
            }
            boolean z3 = c0344p.f5332c;
            boolean z4 = c2.a(((!z2 || z3) && (z2 || !z3)) ? Math.max(iS + (-1), 0) : iS) == c2.j(iS);
            lVar.b(iS);
            int length = ((C0325e) lVar.f4766a.f4775b).f4747a.length();
            ArrayList arrayList = lVar.f4772h;
            o oVar = (o) arrayList.get(iS == length ? m.X(arrayList) : AbstractC0278w.f(iS, arrayList));
            C0321a c0321a = oVar.f4779a;
            int iA = oVar.a(iS);
            v vVar = c0321a.f4733d;
            float fH = z4 ? vVar.h(iA, false) : vVar.i(iA, false);
            long j3 = c2.f4714c;
            return a.b(c.r(fH, 0.0f, (int) (j3 >> 32)), c.r(c2.c(iE), 0.0f, (int) (4294967295L & j3)));
        }
        return 9205357640488583168L;
    }

    public final synchronized int b(C c2) {
        try {
            if (this.f5320d != c2) {
                l lVar = c2.f4713b;
                boolean z2 = lVar.f4768c;
                int i2 = 0;
                if (!(z2 || ((float) ((int) (c2.f4714c & 4294967295L))) < lVar.f4770e) || z2) {
                    i2 = lVar.f - 1;
                } else {
                    int iF = c2.f((int) (c2.f4714c & 4294967295L));
                    int i3 = c2.f4713b.f - 1;
                    if (iF > i3) {
                        iF = i3;
                    }
                    while (iF >= 0 && c2.i(iF) >= ((int) (c2.f4714c & 4294967295L))) {
                        iF--;
                    }
                    if (iF >= 0) {
                        i2 = iF;
                    }
                }
                this.f5321e = c2.d(i2, true);
                this.f5320d = c2;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f5321e;
    }

    public final j c() {
        j jVar = (j) this.f5318b.d();
        if (jVar == null || !jVar.F()) {
            return null;
        }
        return jVar;
    }

    public final C0325e d() {
        C c2 = (C) this.f5319c.d();
        return c2 == null ? new C0325e("", null, null, null) : c2.f4712a.f4703a;
    }
}
