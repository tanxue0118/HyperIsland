package androidx.lifecycle;

import android.app.Application;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.util.LinkedHashMap;
import java.util.Map;
import p033n.AbstractC0274s;

/* JADX INFO: loaded from: classes.dex */
public final class I extends w1.j implements v1.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2228e;
    public final /* synthetic */ p003b.l f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ I(p003b.l lVar, int i2) {
        super(0);
        this.f2228e = i2;
        this.f = lVar;
    }

    @Override // v1.a
    public final Object d() {
        Y0.b cVar;
        boolean zIsInstance;
        K k2;
        switch (this.f2228e) {
            case 0:
                p003b.l lVar = this.f;
                A0.i iVarC = lVar.c();
                if (lVar instanceof InterfaceC0117j) {
                    p003b.l lVar2 = lVar;
                    Y0.a aVar = Y0.a.f1994b;
                    w1.i.e(aVar, "initialExtras");
                    cVar = new Y0.c();
                    cVar.f1995a.putAll(aVar.f1995a);
                    Application application = lVar2.getApplication();
                    LinkedHashMap linkedHashMap = cVar.f1995a;
                    if (application != null) {
                        G g2 = M.f2238b;
                        Application application2 = lVar2.getApplication();
                        w1.i.d(application2, "application");
                        linkedHashMap.put(g2, application2);
                    }
                    linkedHashMap.put(H.f2225a, lVar2);
                    linkedHashMap.put(H.f2226b, lVar2);
                    Intent intent = lVar2.getIntent();
                    Bundle extras = intent != null ? intent.getExtras() : null;
                    if (extras != null) {
                        linkedHashMap.put(H.f2227c, extras);
                    }
                } else {
                    cVar = Y0.a.f1994b;
                }
                w1.i.e(cVar, "defaultCreationExtras");
                w1.d dVarA = w1.u.a(K.class);
                LinkedHashMap linkedHashMap2 = (LinkedHashMap) iVarC.f33e;
                K k3 = (K) linkedHashMap2.get("androidx.lifecycle.internal.SavedStateHandlesVM");
                Class clsH = dVarA.f5154a;
                w1.i.e(clsH, "jClass");
                Map map = w1.d.f5152b;
                w1.i.c(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
                Integer num = (Integer) map.get(clsH);
                if (num != null) {
                    zIsInstance = w1.w.e(num.intValue(), k3);
                } else {
                    if (clsH.isPrimitive()) {
                        clsH = AbstractC0274s.h(w1.u.a(clsH));
                    }
                    zIsInstance = clsH.isInstance(k3);
                }
                if (!zIsInstance) {
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    linkedHashMap3.putAll(cVar.f1995a);
                    linkedHashMap3.put(Z0.b.f2001a, "androidx.lifecycle.internal.SavedStateHandlesVM");
                    try {
                        try {
                            AbstractC0274s.g(dVarA);
                            k2 = new K();
                        } catch (AbstractMethodError unused) {
                            AbstractC0274s.g(dVarA);
                            k2 = new K();
                        }
                        k3 = k2;
                        K k4 = (K) linkedHashMap2.put("androidx.lifecycle.internal.SavedStateHandlesVM", k3);
                        if (k4 != null) {
                            k4.a();
                        }
                    } catch (AbstractMethodError unused2) {
                        AbstractC0274s.g(dVarA);
                        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
                    }
                    break;
                } else {
                    w1.i.c(k3, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel");
                }
                return k3;
            case 1:
                p003b.l lVar3 = this.f;
                return new L(lVar3.getApplication(), lVar3, lVar3.getIntent() != null ? lVar3.getIntent().getExtras() : null);
            case 2:
                this.f.reportFullyDrawn();
                return p025j1.l.f3281a;
            case 3:
                p003b.l lVar4 = this.f;
                return new p003b.m(lVar4.f2306i, new I(lVar4, 2));
            default:
                p003b.l lVar5 = this.f;
                p003b.s sVar = new p003b.s(new H0.a(6, lVar5));
                if (Build.VERSION.SDK_INT >= 33) {
                    if (w1.i.a(Looper.myLooper(), Looper.getMainLooper())) {
                        lVar5.getClass();
                        lVar5.f2302d.a(new p003b.f(sVar, lVar5));
                    } else {
                        new Handler(Looper.getMainLooper()).post(new Q.b(lVar5, 2, sVar));
                    }
                }
                return sVar;
        }
    }
}
