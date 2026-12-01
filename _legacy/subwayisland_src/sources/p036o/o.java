package p036o;

import C.C0005c0;
import C.C0006d;
import C.C0029o0;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0029o0 f4146a = C0006d.E(l.f4144a, C0005c0.f448i);

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o) {
            return i.a((n) ((o) obj).f4146a.getValue(), (n) this.f4146a.getValue());
        }
        return false;
    }

    public final int hashCode() {
        return ((n) this.f4146a.getValue()).hashCode();
    }

    public final String toString() {
        return "ContextMenuState(status=" + ((n) this.f4146a.getValue()) + ')';
    }
}
