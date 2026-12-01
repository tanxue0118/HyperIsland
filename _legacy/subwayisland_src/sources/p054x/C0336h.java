package p054x;

import U.f;
import V.AbstractC0096c;
import V.AbstractC0106m;
import V.C0095b;
import V.C0098e;
import V.C0103j;
import V.C0104k;
import V.o;
import V.q;
import X.b;
import X.d;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import v1.a;
import v1.c;
import w1.j;

/* JADX INFO: renamed from: x.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0336h extends j implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f5302e;
    public final /* synthetic */ a f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f5303g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0336h(long j2, a aVar, boolean z2) {
        super(1);
        this.f5302e = j2;
        this.f = aVar;
        this.f5303g = z2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0038  */
    @Override // v1.c
    public final Object j(Object obj) {
        b bVar;
        S.c cVar = (S.c) obj;
        float fD = f.d(cVar.f1611d.a()) / 2.0f;
        int iCeil = ((int) Math.ceil(fD)) * 2;
        C0098e c0098eE = Y.f5254b;
        C0095b c0095b = Y.f5255c;
        b bVar2 = Y.f5256d;
        if (c0098eE == null || c0095b == null) {
            c0098eE = AbstractC0106m.e(iCeil, iCeil, 1);
            Y.f5254b = c0098eE;
            Canvas canvas = AbstractC0096c.f1751a;
            c0095b = new C0095b();
            c0095b.f1748a = new Canvas(c0098eE.f1752a);
            Y.f5255c = c0095b;
        } else {
            Bitmap bitmap = c0098eE.f1752a;
            if (iCeil > bitmap.getWidth() || iCeil > bitmap.getHeight()) {
                c0098eE = AbstractC0106m.e(iCeil, iCeil, 1);
                Y.f5254b = c0098eE;
                Canvas canvas2 = AbstractC0096c.f1751a;
                c0095b = new C0095b();
                c0095b.f1748a = new Canvas(c0098eE.f1752a);
                Y.f5255c = c0095b;
            }
        }
        C0095b c0095b2 = c0095b;
        if (bVar2 == null) {
            bVar = new b();
            Y.f5256d = bVar;
        } else {
            bVar = bVar2;
        }
        E0.j layoutDirection = cVar.f1611d.getLayoutDirection();
        Bitmap bitmap2 = c0098eE.f1752a;
        long jC = p000a.a.c(bitmap2.getWidth(), bitmap2.getHeight());
        X.a aVar = bVar.f1930d;
        E0.b bVar3 = aVar.f1926a;
        E0.j jVar = aVar.f1927b;
        o oVar = aVar.f1928c;
        long j2 = aVar.f1929d;
        aVar.f1926a = cVar;
        aVar.f1927b = layoutDirection;
        aVar.f1928c = c0095b2;
        aVar.f1929d = jC;
        c0095b2.i();
        b bVar4 = bVar;
        C0098e c0098e = c0098eE;
        bVar4.r(q.f1770b, 0L, (58 & 4) != 0 ? d.g0(bVar4.a(), 0L) : bVar.a(), 1.0f, X.f.f1934b, null, (58 & 64) != 0 ? 3 : 0);
        bVar4.r(AbstractC0106m.c(4278190080L), 0L, (58 & 4) != 0 ? d.g0(bVar4.a(), 0L) : p000a.a.c(fD, fD), 1.0f, X.f.f1934b, null, (58 & 64) != 0 ? 3 : 0);
        bVar.S(AbstractC0106m.c(4278190080L), fD, (124 & 4) != 0 ? bVar.O() : p000a.a.b(fD, fD), 1.0f, X.f.f1934b, null, 3);
        c0095b2.a();
        aVar.f1926a = bVar3;
        aVar.f1927b = jVar;
        aVar.f1928c = oVar;
        aVar.f1929d = j2;
        C0104k c0104k = C0104k.f1765a;
        long j3 = this.f5302e;
        return cVar.b(new C0335g(this.f, this.f5303g, c0098e, new C0103j(j3, 5, c0104k.a(j3, 5))));
    }
}
