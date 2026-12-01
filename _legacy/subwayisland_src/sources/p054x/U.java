package p054x;

import p025j1.l;
import p055x0.e;
import p055x0.s;
import v1.a;
import v1.c;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class U extends j implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f5229e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ U(int i2, Object obj) {
        super(1);
        this.f5229e = i2;
        this.f = obj;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        switch (this.f5229e) {
            case 0:
                long j2 = ((U.c) obj).f1681a;
                ((C0350w) this.f).d();
                return l.f3281a;
            case 1:
                return new U.c(((U.c) ((a) this.f).d()).f1681a);
            default:
                s sVar = (s) obj;
                return ((e) this.f).a(new s(null, sVar.f5382b, sVar.f5383c, sVar.f5384d, sVar.f5385e)).f5386d;
        }
    }
}
