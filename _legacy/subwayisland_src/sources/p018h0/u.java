package p018h0;

import E0.g;
import E0.j;
import p004b0.c;
import p024j0.P;

/* JADX INFO: loaded from: classes.dex */
public abstract class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2759a;

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(u uVar, v vVar) {
        uVar.getClass();
        if (vVar instanceof P) {
            ((P) vVar).k(uVar.f2759a);
        }
    }

    public static void d(u uVar, v vVar, int i2, int i3) {
        uVar.getClass();
        long jD = c.d(i2, i3);
        a(uVar, vVar);
        vVar.R(g.b(jD, vVar.f2763h), 0.0f, null);
    }

    public static void e(u uVar, v vVar, long j2) {
        uVar.getClass();
        a(uVar, vVar);
        vVar.R(g.b(j2, vVar.f2763h), 0.0f, null);
    }

    public static void f(u uVar, v vVar, int i2, int i3) {
        long jD = c.d(i2, i3);
        if (uVar.b() == j.f732d || uVar.c() == 0) {
            a(uVar, vVar);
            vVar.R(g.b(jD, vVar.f2763h), 0.0f, null);
        } else {
            long jD2 = c.d((uVar.c() - vVar.f2760d) - ((int) (jD >> 32)), (int) (jD & 4294967295L));
            a(uVar, vVar);
            vVar.R(g.b(jD2, vVar.f2763h), 0.0f, null);
        }
    }

    public static void g(u uVar, v vVar, int i2, int i3) {
        int i4 = x.f2767b;
        w wVar = w.f;
        long jD = c.d(i2, i3);
        if (uVar.b() == j.f732d || uVar.c() == 0) {
            a(uVar, vVar);
            vVar.R(g.b(jD, vVar.f2763h), 0.0f, wVar);
        } else {
            long jD2 = c.d((uVar.c() - vVar.f2760d) - ((int) (jD >> 32)), (int) (jD & 4294967295L));
            a(uVar, vVar);
            vVar.R(g.b(jD2, vVar.f2763h), 0.0f, wVar);
        }
    }

    public static void h(u uVar, v vVar, v1.c cVar) {
        uVar.getClass();
        long jD = c.d(0, 0);
        a(uVar, vVar);
        vVar.R(g.b(jD, vVar.f2763h), 0.0f, cVar);
    }

    public abstract j b();

    public abstract int c();
}
