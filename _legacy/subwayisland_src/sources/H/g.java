package H;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Iterator, x1.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f897d;

    public g(K.c cVar) {
        o[] oVarArr = new o[8];
        for (int i2 = 0; i2 < 8; i2++) {
            oVarArr[i2] = new q(this);
        }
        this.f897d = new e(cVar, oVarArr);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f897d.f;
    }

    @Override // java.util.Iterator
    public final Object next() {
        return (Map.Entry) this.f897d.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f897d.remove();
    }
}
