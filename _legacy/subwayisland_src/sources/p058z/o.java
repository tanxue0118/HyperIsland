package p058z;

import p000a.a;
import p024j0.AbstractC0174i;
import p024j0.InterfaceC0172g;
import p024j0.Z;
import p040q.i;
import p056y.w;

/* JADX INFO: loaded from: classes.dex */
public final class o extends AbstractC0174i implements InterfaceC0172g, Z {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final i f5669s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f5670t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final float f5671u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final A0.i f5672v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public w f5673w;

    public o(i iVar, boolean z2, float f, A0.i iVar2) {
        this.f5669s = iVar;
        this.f5670t = z2;
        this.f5671u = f;
        this.f5672v = iVar2;
    }

    @Override // p024j0.Z
    public final void X() {
        a.D(this, new n(this, 1));
    }

    @Override // O.n
    public final void o0() {
        a.D(this, new n(this, 1));
    }
}
