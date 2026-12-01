package p045s0;

import C.AbstractC0026n;
import E0.b;
import E0.j;
import java.util.List;
import p000a.a;
import p055x0.d;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0325e f4703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F f4704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f4705c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4706d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f4707e;
    public final int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f4708g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j f4709h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d f4710i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f4711j;

    public B(C0325e c0325e, F f, List list, int i2, boolean z2, int i3, b bVar, j jVar, d dVar, long j2) {
        this.f4703a = c0325e;
        this.f4704b = f;
        this.f4705c = list;
        this.f4706d = i2;
        this.f4707e = z2;
        this.f = i3;
        this.f4708g = bVar;
        this.f4709h = jVar;
        this.f4710i = dVar;
        this.f4711j = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B)) {
            return false;
        }
        B b2 = (B) obj;
        return i.a(this.f4703a, b2.f4703a) && i.a(this.f4704b, b2.f4704b) && this.f4705c.equals(b2.f4705c) && this.f4706d == b2.f4706d && this.f4707e == b2.f4707e && a.n(this.f, b2.f) && i.a(this.f4708g, b2.f4708g) && this.f4709h == b2.f4709h && i.a(this.f4710i, b2.f4710i) && E0.a.b(this.f4711j, b2.f4711j);
    }

    public final int hashCode() {
        return Long.hashCode(this.f4711j) + ((this.f4710i.hashCode() + ((this.f4709h.hashCode() + ((this.f4708g.hashCode() + AbstractC0026n.b(this.f, AbstractC0026n.c((((this.f4705c.hashCode() + ((this.f4704b.hashCode() + (this.f4703a.hashCode() * 31)) * 31)) * 31) + this.f4706d) * 31, 31, this.f4707e), 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TextLayoutInput(text=" + ((Object) this.f4703a) + ", style=" + this.f4704b + ", placeholders=" + this.f4705c + ", maxLines=" + this.f4706d + ", softWrap=" + this.f4707e + ", overflow=" + ((Object) a.W(this.f)) + ", density=" + this.f4708g + ", layoutDirection=" + this.f4709h + ", fontFamilyResolver=" + this.f4710i + ", constraints=" + ((Object) E0.a.k(this.f4711j)) + ')';
    }
}
