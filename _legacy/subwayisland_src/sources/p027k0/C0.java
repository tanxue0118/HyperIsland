package p027k0;

import java.util.List;
import p023j.k;
import p023j.s;
import p023j.t;
import p041q0.h;
import p041q0.l;

/* JADX INFO: loaded from: classes.dex */
public final class C0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f3304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f3305b;

    public C0(l lVar, s sVar) {
        this.f3304a = lVar.f4550d;
        int[] iArr = k.f2968a;
        this.f3305b = new t();
        List listH = l.h(lVar, true, 4);
        int size = listH.size();
        for (int i2 = 0; i2 < size; i2++) {
            l lVar2 = (l) listH.get(i2);
            if (sVar.b(lVar2.f4552g)) {
                this.f3305b.a(lVar2.f4552g);
            }
        }
    }
}
