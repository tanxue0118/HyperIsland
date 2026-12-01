package p056y;

import C.C0005c0;
import C.C0006d;
import C.C0029o0;
import C.C0034r0;
import C.H0;
import C.InterfaceC0017i0;
import I1.i;
import V.AbstractC0096c;
import V.o;
import V.q;
import X.b;
import Y.a;
import android.view.ViewGroup;
import java.util.LinkedHashMap;
import p024j0.B;
import p028k1.w;
import p033n.S;

/* JADX INFO: renamed from: y.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0354a implements H0, s, S {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f5400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f5401e;
    public final boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f5402g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final InterfaceC0017i0 f5403h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final InterfaceC0017i0 f5404i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ViewGroup f5405j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public r f5406k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0029o0 f5407l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C0029o0 f5408m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f5409n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5410o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C0034r0 f5411p;

    public C0354a(boolean z2, float f, InterfaceC0017i0 interfaceC0017i0, InterfaceC0017i0 interfaceC0017i1, ViewGroup viewGroup) {
        this.f5400d = z2;
        this.f5401e = new a(new C0034r0(25, interfaceC0017i1), z2);
        this.f = z2;
        this.f5402g = f;
        this.f5403h = interfaceC0017i0;
        this.f5404i = interfaceC0017i1;
        this.f5405j = viewGroup;
        C0005c0 c0005c0 = C0005c0.f448i;
        this.f5407l = C0006d.E(null, c0005c0);
        this.f5408m = C0006d.E(Boolean.TRUE, c0005c0);
        this.f5409n = 0L;
        this.f5410o = -1;
        this.f5411p = new C0034r0(23, this);
    }

    @Override // C.H0
    public final void a() {
        r rVar = this.f5406k;
        if (rVar != null) {
            u();
            i iVar = rVar.f5460g;
            t tVar = (t) ((LinkedHashMap) iVar.f1145e).get(this);
            if (tVar != null) {
                tVar.c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) iVar.f1145e;
                t tVar2 = (t) linkedHashMap.get(this);
                if (tVar2 != null) {
                }
                linkedHashMap.remove(this);
                rVar.f.add(tVar);
            }
        }
    }

    @Override // C.H0
    public final void b() {
    }

    @Override // p033n.S
    public final void c(B b2) {
        int iL;
        float fJ0;
        b bVar = b2.f3029d;
        this.f5409n = bVar.a();
        float f = this.f5402g;
        if (Float.isNaN(f)) {
            iL = w.N(q.a(b2, this.f, bVar.a()));
        } else {
            iL = bVar.l(f);
        }
        this.f5410o = iL;
        long j2 = ((q) this.f5403h.getValue()).f1776a;
        float f2 = ((h) this.f5404i.getValue()).f5430d;
        b2.b();
        if (Float.isNaN(f)) {
            fJ0 = q.a(b2, this.f5400d, bVar.a());
        } else {
            fJ0 = b2.j0(f);
        }
        this.f5401e.a(b2, fJ0, j2);
        o oVarF = bVar.f1931e.f();
        ((Boolean) this.f5408m.getValue()).booleanValue();
        t tVar = (t) this.f5407l.getValue();
        if (tVar != null) {
            tVar.e(bVar.a(), j2, f2);
            tVar.draw(AbstractC0096c.a(oVarF));
        }
    }

    @Override // C.H0
    public final void d() {
        r rVar = this.f5406k;
        if (rVar != null) {
            u();
            i iVar = rVar.f5460g;
            t tVar = (t) ((LinkedHashMap) iVar.f1145e).get(this);
            if (tVar != null) {
                tVar.c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) iVar.f1145e;
                t tVar2 = (t) linkedHashMap.get(this);
                if (tVar2 != null) {
                }
                linkedHashMap.remove(this);
                rVar.f.add(tVar);
            }
        }
    }

    @Override // p056y.s
    public final void u() {
        this.f5407l.setValue(null);
    }
}
