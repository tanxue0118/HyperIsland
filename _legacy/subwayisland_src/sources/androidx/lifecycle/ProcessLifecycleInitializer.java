package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements p008c1.b {
    @Override // p008c1.b
    public final List a() {
        return p028k1.t.f3712d;
    }

    @Override // p008c1.b
    public final Object b(Context context) {
        w1.i.e(context, "context");
        p008c1.a aVarC = p008c1.a.c(context);
        w1.i.d(aVarC, "getInstance(context)");
        if (!aVarC.f2389b.contains(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        if (!q.f2261a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            w1.i.c(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new p());
        }
        A a2 = A.f2217k;
        a2.getClass();
        a2.f2221h = new Handler();
        a2.f2222i.d(EnumC0121n.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        w1.i.c(applicationContext2, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new z(a2));
        return a2;
    }
}
