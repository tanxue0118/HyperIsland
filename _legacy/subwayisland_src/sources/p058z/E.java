package p058z;

import C.C0006d;
import C.r;
import O.o;
import V.I;
import androidx.compose.material3.a;
import p025j1.l;
import p040q.i;
import v1.c;
import v1.e;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class E extends j implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f5524e = 1;
    public final /* synthetic */ o f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f5525g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f5526h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ D f5527i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ e f5528j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ i f5529k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f5530l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f5531m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(o oVar, boolean z2, boolean z3, D d2, e eVar, i iVar, I i2, int i3) {
        super(2);
        this.f = oVar;
        this.f5525g = z2;
        this.f5526h = z3;
        this.f5527i = d2;
        this.f5528j = eVar;
        this.f5529k = iVar;
        this.f5531m = i2;
        this.f5530l = i3;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        switch (this.f5524e) {
            case 0:
                ((Number) obj2).intValue();
                int iO = C0006d.O(this.f5530l | 1);
                e eVar = this.f5528j;
                boolean z2 = this.f5526h;
                a.a(this.f5525g, (c) this.f5531m, this.f, eVar, z2, this.f5527i, this.f5529k, (r) obj, iO);
                break;
            default:
                ((Number) obj2).intValue();
                int iO2 = C0006d.O(this.f5530l | 1);
                D d2 = this.f5527i;
                e eVar2 = this.f5528j;
                a.b(this.f, this.f5525g, this.f5526h, d2, eVar2, this.f5529k, (I) this.f5531m, (r) obj, iO2);
                break;
        }
        return l.f3281a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(boolean z2, c cVar, o oVar, e eVar, boolean z3, D d2, i iVar, int i2) {
        super(2);
        this.f5525g = z2;
        this.f5531m = cVar;
        this.f = oVar;
        this.f5528j = eVar;
        this.f5526h = z3;
        this.f5527i = d2;
        this.f5529k = iVar;
        this.f5530l = i2;
    }
}
