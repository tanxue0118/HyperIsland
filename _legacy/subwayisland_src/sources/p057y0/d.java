package p057y0;

import C.AbstractC0026n;
import I1.i;
import L.k;
import p004b0.c;
import p033n.AbstractC0274s;
import p045s0.C0325e;
import p045s0.E;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0325e f5494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final E f5496c;

    static {
        i iVar = k.f1363a;
    }

    public d(C0325e c0325e, long j2, E e2) {
        E e3;
        this.f5494a = c0325e;
        String str = c0325e.f4747a;
        int length = str.length();
        int i2 = E.f4722c;
        int i3 = (int) (j2 >> 32);
        int iS = c.s(i3, 0, length);
        int i4 = (int) (j2 & 4294967295L);
        int iS2 = c.s(i4, 0, length);
        this.f5495b = (iS == i3 && iS2 == i4) ? j2 : AbstractC0274s.b(iS, iS2);
        if (e2 != null) {
            int length2 = str.length();
            long j3 = e2.f4723a;
            int i5 = (int) (j3 >> 32);
            int iS3 = c.s(i5, 0, length2);
            int i6 = (int) (j3 & 4294967295L);
            int iS4 = c.s(i6, 0, length2);
            e3 = new E((iS3 == i5 && iS4 == i6) ? j3 : AbstractC0274s.b(iS3, iS4));
        } else {
            e3 = null;
        }
        this.f5496c = e3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        long j2 = dVar.f5495b;
        int i2 = E.f4722c;
        return this.f5495b == j2 && w1.i.a(this.f5496c, dVar.f5496c) && this.f5494a.equals(dVar.f5494a);
    }

    public final int hashCode() {
        int iHashCode = this.f5494a.hashCode() * 31;
        int i2 = E.f4722c;
        int iD = AbstractC0026n.d(this.f5495b, iHashCode, 31);
        E e2 = this.f5496c;
        return iD + (e2 != null ? Long.hashCode(e2.f4723a) : 0);
    }

    public final String toString() {
        return "TextFieldValue(text='" + ((Object) this.f5494a) + "', selection=" + ((Object) E.b(this.f5495b)) + ", composition=" + this.f5496c + ')';
    }
}
