package H0;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Trace;
import android.view.MotionEvent;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import androidx.lifecycle.A;
import androidx.lifecycle.EnumC0121n;
import androidx.lifecycle.v;
import com.subwayisland.XposedInit;
import java.nio.MappedByteBuffer;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p027k0.C0;
import p027k0.C0234w;
import p027k0.D0;
import p027k0.J;
import p028k1.w;
import p045s0.C0325e;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f913d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f914e;

    public /* synthetic */ a(int i2, Object obj) {
        this.f913d = i2;
        this.f914e = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p023j.s sVar;
        int[] iArr;
        long[] jArr;
        p023j.s sVar2;
        int[] iArr2;
        long[] jArr2;
        int i2;
        switch (this.f913d) {
            case 0:
                ((j) this.f914e).d();
                return;
            case 1:
                ((j) this.f914e).d();
                return;
            case 2:
                Q.e eVar = (Q.e) this.f914e;
                if (eVar.g()) {
                    C0234w c0234w = eVar.f1583d;
                    c0234w.s(true);
                    eVar.j(c0234w.getSemanticsOwner().a(), eVar.f1596r);
                    eVar.i(c0234w.getSemanticsOwner().a(), eVar.f1596r);
                    p023j.s sVarF = eVar.f();
                    int[] iArr3 = sVarF.f2986b;
                    long[] jArr3 = sVarF.f2985a;
                    int length = jArr3.length - 2;
                    p023j.s sVar3 = eVar.f1595q;
                    int i3 = 8;
                    long j2 = -9187201950435737472L;
                    char c2 = 7;
                    if (length >= 0) {
                        int i4 = 0;
                        while (true) {
                            long j3 = jArr3[i4];
                            if ((((~j3) << c2) & j3 & j2) != j2) {
                                int i5 = 8 - ((~(i4 - length)) >>> 31);
                                int i6 = 0;
                                while (i6 < i5) {
                                    if ((j3 & 255) < 128) {
                                        int i7 = iArr3[(i4 << 3) + i6];
                                        C0 c3 = (C0) sVar3.e(i7);
                                        D0 d1 = (D0) sVarF.e(i7);
                                        p041q0.l lVar = d1 != null ? d1.f3310a : null;
                                        if (lVar == null) {
                                            p000a.a.U("no value for specified key");
                                            throw null;
                                        }
                                        p041q0.h hVar = lVar.f4550d;
                                        int i8 = lVar.f4552g;
                                        LinkedHashMap linkedHashMap = hVar.f4542d;
                                        if (c3 == null) {
                                            Iterator it = hVar.iterator();
                                            while (it.hasNext()) {
                                                Object key = ((Map.Entry) it.next()).getKey();
                                                sVarF = sVarF;
                                                p041q0.r rVar = p041q0.o.f4588t;
                                                if (w1.i.a(key, rVar)) {
                                                    Object obj = linkedHashMap.get(rVar);
                                                    if (obj == null) {
                                                        obj = null;
                                                    }
                                                    List list = (List) obj;
                                                    String strValueOf = String.valueOf(list != null ? (C0325e) p028k1.l.h0(list) : null);
                                                    p034n0.d dVar = eVar.f;
                                                    if (dVar != null) {
                                                        ContentCaptureSession contentCaptureSession = dVar.f4087a;
                                                        AutofillId autofillIdA = p034n0.b.a(contentCaptureSession, p034n0.e.a(dVar.f4088b), i8);
                                                        if (autofillIdA == null) {
                                                            p000a.a.U("Invalid content capture ID");
                                                            throw null;
                                                        }
                                                        p034n0.b.e(contentCaptureSession, autofillIdA, strValueOf);
                                                    }
                                                    iArr3 = iArr3;
                                                    jArr3 = jArr3;
                                                    it = it;
                                                }
                                            }
                                            sVar2 = sVarF;
                                            iArr2 = iArr3;
                                            jArr2 = jArr3;
                                        } else {
                                            sVar2 = sVarF;
                                            iArr2 = iArr3;
                                            jArr2 = jArr3;
                                            Iterator it2 = hVar.iterator();
                                            while (it2.hasNext()) {
                                                p041q0.r rVar2 = (p041q0.r) ((Map.Entry) it2.next()).getKey();
                                                p041q0.r rVar3 = p041q0.o.f4588t;
                                                if (w1.i.a(rVar2, rVar3)) {
                                                    Object obj2 = c3.f3304a.f4542d.get(rVar3);
                                                    if (obj2 == null) {
                                                        obj2 = null;
                                                    }
                                                    List list2 = (List) obj2;
                                                    C0325e c0325e = list2 != null ? (C0325e) p028k1.l.h0(list2) : null;
                                                    Object obj3 = linkedHashMap.get(rVar3);
                                                    if (obj3 == null) {
                                                        obj3 = null;
                                                    }
                                                    List list3 = (List) obj3;
                                                    C0325e c0325e2 = list3 != null ? (C0325e) p028k1.l.h0(list3) : null;
                                                    if (w1.i.a(c0325e, c0325e2)) {
                                                        continue;
                                                    } else {
                                                        String strValueOf2 = String.valueOf(c0325e2);
                                                        p034n0.d dVar2 = eVar.f;
                                                        if (dVar2 != null) {
                                                            ContentCaptureSession contentCaptureSession2 = dVar2.f4087a;
                                                            AutofillId autofillIdA2 = p034n0.b.a(contentCaptureSession2, p034n0.e.a(dVar2.f4088b), i8);
                                                            if (autofillIdA2 == null) {
                                                                p000a.a.U("Invalid content capture ID");
                                                                throw null;
                                                            }
                                                            p034n0.b.e(contentCaptureSession2, autofillIdA2, strValueOf2);
                                                        }
                                                        c3 = c3;
                                                        it2 = it2;
                                                    }
                                                }
                                            }
                                        }
                                        i2 = 8;
                                    } else {
                                        sVar2 = sVarF;
                                        iArr2 = iArr3;
                                        jArr2 = jArr3;
                                        i2 = i3;
                                    }
                                    j3 >>= i2;
                                    i6++;
                                    i3 = i2;
                                    sVarF = sVar2;
                                    iArr3 = iArr2;
                                    jArr3 = jArr2;
                                }
                                sVar = sVarF;
                                iArr = iArr3;
                                jArr = jArr3;
                                if (i5 == i3) {
                                }
                            } else {
                                sVar = sVarF;
                                iArr = iArr3;
                                jArr = jArr3;
                            }
                            if (i4 != length) {
                                i4++;
                                sVarF = sVar;
                                iArr3 = iArr;
                                jArr3 = jArr;
                                i3 = 8;
                                j2 = -9187201950435737472L;
                                c2 = 7;
                            }
                        }
                    }
                    sVar3.a();
                    p023j.s sVarF2 = eVar.f();
                    int[] iArr4 = sVarF2.f2986b;
                    Object[] objArr = sVarF2.f2987c;
                    long[] jArr4 = sVarF2.f2985a;
                    int length2 = jArr4.length - 2;
                    if (length2 >= 0) {
                        int i9 = 0;
                        while (true) {
                            long j4 = jArr4[i9];
                            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i10 = 8 - ((~(i9 - length2)) >>> 31);
                                for (int i11 = 0; i11 < i10; i11++) {
                                    if ((j4 & 255) < 128) {
                                        int i12 = (i9 << 3) + i11;
                                        sVar3.h(iArr4[i12], new C0(((D0) objArr[i12]).f3310a, eVar.f()));
                                    }
                                    j4 >>= 8;
                                }
                                if (i10 == 8) {
                                }
                            }
                            if (i9 != length2) {
                                i9++;
                            }
                        }
                    }
                    eVar.f1596r = new C0(c0234w.getSemanticsOwner().a(), eVar.f());
                    eVar.f1597s = false;
                    return;
                }
                return;
            case 3:
                V0.q qVar = (V0.q) this.f914e;
                synchronized (qVar.f1824g) {
                    try {
                        if (qVar.f1828k == null) {
                            return;
                        }
                        try {
                            P0.c cVarC = qVar.c();
                            int i13 = cVarC.f1574e;
                            if (i13 == 2) {
                                synchronized (qVar.f1824g) {
                                }
                            }
                            if (i13 != 0) {
                                throw new RuntimeException("fetchFonts result is not OK. (" + i13 + ")");
                            }
                            try {
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                A0.n nVar = qVar.f;
                                Context context = qVar.f1822d;
                                nVar.getClass();
                                Typeface typefaceA = M0.c.a(context, new P0.c[]{cVarC});
                                MappedByteBuffer mappedByteBufferJ = w.J(qVar.f1822d, cVarC.f1570a);
                                if (mappedByteBufferJ == null || typefaceA == null) {
                                    throw new RuntimeException("Unable to open file.");
                                }
                                try {
                                    Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                    P0.b bVar = new P0.b(typefaceA, w.M(mappedByteBufferJ));
                                    Trace.endSection();
                                    Trace.endSection();
                                    synchronized (qVar.f1824g) {
                                        try {
                                            p000a.a aVar = qVar.f1828k;
                                            if (aVar != null) {
                                                aVar.F(bVar);
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                        break;
                                    }
                                    qVar.a();
                                    return;
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            } catch (Throwable th3) {
                                Trace.endSection();
                                throw th3;
                            }
                            break;
                        } catch (Throwable th4) {
                            synchronized (qVar.f1824g) {
                                try {
                                    p000a.a aVar2 = qVar.f1828k;
                                    if (aVar2 != null) {
                                        aVar2.E(th4);
                                    }
                                    qVar.a();
                                    return;
                                } catch (Throwable th5) {
                                    throw th5;
                                }
                            }
                        }
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
            case 4:
                A a2 = (A) this.f914e;
                w1.i.e(a2, "this$0");
                int i14 = a2.f2219e;
                v vVar = a2.f2222i;
                if (i14 == 0) {
                    a2.f = true;
                    vVar.d(EnumC0121n.ON_PAUSE);
                }
                if (a2.f2218d == 0 && a2.f) {
                    vVar.d(EnumC0121n.ON_STOP);
                    a2.f2220g = true;
                    return;
                }
                return;
            case 5:
                p003b.i iVar = (p003b.i) this.f914e;
                w1.i.e(iVar, "this$0");
                Runnable runnable = iVar.f2290e;
                if (runnable != null) {
                    runnable.run();
                    iVar.f2290e = null;
                    return;
                }
                return;
            case 6:
                p003b.l lVar2 = (p003b.l) this.f914e;
                w1.i.e(lVar2, "this$0");
                try {
                    super/*android.app.Activity*/.onBackPressed();
                    return;
                } catch (IllegalStateException e2) {
                    if (!w1.i.a(e2.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        throw e2;
                    }
                    return;
                } catch (NullPointerException e3) {
                    if (!w1.i.a(e3.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                        throw e3;
                    }
                    return;
                }
            case 7:
                C0234w c0234w2 = (C0234w) this.f914e;
                c0234w2.f3674v0 = false;
                MotionEvent motionEvent = c0234w2.f3662p0;
                w1.i.b(motionEvent);
                if (motionEvent.getActionMasked() != 10) {
                    throw new IllegalStateException("The ACTION_HOVER_EXIT event was not cleared.");
                }
                c0234w2.E(motionEvent);
                return;
            case XposedInit.$stable /* 8 */:
                J j5 = (J) this.f914e;
                Trace.beginSection("measureAndLayout");
                try {
                    j5.f3345d.s(true);
                    Trace.endSection();
                    Trace.beginSection("checkForSemanticsChanges");
                    try {
                        j5.g();
                        Trace.endSection();
                        j5.f3341J = false;
                        return;
                    } catch (Throwable th7) {
                        Trace.endSection();
                        throw th7;
                    }
                } catch (Throwable th8) {
                    Trace.endSection();
                    throw th8;
                }
            default:
                p056y.t.setRippleState$lambda$2((p056y.t) this.f914e);
                return;
        }
    }
}
