package p025j1;

import java.io.Serializable;
import w1.i;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class m implements d, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j f3282d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f3283e;

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, v1.a, w1.j] */
    @Override // p025j1.d
    public final Object getValue() {
        if (this.f3283e == k.f3280a) {
            ?? r2 = this.f3282d;
            i.b(r2);
            this.f3283e = r2.d();
            this.f3282d = null;
        }
        return this.f3283e;
    }

    public final String toString() {
        return this.f3283e != k.f3280a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
