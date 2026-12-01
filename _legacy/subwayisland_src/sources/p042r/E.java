package p042r;

import O.o;
import androidx.compose.foundation.layout.LayoutWeightElement;
import p004b0.c;

/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final E f4606a = new E();

    public static o a() {
        if (1.0f > 0.0d) {
            return new LayoutWeightElement(c.p(1.0f, Float.MAX_VALUE), true);
        }
        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero");
    }
}
