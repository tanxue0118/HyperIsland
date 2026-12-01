package p058z;

import C.Y0;
import C.r;
import F1.C0068o;
import V.AbstractC0106m;
import V.I;
import com.subwayisland.XposedInit;
import p030m.AbstractC0248g;
import p048u.b;
import p048u.d;
import p048u.e;

/* JADX INFO: loaded from: classes.dex */
public abstract class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Y0 f5499a = new Y0(C0368j.f5659n);

    public static final I a(int i2, r rVar) {
        z zVar = (z) rVar.k(f5499a);
        switch (AbstractC0248g.b(i2)) {
            case 0:
                return zVar.f5699e;
            case 1:
                return b(zVar.f5699e);
            case 2:
                return zVar.f5695a;
            case 3:
                return b(zVar.f5695a);
            case 4:
                return e.f4948a;
            case 5:
                return zVar.f5698d;
            case 6:
                d dVar = zVar.f5698d;
                float f = (float) 0.0d;
                return d.a(dVar, new b(f), null, new b(f), 6);
            case 7:
                return b(zVar.f5698d);
            case XposedInit.$stable /* 8 */:
                return zVar.f5697c;
            case 9:
                return AbstractC0106m.f1767a;
            case 10:
                return zVar.f5696b;
            default:
                throw new C0068o();
        }
    }

    public static final d b(d dVar) {
        float f = (float) 0.0d;
        return d.a(dVar, null, new b(f), new b(f), 3);
    }
}
