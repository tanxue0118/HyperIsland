package p027k0;

import I1.InterfaceC0085f;
import M.t;
import p035n1.d;
import p040q.e;
import p040q.f;
import p040q.g;
import p040q.h;
import p040q.j;
import p040q.k;
import p040q.l;

/* JADX INFO: loaded from: classes.dex */
public final class V0 implements InterfaceC0085f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3440d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f3441e;

    public /* synthetic */ V0(int i2, Object obj) {
        this.f3440d = i2;
        this.f3441e = obj;
    }

    @Override // I1.InterfaceC0085f
    public final Object a(Object obj, d dVar) {
        switch (this.f3440d) {
            case 0:
                ((C0233v0) this.f3441e).f3610d.g(((Number) obj).floatValue());
                break;
            default:
                h hVar = (h) obj;
                boolean z2 = hVar instanceof f;
                t tVar = (t) this.f3441e;
                if (z2) {
                    tVar.add(hVar);
                } else if (hVar instanceof g) {
                    tVar.remove(((g) hVar).f4502a);
                } else if (hVar instanceof p040q.d) {
                    tVar.add(hVar);
                } else if (hVar instanceof e) {
                    tVar.remove(((e) hVar).f4501a);
                } else if (hVar instanceof k) {
                    tVar.add(hVar);
                } else if (hVar instanceof l) {
                    tVar.remove(((l) hVar).f4506a);
                } else if (hVar instanceof j) {
                    tVar.remove(((j) hVar).f4504a);
                }
                break;
        }
        return p025j1.l.f3281a;
    }
}
