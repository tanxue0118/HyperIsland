package p045s0;

import V.C0101h;
import android.graphics.Matrix;
import android.graphics.Path;
import p000a.a;
import p018h0.u;
import p018h0.v;
import p025j1.l;
import p028k1.w;
import v1.c;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class k extends j implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f4763e = 1;
    public final /* synthetic */ int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f4764g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f4765h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(int i2, v vVar, int i3) {
        super(1);
        this.f = i2;
        this.f4765h = vVar;
        this.f4764g = i3;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        switch (this.f4763e) {
            case 0:
                o oVar = (o) obj;
                C0321a c0321a = oVar.f4779a;
                int iA = oVar.a(this.f);
                int iA2 = oVar.a(this.f4764g);
                CharSequence charSequence = c0321a.f4734e;
                if (iA < 0 || iA > iA2 || iA2 > charSequence.length()) {
                    throw new IllegalArgumentException(("start(" + iA + ") or end(" + iA2 + ") is out of range [0.." + charSequence.length() + "], or start > end!").toString());
                }
                Path path = new Path();
                p047t0.v vVar = c0321a.f4733d;
                vVar.f.getSelectionPath(iA, iA2, path);
                int i2 = vVar.f4929h;
                if (i2 != 0 && !path.isEmpty()) {
                    path.offset(0.0f, i2);
                }
                long jB = a.b(0.0f, oVar.f);
                Matrix matrix = new Matrix();
                matrix.setTranslate(U.c.d(jB), U.c.e(jB));
                path.transform(matrix);
                ((C0101h) this.f4765h).f1759a.addPath(path, U.c.d(0L), U.c.e(0L));
                return l.f3281a;
            default:
                v vVar2 = (v) this.f4765h;
                u.d((u) obj, vVar2, w.N((this.f - vVar2.f2760d) / 2.0f), w.N((this.f4764g - vVar2.f2761e) / 2.0f));
                return l.f3281a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(C0101h c0101h, int i2, int i3) {
        super(1);
        this.f4765h = c0101h;
        this.f = i2;
        this.f4764g = i3;
    }
}
