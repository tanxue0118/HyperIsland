package Y;

import A0.i;
import A0.o;
import C.G;
import E0.j;
import V.A;
import V.B;
import V.C;
import V.C0095b;
import V.C0099f;
import V.C0101h;
import V.z;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.os.Build;
import p023j.D;
import p028k1.w;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f1947a;
    public Outline f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f1955j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C f1956k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C0101h f1957l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C0101h f1958m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f1959n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public C0099f f1960o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1961p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f1963r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f1964s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f1965t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f1966u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1967v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public RectF f1968w;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public E0.b f1948b = X.c.f1933a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j f1949c = j.f732d;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public w1.j f1950d = b.f1946e;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final G f1951e = new G(11, this);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1952g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f1953h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f1954i = 9205357640488583168L;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final a f1962q = new a();

    static {
        int i2 = e.f1991a;
        int i3 = e.f1991a;
    }

    public c(d dVar) {
        this.f1947a = dVar;
        dVar.c(false);
        this.f1964s = 0L;
        this.f1965t = 0L;
        this.f1966u = 9205357640488583168L;
    }

    public final void a() {
        if (this.f1952g) {
            boolean z2 = this.f1967v;
            d dVar = this.f1947a;
            RenderNode renderNode = dVar.f1971c;
            if (z2 || dVar.f1980m > 0.0f) {
                C0101h c0101h = this.f1957l;
                if (c0101h != null) {
                    RectF rectF = this.f1968w;
                    if (rectF == null) {
                        rectF = new RectF();
                        this.f1968w = rectF;
                    }
                    Path path = c0101h.f1759a;
                    path.computeBounds(rectF, false);
                    int i2 = Build.VERSION.SDK_INT;
                    Outline outline = this.f;
                    if (outline == null) {
                        outline = new Outline();
                        this.f = outline;
                    }
                    if (i2 >= 30) {
                        f.f1992a.a(outline, c0101h);
                    } else {
                        outline.setConvexPath(path);
                    }
                    this.f1959n = !outline.canClip();
                    this.f1957l = c0101h;
                    outline.setAlpha(dVar.f1974g);
                    Math.round(rectF.width());
                    Math.round(rectF.height());
                    renderNode.setOutline(outline);
                    dVar.f = true;
                    dVar.a();
                    if (this.f1959n && this.f1967v) {
                        dVar.c(false);
                        renderNode.discardDisplayList();
                    } else {
                        dVar.c(this.f1967v);
                    }
                } else {
                    dVar.c(z2);
                    Outline outline2 = this.f;
                    if (outline2 == null) {
                        outline2 = new Outline();
                        this.f = outline2;
                    }
                    long jQ = w.Q(this.f1965t);
                    long j2 = this.f1953h;
                    long j3 = this.f1954i;
                    long j4 = j3 == 9205357640488583168L ? jQ : j3;
                    outline2.setRoundRect(Math.round(U.c.d(j2)), Math.round(U.c.e(j2)), Math.round(U.f.d(j4) + U.c.d(j2)), Math.round(U.f.b(j4) + U.c.e(j2)), this.f1955j);
                    outline2.setAlpha(dVar.f1974g);
                    Math.round(U.f.d(j4));
                    Math.round(U.f.b(j4));
                    renderNode.setOutline(outline2);
                    dVar.f = true;
                    dVar.a();
                }
            } else {
                dVar.c(false);
                renderNode.setOutline(null);
                dVar.f = false;
                dVar.a();
            }
        }
        this.f1952g = false;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0068 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x006a A[LOOP:0: B:14:0x002d->B:24:0x006a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x006d A[EDGE_INSN: B:29:0x006d->B:25:0x006d BREAK  A[LOOP:0: B:14:0x002d->B:24:0x006a], SYNTHETIC] */
    public final void b() {
        if (this.f1963r && this.f1961p == 0) {
            a aVar = this.f1962q;
            c cVar = (c) aVar.f1942b;
            if (cVar != null) {
                cVar.f1961p--;
                cVar.b();
                aVar.f1942b = null;
            }
            D d2 = (D) aVar.f1944d;
            if (d2 != null) {
                Object[] objArr = d2.f2939b;
                long[] jArr = d2.f2938a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    while (true) {
                        long j2 = jArr[i2];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i2 != length) {
                                break;
                                break;
                            }
                            i2++;
                        } else {
                            int i3 = 8 - ((~(i2 - length)) >>> 31);
                            for (int i4 = 0; i4 < i3; i4++) {
                                if ((255 & j2) < 128) {
                                    c cVar2 = (c) objArr[(i2 << 3) + i4];
                                    cVar2.f1961p--;
                                    cVar2.b();
                                }
                                j2 >>= 8;
                            }
                            if (i3 != 8) {
                                break;
                            } else if (i2 != length) {
                                break;
                            } else {
                                i2++;
                            }
                        }
                    }
                }
                d2.b();
            }
            this.f1947a.f1971c.discardDisplayList();
        }
    }

    public final C c() {
        C a2;
        C c2 = this.f1956k;
        C0101h c0101h = this.f1957l;
        if (c2 != null) {
            return c2;
        }
        if (c0101h != null) {
            z zVar = new z(c0101h);
            this.f1956k = zVar;
            return zVar;
        }
        long jQ = w.Q(this.f1965t);
        long j2 = this.f1953h;
        long j3 = this.f1954i;
        if (j3 != 9205357640488583168L) {
            jQ = j3;
        }
        float fD = U.c.d(j2);
        float fE = U.c.e(j2);
        float fD2 = U.f.d(jQ) + fD;
        float fB = U.f.b(jQ) + fE;
        float f = this.f1955j;
        if (f > 0.0f) {
            long jC = p004b0.c.c(f, f);
            long jC2 = p004b0.c.c(U.a.b(jC), U.a.c(jC));
            a2 = new B(new U.e(fD, fE, fD2, fB, jC2, jC2, jC2, jC2));
        } else {
            a2 = new A(new U.d(fD, fE, fD2, fB));
        }
        this.f1956k = a2;
        return a2;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x00c8 A[LOOP:0: B:22:0x008c->B:32:0x00c8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:41:0x00ca A[EDGE_INSN: B:41:0x00ca->B:33:0x00ca BREAK  A[LOOP:0: B:22:0x008c->B:32:0x00c8], SYNTHETIC] */
    public final void d() {
        a aVar = this.f1962q;
        aVar.f1943c = (c) aVar.f1942b;
        D d2 = (D) aVar.f1944d;
        if (d2 != null && d2.h()) {
            D d3 = (D) aVar.f1945e;
            if (d3 == null) {
                int i2 = p023j.G.f2945a;
                d3 = new D();
                aVar.f1945e = d3;
            }
            d3.i(d2);
            d2.b();
        }
        aVar.f1941a = true;
        E0.b bVar = this.f1948b;
        j jVar = this.f1949c;
        G g2 = this.f1951e;
        d dVar = this.f1947a;
        X.b bVar2 = dVar.f1970b;
        RenderNode renderNode = dVar.f1971c;
        RecordingCanvas recordingCanvasBeginRecording = renderNode.beginRecording();
        try {
            i iVar = dVar.f1969a;
            C0095b c0095b = (C0095b) iVar.f33e;
            Canvas canvas = c0095b.f1748a;
            c0095b.f1748a = recordingCanvasBeginRecording;
            o oVar = bVar2.f1931e;
            oVar.p(bVar);
            oVar.q(jVar);
            oVar.f41b = this;
            oVar.r(dVar.f1972d);
            oVar.o(c0095b);
            g2.j(bVar2);
            ((C0095b) iVar.f33e).f1748a = canvas;
            renderNode.endRecording();
            aVar.f1941a = false;
            c cVar = (c) aVar.f1943c;
            if (cVar != null) {
                cVar.f1961p--;
                cVar.b();
            }
            D d4 = (D) aVar.f1945e;
            if (d4 == null || !d4.h()) {
                return;
            }
            Object[] objArr = d4.f2939b;
            long[] jArr = d4.f2938a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i3 = 0;
                while (true) {
                    long j2 = jArr[i3];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i3 != length) {
                            break;
                            break;
                        }
                        i3++;
                    } else {
                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                        for (int i5 = 0; i5 < i4; i5++) {
                            if ((255 & j2) < 128) {
                                c cVar2 = (c) objArr[(i3 << 3) + i5];
                                cVar2.f1961p--;
                                cVar2.b();
                            }
                            j2 >>= 8;
                        }
                        if (i4 != 8) {
                            break;
                        } else if (i3 != length) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
            }
            d4.b();
        } catch (Throwable th) {
            renderNode.endRecording();
            throw th;
        }
    }

    public final void e(long j2, long j3, float f) {
        if (U.c.b(this.f1953h, j2) && U.f.a(this.f1954i, j3) && this.f1955j == f && this.f1957l == null) {
            return;
        }
        this.f1956k = null;
        this.f1957l = null;
        this.f1952g = true;
        this.f1959n = false;
        this.f1953h = j2;
        this.f1954i = j3;
        this.f1955j = f;
        a();
    }
}
