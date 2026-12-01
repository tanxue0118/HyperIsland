package p016g1;

import C.AbstractC0026n;
import java.util.List;
import p028k1.t;
import w1.i;

/* JADX INFO: renamed from: g1.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0130d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f2614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f2615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f2616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f2617e;
    public final String f;

    public C0130d(int i2) {
        t tVar = t.f3712d;
        this.f2613a = i2;
        this.f2614b = tVar;
        this.f2615c = true;
        this.f2616d = "com.subwayisland.MainActivity";
        this.f2617e = false;
        this.f = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0130d)) {
            return false;
        }
        C0130d c0130d = (C0130d) obj;
        return this.f2613a == c0130d.f2613a && i.a(this.f2614b, c0130d.f2614b) && this.f2615c == c0130d.f2615c && i.a(this.f2616d, c0130d.f2616d) && this.f2617e == c0130d.f2617e && i.a(this.f, c0130d.f);
    }

    public final int hashCode() {
        int iC = AbstractC0026n.c((this.f2614b.hashCode() + (Integer.hashCode(this.f2613a) * 31)) * 31, 31, this.f2615c);
        String str = this.f2616d;
        int iC2 = AbstractC0026n.c((iC + (str == null ? 0 : str.hashCode())) * 31, 31, this.f2617e);
        String str2 = this.f;
        return iC2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "Options(protocol=" + this.f2613a + ", actions=" + this.f2614b + ", firstFloat=" + this.f2615c + ", targetPage=" + this.f2616d + ", weakSignal=" + this.f2617e + ", endName=" + this.f + ")";
    }
}
