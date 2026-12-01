package p054x;

import C.AbstractC0026n;
import D0.f;

/* JADX INFO: renamed from: x.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0343o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f5327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f5329c;

    public C0343o(f fVar, int i2, long j2) {
        this.f5327a = fVar;
        this.f5328b = i2;
        this.f5329c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0343o)) {
            return false;
        }
        C0343o c0343o = (C0343o) obj;
        return this.f5327a == c0343o.f5327a && this.f5328b == c0343o.f5328b && this.f5329c == c0343o.f5329c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f5329c) + AbstractC0026n.b(this.f5328b, this.f5327a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "AnchorInfo(direction=" + this.f5327a + ", offset=" + this.f5328b + ", selectableId=" + this.f5329c + ')';
    }
}
