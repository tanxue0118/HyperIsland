package I0;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import p027k0.K0;

/* JADX INFO: loaded from: classes.dex */
public final class t extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1079a;

    public /* synthetic */ t(int i2) {
        this.f1079a = i2;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        switch (this.f1079a) {
            case 0:
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
                outline.setAlpha(0.0f);
                break;
            default:
                w1.i.c(view, "null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer");
                Outline outlineB = ((K0) view).f3376h.b();
                w1.i.b(outlineB);
                outline.set(outlineB);
                break;
        }
    }
}
