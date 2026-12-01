package D0;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m f672c = new m(p000a.a.w(0), p000a.a.w(0));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f674b;

    public m(long j2, long j3) {
        this.f673a = j2;
        this.f674b = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return E0.l.a(this.f673a, mVar.f673a) && E0.l.a(this.f674b, mVar.f674b);
    }

    public final int hashCode() {
        E0.m[] mVarArr = E0.l.f735b;
        return Long.hashCode(this.f674b) + (Long.hashCode(this.f673a) * 31);
    }

    public final String toString() {
        return "TextIndent(firstLine=" + ((Object) E0.l.d(this.f673a)) + ", restLine=" + ((Object) E0.l.d(this.f674b)) + ')';
    }
}
