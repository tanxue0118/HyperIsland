package p020i;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class b extends e implements Iterator {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f2901d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f2902e;
    public final /* synthetic */ int f;

    public b(c cVar, c cVar2, int i2) {
        this.f = i2;
        this.f2901d = cVar2;
        this.f2902e = cVar;
    }

    @Override // p020i.e
    public final void a(c cVar) {
        c cVar2;
        c cVarB = null;
        if (this.f2901d == cVar && cVar == this.f2902e) {
            this.f2902e = null;
            this.f2901d = null;
        }
        c cVar3 = this.f2901d;
        if (cVar3 == cVar) {
            switch (this.f) {
                case 0:
                    cVar2 = cVar3.f2905g;
                    break;
                default:
                    cVar2 = cVar3.f;
                    break;
            }
            this.f2901d = cVar2;
        }
        c cVar4 = this.f2902e;
        if (cVar4 == cVar) {
            c cVar5 = this.f2901d;
            if (cVar4 != cVar5 && cVar5 != null) {
                cVarB = b(cVar4);
            }
            this.f2902e = cVarB;
        }
    }

    public final c b(c cVar) {
        switch (this.f) {
            case 0:
                return cVar.f;
            default:
                return cVar.f2905g;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2902e != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        c cVar = this.f2902e;
        c cVar2 = this.f2901d;
        this.f2902e = (cVar == cVar2 || cVar2 == null) ? null : b(cVar);
        return cVar;
    }
}
