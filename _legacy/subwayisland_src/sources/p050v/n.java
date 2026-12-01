package p050v;

import p025j1.l;
import v1.a;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class n extends j implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f4984e;
    public final /* synthetic */ q f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(q qVar, int i2) {
        super(0);
        this.f4984e = i2;
        this.f = qVar;
    }

    @Override // v1.a
    public final Object d() {
        switch (this.f4984e) {
            case 0:
                this.f.a();
                break;
            default:
                this.f.onCancel();
                break;
        }
        return l.f3281a;
    }
}
