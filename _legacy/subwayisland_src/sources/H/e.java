package H;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;
import w1.w;

/* JADX INFO: loaded from: classes.dex */
public class e extends d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final K.c f891g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f892h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f893i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f894j;

    public e(K.c cVar, o[] oVarArr) {
        super(cVar.f1290e, oVarArr);
        this.f891g = cVar;
        this.f894j = cVar.f1291g;
    }

    public final void c(int i2, n nVar, Object obj, int i3) {
        int i4 = i3 * 5;
        o[] oVarArr = this.f889d;
        if (i4 <= 30) {
            int iG = 1 << p004b0.c.G(i2, i4);
            if (nVar.h(iG)) {
                oVarArr[i3].a(nVar.f908d, Integer.bitCount(nVar.f905a) * 2, nVar.f(iG));
                this.f890e = i3;
                return;
            } else {
                int iT = nVar.t(iG);
                n nVarS = nVar.s(iT);
                oVarArr[i3].a(nVar.f908d, Integer.bitCount(nVar.f905a) * 2, iT);
                c(i2, nVarS, obj, i3 + 1);
                return;
            }
        }
        o oVar = oVarArr[i3];
        Object[] objArr = nVar.f908d;
        oVar.a(objArr, objArr.length, 0);
        while (true) {
            o oVar2 = oVarArr[i3];
            if (w1.i.a(oVar2.f909d[oVar2.f], obj)) {
                this.f890e = i3;
                return;
            } else {
                oVarArr[i3].f += 2;
            }
        }
    }

    @Override // H.d, java.util.Iterator
    public final Object next() {
        if (this.f891g.f1291g != this.f894j) {
            throw new ConcurrentModificationException();
        }
        if (!this.f) {
            throw new NoSuchElementException();
        }
        o oVar = this.f889d[this.f890e];
        this.f892h = oVar.f909d[oVar.f];
        this.f893i = true;
        return super.next();
    }

    @Override // H.d, java.util.Iterator
    public final void remove() {
        if (!this.f893i) {
            throw new IllegalStateException();
        }
        boolean z2 = this.f;
        K.c cVar = this.f891g;
        if (!z2) {
            w.c(cVar).remove(this.f892h);
        } else {
            if (!z2) {
                throw new NoSuchElementException();
            }
            o oVar = this.f889d[this.f890e];
            Object obj = oVar.f909d[oVar.f];
            w.c(cVar).remove(this.f892h);
            c(obj != null ? obj.hashCode() : 0, cVar.f1290e, obj, 0);
        }
        this.f892h = null;
        this.f893i = false;
        this.f894j = cVar.f1291g;
    }
}
