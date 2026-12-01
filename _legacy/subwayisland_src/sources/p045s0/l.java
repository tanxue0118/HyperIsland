package p045s0;

import A0.d;
import D0.h;
import E0.a;
import V.AbstractC0106m;
import V.C0107n;
import V.G;
import V.H;
import V.K;
import V.o;
import android.graphics.Matrix;
import android.graphics.Shader;
import java.util.ArrayList;
import p004b0.c;
import p028k1.m;
import p028k1.r;
import p047t0.v;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f4766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f4769d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f4770e;
    public final int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f4771g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f4772h;

    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, java.util.List] */
    public l(n nVar, long j2, int i2, boolean z2) {
        boolean z3;
        int iG;
        this.f4766a = nVar;
        this.f4767b = i2;
        if (a.j(j2) != 0 || a.i(j2) != 0) {
            throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = nVar.f4774a;
        int size = arrayList2.size();
        int i3 = 0;
        int i4 = 0;
        float f = 0.0f;
        while (true) {
            if (i3 >= size) {
                z3 = false;
                break;
            }
            p pVar = (p) arrayList2.get(i3);
            d dVar = pVar.f4785a;
            int iH = a.h(j2);
            if (a.c(j2)) {
                iG = a.g(j2) - ((int) Math.ceil(f));
                if (iG < 0) {
                    iG = 0;
                }
            } else {
                iG = a.g(j2);
            }
            C0321a c0321a = new C0321a(dVar, this.f4767b - i4, z2, c.b(iH, iG, 5));
            float fB = c0321a.b() + f;
            v vVar = c0321a.f4733d;
            int i5 = i4 + vVar.f4928g;
            ArrayList arrayList3 = arrayList2;
            arrayList.add(new o(c0321a, pVar.f4786b, pVar.f4787c, i4, i5, f, fB));
            if (vVar.f4926d || (i5 == this.f4767b && i3 != m.X(this.f4766a.f4774a))) {
                z3 = true;
                f = fB;
                i4 = i5;
                break;
            } else {
                i3++;
                f = fB;
                i4 = i5;
                arrayList2 = arrayList3;
            }
        }
        this.f4770e = f;
        this.f = i4;
        this.f4768c = z3;
        this.f4772h = arrayList;
        this.f4769d = a.h(j2);
        ArrayList arrayList4 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i6 = 0; i6 < size2; i6++) {
            o oVar = (o) arrayList.get(i6);
            ?? r7 = oVar.f4779a.f;
            ArrayList arrayList5 = new ArrayList(r7.size());
            int size3 = r7.size();
            for (int i7 = 0; i7 < size3; i7++) {
                U.d dVar2 = (U.d) r7.get(i7);
                arrayList5.add(dVar2 != null ? dVar2.f(p000a.a.b(0.0f, oVar.f)) : null);
            }
            r.d0(arrayList4, arrayList5);
        }
        if (arrayList4.size() < this.f4766a.f4776c.size()) {
            int size4 = this.f4766a.f4776c.size() - arrayList4.size();
            ArrayList arrayList6 = new ArrayList(size4);
            for (int i8 = 0; i8 < size4; i8++) {
                arrayList6.add(null);
            }
            arrayList4 = p028k1.l.n0(arrayList4, arrayList6);
        }
        this.f4771g = arrayList4;
    }

    public static void a(l lVar, o oVar, AbstractC0106m abstractC0106m, float f, H h2, h hVar, X.c cVar) {
        oVar.i();
        ArrayList arrayList = lVar.f4772h;
        if (arrayList.size() <= 1 || (abstractC0106m instanceof K)) {
            A0.l.a(lVar, oVar, abstractC0106m, f, h2, hVar, cVar, 3);
        } else if (abstractC0106m instanceof G) {
            int size = arrayList.size();
            float fMax = 0.0f;
            float fB = 0.0f;
            for (int i2 = 0; i2 < size; i2++) {
                o oVar2 = (o) arrayList.get(i2);
                fB += oVar2.f4779a.b();
                fMax = Math.max(fMax, oVar2.f4779a.c());
            }
            Shader shaderD = ((G) abstractC0106m).D(p000a.a.c(fMax, fB));
            Matrix matrix = new Matrix();
            shaderD.getLocalMatrix(matrix);
            int size2 = arrayList.size();
            for (int i3 = 0; i3 < size2; i3++) {
                o oVar3 = (o) arrayList.get(i3);
                oVar3.f4779a.f(oVar, new C0107n(shaderD), f, h2, hVar, cVar, 3);
                C0321a c0321a = oVar3.f4779a;
                oVar.p(0.0f, c0321a.b());
                matrix.setTranslate(0.0f, -c0321a.b());
                shaderD.setLocalMatrix(matrix);
            }
        }
        oVar.a();
    }

    public final void b(int i2) {
        n nVar = this.f4766a;
        if (i2 < 0 || i2 > ((C0325e) nVar.f4775b).f4747a.length()) {
            throw new IllegalArgumentException(("offset(" + i2 + ") is out of bounds [0, " + ((C0325e) nVar.f4775b).f4747a.length() + ']').toString());
        }
    }

    public final void c(int i2) {
        int i3 = this.f;
        if (i2 < 0 || i2 >= i3) {
            throw new IllegalArgumentException(("lineIndex(" + i2 + ") is out of bounds [0, " + i3 + ')').toString());
        }
    }
}
