package p027k0;

import C.G0;
import android.view.View;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public final class T0 implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f3432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ G0 f3433e;

    public T0(View view, G0 g0) {
        this.f3432d = view;
        this.f3433e = g0;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) throws IllegalAccessException, InvocationTargetException {
        this.f3432d.removeOnAttachStateChangeListener(this);
        this.f3433e.s();
    }
}
