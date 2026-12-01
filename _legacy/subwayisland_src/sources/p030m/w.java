package p030m;

import I1.i;
import P0.b;

/* JADX INFO: loaded from: classes.dex */
public interface w extends InterfaceC0251j {
    @Override // p030m.InterfaceC0251j
    default O a(i iVar) {
        return new b(this);
    }

    float b(long j2, float f, float f2, float f3);

    float c(long j2, float f, float f2, float f3);

    default float d(float f, float f2, float f3) {
        return c(e(f, f2, f3), f, f2, f3);
    }

    long e(float f, float f2, float f3);
}
