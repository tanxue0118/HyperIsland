package p027k0;

import android.view.PointerIcon;
import android.view.View;
import p010d0.C0123a;
import p010d0.o;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final N f3390a = new N();

    public final void a(View view, o oVar) {
        PointerIcon systemIcon = oVar instanceof C0123a ? PointerIcon.getSystemIcon(view.getContext(), ((C0123a) oVar).f2424b) : PointerIcon.getSystemIcon(view.getContext(), 1000);
        if (i.a(view.getPointerIcon(), systemIcon)) {
            return;
        }
        view.setPointerIcon(systemIcon);
    }
}
