package p020i;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class d extends e implements Iterator {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f2906d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2907e = true;
    public final /* synthetic */ f f;

    public d(f fVar) {
        this.f = fVar;
    }

    @Override // p020i.e
    public final void a(c cVar) {
        c cVar2 = this.f2906d;
        if (cVar == cVar2) {
            c cVar3 = cVar2.f2905g;
            this.f2906d = cVar3;
            this.f2907e = cVar3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f2907e) {
            return this.f.f2908d != null;
        }
        c cVar = this.f2906d;
        return (cVar == null || cVar.f == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f2907e) {
            this.f2907e = false;
            this.f2906d = this.f.f2908d;
        } else {
            c cVar = this.f2906d;
            this.f2906d = cVar != null ? cVar.f : null;
        }
        return this.f2906d;
    }
}
