package p054x;

import p036o.l;
import p036o.o;
import v1.a;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class Z extends j implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f5257e;
    public final /* synthetic */ o f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ W f5258g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Z(o oVar, W w2, int i2) {
        super(0);
        this.f5257e = i2;
        this.f = oVar;
        this.f5258g = w2;
    }

    @Override // v1.a
    public final Object d() {
        switch (this.f5257e) {
            case 0:
                this.f5258g.b();
                this.f.f4146a.setValue(l.f4144a);
                break;
            default:
                this.f5258g.k();
                this.f.f4146a.setValue(l.f4144a);
                break;
        }
        return p025j1.l.f3281a;
    }
}
