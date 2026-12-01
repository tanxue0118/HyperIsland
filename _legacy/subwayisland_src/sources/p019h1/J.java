package p019h1;

import C.C0006d;
import C.r;
import java.util.Map;
import p025j1.c;
import p025j1.l;
import v1.a;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class J implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2807d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2808e;
    public final /* synthetic */ Object f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c f2809g;

    public /* synthetic */ J(Object obj, c cVar, int i2, int i3) {
        this.f2807d = i3;
        this.f = obj;
        this.f2809g = cVar;
        this.f2808e = i2;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        int i2 = this.f2807d;
        r rVar = (r) obj;
        ((Integer) obj2).intValue();
        switch (i2) {
            case 0:
                T.f((a) this.f, (a) this.f2809g, rVar, C0006d.O(this.f2808e | 1));
                break;
            default:
                T.k((Map) this.f, (e) this.f2809g, rVar, C0006d.O(this.f2808e | 1));
                break;
        }
        return l.f3281a;
    }
}
