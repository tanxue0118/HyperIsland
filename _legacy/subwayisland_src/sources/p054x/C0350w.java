package p054x;

import U.c;
import p025j1.l;
import v1.a;
import w1.j;

/* JADX INFO: renamed from: x.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0350w extends j implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f5351e;
    public final /* synthetic */ W f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0350w(W w2, int i2) {
        super(0);
        this.f5351e = i2;
        this.f = w2;
    }

    @Override // v1.a
    public final Object d() {
        switch (this.f5351e) {
            case 0:
                c cVar = (c) this.f.f5246n.getValue();
                return new c(cVar != null ? cVar.f1681a : 9205357640488583168L);
            case 1:
                c cVar2 = (c) this.f.f5247o.getValue();
                return new c(cVar2 != null ? cVar2.f1681a : 9205357640488583168L);
            case 2:
                W w2 = this.f;
                w2.f5251s = true;
                w2.p();
                w2.f5248p.setValue(null);
                w2.f5249q.setValue(null);
                return l.f3281a;
            default:
                this.f.i();
                return l.f3281a;
        }
    }
}
