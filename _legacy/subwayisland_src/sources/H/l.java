package H;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class l extends p028k1.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f901d;

    public l(c cVar) {
        this.f901d = cVar;
    }

    @Override // p028k1.a
    public final int a() {
        c cVar = this.f901d;
        cVar.getClass();
        return cVar.f888e;
    }

    @Override // p028k1.a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f901d.containsValue(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        c cVar = this.f901d;
        o[] oVarArr = new o[8];
        for (int i2 = 0; i2 < 8; i2++) {
            oVarArr[i2] = new p(2);
        }
        return new k(cVar.f887d, oVarArr);
    }
}
