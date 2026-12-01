package p055x0;

import p004b0.c;

/* JADX INFO: loaded from: classes.dex */
public final class a implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5359a;

    public a(int i2) {
        this.f5359a = i2;
    }

    @Override // p055x0.q
    public final l a(l lVar) {
        int i2 = this.f5359a;
        return (i2 == 0 || i2 == Integer.MAX_VALUE) ? lVar : new l(c.s(lVar.f5373d + i2, 1, 1000));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f5359a == ((a) obj).f5359a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f5359a);
    }

    public final String toString() {
        return "AndroidFontResolveInterceptor(fontWeightAdjustment=" + this.f5359a + ')';
    }
}
