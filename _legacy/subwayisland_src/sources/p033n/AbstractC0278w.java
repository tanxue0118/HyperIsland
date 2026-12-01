package p033n;

import C.AbstractC0026n;
import C.C0006d;
import C.C0012g;
import C.C0024m;
import C.C0046x0;
import C.C0047y;
import C.InterfaceC0038t0;
import C.r;
import F1.AbstractC0071s;
import O.b;
import O.l;
import O.o;
import android.graphics.Paint;
import android.text.Layout;
import androidx.compose.ui.draw.a;
import java.io.IOException;
import java.io.Reader;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;
import p010d0.y;
import p024j0.C0169d;
import p024j0.C0170e;
import p024j0.C0175j;
import p024j0.InterfaceC0171f;
import p035n1.d;
import p035n1.f;
import p035n1.j;
import p036o.e;
import p036o.g;
import p036o.h;
import p036o.m;
import p036o.n;
import p042r.AbstractC0313b;
import p047t0.u;
import p047t0.w;
import v1.c;
import w1.i;

/* JADX INFO: renamed from: n.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0278w {
    public static final void a(o oVar, c cVar, r rVar, int i2) {
        int i3;
        rVar.R(-932836462);
        if ((i2 & 6) == 0) {
            i3 = (rVar.f(oVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.h(cVar) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && rVar.y()) {
            rVar.L();
        } else {
            AbstractC0313b.a(rVar, a.a(oVar, cVar));
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new C0047y(i2, 4, oVar, cVar);
        }
    }

    public static final void b(p036o.o oVar, v1.a aVar, o oVar2, C0012g c0012g, r rVar, int i2) {
        int i3;
        o oVar3;
        rVar.R(645832757);
        if ((i2 & 6) == 0) {
            i3 = (rVar.f(oVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.h(aVar) ? 32 : 16;
        }
        int i4 = i3 | 384;
        if ((i2 & 3072) == 0) {
            i4 |= rVar.h(c0012g) ? 2048 : 1024;
        }
        if ((i4 & 1171) == 1170 && rVar.y()) {
            rVar.L();
            oVar3 = oVar2;
        } else {
            l lVar = l.f1545a;
            n nVar = (n) oVar.f4146a.getValue();
            if (!(nVar instanceof m)) {
                C0046x0 c0046x0S = rVar.s();
                if (c0046x0S != null) {
                    c0046x0S.f578d = new p036o.a(oVar, aVar, lVar, c0012g, i2, 0);
                    return;
                }
                return;
            }
            boolean zF = rVar.f(nVar);
            Object objH = rVar.H();
            if (zF || objH == C0024m.f475a) {
                objH = new h(p004b0.c.P(((m) nVar).f4145a));
                rVar.Y(objH);
            }
            p036o.r.c((h) objH, aVar, lVar, c0012g, rVar, i4 & 8176);
            oVar3 = lVar;
        }
        C0046x0 c0046x0S2 = rVar.s();
        if (c0046x0S2 != null) {
            c0046x0S2.f578d = new p036o.a(oVar, aVar, oVar3, c0012g, i2, 1);
        }
    }

    public static final void c(p036o.o oVar, v1.a aVar, C0012g c0012g, o oVar2, boolean z2, K.a aVar2, r rVar, int i2) {
        int i3;
        o oVar3;
        boolean z3;
        rVar.R(-84584070);
        if ((i2 & 6) == 0) {
            i3 = (rVar.f(oVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.h(aVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.h(c0012g) ? 256 : 128;
        }
        int i4 = i3 | 27648;
        if ((196608 & i2) == 0) {
            i4 |= rVar.h(aVar2) ? 131072 : 65536;
        }
        if ((74899 & i4) == 74898 && rVar.y()) {
            rVar.L();
            oVar3 = oVar2;
            z3 = z2;
        } else {
            l lVar = l.f1545a;
            o oVarA = y.a(lVar, g.f4124a, new e(oVar, null));
            p018h0.n nVarE = p042r.m.e(b.f1522d, true);
            int i5 = rVar.f507N;
            InterfaceC0038t0 interfaceC0038t0M = rVar.m();
            o oVarD = O.a.d(rVar, oVarA);
            InterfaceC0171f.f3196c.getClass();
            C0175j c0175j = C0170e.f3192b;
            rVar.S();
            if (rVar.f506M) {
                rVar.l(c0175j);
            } else {
                rVar.b0();
            }
            C0006d.L(rVar, nVarE, C0170e.f3195e);
            C0006d.L(rVar, interfaceC0038t0M, C0170e.f3194d);
            C0169d c0169d = C0170e.f;
            if (rVar.f506M || !i.a(rVar.H(), Integer.valueOf(i5))) {
                AbstractC0026n.k(i5, rVar, i5, c0169d);
            }
            C0006d.L(rVar, oVarD, C0170e.f3193c);
            aVar2.g(rVar, Integer.valueOf((i4 >> 15) & 14));
            b(oVar, aVar, null, c0012g, rVar, (i4 & 126) | ((i4 << 3) & 7168));
            rVar.q(true);
            oVar3 = lVar;
            z3 = true;
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new p036o.b(oVar, aVar, c0012g, oVar3, z3, aVar2, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static d d(d dVar, d dVar2, v1.e eVar) {
        i.e(eVar, "<this>");
        if (eVar instanceof p1.a) {
            return ((p1.a) eVar).b(dVar, dVar2);
        }
        p035n1.i iVarW = dVar2.w();
        return iVarW == j.f4096d ? new o1.b(dVar2, dVar, eVar) : new o1.c(dVar2, iVarW, eVar, dVar);
    }

    public static final boolean e(int i2, int i3) {
        return i2 == i3;
    }

    public static final int f(int i2, List list) {
        byte b2;
        int size = list.size() - 1;
        int i3 = 0;
        while (i3 <= size) {
            int i4 = (i3 + size) >>> 1;
            p045s0.o oVar = (p045s0.o) list.get(i4);
            if (oVar.f4780b > i2) {
                b2 = 1;
            } else {
                b2 = oVar.f4781c <= i2 ? (byte) -1 : (byte) 0;
            }
            if (b2 < 0) {
                i3 = i4 + 1;
            } else {
                if (b2 <= 0) {
                    return i4;
                }
                size = i4 - 1;
            }
        }
        return -(i3 + 1);
    }

    public static final int g(int i2, List list) {
        byte b2;
        int size = list.size() - 1;
        int i3 = 0;
        while (i3 <= size) {
            int i4 = (i3 + size) >>> 1;
            p045s0.o oVar = (p045s0.o) list.get(i4);
            if (oVar.f4782d > i2) {
                b2 = 1;
            } else {
                b2 = oVar.f4783e <= i2 ? (byte) -1 : (byte) 0;
            }
            if (b2 < 0) {
                i3 = i4 + 1;
            } else {
                if (b2 <= 0) {
                    return i4;
                }
                size = i4 - 1;
            }
        }
        return -(i3 + 1);
    }

    public static final int h(ArrayList arrayList, float f) {
        byte b2;
        if (f <= 0.0f) {
            return 0;
        }
        if (f >= ((p045s0.o) p028k1.l.l0(arrayList)).f4784g) {
            return p028k1.m.X(arrayList);
        }
        int size = arrayList.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            p045s0.o oVar = (p045s0.o) arrayList.get(i3);
            if (oVar.f > f) {
                b2 = 1;
            } else {
                b2 = oVar.f4784g <= f ? (byte) -1 : (byte) 0;
            }
            if (b2 < 0) {
                i2 = i3 + 1;
            } else {
                if (b2 <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final float i(Layout layout, int i2, Paint paint) {
        float fAbs;
        float width;
        float lineLeft = layout.getLineLeft(i2);
        u uVar = w.f4939a;
        if (layout.getEllipsisCount(i2) <= 0 || layout.getParagraphDirection(i2) != 1 || lineLeft >= 0.0f) {
            return 0.0f;
        }
        float fMeasureText = paint.measureText("…") + (layout.getPrimaryHorizontal(layout.getEllipsisStart(i2) + layout.getLineStart(i2)) - lineLeft);
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i2);
        if ((paragraphAlignment == null ? -1 : p051v0.d.f5015a[paragraphAlignment.ordinal()]) == 1) {
            fAbs = Math.abs(lineLeft);
            width = (layout.getWidth() - fMeasureText) / 2.0f;
        } else {
            fAbs = Math.abs(lineLeft);
            width = layout.getWidth() - fMeasureText;
        }
        return width + fAbs;
    }

    public static final float j(Layout layout, int i2, Paint paint) {
        float width;
        float width2;
        u uVar = w.f4939a;
        if (layout.getEllipsisCount(i2) <= 0) {
            return 0.0f;
        }
        if (layout.getParagraphDirection(i2) != -1 || layout.getWidth() >= layout.getLineRight(i2)) {
            return 0.0f;
        }
        float fMeasureText = paint.measureText("…") + (layout.getLineRight(i2) - layout.getPrimaryHorizontal(layout.getEllipsisStart(i2) + layout.getLineStart(i2)));
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i2);
        if ((paragraphAlignment != null ? p051v0.d.f5015a[paragraphAlignment.ordinal()] : -1) == 1) {
            width = layout.getWidth() - layout.getLineRight(i2);
            width2 = (layout.getWidth() - fMeasureText) / 2.0f;
        } else {
            width = layout.getWidth() - layout.getLineRight(i2);
            width2 = layout.getWidth() - fMeasureText;
        }
        return width - width2;
    }

    public static d k(d dVar) {
        i.e(dVar, "<this>");
        p1.c cVar = dVar instanceof p1.c ? (p1.c) dVar : null;
        if (cVar == null) {
            return dVar;
        }
        d dVar2 = cVar.f;
        if (dVar2 != null) {
            return dVar2;
        }
        f fVar = (f) cVar.w().k(p035n1.e.f4095d);
        d gVar = fVar != null ? new K1.g((AbstractC0071s) fVar, cVar) : cVar;
        cVar.f = gVar;
        return gVar;
    }

    public static final String l(Reader reader) throws IOException {
        StringWriter stringWriter = new StringWriter();
        char[] cArr = new char[8192];
        int i2 = reader.read(cArr);
        while (i2 >= 0) {
            stringWriter.write(cArr, 0, i2);
            i2 = reader.read(cArr);
        }
        String string = stringWriter.toString();
        i.d(string, "toString(...)");
        return string;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v0 s0.F, still in use, count: 2, list:
          (r2v0 s0.F) from 0x00d0: MOVE (r24v0 s0.F) = (r2v0 s0.F)
          (r2v0 s0.F) from 0x007f: MOVE (r24v2 s0.F) = (r2v0 s0.F)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:59)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:463)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    public static final p045s0.F m(p045s0.F r26, E0.j r27) {
        /*
            Method dump skipped, instruction units count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p033n.AbstractC0278w.m(s0.F, E0.j):s0.F");
    }
}
