package androidx.lifecycle;

import java.lang.reflect.Method;

/* JADX INFO: renamed from: androidx.lifecycle.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0109b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Method f2246b;

    public C0109b(int i2, Method method) {
        this.f2245a = i2;
        this.f2246b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0109b)) {
            return false;
        }
        C0109b c0109b = (C0109b) obj;
        return this.f2245a == c0109b.f2245a && this.f2246b.getName().equals(c0109b.f2246b.getName());
    }

    public final int hashCode() {
        return this.f2246b.getName().hashCode() + (this.f2245a * 31);
    }
}
