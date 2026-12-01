package p042r;

import O.g;
import p018h0.m;
import p018h0.p;
import p018h0.u;
import p018h0.v;
import p025j1.l;
import v1.c;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class n extends j implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f4642e;
    public final /* synthetic */ m f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p f4643g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f4644h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f4645i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p f4646j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(v vVar, m mVar, p pVar, int i2, int i3, p pVar2) {
        super(1);
        this.f4642e = vVar;
        this.f = mVar;
        this.f4643g = pVar;
        this.f4644h = i2;
        this.f4645i = i3;
        this.f4646j = pVar2;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        E0.j layoutDirection = this.f4643g.getLayoutDirection();
        g gVar = this.f4646j.f4652a;
        m.b((u) obj, this.f4642e, this.f, layoutDirection, this.f4644h, this.f4645i, gVar);
        return l.f3281a;
    }
}
