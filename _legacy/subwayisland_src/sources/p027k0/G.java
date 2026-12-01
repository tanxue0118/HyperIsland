package p027k0;

import C.A0;
import android.view.accessibility.AccessibilityEvent;
import p025j1.l;
import v1.c;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class G extends j implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3323e;
    public final /* synthetic */ J f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ G(J j2, int i2) {
        super(1);
        this.f3323e = i2;
        this.f = j2;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        switch (this.f3323e) {
            case 0:
                J j2 = this.f;
                return Boolean.valueOf(j2.f3345d.getParent().requestSendAccessibilityEvent(j2.f3345d, (AccessibilityEvent) obj));
            default:
                B0 b2 = (B0) obj;
                J j3 = this.f;
                j3.getClass();
                if (b2.f3300e.contains(b2)) {
                    j3.f3345d.getSnapshotObserver().a(b2, j3.f3344M, new A0(b2, 8, j3));
                }
                return l.f3281a;
        }
    }
}
