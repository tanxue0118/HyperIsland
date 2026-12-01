package V0;

import android.os.Build;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class d extends p000a.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f1791a;

    public d(e eVar) {
        this.f1791a = eVar;
    }

    @Override // p000a.a
    public final void E(Throwable th) {
        this.f1791a.f1792a.d(th);
    }

    @Override // p000a.a
    public final void F(P0.b bVar) {
        e eVar = this.f1791a;
        eVar.f1794c = bVar;
        P0.b bVar2 = eVar.f1794c;
        h hVar = eVar.f1792a;
        A0.n nVar = hVar.f1804g;
        c cVar = hVar.f1806i;
        Set<int[]> setA = Build.VERSION.SDK_INT >= 34 ? m.a() : p004b0.c.C();
        A0.o oVar = new A0.o();
        oVar.f40a = nVar;
        oVar.f41b = bVar2;
        oVar.f42c = cVar;
        if (!setA.isEmpty()) {
            for (int[] iArr : setA) {
                String str = new String(iArr, 0, iArr.length);
                oVar.m(str, 0, str.length(), 1, true, new K1.u(str, 1));
            }
        }
        eVar.f1793b = oVar;
        h hVar2 = eVar.f1792a;
        hVar2.getClass();
        ArrayList arrayList = new ArrayList();
        hVar2.f1799a.writeLock().lock();
        try {
            hVar2.f1801c = 1;
            arrayList.addAll(hVar2.f1800b);
            hVar2.f1800b.clear();
            hVar2.f1799a.writeLock().unlock();
            hVar2.f1802d.post(new f(arrayList, hVar2.f1801c, null));
        } catch (Throwable th) {
            hVar2.f1799a.writeLock().unlock();
            throw th;
        }
    }
}
