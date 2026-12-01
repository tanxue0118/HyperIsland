package V;

import android.graphics.Bitmap;

/* JADX INFO: renamed from: V.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0098e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bitmap f1752a;

    public C0098e(Bitmap bitmap) {
        this.f1752a = bitmap;
    }

    public final int a() {
        Bitmap.Config config = this.f1752a.getConfig();
        if (config == Bitmap.Config.ALPHA_8) {
            return 1;
        }
        if (config == Bitmap.Config.RGB_565) {
            return 2;
        }
        if (config != Bitmap.Config.ARGB_4444) {
            if (config == Bitmap.Config.RGBA_F16) {
                return 3;
            }
            if (config == Bitmap.Config.HARDWARE) {
                return 4;
            }
        }
        return 0;
    }
}
