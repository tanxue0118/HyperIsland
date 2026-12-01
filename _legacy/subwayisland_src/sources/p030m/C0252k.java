package p030m;

import C.C0005c0;
import C.C0006d;
import C.C0029o0;
import C.X0;
import I1.i;
import w1.j;

/* JADX INFO: renamed from: m.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0252k implements X0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f3827d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0029o0 f3828e;
    public p f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f3829g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f3830h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3831i;

    public /* synthetic */ C0252k(i iVar, Object obj, p pVar, int i2) {
        this(iVar, obj, (i2 & 4) != 0 ? null : pVar, Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    @Override // C.X0
    public final Object getValue() {
        return this.f3828e.getValue();
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [v1.c, w1.j] */
    public final String toString() {
        return "AnimationState(value=" + this.f3828e.getValue() + ", velocity=" + ((j) this.f3827d.f).j(this.f) + ", isRunning=" + this.f3831i + ", lastFrameTimeNanos=" + this.f3829g + ", finishedTimeNanos=" + this.f3830h + ')';
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [v1.c, w1.j] */
    public C0252k(i iVar, Object obj, p pVar, long j2, long j3, boolean z2) {
        p pVarD;
        this.f3827d = iVar;
        this.f3828e = C0006d.E(obj, C0005c0.f448i);
        if (pVar != null) {
            pVarD = AbstractC0246e.d(pVar);
        } else {
            pVarD = (p) ((j) iVar.f1145e).j(obj);
            pVarD.d();
        }
        this.f = pVarD;
        this.f3829g = j2;
        this.f3830h = j3;
        this.f3831i = z2;
    }
}
