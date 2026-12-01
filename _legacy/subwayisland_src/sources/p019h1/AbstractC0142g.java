package p019h1;

import C.AbstractC0026n;
import C.AbstractC0040u0;
import C.C0005c0;
import C.C0006d;
import C.C0024m;
import C.C0046x0;
import C.InterfaceC0017i0;
import C.InterfaceC0038t0;
import C.Y0;
import C.r;
import K.a;
import K.f;
import O.b;
import O.g;
import O.l;
import O.o;
import V.AbstractC0106m;
import V.y;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.widget.FrameLayout;
import android.widget.RemoteViews;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.c;
import com.subwayisland.ui.MainActivity;
import java.text.SimpleDateFormat;
import java.util.List;
import p016g1.AbstractC0129c;
import p016g1.C0128b;
import p016g1.H;
import p016g1.I;
import p016g1.p;
import p018h0.n;
import p024j0.C0169d;
import p024j0.C0170e;
import p024j0.C0175j;
import p024j0.InterfaceC0171f;
import p025j1.h;
import p027k0.X;
import p028k1.w;
import p042r.AbstractC0313b;
import p042r.AbstractC0320i;
import p042r.C;
import p042r.C0316e;
import p042r.D;
import p042r.E;
import p042r.m;
import p042r.q;
import p042r.s;
import p045s0.F;
import p048u.d;
import p048u.e;
import p058z.AbstractC0369k;
import p058z.C0367i;
import p058z.G;
import p058z.L;
import p058z.M;
import p058z.v;
import w1.i;

/* JADX INFO: renamed from: h1.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0142g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f2849a = {-1834965, -16734640, -14548, -7453523, -6267211, -16733795, -687584, -16750900, -11549705, -3889969, -7727816, -16734065, -1075761, -6381922, -4873366, -6761016, -4420417};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f2850b = {-16733795, -11549705, -8497214, -14244198, -10720320, -10044566};

    public static final void a(a aVar, r rVar, int i2) {
        int i3;
        rVar.R(-248623754);
        if ((i2 & 6) == 0) {
            i3 = (rVar.h(aVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i3 & 3) == 2 && rVar.y()) {
            rVar.L();
        } else {
            o oVarB = androidx.compose.foundation.a.b(w.r(c.f2112a, e.a(18)), ((C0367i) rVar.k(AbstractC0369k.f5664a)).f5641p, AbstractC0106m.f1767a);
            n nVarE = m.e(b.f1522d, false);
            int i4 = rVar.f507N;
            InterfaceC0038t0 interfaceC0038t0M = rVar.m();
            o oVarD = O.a.d(rVar, oVarB);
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
            if (rVar.f506M || !i.a(rVar.H(), Integer.valueOf(i4))) {
                AbstractC0026n.k(i4, rVar, i4, c0169d);
            }
            C0006d.L(rVar, oVarD, C0170e.f3193c);
            aVar.g(rVar, Integer.valueOf(i3 & 14));
            rVar.q(true);
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new C0152q(i2, 0, aVar);
        }
    }

    public static final void b(final C0155u c0155u, final v1.a aVar, final v1.a aVar2, final v1.a aVar3, r rVar, final int i2) {
        int i3;
        i.e(c0155u, "state");
        i.e(aVar, "onRefresh");
        i.e(aVar2, "onCopy");
        i.e(aVar3, "onBack");
        rVar.R(1059999348);
        if ((i2 & 6) == 0) {
            i3 = (rVar.f(c0155u) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.h(aVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.h(aVar2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= rVar.h(aVar3) ? 2048 : 1024;
        }
        int i4 = i3;
        if ((i4 & 1171) == 1170 && rVar.y()) {
            rVar.L();
        } else {
            l lVar = l.f1545a;
            FillElement fillElement = c.f2113b;
            long j2 = v.c(rVar).f5639n;
            A0.n nVar = AbstractC0106m.f1767a;
            o oVarB = androidx.compose.foundation.a.b(fillElement, j2, nVar);
            s sVarA = q.a(AbstractC0320i.f4630b, rVar, 0);
            int i5 = rVar.f507N;
            InterfaceC0038t0 interfaceC0038t0M = rVar.m();
            o oVarD = O.a.d(rVar, oVarB);
            InterfaceC0171f.f3196c.getClass();
            C0175j c0175j = C0170e.f3192b;
            rVar.S();
            if (rVar.f506M) {
                rVar.l(c0175j);
            } else {
                rVar.b0();
            }
            C0169d c0169d = C0170e.f3195e;
            C0006d.L(rVar, sVarA, c0169d);
            C0169d c0169d2 = C0170e.f3194d;
            C0006d.L(rVar, interfaceC0038t0M, c0169d2);
            C0169d c0169d3 = C0170e.f;
            if (rVar.f506M || !i.a(rVar.H(), Integer.valueOf(i5))) {
                AbstractC0026n.k(i5, rVar, i5, c0169d3);
            }
            C0169d c0169d4 = C0170e.f3193c;
            C0006d.L(rVar, oVarD, c0169d4);
            float f = 10;
            float f2 = 16;
            o oVarE = androidx.compose.foundation.layout.b.e(androidx.compose.foundation.a.b(c.f2112a, v.c(rVar).f5641p, nVar), 18, f2, f, f);
            D dA = C.a(AbstractC0320i.f4629a, b.f1531n, rVar, 48);
            int i6 = rVar.f507N;
            InterfaceC0038t0 interfaceC0038t0M2 = rVar.m();
            o oVarD2 = O.a.d(rVar, oVarE);
            rVar.S();
            if (rVar.f506M) {
                rVar.l(c0175j);
            } else {
                rVar.b0();
            }
            C0006d.L(rVar, dA, c0169d);
            C0006d.L(rVar, interfaceC0038t0M2, c0169d2);
            if (rVar.f506M || !i.a(rVar.H(), Integer.valueOf(i6))) {
                AbstractC0026n.k(i6, rVar, i6, c0169d3);
            }
            C0006d.L(rVar, oVarD2, c0169d4);
            Y0 y1 = M.f5581a;
            G.b("日志", null, v.c(rVar).f5642q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((L) rVar.k(y1)).f, rVar, 6, 0, 65530);
            AbstractC0313b.a(rVar, E.a());
            boolean z2 = c0155u.f2885a;
            e("刷新", !z2, aVar, rVar, ((i4 << 3) & 896) | 6, 0);
            e("复制反馈", false, aVar2, rVar, (i4 & 896) | 6, 2);
            e("返回", false, aVar3, rVar, ((i4 >> 3) & 896) | 6, 2);
            rVar.q(true);
            v.b(null, (float) 0.7d, v.c(rVar).f5617B, rVar, 48, 1);
            o oVarC = androidx.compose.foundation.layout.b.c(p032m1.b.l(fillElement, p032m1.b.k(rVar)), f2, 14);
            float f3 = 12;
            s sVarA2 = q.a(new C0316e(f3), rVar, 6);
            int i7 = rVar.f507N;
            InterfaceC0038t0 interfaceC0038t0M3 = rVar.m();
            o oVarD3 = O.a.d(rVar, oVarC);
            rVar.S();
            if (rVar.f506M) {
                rVar.l(c0175j);
            } else {
                rVar.b0();
            }
            C0006d.L(rVar, sVarA2, c0169d);
            C0006d.L(rVar, interfaceC0038t0M3, c0169d2);
            if (rVar.f506M || !i.a(rVar.H(), Integer.valueOf(i7))) {
                AbstractC0026n.k(i7, rVar, i7, c0169d3);
            }
            C0006d.L(rVar, oVarD3, c0169d4);
            float f4 = 4;
            G.b(z2 ? "正在读取（首次可能弹 root 授权）…" : c0155u.f2886b, androidx.compose.foundation.layout.b.f(lVar, f4, 0.0f, 0.0f, 0.0f, 14), v.c(rVar).f5644s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((L) rVar.k(y1)).f5577l, rVar, 48, 0, 65528);
            rVar.Q(162003551);
            if (!E1.i.o0(c0155u.f2887c)) {
                a(f.b(-821396136, new C0154t(c0155u, 1), rVar), rVar, 6);
            }
            rVar.q(false);
            a(f.b(1974650429, new C0154t(c0155u, 3), rVar), rVar, 6);
            G.b("复制的内容 = 环境 + 运行状态 + 本机日志 + 系统日志", androidx.compose.foundation.layout.b.f(lVar, f4, 0.0f, 0.0f, f3, 6), v.c(rVar).f5644s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((L) rVar.k(y1)).f5577l, rVar, 54, 0, 65528);
            rVar.q(true);
            rVar.q(true);
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new v1.e() { // from class: h1.p
                @Override // v1.e
                public final Object g(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    AbstractC0142g.b(c0155u, aVar, aVar2, aVar3, (r) obj, C0006d.O(i2 | 1));
                    return p025j1.l.f3281a;
                }
            };
        }
    }

    public static final void c(final String str, final boolean z2, final v1.a aVar, r rVar, final int i2) {
        int i3;
        rVar.R(-1100357260);
        if ((i2 & 6) == 0) {
            i3 = (rVar.f(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.g(z2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.h(aVar) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && rVar.y()) {
            rVar.L();
        } else {
            F f = ((L) rVar.k(M.f5581a)).f5579n;
            rVar.Q(-1512837460);
            long j2 = z2 ? p022i1.a.f : ((C0367i) rVar.k(AbstractC0369k.f5664a)).f5644s;
            rVar.q(false);
            l lVar = l.f1545a;
            d dVar = e.f4948a;
            p048u.c cVar = new p048u.c(50);
            G.b(str, androidx.compose.foundation.layout.b.c(androidx.compose.foundation.a.d(androidx.compose.foundation.a.b(w.r(lVar, new d(cVar, cVar, cVar, cVar)), z2 ? V.q.b(0.22f, p022i1.a.f2912a) : V.q.f, AbstractC0106m.f1767a), false, null, aVar, 7), 12, 6), j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, f, rVar, i3 & 14, 0, 65528);
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new v1.e() { // from class: h1.d
                @Override // v1.e
                public final Object g(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iO = C0006d.O(i2 | 1);
                    AbstractC0142g.c(str, z2, aVar, (r) obj, iO);
                    return p025j1.l.f3281a;
                }
            };
        }
    }

    public static final void d(o oVar, r rVar, int i2) {
        Object objK;
        boolean z2;
        Object obj;
        o oVar2;
        rVar.R(-1929617028);
        if (((i2 | 6) & 3) == 2 && rVar.y()) {
            rVar.L();
            oVar2 = oVar;
        } else {
            l lVar = l.f1545a;
            Context context = (Context) rVar.k(X.f3447b);
            rVar.Q(-1387853537);
            Object objH = rVar.H();
            Object obj2 = C0024m.f475a;
            C0005c0 c0005c0 = C0005c0.f448i;
            Object obj3 = objH;
            if (objH == obj2) {
                Object objE = C0006d.E(Boolean.FALSE, c0005c0);
                rVar.Y(objE);
                obj3 = objE;
            }
            final InterfaceC0017i0 interfaceC0017i0 = (InterfaceC0017i0) obj3;
            rVar.q(false);
            rVar.Q(-1387851873);
            Object objH2 = rVar.H();
            Object obj4 = objH2;
            if (objH2 == obj2) {
                Object objE2 = C0006d.E(Boolean.FALSE, c0005c0);
                rVar.Y(objE2);
                obj4 = objE2;
            }
            final InterfaceC0017i0 interfaceC0017i1 = (InterfaceC0017i0) obj4;
            rVar.q(false);
            boolean zBooleanValue = ((Boolean) interfaceC0017i0.getValue()).booleanValue();
            rVar.Q(-1387850209);
            boolean zG = rVar.g(zBooleanValue);
            Object objH3 = rVar.H();
            if (zG || objH3 == obj2) {
                boolean zBooleanValue2 = ((Boolean) interfaceC0017i0.getValue()).booleanValue();
                List listY = zBooleanValue2 ? p028k1.m.Y("中山北路", "曹家渡", "静安寺", "南京西路", "人民广场", "外滩") : p028k1.m.Y("莘庄", "外环路", "莲花路", "锦江乐园", "上海南站", "漕宝路", "上海体育馆", "徐家汇", "衡山路", "常熟路", "陕西南路", "黄陂南路", "人民广场", "新闸路", "汉中路", "上海火车站", "中山北路", "延长路");
                int i3 = zBooleanValue2 ? 2 : 12;
                int i4 = i3 + 1;
                Object pVar = new p(zBooleanValue2 ? "com.baidu.BaiduMap" : "com.autonavi.minimap", zBooleanValue2 ? "123路" : "1号线", (String) p028k1.l.i0(i4, listY), (String) p028k1.l.l0(listY), Integer.valueOf((listY.size() - 1) - i3), Integer.valueOf(zBooleanValue2 ? 8 : 12), null, Integer.valueOf(listY.size()), Integer.valueOf((i4 * 100) / listY.size()), zBooleanValue2 ? H.f2591e : H.f2590d, zBooleanValue2 ? null : "2号线", zBooleanValue2 ? null : "人民广场", zBooleanValue2 ? null : 320, zBooleanValue2 ? null : 4, null, null, null, false, 0L, "preview", listY, Integer.valueOf(i3), 507968);
                rVar.Y(pVar);
                objH3 = pVar;
            }
            final p pVar2 = (p) objH3;
            rVar.q(false);
            rVar.Q(-1387847108);
            Object objH4 = rVar.H();
            Object obj5 = objH4;
            if (objH4 == obj2) {
                try {
                    objK = PendingIntent.getActivity(context, 39425, new Intent(context, (Class<?>) MainActivity.class).addFlags(268435456), 201326592);
                } catch (Throwable th) {
                    objK = p000a.a.k(th);
                }
                Object obj6 = (PendingIntent) (objK instanceof h ? null : objK);
                rVar.Y(obj6);
                obj5 = obj6;
            }
            final PendingIntent pendingIntent = (PendingIntent) obj5;
            rVar.q(false);
            s sVarA = q.a(AbstractC0320i.f4630b, rVar, 0);
            int i5 = rVar.f507N;
            InterfaceC0038t0 interfaceC0038t0M = rVar.m();
            o oVarD = O.a.d(rVar, lVar);
            InterfaceC0171f.f3196c.getClass();
            v1.a aVar = C0170e.f3192b;
            rVar.S();
            if (rVar.f506M) {
                rVar.l(aVar);
            } else {
                rVar.b0();
            }
            C0169d c0169d = C0170e.f3195e;
            C0006d.L(rVar, sVarA, c0169d);
            C0169d c0169d2 = C0170e.f3194d;
            C0006d.L(rVar, interfaceC0038t0M, c0169d2);
            C0169d c0169d3 = C0170e.f;
            if (rVar.f506M || !i.a(rVar.H(), Integer.valueOf(i5))) {
                AbstractC0026n.k(i5, rVar, i5, c0169d3);
            }
            C0169d c0169d4 = C0170e.f3193c;
            C0006d.L(rVar, oVarD, c0169d4);
            float f = 8;
            D dA = C.a(new C0316e(f), b.f1530m, rVar, 6);
            int i6 = rVar.f507N;
            InterfaceC0038t0 interfaceC0038t0M2 = rVar.m();
            o oVarD2 = O.a.d(rVar, lVar);
            rVar.S();
            if (rVar.f506M) {
                rVar.l(aVar);
            } else {
                rVar.b0();
            }
            C0006d.L(rVar, dA, c0169d);
            C0006d.L(rVar, interfaceC0038t0M2, c0169d2);
            if (rVar.f506M || !i.a(rVar.H(), Integer.valueOf(i6))) {
                AbstractC0026n.k(i6, rVar, i6, c0169d3);
            }
            C0006d.L(rVar, oVarD2, c0169d4);
            boolean z3 = !((Boolean) interfaceC0017i0.getValue()).booleanValue();
            rVar.Q(-1974988982);
            Object objH5 = rVar.H();
            if (objH5 == obj2) {
                z2 = false;
                final boolean z4 = false ? 1 : 0;
                Object obj7 = new v1.a() { // from class: h1.a
                    @Override // v1.a
                    public final Object d() {
                        switch (z4) {
                            case 0:
                                interfaceC0017i0.setValue(Boolean.FALSE);
                                break;
                            case 1:
                                interfaceC0017i0.setValue(Boolean.TRUE);
                                break;
                            case 2:
                                interfaceC0017i0.setValue(Boolean.FALSE);
                                break;
                            default:
                                interfaceC0017i0.setValue(Boolean.TRUE);
                                break;
                        }
                        return p025j1.l.f3281a;
                    }
                };
                rVar.Y(obj7);
                obj = obj7;
            } else {
                z2 = false;
                obj = objH5;
            }
            rVar.q(z2);
            c("地铁", z3, (v1.a) obj, rVar, 390);
            boolean zBooleanValue3 = ((Boolean) interfaceC0017i0.getValue()).booleanValue();
            rVar.Q(-1974987351);
            Object objH6 = rVar.H();
            Object obj8 = objH6;
            if (objH6 == obj2) {
                final int i7 = 1;
                Object obj9 = new v1.a() { // from class: h1.a
                    @Override // v1.a
                    public final Object d() {
                        switch (i7) {
                            case 0:
                                interfaceC0017i0.setValue(Boolean.FALSE);
                                break;
                            case 1:
                                interfaceC0017i0.setValue(Boolean.TRUE);
                                break;
                            case 2:
                                interfaceC0017i0.setValue(Boolean.FALSE);
                                break;
                            default:
                                interfaceC0017i0.setValue(Boolean.TRUE);
                                break;
                        }
                        return p025j1.l.f3281a;
                    }
                };
                rVar.Y(obj9);
                obj8 = obj9;
            }
            rVar.q(false);
            c("公交", zBooleanValue3, (v1.a) obj8, rVar, 390);
            float f2 = 6;
            AbstractC0313b.a(rVar, c.h(f2));
            boolean z5 = !((Boolean) interfaceC0017i1.getValue()).booleanValue();
            rVar.Q(-1974984340);
            Object objH7 = rVar.H();
            Object obj10 = objH7;
            if (objH7 == obj2) {
                final int i8 = 2;
                Object obj11 = new v1.a() { // from class: h1.a
                    @Override // v1.a
                    public final Object d() {
                        switch (i8) {
                            case 0:
                                interfaceC0017i1.setValue(Boolean.FALSE);
                                break;
                            case 1:
                                interfaceC0017i1.setValue(Boolean.TRUE);
                                break;
                            case 2:
                                interfaceC0017i1.setValue(Boolean.FALSE);
                                break;
                            default:
                                interfaceC0017i1.setValue(Boolean.TRUE);
                                break;
                        }
                        return p025j1.l.f3281a;
                    }
                };
                rVar.Y(obj11);
                obj10 = obj11;
            }
            rVar.q(false);
            c("深色", z5, (v1.a) obj10, rVar, 390);
            boolean zBooleanValue4 = ((Boolean) interfaceC0017i1.getValue()).booleanValue();
            rVar.Q(-1974982581);
            Object objH8 = rVar.H();
            Object obj12 = objH8;
            if (objH8 == obj2) {
                final int i9 = 3;
                Object obj13 = new v1.a() { // from class: h1.a
                    @Override // v1.a
                    public final Object d() {
                        switch (i9) {
                            case 0:
                                interfaceC0017i1.setValue(Boolean.FALSE);
                                break;
                            case 1:
                                interfaceC0017i1.setValue(Boolean.TRUE);
                                break;
                            case 2:
                                interfaceC0017i1.setValue(Boolean.FALSE);
                                break;
                            default:
                                interfaceC0017i1.setValue(Boolean.TRUE);
                                break;
                        }
                        return p025j1.l.f3281a;
                    }
                };
                rVar.Y(obj13);
                obj12 = obj13;
            }
            rVar.q(false);
            c("浅色", zBooleanValue4, (v1.a) obj12, rVar, 390);
            rVar.q(true);
            float f3 = 10;
            AbstractC0313b.a(rVar, c.b(lVar, f3));
            y yVarK = ((Boolean) interfaceC0017i1.getValue()).booleanValue() ? A0.n.k(p028k1.m.Y(new V.q(AbstractC0106m.c(4294441210L)), new V.q(AbstractC0106m.c(4293783539L)))) : A0.n.k(p028k1.m.Y(new V.q(AbstractC0106m.c(4279638047L)), new V.q(AbstractC0106m.c(4278979858L))));
            FillElement fillElement = c.f2112a;
            float f4 = 4;
            o oVarC = androidx.compose.foundation.layout.b.c(androidx.compose.foundation.a.a(w.r(fillElement, e.a(26)), yVarK), 2, f4);
            g gVar = b.f1522d;
            n nVarE = m.e(gVar, false);
            int i10 = rVar.f507N;
            InterfaceC0038t0 interfaceC0038t0M3 = rVar.m();
            o oVarD3 = O.a.d(rVar, oVarC);
            rVar.S();
            if (rVar.f506M) {
                rVar.l(aVar);
            } else {
                rVar.b0();
            }
            C0006d.L(rVar, nVarE, c0169d);
            C0006d.L(rVar, interfaceC0038t0M3, c0169d2);
            if (rVar.f506M || !i.a(rVar.H(), Integer.valueOf(i10))) {
                AbstractC0026n.k(i10, rVar, i10, c0169d3);
            }
            C0006d.L(rVar, oVarD3, c0169d4);
            rVar.Q(-1974961646);
            Object objH9 = rVar.H();
            Object obj14 = objH9;
            if (objH9 == obj2) {
                Object bVar = new com.subwayisland.map.b(7);
                rVar.Y(bVar);
                obj14 = bVar;
            }
            v1.c cVar = (v1.c) obj14;
            rVar.q(false);
            rVar.Q(-1974959234);
            boolean zH = rVar.h(pVar2) | rVar.h(pendingIntent);
            Object objH10 = rVar.H();
            Object obj15 = objH10;
            if (zH || objH10 == obj2) {
                Object obj16 = new v1.c() { // from class: h1.b
                    @Override // v1.c
                    public final Object j(Object obj17) {
                        Object objK2;
                        Object objK3;
                        InterfaceC0017i0 interfaceC0017i2 = interfaceC0017i1;
                        FrameLayout frameLayout = (FrameLayout) obj17;
                        i.e(frameLayout, "box");
                        frameLayout.removeAllViews();
                        try {
                            boolean zBooleanValue5 = ((Boolean) interfaceC0017i2.getValue()).booleanValue();
                            p pVar3 = pVar2;
                            PendingIntent pendingIntent2 = pendingIntent;
                            if (zBooleanValue5) {
                                SimpleDateFormat simpleDateFormat = AbstractC0129c.f2612a;
                                Context context2 = frameLayout.getContext();
                                i.d(context2, "getContext(...)");
                                i.e(pVar3, "state");
                                objK2 = AbstractC0129c.a(context2, pVar3, pendingIntent2, true);
                            } else {
                                SimpleDateFormat simpleDateFormat2 = AbstractC0129c.f2612a;
                                Context context3 = frameLayout.getContext();
                                i.d(context3, "getContext(...)");
                                i.e(pVar3, "state");
                                objK2 = AbstractC0129c.a(context3, pVar3, pendingIntent2, false);
                            }
                        } catch (Throwable th2) {
                            objK2 = p000a.a.k(th2);
                        }
                        Throwable thA = p025j1.i.a(objK2);
                        if (thA != null) {
                            I.b("PRE-01", "build_fail", thA);
                        }
                        if (objK2 instanceof h) {
                            objK2 = null;
                        }
                        RemoteViews remoteViews = (RemoteViews) objK2;
                        p025j1.l lVar2 = p025j1.l.f3281a;
                        if (remoteViews != null) {
                            try {
                                frameLayout.addView(remoteViews.apply(frameLayout.getContext(), frameLayout), new FrameLayout.LayoutParams(-1, -2));
                                objK3 = lVar2;
                            } catch (Throwable th3) {
                                objK3 = p000a.a.k(th3);
                            }
                            Throwable thA2 = p025j1.i.a(objK3);
                            if (thA2 != null) {
                                I.b("PRE-02", "apply_fail", thA2);
                            }
                        }
                        return lVar2;
                    }
                };
                rVar.Y(obj16);
                obj15 = obj16;
            }
            rVar.q(false);
            androidx.compose.ui.viewinterop.a.a(cVar, fillElement, (v1.c) obj15, rVar, 54, 0);
            rVar.q(true);
            AbstractC0313b.a(rVar, c.b(lVar, f3));
            AbstractC0040u0 abstractC0040u0 = M.f5581a;
            F f5 = ((L) rVar.k(abstractC0040u0)).f5579n;
            AbstractC0040u0 abstractC0040u1 = AbstractC0369k.f5664a;
            G.b("折叠态（rv.fullAod）", null, ((C0367i) rVar.k(abstractC0040u1)).f5644s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, f5, rVar, 6, 0, 65530);
            AbstractC0313b.a(rVar, c.b(lVar, f2));
            o oVarC2 = androidx.compose.foundation.layout.b.c(androidx.compose.foundation.a.b(w.r(lVar, e.a(22)), AbstractC0106m.c(((Boolean) interfaceC0017i1.getValue()).booleanValue() ? 4294112245L : 4279374873L), AbstractC0106m.f1767a), f2, f4);
            n nVarE2 = m.e(gVar, false);
            int i11 = rVar.f507N;
            InterfaceC0038t0 interfaceC0038t0M4 = rVar.m();
            o oVarD4 = O.a.d(rVar, oVarC2);
            rVar.S();
            if (rVar.f506M) {
                rVar.l(aVar);
            } else {
                rVar.b0();
            }
            C0006d.L(rVar, nVarE2, c0169d);
            C0006d.L(rVar, interfaceC0038t0M4, c0169d2);
            if (rVar.f506M || !i.a(rVar.H(), Integer.valueOf(i11))) {
                AbstractC0026n.k(i11, rVar, i11, c0169d3);
            }
            C0006d.L(rVar, oVarD4, c0169d4);
            rVar.Q(-1974915182);
            Object objH11 = rVar.H();
            Object obj17 = objH11;
            if (objH11 == obj2) {
                Object bVar2 = new com.subwayisland.map.b(8);
                rVar.Y(bVar2);
                obj17 = bVar2;
            }
            v1.c cVar2 = (v1.c) obj17;
            rVar.q(false);
            rVar.Q(-1974913273);
            boolean zH2 = rVar.h(pVar2);
            Object objH12 = rVar.H();
            Object obj18 = objH12;
            if (zH2 || objH12 == obj2) {
                Object obj19 = new v1.c() { // from class: h1.c
                    @Override // v1.c
                    public final Object j(Object obj20) {
                        Object objK2;
                        p pVar3 = pVar2;
                        FrameLayout frameLayout = (FrameLayout) obj20;
                        p025j1.l lVar2 = p025j1.l.f3281a;
                        i.e(frameLayout, "box");
                        frameLayout.removeAllViews();
                        try {
                            SimpleDateFormat simpleDateFormat = AbstractC0129c.f2612a;
                            Context context2 = frameLayout.getContext();
                            i.d(context2, "getContext(...)");
                            frameLayout.addView(AbstractC0129c.b(context2, pVar3).apply(frameLayout.getContext(), frameLayout));
                            objK2 = lVar2;
                        } catch (Throwable th2) {
                            objK2 = p000a.a.k(th2);
                        }
                        Throwable thA = p025j1.i.a(objK2);
                        if (thA != null) {
                            I.b("PRE-03", "collapsed_fail", thA);
                        }
                        return lVar2;
                    }
                };
                rVar.Y(obj19);
                obj18 = obj19;
            }
            rVar.q(false);
            androidx.compose.ui.viewinterop.a.a(cVar2, null, (v1.c) obj18, rVar, 6, 2);
            rVar.q(true);
            AbstractC0313b.a(rVar, c.b(lVar, f));
            List list = C0128b.f2601a;
            G.b(C0128b.f2610k ? "当前走自定义通道：岛上就是上面这张卡。地铁样例带换乘步行段，轨道右侧的虚线小人就是它" : "「灵动岛展开卡」已关闭，岛上走系统出行模板；上面这张卡不会出现", androidx.compose.foundation.layout.b.f(lVar, f4, 0.0f, 0.0f, 0.0f, 14), ((C0367i) rVar.k(abstractC0040u1)).f5644s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((L) rVar.k(abstractC0040u0)).f5577l, rVar, 48, 0, 65528);
            rVar.q(true);
            oVar2 = lVar;
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new C0152q(i2, 2, oVar2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:25:0x0047  */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:34:0x0060  */
    /* JADX WARN: Code duplicated, block: B:36:0x0063  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:40:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x0087  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:55:0x0115  */
    /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:34:0x0060, please report this as an issue */
    public static final void e(final String str, boolean z2, final v1.a aVar, r rVar, final int i2, final int i3) {
        int i4;
        boolean z3;
        boolean z4;
        long jB;
        boolean z5;
        Object objH;
        boolean z6;
        C0046x0 c0046x0S;
        int i5;
        rVar.R(-125897561);
        if ((i2 & 6) == 0) {
            i4 = (rVar.f(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i6 = i3 & 2;
        if (i6 == 0) {
            if ((i2 & 48) == 0) {
                z3 = z2;
                i4 |= rVar.g(z3) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                if (rVar.h(aVar)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i4 |= i5;
            }
            if ((i4 & 147) == 146 || !rVar.y()) {
                if (i6 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                long jW = p000a.a.w(14);
                p055x0.l lVar = p055x0.l.f5370g;
                if (z4) {
                    rVar.Q(-1415432153);
                    jB = ((C0367i) rVar.k(AbstractC0369k.f5664a)).f5627a;
                    rVar.q(false);
                } else {
                    rVar.Q(-1415430094);
                    jB = V.q.b(0.5f, ((C0367i) rVar.k(AbstractC0369k.f5664a)).f5644s);
                    rVar.q(false);
                }
                long j2 = jB;
                o oVarR = w.r(l.f1545a, e.a(9));
                rVar.Q(-1415425811);
                z5 = (i4 & 896) == 256;
                objH = rVar.H();
                if (z5 || objH == C0024m.f475a) {
                    objH = new r(aVar, 0);
                    rVar.Y(objH);
                }
                rVar.q(false);
                z6 = z4;
                G.b(str, androidx.compose.foundation.layout.b.c(androidx.compose.foundation.a.d(oVarR, z4, null, (v1.a) objH, 6), 10, 6), j2, jW, null, lVar, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, rVar, (i4 & 14) | 199680, 0, 131024);
            } else {
                rVar.L();
                z6 = z3;
            }
            c0046x0S = rVar.s();
            if (c0046x0S != null) {
                final boolean z7 = z6;
                c0046x0S.f578d = new v1.e() { // from class: h1.s
                    @Override // v1.e
                    public final Object g(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iO = C0006d.O(i2 | 1);
                        String str2 = str;
                        v1.a aVar2 = aVar;
                        AbstractC0142g.e(str2, z7, aVar2, (r) obj, iO, i3);
                        return p025j1.l.f3281a;
                    }
                };
            }
        }
        i4 |= 48;
        z3 = z2;
        if ((i2 & 384) == 0) {
            if (rVar.h(aVar)) {
                i5 = 256;
            } else {
                i5 = 128;
            }
            i4 |= i5;
        }
        if ((i4 & 147) == 146) {
            if (i6 != 0) {
                z4 = true;
            } else {
                z4 = z3;
            }
            long jW2 = p000a.a.w(14);
            p055x0.l lVar2 = p055x0.l.f5370g;
            if (z4) {
                rVar.Q(-1415432153);
                jB = ((C0367i) rVar.k(AbstractC0369k.f5664a)).f5627a;
                rVar.q(false);
            } else {
                rVar.Q(-1415430094);
                jB = V.q.b(0.5f, ((C0367i) rVar.k(AbstractC0369k.f5664a)).f5644s);
                rVar.q(false);
            }
            long j3 = jB;
            o oVarR2 = w.r(l.f1545a, e.a(9));
            rVar.Q(-1415425811);
            if ((i4 & 896) == 256) {
            }
            objH = rVar.H();
            if (z5) {
                objH = new r(aVar, 0);
                rVar.Y(objH);
            } else {
                objH = new r(aVar, 0);
                rVar.Y(objH);
            }
            rVar.q(false);
            z6 = z4;
            G.b(str, androidx.compose.foundation.layout.b.c(androidx.compose.foundation.a.d(oVarR2, z4, null, (v1.a) objH, 6), 10, 6), j3, jW2, null, lVar2, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, rVar, (i4 & 14) | 199680, 0, 131024);
        } else {
            if (i6 != 0) {
                z4 = true;
            } else {
                z4 = z3;
            }
            long jW3 = p000a.a.w(14);
            p055x0.l lVar3 = p055x0.l.f5370g;
            if (z4) {
                rVar.Q(-1415432153);
                jB = ((C0367i) rVar.k(AbstractC0369k.f5664a)).f5627a;
                rVar.q(false);
            } else {
                rVar.Q(-1415430094);
                jB = V.q.b(0.5f, ((C0367i) rVar.k(AbstractC0369k.f5664a)).f5644s);
                rVar.q(false);
            }
            long j4 = jB;
            o oVarR3 = w.r(l.f1545a, e.a(9));
            rVar.Q(-1415425811);
            if ((i4 & 896) == 256) {
            }
            objH = rVar.H();
            if (z5) {
                objH = new r(aVar, 0);
                rVar.Y(objH);
            } else {
                objH = new r(aVar, 0);
                rVar.Y(objH);
            }
            rVar.q(false);
            z6 = z4;
            G.b(str, androidx.compose.foundation.layout.b.c(androidx.compose.foundation.a.d(oVarR3, z4, null, (v1.a) objH, 6), 10, 6), j4, jW3, null, lVar3, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, rVar, (i4 & 14) | 199680, 0, 131024);
        }
        c0046x0S = rVar.s();
        if (c0046x0S != null) {
            final boolean z8 = z6;
            c0046x0S.f578d = new v1.e() { // from class: h1.s
                @Override // v1.e
                public final Object g(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iO = C0006d.O(i2 | 1);
                    String str2 = str;
                    v1.a aVar2 = aVar;
                    AbstractC0142g.e(str2, z8, aVar2, (r) obj, iO, i3);
                    return p025j1.l.f3281a;
                }
            };
        }
    }

    public static int f(String str, H h2) {
        Integer numE0;
        i.e(h2, "mode");
        if (h2 == H.f2591e) {
            return -13722021;
        }
        if (str != null) {
            StringBuilder sb = new StringBuilder();
            int length = str.length();
            for (int i2 = 0; i2 < length; i2++) {
                char cCharAt = str.charAt(i2);
                if (Character.isDigit(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            String string = sb.toString();
            i.d(string, "toString(...)");
            numE0 = E1.p.e0(E1.i.z0(string, 2));
        } else {
            numE0 = null;
        }
        if (numE0 != null) {
            B1.d dVar = new B1.d(1, 17, 1);
            int iIntValue = numE0.intValue();
            if (1 <= iIntValue && iIntValue <= dVar.f262e) {
                return f2849a[numE0.intValue() - 1];
            }
        }
        if (str == null) {
            str = "";
        }
        boolean zO0 = E1.i.o0(str);
        int[] iArr = f2850b;
        if (zO0) {
            return iArr[0];
        }
        int iHashCode = str.hashCode();
        if (iHashCode < 0) {
            iHashCode = -iHashCode;
        }
        return iArr[iHashCode % 6];
    }
}
