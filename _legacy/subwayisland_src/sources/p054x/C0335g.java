package p054x;

import A0.i;
import A0.o;
import V.C0098e;
import V.C0103j;
import X.b;
import X.d;
import p024j0.B;
import p025j1.l;
import v1.a;
import v1.c;
import w1.j;

/* JADX INFO: renamed from: x.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0335g extends j implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f5294e;
    public final /* synthetic */ boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0098e f5295g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0103j f5296h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0335g(a aVar, boolean z2, C0098e c0098e, C0103j c0103j) {
        super(1);
        this.f5294e = aVar;
        this.f = z2;
        this.f5295g = c0098e;
        this.f5296h = c0103j;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        B b2 = (B) obj;
        b2.b();
        if (((Boolean) this.f5294e.d()).booleanValue()) {
            boolean z2 = this.f;
            C0103j c0103j = this.f5296h;
            C0098e c0098e = this.f5295g;
            if (z2) {
                b bVar = b2.f3029d;
                long jO = bVar.O();
                o oVar = bVar.f1931e;
                long jI = oVar.i();
                oVar.f().i();
                try {
                    ((i) oVar.f40a).A(-1.0f, 1.0f, jO);
                    d.t(b2, c0098e, c0103j);
                } finally {
                    oVar.f().a();
                    oVar.r(jI);
                }
            } else {
                d.t(b2, c0098e, c0103j);
            }
        }
        return l.f3281a;
    }
}
