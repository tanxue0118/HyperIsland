package p027k0;

import S0.e;
import S0.j;
import android.R;
import p041q0.a;
import p041q0.g;
import p041q0.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class A {
    public static final void a(j jVar, l lVar) {
        if (P.e(lVar)) {
            Object obj = lVar.f4550d.f4542d.get(g.f);
            if (obj == null) {
                obj = null;
            }
            a aVar = (a) obj;
            if (aVar != null) {
                jVar.a(new e(null, R.id.accessibilityActionSetProgress, aVar.f4507a, null));
            }
        }
    }
}
