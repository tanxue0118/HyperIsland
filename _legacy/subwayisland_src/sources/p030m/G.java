package p030m;

import U.c;
import p025j1.l;
import v1.a;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class G extends j implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3758e;
    public final /* synthetic */ C0252k f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ G(C0252k c0252k, int i2) {
        super(0);
        this.f3758e = i2;
        this.f = c0252k;
    }

    @Override // v1.a
    public final Object d() {
        switch (this.f3758e) {
            case 0:
                this.f.f3831i = false;
                return l.f3281a;
            case 1:
                this.f.f3831i = false;
                return l.f3281a;
            default:
                return new c(((c) this.f.f3828e.getValue()).f1681a);
        }
    }
}
