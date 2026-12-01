package p054x;

import p045s0.C;

/* JADX INFO: renamed from: x.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0342n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5324c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5325d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5326e;
    public final C f;

    public C0342n(long j2, int i2, int i3, int i4, int i5, C c2) {
        this.f5322a = j2;
        this.f5323b = i2;
        this.f5324c = i3;
        this.f5325d = i4;
        this.f5326e = i5;
        this.f = c2;
    }

    public final C0343o a(int i2) {
        return new C0343o(Y.i(this.f, i2), i2, this.f5322a);
    }

    public final int b() {
        int i2 = this.f5324c;
        int i3 = this.f5325d;
        if (i2 < i3) {
            return 2;
        }
        return i2 > i3 ? 1 : 3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectionInfo(id=");
        sb.append(this.f5322a);
        sb.append(", range=(");
        int i2 = this.f5324c;
        sb.append(i2);
        sb.append('-');
        C c2 = this.f;
        sb.append(Y.i(c2, i2));
        sb.append(',');
        int i3 = this.f5325d;
        sb.append(i3);
        sb.append('-');
        sb.append(Y.i(c2, i3));
        sb.append("), prevOffset=");
        sb.append(this.f5326e);
        sb.append(')');
        return sb.toString();
    }
}
