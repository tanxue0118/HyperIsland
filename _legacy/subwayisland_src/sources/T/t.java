package T;

import androidx.lifecycle.EnumC0122o;
import java.util.ArrayList;
import p023j.A;
import p023j.F;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1672c;

    public t(p023j.o oVar, I1.i iVar) {
        this.f1671b = oVar;
        this.f1672c = iVar;
    }

    public static final void a(t tVar) {
        ((A) tVar.f1671b).a();
        int i2 = 0;
        tVar.f1670a = false;
        E.d dVar = (E.d) tVar.f1672c;
        int i3 = dVar.f;
        if (i3 > 0) {
            Object[] objArr = dVar.f706d;
            do {
                ((v1.a) objArr[i2]).d();
                i2++;
            } while (i2 < i3);
        }
        dVar.g();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0060 A[LOOP:0: B:5:0x000f->B:19:0x0060, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x0063 A[SYNTHETIC] */
    public static final void b(t tVar) {
        A a2 = (A) tVar.f1671b;
        Object[] objArr = a2.f2921b;
        long[] jArr = a2.f2920a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j2 = jArr[i2];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j2) < 128) {
                            s sVar = (s) objArr[(i2 << 3) + i4];
                            sVar.getClass();
                            r rVar = (r) ((A) d.F(sVar).f1671b).e(sVar);
                            if (rVar == null) {
                                p000a.a.U("committing a node that was not updated in the current transaction");
                                throw null;
                            }
                            sVar.f1669s = rVar;
                        }
                        j2 >>= 8;
                    }
                    if (i3 == 8) {
                        if (i2 != length) {
                            i2++;
                        }
                    }
                } else if (i2 != length) {
                    i2++;
                }
            }
        }
        a2.a();
        tVar.f1670a = false;
        ((E.d) tVar.f1672c).g();
    }

    public boolean c(long j2) {
        Object obj;
        ArrayList arrayList = (ArrayList) ((I1.i) this.f1672c).f1145e;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i2);
            if (p010d0.r.a(((p010d0.u) obj).f2475a, j2)) {
                break;
            }
            i2++;
        }
        p010d0.u uVar = (p010d0.u) obj;
        if (uVar != null) {
            return uVar.f2481h;
        }
        return false;
    }

    public void d() {
        p003b.l lVar = (p003b.l) this.f1671b;
        androidx.lifecycle.v vVar = lVar.f2302d;
        if (vVar.f2266c != EnumC0122o.f2257e) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        vVar.a(new p005b1.b(lVar, 0));
        p005b1.e eVar = (p005b1.e) this.f1672c;
        eVar.getClass();
        if (eVar.f2356b) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        vVar.a(new p003b.c(2, eVar));
        eVar.f2356b = true;
        this.f1670a = true;
    }

    public t(p003b.l lVar) {
        this.f1671b = lVar;
        this.f1672c = new p005b1.e();
    }

    public t() {
        long[] jArr = F.f2944a;
        this.f1671b = new A();
        this.f1672c = new E.d(new v1.a[16]);
    }
}
