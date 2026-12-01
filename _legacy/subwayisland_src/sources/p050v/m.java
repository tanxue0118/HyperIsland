package p050v;

import p010d0.q;
import p010d0.s;
import p025j1.l;
import v1.c;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class m extends j implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f4983e;
    public final /* synthetic */ q f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(q qVar, int i2) {
        super(1);
        this.f4983e = i2;
        this.f = qVar;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        switch (this.f4983e) {
            case 0:
                this.f.c(((U.c) obj).f1681a);
                break;
            default:
                s sVar = (s) obj;
                this.f.d(q.h(sVar, false));
                sVar.a();
                break;
        }
        return l.f3281a;
    }
}
