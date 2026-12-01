package C;

import java.util.Arrays;
import p027k0.C0234w;
import p033n.AbstractC0278w;

/* JADX INFO: renamed from: C.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0047y extends w1.j implements v1.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f581e;
    public final /* synthetic */ int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f582g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f583h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0047y(int i2, int i3, Object obj, Object obj2) {
        super(2);
        this.f581e = i3;
        this.f582g = obj;
        this.f583h = obj2;
        this.f = i2;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        switch (this.f581e) {
            case 0:
                ((Number) obj2).intValue();
                C0042v0[] c0042v0Arr = (C0042v0[]) this.f582g;
                C0042v0[] c0042v0Arr2 = (C0042v0[]) Arrays.copyOf(c0042v0Arr, c0042v0Arr.length);
                int iO = C0006d.O(this.f | 1);
                C0006d.b(c0042v0Arr2, (K.a) this.f583h, (r) obj, iO);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iO2 = C0006d.O(this.f | 1);
                C0006d.a((C0042v0) this.f582g, (v1.e) this.f583h, (r) obj, iO2);
                break;
            case 2:
                ((Number) obj2).intValue();
                int iO3 = C0006d.O(this.f) | 1;
                ((K.a) this.f583h).a(this.f582g, (r) obj, iO3);
                break;
            case 3:
                ((Number) obj2).intValue();
                int iO4 = C0006d.O(this.f | 1);
                p027k0.X.a((C0234w) this.f582g, (K.a) this.f583h, (r) obj, iO4);
                break;
            case 4:
                ((Number) obj2).intValue();
                int iO5 = C0006d.O(this.f | 1);
                AbstractC0278w.a((O.o) this.f582g, (v1.c) this.f583h, (r) obj, iO5);
                break;
            case 5:
                ((Number) obj2).intValue();
                int iO6 = C0006d.O(this.f | 1);
                ((p036o.j) this.f582g).a((p036o.c) this.f583h, (r) obj, iO6);
                break;
            case 6:
                ((Number) obj2).intValue();
                int iO7 = C0006d.O(this.f | 1);
                p050v.i.b((p054x.W) this.f582g, (K.a) this.f583h, (r) obj, iO7);
                break;
            default:
                ((Number) obj2).intValue();
                int iO8 = C0006d.O(this.f | 1);
                K.a aVar = (K.a) this.f583h;
                p058z.G.a((p045s0.F) this.f582g, aVar, (r) obj, iO8);
                break;
        }
        return p025j1.l.f3281a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0047y(K.a aVar, Object obj, int i2) {
        super(2);
        this.f581e = 2;
        this.f583h = aVar;
        this.f582g = obj;
        this.f = i2;
    }
}
