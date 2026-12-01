package p027k0;

import android.os.SystemClock;
import android.view.MotionEvent;
import p025j1.l;
import v1.a;
import w1.j;

/* JADX INFO: renamed from: k0.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0230u extends j implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3601e;
    public final /* synthetic */ C0234w f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0230u(C0234w c0234w, int i2) {
        super(0);
        this.f3601e = i2;
        this.f = c0234w;
    }

    @Override // v1.a
    public final Object d() {
        int actionMasked;
        switch (this.f3601e) {
            case 0:
                C0234w c0234w = this.f;
                MotionEvent motionEvent = c0234w.f3662p0;
                if (motionEvent != null && ((actionMasked = motionEvent.getActionMasked()) == 7 || actionMasked == 9)) {
                    c0234w.f3664q0 = SystemClock.uptimeMillis();
                    c0234w.post(c0234w.f3670t0);
                }
                return l.f3281a;
            default:
                return this.f.get_viewTreeOwners();
        }
    }
}
