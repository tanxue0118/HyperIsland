package androidx.compose.foundation.text.modifiers;

import A0.i;
import C.AbstractC0026n;
import O.n;
import p000a.a;
import p024j0.O;
import p045s0.C0325e;
import p045s0.F;
import p052w.f;
import p052w.h;
import p055x0.d;
import v1.c;

/* JADX INFO: loaded from: classes.dex */
public final class SelectableTextAnnotatedStringElement extends O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0325e f2121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F f2122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f2123c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f2124d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2125e;
    public final boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2126g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2127h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final h f2128i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i f2129j;

    public SelectableTextAnnotatedStringElement(C0325e c0325e, F f, d dVar, c cVar, int i2, boolean z2, int i3, int i4, h hVar, i iVar) {
        this.f2121a = c0325e;
        this.f2122b = f;
        this.f2123c = dVar;
        this.f2124d = cVar;
        this.f2125e = i2;
        this.f = z2;
        this.f2126g = i3;
        this.f2127h = i4;
        this.f2128i = hVar;
        this.f2129j = iVar;
    }

    @Override // p024j0.O
    public final n e() {
        return new f(this.f2121a, this.f2122b, this.f2123c, this.f2124d, this.f2125e, this.f, this.f2126g, this.f2127h, this.f2128i, this.f2129j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SelectableTextAnnotatedStringElement)) {
            return false;
        }
        SelectableTextAnnotatedStringElement selectableTextAnnotatedStringElement = (SelectableTextAnnotatedStringElement) obj;
        return w1.i.a(this.f2129j, selectableTextAnnotatedStringElement.f2129j) && this.f2121a.equals(selectableTextAnnotatedStringElement.f2121a) && w1.i.a(this.f2122b, selectableTextAnnotatedStringElement.f2122b) && w1.i.a(null, null) && w1.i.a(this.f2123c, selectableTextAnnotatedStringElement.f2123c) && this.f2124d == selectableTextAnnotatedStringElement.f2124d && a.n(this.f2125e, selectableTextAnnotatedStringElement.f2125e) && this.f == selectableTextAnnotatedStringElement.f && this.f2126g == selectableTextAnnotatedStringElement.f2126g && this.f2127h == selectableTextAnnotatedStringElement.f2127h && this.f2128i.equals(selectableTextAnnotatedStringElement.f2128i);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0026  */
    @Override // p024j0.O
    public final void f(n nVar) {
        boolean z2;
        f fVar = (f) nVar;
        p052w.n nVar2 = fVar.f5083u;
        i iVar = nVar2.f5108B;
        i iVar2 = this.f2129j;
        boolean zA = w1.i.a(iVar2, iVar);
        nVar2.f5108B = iVar2;
        F f = this.f2122b;
        if (zA) {
            F f2 = nVar2.f5115r;
            if (f == f2) {
                f.getClass();
            } else if (!f.f4725a.b(f2.f4725a)) {
                z2 = true;
            }
            z2 = false;
        } else {
            z2 = true;
        }
        boolean zA0 = nVar2.A0(this.f2121a);
        boolean zZ0 = fVar.f5083u.z0(f, this.f2127h, this.f2126g, this.f, this.f2123c, this.f2125e);
        h hVar = this.f2128i;
        nVar2.v0(z2, zA0, zZ0, nVar2.y0(this.f2124d, hVar, fVar.f5082t));
        fVar.f5081s = hVar;
        a.y(fVar);
    }

    public final int hashCode() {
        int iHashCode = (this.f2123c.hashCode() + ((this.f2122b.hashCode() + (this.f2121a.hashCode() * 31)) * 31)) * 31;
        c cVar = this.f2124d;
        int iHashCode2 = (this.f2128i.hashCode() + ((((AbstractC0026n.c(AbstractC0026n.b(this.f2125e, (iHashCode + (cVar != null ? cVar.hashCode() : 0)) * 31, 31), 31, this.f) + this.f2126g) * 31) + this.f2127h) * 29791)) * 31;
        i iVar = this.f2129j;
        return iHashCode2 + (iVar != null ? iVar.hashCode() : 0);
    }

    public final String toString() {
        return "SelectableTextAnnotatedStringElement(text=" + ((Object) this.f2121a) + ", style=" + this.f2122b + ", fontFamilyResolver=" + this.f2123c + ", onTextLayout=" + this.f2124d + ", overflow=" + ((Object) a.W(this.f2125e)) + ", softWrap=" + this.f + ", maxLines=" + this.f2126g + ", minLines=" + this.f2127h + ", placeholders=null, onPlaceholderLayout=null, selectionController=" + this.f2128i + ", color=" + this.f2129j + ')';
    }
}
