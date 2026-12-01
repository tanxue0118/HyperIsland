package p036o;

import p025j1.c;
import p025j1.l;
import v1.a;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class p extends j implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f4147e = 0;
    public final /* synthetic */ boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c f4148g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public p(a aVar, boolean z2) {
        super(0);
        this.f = z2;
        this.f4148g = (j) aVar;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [v1.a, w1.j] */
    @Override // v1.a
    public final Object d() {
        switch (this.f4147e) {
            case 0:
                if (this.f) {
                    ((j) this.f4148g).d();
                }
                break;
            default:
                ((v1.c) this.f4148g).j(Boolean.valueOf(!this.f));
                break;
        }
        return l.f3281a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(v1.c cVar, boolean z2) {
        super(0);
        this.f4148g = cVar;
        this.f = z2;
    }
}
