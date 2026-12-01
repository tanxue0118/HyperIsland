package H0;

import C.A0;
import android.view.MotionEvent;
import p024j0.d0;
import p027k0.C0234w;

/* JADX INFO: loaded from: classes.dex */
public final class d extends w1.j implements v1.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f921e;
    public final /* synthetic */ t f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(t tVar, int i2) {
        super(1);
        this.f921e = i2;
        this.f = tVar;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        boolean zDispatchTouchEvent;
        switch (this.f921e) {
            case 0:
                d0 d0Var = (d0) obj;
                C0234w c0234w = d0Var instanceof C0234w ? (C0234w) d0Var : null;
                t tVar = this.f;
                if (c0234w != null) {
                    A0 a2 = new A0(c0234w, 7, tVar);
                    E.d dVar = c0234w.f3668s0;
                    if (!dVar.h(a2)) {
                        dVar.b(a2);
                    }
                }
                tVar.removeAllViewsInLayout();
                return p025j1.l.f3281a;
            default:
                MotionEvent motionEvent = (MotionEvent) obj;
                int actionMasked = motionEvent.getActionMasked();
                t tVar2 = this.f;
                switch (actionMasked) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        zDispatchTouchEvent = tVar2.dispatchTouchEvent(motionEvent);
                        break;
                    default:
                        zDispatchTouchEvent = tVar2.dispatchGenericMotionEvent(motionEvent);
                        break;
                }
                return Boolean.valueOf(zDispatchTouchEvent);
        }
    }
}
