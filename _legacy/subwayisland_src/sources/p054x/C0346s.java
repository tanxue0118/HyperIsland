package p054x;

import p025j1.d;
import p045s0.C;
import p045s0.E;
import v1.a;
import w1.j;

/* JADX INFO: renamed from: x.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0346s extends j implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0342n f5340e;
    public final /* synthetic */ int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f5341g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ K f5342h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f5343i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0346s(C0342n c0342n, int i2, int i3, K k2, d dVar) {
        super(0);
        this.f5340e = c0342n;
        this.f = i2;
        this.f5341g = i3;
        this.f5342h = k2;
        this.f5343i = dVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [j1.d, java.lang.Object] */
    @Override // v1.a
    public final Object d() {
        int iIntValue = ((Number) this.f5343i.getValue()).intValue();
        K k2 = this.f5342h;
        boolean zA = k2.a();
        boolean z2 = k2.e() == 1;
        C0342n c0342n = this.f5340e;
        C c2 = c0342n.f;
        int i2 = this.f;
        long jK = c2.k(i2);
        int i3 = E.f4722c;
        int iH = (int) (jK >> 32);
        C c3 = c0342n.f;
        int iE = c3.e(iH);
        int i4 = c3.f4713b.f;
        if (iE != iIntValue) {
            iH = iIntValue >= i4 ? c3.h(i4 - 1) : c3.h(iIntValue);
        }
        int iD = (int) (jK & 4294967295L);
        if (c3.e(iD) != iIntValue) {
            iD = iIntValue >= i4 ? c3.d(i4 - 1, false) : c3.d(iIntValue, false);
        }
        int i5 = this.f5341g;
        if (iH == i5) {
            return c0342n.a(iD);
        }
        if (iD == i5) {
            return c0342n.a(iH);
        }
        if (!(zA ^ z2) ? i2 >= iH : i2 > iD) {
            iH = iD;
        }
        return c0342n.a(iH);
    }
}
