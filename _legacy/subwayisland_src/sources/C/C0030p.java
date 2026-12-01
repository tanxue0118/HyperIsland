package C;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: renamed from: C.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0030p extends AbstractC0039u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f481c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HashSet f482d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashSet f483e = new LinkedHashSet();
    public final C0029o0 f = C0006d.E(K.d.f1294g, C0005c0.f446g);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r f484g;

    public C0030p(r rVar, int i2, boolean z2, boolean z3, B b2) {
        this.f484g = rVar;
        this.f479a = i2;
        this.f480b = z2;
        this.f481c = z3;
    }

    @Override // C.AbstractC0039u
    public final void a(C0045x c0045x, K.a aVar) {
        this.f484g.f509b.a(c0045x, aVar);
    }

    @Override // C.AbstractC0039u
    public final void b() {
        this.f484g.f530x--;
    }

    @Override // C.AbstractC0039u
    public final boolean c() {
        return this.f484g.f509b.c();
    }

    @Override // C.AbstractC0039u
    public final boolean d() {
        return this.f480b;
    }

    @Override // C.AbstractC0039u
    public final boolean e() {
        return this.f481c;
    }

    @Override // C.AbstractC0039u
    public final InterfaceC0038t0 f() {
        return (InterfaceC0038t0) this.f.getValue();
    }

    @Override // C.AbstractC0039u
    public final int g() {
        return this.f479a;
    }

    @Override // C.AbstractC0039u
    public final p035n1.i h() {
        return this.f484g.f509b.h();
    }

    @Override // C.AbstractC0039u
    public final void i(C0045x c0045x) {
        r rVar = this.f484g;
        rVar.f509b.i(rVar.f513g);
        rVar.f509b.i(c0045x);
    }

    @Override // C.AbstractC0039u
    public final void j(Set set) {
        HashSet hashSet = this.f482d;
        if (hashSet == null) {
            hashSet = new HashSet();
            this.f482d = hashSet;
        }
        hashSet.add(set);
    }

    @Override // C.AbstractC0039u
    public final void k(r rVar) {
        this.f483e.add(rVar);
    }

    @Override // C.AbstractC0039u
    public final void l(C0045x c0045x) {
        this.f484g.f509b.l(c0045x);
    }

    @Override // C.AbstractC0039u
    public final void m() {
        this.f484g.f530x++;
    }

    @Override // C.AbstractC0039u
    public final void n(r rVar) {
        HashSet hashSet = this.f482d;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((Set) it.next()).remove(rVar.f510c);
            }
        }
        LinkedHashSet linkedHashSet = this.f483e;
        w1.w.a(linkedHashSet);
        linkedHashSet.remove(rVar);
    }

    @Override // C.AbstractC0039u
    public final void o(C0045x c0045x) {
        this.f484g.f509b.o(c0045x);
    }

    public final void p() {
        LinkedHashSet<r> linkedHashSet = this.f483e;
        if (linkedHashSet.isEmpty()) {
            return;
        }
        HashSet hashSet = this.f482d;
        if (hashSet != null) {
            for (r rVar : linkedHashSet) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ((Set) it.next()).remove(rVar.f510c);
                }
            }
        }
        linkedHashSet.clear();
    }
}
