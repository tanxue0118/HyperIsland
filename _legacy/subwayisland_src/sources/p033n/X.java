package p033n;

import U.c;
import p025j1.l;
import v1.a;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class X extends j implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3922e;
    public final /* synthetic */ Z f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ X(Z z2, int i2) {
        super(0);
        this.f3922e = i2;
        this.f = z2;
    }

    @Override // v1.a
    public final Object d() {
        switch (this.f3922e) {
            case 0:
                p018h0.j jVar = (p018h0.j) this.f.f3928D.getValue();
                return new c(jVar != null ? jVar.n(0L) : 9205357640488583168L);
            case 1:
                return new c(this.f.f3930F);
            default:
                this.f.x0();
                return l.f3281a;
        }
    }
}
