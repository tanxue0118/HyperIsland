package H;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class d implements Iterator, x1.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o[] f889d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f890e;
    public boolean f = true;

    public d(n nVar, o[] oVarArr) {
        this.f889d = oVarArr;
        oVarArr[0].a(nVar.f908d, Integer.bitCount(nVar.f905a) * 2, 0);
        this.f890e = 0;
        a();
    }

    public final void a() {
        int i2 = this.f890e;
        o[] oVarArr = this.f889d;
        o oVar = oVarArr[i2];
        if (oVar.f < oVar.f910e) {
            return;
        }
        while (-1 < i2) {
            int iB = b(i2);
            if (iB == -1) {
                o oVar2 = oVarArr[i2];
                int i3 = oVar2.f;
                Object[] objArr = oVar2.f909d;
                if (i3 < objArr.length) {
                    int length = objArr.length;
                    oVar2.f = i3 + 1;
                    iB = b(i2);
                }
            }
            if (iB != -1) {
                this.f890e = iB;
                return;
            }
            if (i2 > 0) {
                o oVar3 = oVarArr[i2 - 1];
                int i4 = oVar3.f;
                int length2 = oVar3.f909d.length;
                oVar3.f = i4 + 1;
            }
            oVarArr[i2].a(n.f904e.f908d, 0, 0);
            i2--;
        }
        this.f = false;
    }

    public final int b(int i2) {
        o[] oVarArr = this.f889d;
        o oVar = oVarArr[i2];
        int i3 = oVar.f;
        if (i3 < oVar.f910e) {
            return i2;
        }
        Object[] objArr = oVar.f909d;
        if (i3 >= objArr.length) {
            return -1;
        }
        int length = objArr.length;
        Object obj = objArr[i3];
        w1.i.c(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator>");
        n nVar = (n) obj;
        if (i2 == 6) {
            o oVar2 = oVarArr[i2 + 1];
            Object[] objArr2 = nVar.f908d;
            oVar2.a(objArr2, objArr2.length, 0);
        } else {
            oVarArr[i2 + 1].a(nVar.f908d, Integer.bitCount(nVar.f905a) * 2, 0);
        }
        return b(i2 + 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.f) {
            throw new NoSuchElementException();
        }
        Object next = this.f889d[this.f890e].next();
        a();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
