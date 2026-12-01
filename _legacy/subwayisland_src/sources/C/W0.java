package C;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class W0 implements p030m.q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f426d;

    public W0() {
        this.f426d = new ArrayList();
    }

    @Override // p030m.q
    public p030m.w get(int i2) {
        return (p030m.x) this.f426d.get(i2);
    }

    public W0(float f, float f2, p030m.p pVar) {
        B1.d dVarV = p004b0.c.V(0, pVar.b());
        ArrayList arrayList = new ArrayList(p028k1.n.b0(dVarV, 10));
        Iterator it = dVarV.iterator();
        while (((B1.c) it).f) {
            arrayList.add(new p030m.x(f, f2, pVar.a(((B1.c) it).a())));
        }
        this.f426d = arrayList;
    }
}
