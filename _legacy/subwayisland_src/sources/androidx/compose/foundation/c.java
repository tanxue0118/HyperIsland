package androidx.compose.foundation;

import O.n;
import O.o;
import p024j0.O;
import p033n.H;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    static {
        new O() { // from class: androidx.compose.foundation.FocusableKt$FocusableInNonTouchModeElement$1
            @Override // p024j0.O
            public final n e() {
                return new H();
            }

            public final boolean equals(Object obj) {
                return this == obj;
            }

            @Override // p024j0.O
            public final /* bridge */ /* synthetic */ void f(n nVar) {
            }

            public final int hashCode() {
                return System.identityHashCode(this);
            }
        };
    }

    public static o a(o oVar) {
        return oVar.d(new FocusableElement(null));
    }
}
