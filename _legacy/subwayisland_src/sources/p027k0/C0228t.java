package p027k0;

import T.d;
import T.s;
import v1.c;
import w1.j;

/* JADX INFO: renamed from: k0.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0228t extends j implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3598e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0228t(int i2) {
        super(1);
        this.f3598e = i2;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        Boolean boolC = d.C((s) obj, this.f3598e);
        return Boolean.valueOf(boolC != null ? boolC.booleanValue() : false);
    }
}
