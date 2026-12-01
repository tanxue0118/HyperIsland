package p042r;

import E0.g;
import E0.i;
import p018h0.p;
import p018h0.u;
import p018h0.v;
import p025j1.l;
import p028k1.w;
import v1.c;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class H extends j implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ I f4614e;
    public final /* synthetic */ int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ v f4615g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f4616h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p f4617i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(I i2, int i3, v vVar, int i4, p pVar) {
        super(1);
        this.f4614e = i2;
        this.f = i3;
        this.f4615g = vVar;
        this.f4616h = i4;
        this.f4617i = pVar;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [v1.e, w1.j] */
    @Override // v1.c
    public final Object j(Object obj) {
        ?? r2 = this.f4614e.f4620s;
        v vVar = this.f4615g;
        u.e((u) obj, vVar, ((g) r2.g(new i(w.b(this.f - vVar.f2760d, this.f4616h - vVar.f2761e)), this.f4617i.getLayoutDirection())).f725a);
        return l.f3281a;
    }
}
