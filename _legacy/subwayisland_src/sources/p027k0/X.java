package p027k0;

import C.AbstractC0040u0;
import C.C0005c0;
import C.C0006d;
import C.C0012g;
import C.C0024m;
import C.C0042v0;
import C.C0046x0;
import C.C0047y;
import C.D;
import C.G;
import C.InterfaceC0017i0;
import C.Y0;
import C.r;
import K.a;
import L.d;
import L.g;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import com.subwayisland.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import p003b.l;
import p005b1.e;
import p005b1.f;
import p037o0.b;
import v1.c;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final D f3446a = new D(C0005c0.f448i, Q.f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Y0 f3447b = new Y0(Q.f3403g);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Y0 f3448c = new Y0(Q.f3404h);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Y0 f3449d = new Y0(Q.f3405i);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Y0 f3450e = new Y0(Q.f3406j);
    public static final Y0 f = new Y0(Q.f3407k);

    public static final void a(C0234w c0234w, a aVar, r rVar, int i2) {
        boolean z2;
        rVar.R(1396852028);
        int i3 = (i2 & 6) == 0 ? (rVar.h(c0234w) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i3 |= rVar.h(aVar) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && rVar.y()) {
            rVar.L();
        } else {
            Context context = c0234w.getContext();
            Object objH = rVar.H();
            Object obj = C0024m.f475a;
            Object obj2 = objH;
            if (objH == obj) {
                Object objE = C0006d.E(new Configuration(context.getResources().getConfiguration()), C0005c0.f448i);
                rVar.Y(objE);
                obj2 = objE;
            }
            InterfaceC0017i0 interfaceC0017i0 = (InterfaceC0017i0) obj2;
            Object objH2 = rVar.H();
            Object obj3 = objH2;
            if (objH2 == obj) {
                Object s2 = new S(interfaceC0017i0, 0);
                rVar.Y(s2);
                obj3 = s2;
            }
            c0234w.setConfigurationChangeObserver((c) obj3);
            Object objH3 = rVar.H();
            Object obj4 = objH3;
            if (objH3 == obj) {
                Object c0198d0 = new C0198d0();
                rVar.Y(c0198d0);
                obj4 = c0198d0;
            }
            C0198d0 c0198d1 = (C0198d0) obj4;
            C0213l viewTreeOwners = c0234w.getViewTreeOwners();
            if (viewTreeOwners == null) {
                throw new IllegalStateException("Called when the ViewTreeOwnersAvailability is not yet in Available state");
            }
            Object objH4 = rVar.H();
            f fVar = viewTreeOwners.f3535b;
            if (objH4 == obj) {
                Object parent = c0234w.getParent();
                i.c(parent, "null cannot be cast to non-null type android.view.View");
                View view = (View) parent;
                Object tag = view.getTag(R.id.compose_view_saveable_id_tag);
                LinkedHashMap linkedHashMap = null;
                String strValueOf = tag instanceof String ? (String) tag : null;
                if (strValueOf == null) {
                    strValueOf = String.valueOf(view.getId());
                }
                String str = d.class.getSimpleName() + ':' + strValueOf;
                e eVar = (e) ((l) fVar).f2304g.f1672c;
                Bundle bundleA = eVar.a(str);
                if (bundleA != null) {
                    linkedHashMap = new LinkedHashMap();
                    for (String str2 : bundleA.keySet()) {
                        ArrayList parcelableArrayList = bundleA.getParcelableArrayList(str2);
                        i.c(parcelableArrayList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Any?>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Any?> }");
                        linkedHashMap.put(str2, parcelableArrayList);
                        bundleA = bundleA;
                    }
                }
                Y0 y1 = g.f1360a;
                L.e eVar2 = new L.e(linkedHashMap);
                try {
                    z2 = true;
                    eVar.b(str, new p003b.d(true ? 1 : 0, eVar2));
                } catch (IllegalArgumentException unused) {
                    z2 = false;
                }
                Object c0216m0 = new C0216m0(eVar2, new C0218n0(z2, eVar, str));
                rVar.Y(c0216m0);
                objH4 = c0216m0;
            }
            Object obj5 = (C0216m0) objH4;
            p025j1.l lVar = p025j1.l.f3281a;
            boolean zH = rVar.h(obj5);
            Object objH5 = rVar.H();
            Object obj6 = objH5;
            if (zH || objH5 == obj) {
                Object g2 = new G(15, obj5);
                rVar.Y(g2);
                obj6 = g2;
            }
            C0006d.c(lVar, (c) obj6, rVar);
            Configuration configuration = (Configuration) interfaceC0017i0.getValue();
            Object objH6 = rVar.H();
            Object obj7 = objH6;
            if (objH6 == obj) {
                Object aVar2 = new p037o0.a();
                rVar.Y(aVar2);
                obj7 = aVar2;
            }
            p037o0.a aVar3 = (p037o0.a) obj7;
            Object objH7 = rVar.H();
            Object obj8 = objH7;
            if (objH7 == obj) {
                Configuration configuration2 = new Configuration();
                if (configuration != null) {
                    configuration2.setTo(configuration);
                }
                rVar.Y(configuration2);
                obj8 = configuration2;
            }
            Configuration configuration3 = (Configuration) obj8;
            Object objH8 = rVar.H();
            Object obj9 = objH8;
            if (objH8 == obj) {
                Object v2 = new V(configuration3, aVar3);
                rVar.Y(v2);
                obj9 = v2;
            }
            V v3 = (V) obj9;
            boolean zH2 = rVar.h(context);
            Object objH9 = rVar.H();
            Object obj10 = objH9;
            if (zH2 || objH9 == obj) {
                Object c0012g = new C0012g(context, 9, v3);
                rVar.Y(c0012g);
                obj10 = c0012g;
            }
            C0006d.c(aVar3, (c) obj10, rVar);
            Object objH10 = rVar.H();
            Object obj11 = objH10;
            if (objH10 == obj) {
                Object bVar = new b();
                rVar.Y(bVar);
                obj11 = bVar;
            }
            b bVar2 = (b) obj11;
            Object objH11 = rVar.H();
            Object obj12 = objH11;
            if (objH11 == obj) {
                Object w2 = new W(bVar2);
                rVar.Y(w2);
                obj12 = w2;
            }
            W w3 = (W) obj12;
            boolean zH3 = rVar.h(context);
            Object objH12 = rVar.H();
            Object obj13 = objH12;
            if (zH3 || objH12 == obj) {
                Object c0012g2 = new C0012g(context, 10, w3);
                rVar.Y(c0012g2);
                obj13 = c0012g2;
            }
            C0006d.c(bVar2, (c) obj13, rVar);
            AbstractC0040u0 abstractC0040u0 = AbstractC0214l0.f3554t;
            C0006d.b(new C0042v0[]{f3446a.a((Configuration) interfaceC0017i0.getValue()), f3447b.a(context), X0.b.f1940a.a(viewTreeOwners.f3534a), f3450e.a(fVar), g.f1360a.a(obj5), f.a(c0234w.getView()), f3448c.a(aVar3), f3449d.a(bVar2), abstractC0040u0.a(Boolean.valueOf(((Boolean) rVar.k(abstractC0040u0)).booleanValue() | c0234w.getScrollCaptureInProgress$ui_release()))}, K.f.b(1471621628, new T(c0234w, c0198d1, aVar, 0), rVar), rVar, 56);
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new C0047y(i2, 3, c0234w, aVar);
        }
    }

    public static final void b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}
