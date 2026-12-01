package D1;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class f implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f690a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f692c;

    public f(g gVar, v1.c cVar) {
        this.f691b = gVar;
        this.f692c = cVar;
    }

    @Override // D1.g
    public final Iterator iterator() {
        switch (this.f690a) {
            case 0:
                return new e(this);
            default:
                return new n(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f(v1.a aVar, v1.c cVar) {
        this.f691b = (w1.j) aVar;
        this.f692c = cVar;
    }
}
