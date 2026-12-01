package C;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class N0 implements Iterable, x1.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final M0 f370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f371e;
    public final int f;

    public N0(M0 m2, int i2, int i3) {
        this.f370d = m2;
        this.f371e = i2;
        this.f = i3;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int i2;
        ArrayList arrayList;
        int iK;
        M0 m2 = this.f370d;
        if (m2.f366j != this.f) {
            throw new ConcurrentModificationException();
        }
        HashMap map = m2.f368l;
        C0004c c0004c = null;
        int i3 = this.f371e;
        if (map != null) {
            if (m2.f365i) {
                C0006d.s("use active SlotWriter to crate an anchor for location instead");
                throw null;
            }
            if (i3 >= 0 && i3 < (i2 = m2.f362e) && (iK = C0006d.K((arrayList = m2.f367k), i3, i2)) >= 0) {
                c0004c = (C0004c) arrayList.get(iK);
            }
            if (c0004c != null) {
            }
        }
        return new S(m2, i3 + 1, m2.f361d[(i3 * 5) + 3] + i3);
    }
}
