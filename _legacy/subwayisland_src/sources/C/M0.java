package C;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class M0 implements Iterable, x1.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f362e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f363g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f364h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f365i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f366j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public HashMap f368l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public p023j.s f369m;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f361d = new int[0];
    public Object[] f = new Object[0];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList f367k = new ArrayList();

    public final int a(C0004c c0004c) {
        if (this.f365i) {
            C0006d.s("Use active SlotWriter to determine anchor location instead");
            throw null;
        }
        if (c0004c.a()) {
            return c0004c.f444a;
        }
        C0006d.M("Anchor refers to a group that was removed");
        throw null;
    }

    public final void b() {
        this.f368l = new HashMap();
    }

    public final L0 c() {
        if (this.f365i) {
            throw new IllegalStateException("Cannot read while a writer is pending");
        }
        this.f364h++;
        return new L0(this);
    }

    public final O0 d() {
        if (this.f365i) {
            C0006d.s("Cannot start a writer when another writer is pending");
            throw null;
        }
        if (this.f364h > 0) {
            C0006d.s("Cannot start a writer when a reader is pending");
            throw null;
        }
        this.f365i = true;
        this.f366j++;
        return new O0(this);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new S(this, 0, this.f362e);
    }
}
