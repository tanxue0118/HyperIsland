package A0;

import C.C0005c0;
import C.C0006d;
import C.C0029o0;
import C.W0;
import C.X0;
import I1.C0080a;
import I1.InterfaceC0084e;
import I1.InterfaceC0085f;
import J1.t;
import V.C0095b;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.util.Log;
import android.util.SparseArray;
import androidx.profileinstaller.ProfileInstallReceiver;
import com.subwayisland.XposedInit;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p010d0.s;
import p023j.A;
import p023j.D;
import p023j.F;
import p027k0.C0234w;
import p028k1.w;
import p030m.O;
import p030m.p;
import p030m.q;
import p030m.x;
import p058z.AbstractC0371m;
import p058z.u;

/* JADX INFO: loaded from: classes.dex */
public class i implements InterfaceC0084e, V0.g, p002a1.e, q, O {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f32d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f33e;

    public /* synthetic */ i(int i2, Object obj) {
        this.f32d = i2;
        this.f33e = obj;
    }

    public void A(float f, float f2, long j2) {
        V.o oVarF = ((o) this.f33e).f();
        oVarF.p(U.c.d(j2), U.c.e(j2));
        oVarF.h(f, f2);
        oVarF.p(-U.c.d(j2), -U.c.e(j2));
    }

    public int B() {
        int iIntValue;
        List list = (List) this.f33e;
        if (!(list.size() > 0)) {
            C0006d.s("Set is empty");
            throw null;
        }
        int iIntValue2 = ((Number) list.get(0)).intValue();
        while (!list.isEmpty() && ((Number) list.get(0)).intValue() == iIntValue2) {
            list.set(0, p028k1.l.l0(list));
            list.remove(list.size() - 1);
            int size = list.size();
            int size2 = list.size() >>> 1;
            int i2 = 0;
            while (i2 < size2) {
                int iIntValue3 = ((Number) list.get(i2)).intValue();
                int i3 = (i2 + 1) * 2;
                int i4 = i3 - 1;
                int iIntValue4 = ((Number) list.get(i4)).intValue();
                if (i3 < size && (iIntValue = ((Number) list.get(i3)).intValue()) > iIntValue4) {
                    if (iIntValue <= iIntValue3) {
                        break;
                    }
                    list.set(i2, Integer.valueOf(iIntValue));
                    list.set(i3, Integer.valueOf(iIntValue3));
                    i2 = i3;
                } else {
                    if (iIntValue4 <= iIntValue3) {
                        break;
                    }
                    list.set(i2, Integer.valueOf(iIntValue4));
                    list.set(i4, Integer.valueOf(iIntValue3));
                    i2 = i4;
                }
            }
        }
        return iIntValue2;
    }

    public void C(float f, float f2) {
        ((o) this.f33e).f().p(f, f2);
    }

    @Override // p030m.O
    public long a(p pVar, p pVar2, p pVar3) {
        return ((P0.b) this.f33e).a(pVar, pVar2, pVar3);
    }

    @Override // V0.g
    public void b(final p000a.a aVar) {
        final ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new V0.a("EmojiCompatInitializer"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new Runnable() { // from class: V0.j
            @Override // java.lang.Runnable
            public final void run() {
                A0.i iVar = this.f1809d;
                p000a.a aVar2 = aVar;
                ThreadPoolExecutor threadPoolExecutor2 = threadPoolExecutor;
                iVar.getClass();
                try {
                    r rVarT = w.t((Context) iVar.f33e);
                    if (rVarT == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    q qVar = (q) rVarT.f1830a;
                    synchronized (qVar.f1824g) {
                        qVar.f1826i = threadPoolExecutor2;
                    }
                    rVarT.f1830a.b(new k(aVar2, threadPoolExecutor2));
                } catch (Throwable th) {
                    aVar2.E(th);
                    threadPoolExecutor2.shutdown();
                }
            }
        });
    }

    @Override // p030m.O
    public void c() {
        ((P0.b) this.f33e).getClass();
    }

    @Override // p002a1.e
    public void d(int i2, Serializable serializable) {
        String str;
        switch (i2) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case XposedInit.$stable /* 8 */:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i2 == 6 || i2 == 7 || i2 == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.f33e).setResultCode(i2);
    }

    @Override // p030m.O
    public p e(p pVar, p pVar2, p pVar3) {
        return ((P0.b) this.f33e).e(pVar, pVar2, pVar3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v4, types: [p1.i, v1.e] */
    @Override // I1.InterfaceC0084e
    public Object f(InterfaceC0085f interfaceC0085f, p035n1.d dVar) throws Throwable {
        C0080a c0080a;
        t tVar;
        if (dVar instanceof C0080a) {
            c0080a = (C0080a) dVar;
            int i2 = c0080a.f1129j;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0080a.f1129j = i2 - Integer.MIN_VALUE;
            } else {
                c0080a = new C0080a(this, dVar);
            }
        } else {
            c0080a = new C0080a(this, dVar);
        }
        Object obj = c0080a.f1127h;
        o1.a aVar = o1.a.f4158d;
        int i3 = c0080a.f1129j;
        p025j1.l lVar = p025j1.l.f3281a;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            tVar = c0080a.f1126g;
            try {
                p000a.a.V(obj);
                tVar.l();
                return lVar;
            } catch (Throwable th) {
                th = th;
                tVar.l();
                throw th;
            }
        }
        p000a.a.V(obj);
        p035n1.i iVar = c0080a.f4494e;
        w1.i.b(iVar);
        t tVar2 = new t(interfaceC0085f, iVar);
        try {
            c0080a.f1126g = tVar2;
            c0080a.f1129j = 1;
            try {
                Object objG = ((p1.i) this.f33e).g(tVar2, c0080a);
                if (objG != aVar) {
                    objG = lVar;
                }
                if (objG == aVar) {
                    return aVar;
                }
                tVar = tVar2;
                tVar.l();
                return lVar;
            } catch (Throwable th2) {
                th = th2;
                tVar = tVar2;
                tVar.l();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // p030m.O
    public p g(long j2, p pVar, p pVar2, p pVar3) {
        return ((P0.b) this.f33e).g(j2, pVar, pVar2, pVar3);
    }

    @Override // p030m.q
    public p030m.w get(int i2) {
        switch (this.f32d) {
            case 21:
                return (x) this.f33e;
            default:
                return (p030m.w) this.f33e;
        }
    }

    @Override // p002a1.e
    public void h() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // p030m.O
    public p i(long j2, p pVar, p pVar2, p pVar3) {
        return ((P0.b) this.f33e).i(j2, pVar, pVar2, pVar3);
    }

    public void m(int i2) {
        List list = (List) this.f33e;
        if (list.isEmpty() || !(((Number) list.get(0)).intValue() == i2 || ((Number) list.get(list.size() - 1)).intValue() == i2)) {
            int size = list.size();
            list.add(Integer.valueOf(i2));
            while (size > 0) {
                int i3 = ((size + 1) >>> 1) - 1;
                int iIntValue = ((Number) list.get(i3)).intValue();
                if (i2 <= iIntValue) {
                    break;
                }
                list.set(size, Integer.valueOf(iIntValue));
                size = i3;
            }
            list.set(size, Integer.valueOf(i2));
        }
    }

    public void n(Object obj, Object obj2) {
        A a2 = (A) this.f33e;
        int iD = a2.d(obj);
        boolean z2 = iD < 0;
        Object obj3 = z2 ? null : a2.f2922c[iD];
        if (obj3 != null) {
            if (obj3 instanceof D) {
                ((D) obj3).a(obj2);
            } else if (obj3 != obj2) {
                D d2 = new D();
                d2.a(obj3);
                d2.a(obj2);
                obj2 = d2;
            }
            obj2 = obj3;
        }
        if (!z2) {
            a2.f2922c[iD] = obj2;
            return;
        }
        int i2 = ~iD;
        a2.f2921b[i2] = obj;
        a2.f2922c[i2] = obj2;
    }

    public void o(int i2, S0.j jVar, String str, Bundle bundle) {
    }

    public S0.j p(int i2) {
        return null;
    }

    public void q(byte b2) {
        ((Parcel) this.f33e).writeByte(b2);
    }

    public void r(float f) {
        ((Parcel) this.f33e).writeFloat(f);
    }

    public void s(long j2) {
        long jB = E0.l.b(j2);
        byte b2 = 0;
        if (!E0.m.a(jB, 0L)) {
            if (E0.m.a(jB, 4294967296L)) {
                b2 = 1;
            } else if (E0.m.a(jB, 8589934592L)) {
                b2 = 2;
            }
        }
        q(b2);
        if (E0.m.a(E0.l.b(j2), 0L)) {
            return;
        }
        r(E0.l.c(j2));
    }

    public S0.j t() {
        return null;
    }

    public X0 u() {
        V0.h hVarA = V0.h.a();
        if (hVarA.b() == 1) {
            return new m(true);
        }
        C0029o0 c0029o0E = C0006d.E(Boolean.FALSE, C0005c0.f448i);
        h hVar = new h(c0029o0E, this);
        hVarA.f1799a.writeLock().lock();
        try {
            if (hVarA.f1801c == 1 || hVarA.f1801c == 2) {
                hVarA.f1802d.post(new V0.f(Arrays.asList(hVar), hVarA.f1801c, null));
            } else {
                hVarA.f1800b.add(hVar);
            }
            return c0029o0E;
        } finally {
            hVarA.f1799a.writeLock().unlock();
        }
    }

    public long v() {
        switch (this.f32d) {
            case 25:
                p058z.o oVar = (p058z.o) this.f33e;
                long j2 = ((p058z.x) oVar.f5672v.f33e).f5689c;
                if (j2 != 16) {
                    return j2;
                }
                u uVar = (u) w.u(oVar, p058z.w.f5684b);
                if (uVar != null) {
                    long j3 = uVar.f5680a;
                    if (j3 != 16) {
                        return j3;
                    }
                }
                return ((V.q) w.u(oVar, AbstractC0371m.f5667a)).f1776a;
            default:
                return ((p058z.x) this.f33e).f5689c;
        }
    }

    public boolean w(int i2, int i3, Bundle bundle) {
        return false;
    }

    public T.t x(I1.i iVar, C0234w c0234w) {
        Object obj;
        boolean z2;
        long j2;
        long j3;
        int i2;
        ArrayList arrayList = (ArrayList) iVar.f1145e;
        p023j.o oVar = new p023j.o(arrayList.size());
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            p010d0.u uVar = (p010d0.u) arrayList.get(i3);
            long j4 = uVar.f2475a;
            p023j.o oVar2 = (p023j.o) this.f33e;
            int iB = p026k.a.b(oVar2.f2973e, oVar2.f2974g, j4);
            Object obj2 = p023j.p.f2975a;
            if (iB < 0 || (obj = oVar2.f[iB]) == obj2) {
                obj = null;
            }
            p010d0.t tVar = (p010d0.t) obj;
            if (tVar == null) {
                j3 = uVar.f2476b;
                j2 = uVar.f2478d;
                z2 = false;
            } else {
                long jD = c0234w.D(tVar.f2473b);
                long j5 = tVar.f2472a;
                z2 = tVar.f2474c;
                j2 = jD;
                j3 = j5;
            }
            ArrayList arrayList2 = uVar.f2482i;
            long j6 = uVar.f2483j;
            long j7 = uVar.f2484k;
            long j8 = uVar.f2475a;
            oVar.b(j8, new s(j8, uVar.f2476b, uVar.f2478d, uVar.f2479e, uVar.f, j3, j2, z2, uVar.f2480g, arrayList2, j6, j7));
            long j9 = uVar.f2475a;
            boolean z3 = uVar.f2479e;
            if (z3) {
                i2 = i3;
                oVar2.b(j9, new p010d0.t(uVar.f2476b, uVar.f2477c, z3));
            } else {
                i2 = i3;
                int iB2 = p026k.a.b(oVar2.f2973e, oVar2.f2974g, j9);
                if (iB2 >= 0) {
                    Object[] objArr = oVar2.f;
                    if (objArr[iB2] != obj2) {
                        objArr[iB2] = obj2;
                        oVar2.f2972d = true;
                    }
                }
            }
            i3 = i2 + 1;
        }
        return new T.t(oVar, iVar);
    }

    public boolean y(Object obj, Object obj2) {
        A a2 = (A) this.f33e;
        Object objE = a2.e(obj);
        if (objE == null) {
            return false;
        }
        if (!(objE instanceof D)) {
            if (!objE.equals(obj2)) {
                return false;
            }
            a2.g(obj);
            return true;
        }
        D d2 = (D) objE;
        boolean zJ = d2.j(obj2);
        if (zJ && d2.g()) {
            a2.g(obj);
        }
        return zJ;
    }

    public void z(Object obj) {
        boolean zG;
        A a2 = (A) this.f33e;
        long[] jArr = a2.f2920a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j2 = jArr[i2];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i2 - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((255 & j2) < 128) {
                        int i5 = (i2 << 3) + i4;
                        Object obj2 = a2.f2921b[i5];
                        Object obj3 = a2.f2922c[i5];
                        if (obj3 instanceof D) {
                            w1.i.c(obj3, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScope$lambda$3>");
                            D d2 = (D) obj3;
                            d2.j(obj);
                            zG = d2.g();
                        } else {
                            zG = obj3 == obj;
                        }
                        if (zG) {
                            a2.h(i5);
                        }
                    }
                    j2 >>= 8;
                }
                if (i3 != 8) {
                    return;
                }
            }
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    public /* synthetic */ i(int i2, boolean z2) {
        this.f32d = i2;
    }

    public i(E0.b bVar) {
        this.f32d = 19;
        this.f33e = new p029l.d(p029l.f.f3724a, bVar);
    }

    public i(Context context) {
        this.f32d = 13;
        this.f33e = context.getApplicationContext();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public i(v1.e eVar) {
        this.f32d = 6;
        this.f33e = (p1.i) eVar;
    }

    public i(float f, float f2, p pVar) {
        Object iVar;
        this.f32d = 23;
        if (pVar != null) {
            iVar = new W0(f, f2, pVar);
        } else {
            iVar = new i(f, f2);
        }
        this.f33e = new P0.b(2, iVar);
    }

    public i(float f, float f2) {
        this.f32d = 21;
        this.f33e = new x(f, f2, 0.01f);
    }

    public i(int i2) {
        this.f32d = i2;
        switch (i2) {
            case 3:
                this.f33e = new SparseArray(10);
                break;
            case 4:
                long[] jArr = F.f2944a;
                this.f33e = new A();
                break;
            case XposedInit.$stable /* 8 */:
                this.f33e = new CopyOnWriteArrayList();
                new HashMap();
                break;
            case 11:
                this.f33e = new S0.k(this);
                break;
            case 12:
                this.f33e = new C0095b();
                break;
            case 16:
                this.f33e = new LinkedHashMap();
                break;
            case 17:
                this.f33e = new p023j.o(10);
                break;
            default:
                this.f33e = new ArrayList();
                break;
        }
    }
}
