package p054x;

import p000a.a;
import p025j1.l;
import p041q0.h;
import p050v.e;
import v1.c;
import w1.j;

/* JADX INFO: renamed from: x.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0333e extends j implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ A f5287e;
    public final /* synthetic */ boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f5288g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0333e(A a2, boolean z2, boolean z3) {
        super(1);
        this.f5287e = a2;
        this.f = z2;
        this.f5288g = z3;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        h hVar = (h) obj;
        long j2 = ((U.c) this.f5287e.f5167a.d()).f1681a;
        hVar.c(J.f5199c, new I(this.f ? e.f4967d : e.f4968e, j2, this.f5288g ? 1 : 3, a.A(j2)));
        return l.f3281a;
    }
}
