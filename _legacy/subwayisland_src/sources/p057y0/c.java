package p057y0;

import C.C0034r0;
import V.AbstractC0106m;
import android.graphics.Matrix;
import android.view.Choreographer;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import java.util.ArrayList;
import p027k0.C0234w;
import p028k1.w;
import p045s0.C0325e;
import p045s0.E;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f5492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f5493b;

    public c(View view) {
        this.f5492a = view;
        w.F(new C0034r0(26, this));
    }

    public c(View view, C0234w c0234w) {
        new c(view);
        Choreographer.getInstance();
        this.f5492a = view;
        new d(new C0325e("", null, null, null), E.f4721b, null);
        int i2 = b.f5486g;
        new ArrayList();
        w.F(new C0034r0(27, this));
        new CursorAnchorInfo.Builder();
        AbstractC0106m.k();
        new Matrix();
    }
}
