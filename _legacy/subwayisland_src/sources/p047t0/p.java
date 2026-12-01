package p047t0;

import S0.d;
import android.text.StaticLayout;

/* JADX INFO: loaded from: classes.dex */
public abstract class p {
    public static final boolean a(StaticLayout staticLayout) {
        return staticLayout.isFallbackLineSpacingEnabled();
    }

    public static final void b(StaticLayout.Builder builder, int i2, int i3) {
        builder.setLineBreakConfig(d.c().setLineBreakStyle(i2).setLineBreakWordStyle(i3).build());
    }
}
