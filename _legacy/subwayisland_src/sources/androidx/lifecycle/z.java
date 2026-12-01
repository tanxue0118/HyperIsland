package androidx.lifecycle;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class z extends AbstractC0115h {
    final /* synthetic */ A this$0;

    public static final class a extends AbstractC0115h {
        final /* synthetic */ A this$0;

        public a(A a2) {
            this.this$0 = a2;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            w1.i.e(activity, "activity");
            A a2 = this.this$0;
            int i2 = a2.f2219e + 1;
            a2.f2219e = i2;
            if (i2 == 1) {
                if (a2.f) {
                    a2.f2222i.d(EnumC0121n.ON_RESUME);
                    a2.f = false;
                } else {
                    Handler handler = a2.f2221h;
                    w1.i.b(handler);
                    handler.removeCallbacks(a2.f2223j);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            w1.i.e(activity, "activity");
            A a2 = this.this$0;
            int i2 = a2.f2218d + 1;
            a2.f2218d = i2;
            if (i2 == 1 && a2.f2220g) {
                a2.f2222i.d(EnumC0121n.ON_START);
                a2.f2220g = false;
            }
        }
    }

    public z(A a2) {
        this.this$0 = a2;
    }

    @Override // androidx.lifecycle.AbstractC0115h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        w1.i.e(activity, "activity");
    }

    @Override // androidx.lifecycle.AbstractC0115h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        w1.i.e(activity, "activity");
        A a2 = this.this$0;
        int i2 = a2.f2219e - 1;
        a2.f2219e = i2;
        if (i2 == 0) {
            Handler handler = a2.f2221h;
            w1.i.b(handler);
            handler.postDelayed(a2.f2223j, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        w1.i.e(activity, "activity");
        y.a(activity, new a(this.this$0));
    }

    @Override // androidx.lifecycle.AbstractC0115h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        w1.i.e(activity, "activity");
        A a2 = this.this$0;
        int i2 = a2.f2218d - 1;
        a2.f2218d = i2;
        if (i2 == 0 && a2.f) {
            a2.f2222i.d(EnumC0121n.ON_STOP);
            a2.f2220g = true;
        }
    }
}
