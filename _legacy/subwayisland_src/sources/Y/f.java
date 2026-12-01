package Y;

import V.C0101h;
import V.D;
import android.graphics.Outline;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f1992a = new f();

    public final void a(Outline outline, D d2) {
        if (!(d2 instanceof C0101h)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        outline.setPath(((C0101h) d2).f1759a);
    }
}
