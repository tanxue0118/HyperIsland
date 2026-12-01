package p036o;

import C.C0006d;
import C.C0012g;
import C.r;
import O.o;
import p025j1.l;
import p033n.AbstractC0278w;
import v1.e;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class a extends j implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f4099e;
    public final /* synthetic */ o f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ v1.a f4100g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ o f4101h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C0012g f4102i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f4103j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(o oVar, v1.a aVar, o oVar2, C0012g c0012g, int i2, int i3) {
        super(2);
        this.f4099e = i3;
        this.f = oVar;
        this.f4100g = aVar;
        this.f4101h = oVar2;
        this.f4102i = c0012g;
        this.f4103j = i2;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        switch (this.f4099e) {
            case 0:
                ((Number) obj2).intValue();
                int iO = C0006d.O(this.f4103j | 1);
                C0012g c0012g = this.f4102i;
                AbstractC0278w.b(this.f, this.f4100g, this.f4101h, c0012g, (r) obj, iO);
                break;
            default:
                ((Number) obj2).intValue();
                int iO2 = C0006d.O(this.f4103j | 1);
                C0012g c0012g2 = this.f4102i;
                AbstractC0278w.b(this.f, this.f4100g, this.f4101h, c0012g2, (r) obj, iO2);
                break;
        }
        return l.f3281a;
    }
}
