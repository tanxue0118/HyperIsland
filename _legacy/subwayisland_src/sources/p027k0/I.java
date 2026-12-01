package p027k0;

import android.graphics.Matrix;
import android.view.View;
import p041q0.h;
import p041q0.l;
import p041q0.o;
import p041q0.r;
import v1.e;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class I extends j implements e {
    public static final I f = new I(2, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final I f3327g = new I(2, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final I f3328h = new I(2, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final I f3329i = new I(2, 3);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3330e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ I(int i2, int i3) {
        super(i2);
        this.f3330e = i3;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        switch (this.f3330e) {
            case 0:
                l lVar = (l) obj2;
                h hVar = ((l) obj).f4550d;
                r rVar = o.f4582n;
                Object objValueOf = hVar.f4542d.get(rVar);
                if (objValueOf == null) {
                    objValueOf = Float.valueOf(0.0f);
                }
                float fFloatValue = ((Number) objValueOf).floatValue();
                Object objValueOf2 = lVar.f4550d.f4542d.get(rVar);
                if (objValueOf2 == null) {
                    objValueOf2 = Float.valueOf(0.0f);
                }
                return Integer.valueOf(Float.compare(fFloatValue, ((Number) objValueOf2).floatValue()));
            case 1:
                C.r rVar2 = (C.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar2.y()) {
                    rVar2.L();
                }
                return p025j1.l.f3281a;
            case 2:
                ((C0239y0) obj).f3697a.getMatrix((Matrix) obj2);
                return p025j1.l.f3281a;
            default:
                ((Matrix) obj2).set(((View) obj).getMatrix());
                return p025j1.l.f3281a;
        }
    }
}
