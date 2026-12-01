package p027k0;

import T.b;
import T.d;
import T.s;
import v1.c;
import w1.j;

/* JADX INFO: renamed from: k0.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0223q extends j implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3570e;
    public final /* synthetic */ b f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0223q(b bVar, int i2) {
        super(1);
        this.f3570e = i2;
        this.f = bVar;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        switch (this.f3570e) {
            case 0:
                Boolean boolC = d.C((s) obj, this.f.f1634a);
                return Boolean.valueOf(boolC != null ? boolC.booleanValue() : true);
            default:
                Boolean boolC2 = d.C((s) obj, this.f.f1634a);
                return Boolean.valueOf(boolC2 != null ? boolC2.booleanValue() : true);
        }
    }
}
