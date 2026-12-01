package p027k0;

import p005b1.e;
import p025j1.l;
import v1.a;
import w1.i;
import w1.j;

/* JADX INFO: renamed from: k0.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0218n0 extends j implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f3564e;
    public final /* synthetic */ e f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f3565g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0218n0(boolean z2, e eVar, String str) {
        super(0);
        this.f3564e = z2;
        this.f = eVar;
        this.f3565g = str;
    }

    @Override // v1.a
    public final Object d() {
        if (this.f3564e) {
            e eVar = this.f;
            eVar.getClass();
            String str = this.f3565g;
            i.e(str, "key");
            eVar.f2355a.b(str);
        }
        return l.f3281a;
    }
}
