package K;

import C.C0046x0;
import C.C0047y;
import C.r;
import java.util.ArrayList;
import v1.g;
import v1.h;
import w1.i;
import w1.w;

/* JADX INFO: loaded from: classes.dex */
public final class a implements v1.e, v1.f, g, h, p025j1.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1284d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f1285e;
    public Object f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C0046x0 f1286g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f1287h;

    public a(int i2, Object obj, boolean z2) {
        this.f1284d = i2;
        this.f1285e = z2;
        this.f = obj;
    }

    public final Object a(Object obj, r rVar, int i2) {
        rVar.R(this.f1284d);
        b(rVar);
        int iA = rVar.f(this) ? f.a(2, 1) : f.a(1, 1);
        Object obj2 = this.f;
        i.c(obj2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        w.d(3, obj2);
        Object objF = ((v1.f) obj2).f(obj, rVar, Integer.valueOf(iA | i2));
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new C0047y(this, obj, i2);
        }
        return objF;
    }

    public final void b(r rVar) {
        C0046x0 c0046x0W;
        if (!this.f1285e || (c0046x0W = rVar.w()) == null) {
            return;
        }
        c0046x0W.f575a |= 1;
        if (f.c(this.f1286g, c0046x0W)) {
            this.f1286g = c0046x0W;
            return;
        }
        ArrayList arrayList = this.f1287h;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            this.f1287h = arrayList2;
            arrayList2.add(c0046x0W);
            return;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (f.c((C0046x0) arrayList.get(i2), c0046x0W)) {
                arrayList.set(i2, c0046x0W);
                return;
            }
        }
        arrayList.add(c0046x0W);
    }

    @Override // v1.f
    public final /* bridge */ /* synthetic */ Object f(Object obj, Object obj2, Object obj3) {
        return a(obj, (r) obj2, ((Number) obj3).intValue());
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        r rVar = (r) obj;
        int iIntValue = ((Number) obj2).intValue();
        rVar.R(this.f1284d);
        b(rVar);
        int iA = iIntValue | (rVar.f(this) ? f.a(2, 0) : f.a(1, 0));
        Object obj3 = this.f;
        i.c(obj3, "null cannot be cast to non-null type kotlin.Function2<@[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        w.d(2, obj3);
        Object objG = ((v1.e) obj3).g(rVar, Integer.valueOf(iA));
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            w.d(2, this);
            c0046x0S.f578d = this;
        }
        return objG;
    }
}
