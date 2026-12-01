package p054x;

import C.C0006d;
import C.r;
import D0.f;
import O.o;
import p025j1.l;
import v1.e;
import w1.j;

/* JADX INFO: renamed from: x.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0332d extends j implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ A f5270e;
    public final /* synthetic */ boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f f5271g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f5272h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f5273i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ o f5274j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f5275k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0332d(A a2, boolean z2, f fVar, boolean z3, long j2, o oVar, int i2) {
        super(2);
        this.f5270e = a2;
        this.f = z2;
        this.f5271g = fVar;
        this.f5272h = z3;
        this.f5273i = j2;
        this.f5274j = oVar;
        this.f5275k = i2;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iO = C0006d.O(this.f5275k | 1);
        A a2 = this.f5270e;
        f fVar = this.f5271g;
        boolean z2 = this.f5272h;
        Y.d(a2, this.f, fVar, z2, this.f5273i, this.f5274j, (r) obj, iO);
        return l.f3281a;
    }
}
