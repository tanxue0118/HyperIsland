package p004b0;

import android.view.KeyEvent;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final KeyEvent f2347a;

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            return i.a(this.f2347a, ((b) obj).f2347a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2347a.hashCode();
    }

    public final String toString() {
        return "KeyEvent(nativeKeyEvent=" + this.f2347a + ')';
    }
}
