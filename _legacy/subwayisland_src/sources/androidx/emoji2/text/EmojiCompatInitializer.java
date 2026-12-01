package androidx.emoji2.text;

import A0.i;
import V0.h;
import V0.r;
import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import androidx.lifecycle.t;
import androidx.lifecycle.v;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import p008c1.a;
import p008c1.b;

/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements b {
    @Override // p008c1.b
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // p008c1.b
    public final Object b(Context context) {
        Object objB;
        r rVar = new r(new i(context));
        rVar.f1831b = 1;
        if (h.f1798k == null) {
            synchronized (h.f1797j) {
                try {
                    if (h.f1798k == null) {
                        h.f1798k = new h(rVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        a aVarC = a.c(context);
        aVarC.getClass();
        synchronized (a.f2387e) {
            try {
                objB = aVarC.f2388a.get(ProcessLifecycleInitializer.class);
                if (objB == null) {
                    objB = aVarC.b(ProcessLifecycleInitializer.class, new HashSet());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        v vVarA = ((t) objB).a();
        vVarA.a(new V0.i(this, vVarA));
        return Boolean.TRUE;
    }
}
