package p027k0;

import S0.e;
import S0.j;
import android.R;
import java.util.LinkedHashMap;
import p041q0.a;
import p041q0.g;
import p041q0.l;
import p041q0.r;

/* JADX INFO: loaded from: classes.dex */
public abstract class B {
    public static final void a(j jVar, l lVar) {
        if (P.e(lVar)) {
            r rVar = g.f4537u;
            LinkedHashMap linkedHashMap = lVar.f4550d.f4542d;
            Object obj = linkedHashMap.get(rVar);
            if (obj == null) {
                obj = null;
            }
            a aVar = (a) obj;
            if (aVar != null) {
                jVar.a(new e(null, R.id.accessibilityActionPageUp, aVar.f4507a, null));
            }
            Object obj2 = linkedHashMap.get(g.f4539w);
            if (obj2 == null) {
                obj2 = null;
            }
            a aVar2 = (a) obj2;
            if (aVar2 != null) {
                jVar.a(new e(null, R.id.accessibilityActionPageDown, aVar2.f4507a, null));
            }
            Object obj3 = linkedHashMap.get(g.f4538v);
            if (obj3 == null) {
                obj3 = null;
            }
            a aVar3 = (a) obj3;
            if (aVar3 != null) {
                jVar.a(new e(null, R.id.accessibilityActionPageLeft, aVar3.f4507a, null));
            }
            Object obj4 = linkedHashMap.get(g.f4540x);
            if (obj4 == null) {
                obj4 = null;
            }
            a aVar4 = (a) obj4;
            if (aVar4 != null) {
                jVar.a(new e(null, R.id.accessibilityActionPageRight, aVar4.f4507a, null));
            }
        }
    }
}
