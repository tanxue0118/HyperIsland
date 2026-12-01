package p024j0;

import p004b0.c;
import p018h0.d;
import p018h0.i;
import p018h0.m;
import p018h0.o;
import p018h0.p;

/* JADX INFO: renamed from: j0.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0183s extends InterfaceC0173h {
    default int E(K k2, m mVar, int i2) {
        int i3 = 1;
        return g(new i(k2, k2.getLayoutDirection()), new d(mVar, i3, i3, 1), c.b(0, i2, 7)).h();
    }

    default int N(K k2, m mVar, int i2) {
        return g(new i(k2, k2.getLayoutDirection()), new d(mVar, 1, 2, 1), c.b(i2, 0, 13)).k();
    }

    default int Y(K k2, m mVar, int i2) {
        int i3 = 2;
        return g(new i(k2, k2.getLayoutDirection()), new d(mVar, i3, i3, 1), c.b(i2, 0, 13)).k();
    }

    o g(p pVar, m mVar, long j2);

    default int o(K k2, m mVar, int i2) {
        return g(new i(k2, k2.getLayoutDirection()), new d(mVar, 2, 1, 1), c.b(0, i2, 7)).h();
    }
}
