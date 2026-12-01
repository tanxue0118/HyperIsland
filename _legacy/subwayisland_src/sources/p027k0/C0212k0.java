package p027k0;

import C.C0006d;
import C.r;
import K.a;
import O.d;
import O.o;
import p024j0.d0;
import p025j1.l;
import p036o.c;
import p054x.A;
import p054x.Y;
import v1.e;
import w1.j;

/* JADX INFO: renamed from: k0.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0212k0 extends j implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3530e;
    public final /* synthetic */ a f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f3531g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f3532h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f3533i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0212k0(Object obj, Object obj2, a aVar, int i2, int i3) {
        super(2);
        this.f3530e = i3;
        this.f3532h = obj;
        this.f3533i = obj2;
        this.f = aVar;
        this.f3531g = i2;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        int i2 = this.f3530e;
        r rVar = (r) obj;
        ((Number) obj2).intValue();
        switch (i2) {
            case 0:
                AbstractC0214l0.a((d0) this.f3532h, (C0198d0) this.f3533i, this.f, rVar, C0006d.O(this.f3531g | 1));
                break;
            case 1:
                int iO = C0006d.O(this.f3531g | 1);
                p036o.r.a((c) this.f3532h, (o) this.f3533i, this.f, rVar, iO);
                break;
            default:
                int iO2 = C0006d.O(this.f3531g | 1);
                Y.a((A) this.f3532h, (d) this.f3533i, this.f, rVar, iO2);
                break;
        }
        return l.f3281a;
    }
}
