package androidx.profileinstaller;

import A0.n;
import android.content.Context;
import java.util.Collections;
import java.util.List;
import p002a1.i;
import p008c1.b;

/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallerInitializer implements b {
    @Override // p008c1.b
    public final List a() {
        return Collections.emptyList();
    }

    @Override // p008c1.b
    public final Object b(Context context) {
        i.a(new Q.b(this, 1, context.getApplicationContext()));
        return new n(15, false);
    }
}
