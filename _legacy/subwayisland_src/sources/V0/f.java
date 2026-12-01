package V0;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f1795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1796e;

    public f(List list, int i2, Throwable th) {
        p000a.a.j(list, "initCallbacks cannot be null");
        this.f1795d = new ArrayList(list);
        this.f1796e = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f1795d;
        int size = arrayList.size();
        int i2 = 0;
        if (this.f1796e != 1) {
            while (i2 < size) {
                ((A0.h) arrayList.get(i2)).f31b.f33e = A0.l.f36a;
                i2++;
            }
            return;
        }
        while (i2 < size) {
            A0.h hVar = (A0.h) arrayList.get(i2);
            hVar.f30a.setValue(Boolean.TRUE);
            hVar.f31b.f33e = new A0.m(true);
            i2++;
        }
    }
}
