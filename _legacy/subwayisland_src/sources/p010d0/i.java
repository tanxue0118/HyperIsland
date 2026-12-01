package p010d0;

import T.t;
import android.view.MotionEvent;
import com.subwayisland.XposedInit;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f2446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2448d;

    /* JADX WARN: Code duplicated, block: B:20:0x003c  */
    /* JADX WARN: Code duplicated, block: B:21:0x003e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0040  */
    public i(List list, t tVar) {
        this.f2445a = list;
        this.f2446b = tVar;
        MotionEvent motionEventA = a();
        int i2 = 0;
        this.f2447c = motionEventA != null ? motionEventA.getButtonState() : 0;
        MotionEvent motionEventA2 = a();
        if (motionEventA2 != null) {
            motionEventA2.getMetaState();
        }
        MotionEvent motionEventA3 = a();
        int i3 = 1;
        if (motionEventA3 != null) {
            int actionMasked = motionEventA3.getActionMasked();
            if (actionMasked == 0) {
                i2 = 1;
            } else if (actionMasked == 1) {
                i2 = 2;
            } else if (actionMasked != 2) {
                switch (actionMasked) {
                    case 5:
                        i2 = 1;
                        break;
                    case 6:
                        i2 = 2;
                        break;
                    case 7:
                        i2 = 3;
                        break;
                    case XposedInit.$stable /* 8 */:
                        i2 = 6;
                        break;
                    case 9:
                        i2 = 4;
                        break;
                    case 10:
                        i2 = 5;
                        break;
                }
            } else {
                i2 = 3;
            }
            i3 = i2;
        } else {
            int size = list.size();
            while (i2 < size) {
                s sVar = (s) list.get(i2);
                if (q.c(sVar)) {
                    i3 = 2;
                } else if (!q.a(sVar)) {
                    i2++;
                }
            }
            i3 = 3;
        }
        this.f2448d = i3;
    }

    public final MotionEvent a() {
        t tVar = this.f2446b;
        if (tVar != null) {
            return (MotionEvent) ((I1.i) tVar.f1672c).f;
        }
        return null;
    }
}
