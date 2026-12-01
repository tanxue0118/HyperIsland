package p005b1;

import android.os.Bundle;
import androidx.lifecycle.EnumC0121n;
import androidx.lifecycle.H;
import androidx.lifecycle.K;
import androidx.lifecycle.r;
import androidx.lifecycle.t;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import p003b.h;
import p003b.l;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class b implements r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l f2354e;

    public /* synthetic */ b(l lVar, int i2) {
        this.f2353d = i2;
        this.f2354e = lVar;
    }

    @Override // androidx.lifecycle.r
    public final void d(t tVar, EnumC0121n enumC0121n) {
        switch (this.f2353d) {
            case 0:
                if (enumC0121n != EnumC0121n.ON_CREATE) {
                    throw new AssertionError("Next event must be ON_CREATE");
                }
                tVar.a().f(this);
                l lVar = this.f2354e;
                T.t tVar2 = lVar.f2304g;
                Bundle bundleA = ((e) tVar2.f1672c).a("androidx.savedstate.Restarter");
                if (bundleA == null) {
                    return;
                }
                ArrayList<String> stringArrayList = bundleA.getStringArrayList("classes_to_restore");
                if (stringArrayList == null) {
                    throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                }
                for (String str : stringArrayList) {
                    try {
                        Class<? extends U> clsAsSubclass = Class.forName(str, false, b.class.getClassLoader()).asSubclass(c.class);
                        i.d(clsAsSubclass, "{\n                Class.…class.java)\n            }");
                        try {
                            Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                            declaredConstructor.setAccessible(true);
                            try {
                                Object objNewInstance = declaredConstructor.newInstance(null);
                                i.d(objNewInstance, "{\n                constr…wInstance()\n            }");
                                A0.i iVarC = lVar.c();
                                e eVar = (e) tVar2.f1672c;
                                LinkedHashMap linkedHashMap = (LinkedHashMap) iVarC.f33e;
                                for (String str2 : new HashSet(linkedHashMap.keySet())) {
                                    i.e(str2, "key");
                                    K k2 = (K) linkedHashMap.get(str2);
                                    i.b(k2);
                                    H.a(k2, eVar, lVar.f2302d);
                                }
                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                    eVar.c();
                                }
                            } catch (Exception e2) {
                                throw new RuntimeException("Failed to instantiate " + str, e2);
                            }
                        } catch (NoSuchMethodException e3) {
                            throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e3);
                        }
                    } catch (ClassNotFoundException e4) {
                        throw new RuntimeException("Class " + str + " wasn't found", e4);
                    }
                }
                return;
            default:
                l lVar2 = this.f2354e;
                if (lVar2.f2305h == null) {
                    h hVar = (h) lVar2.getLastNonConfigurationInstance();
                    if (hVar != null) {
                        lVar2.f2305h = hVar.f2288a;
                    }
                    if (lVar2.f2305h == null) {
                        lVar2.f2305h = new A0.i(16);
                    }
                }
                lVar2.f2302d.f(this);
                return;
        }
    }
}
