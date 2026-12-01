package C;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: C.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0023l0 extends M.A implements Parcelable, M.q, InterfaceC0017i0, X0 {
    public static final Parcelable.Creator<C0023l0> CREATOR = new C0021k0(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public P0 f474e;

    public C0023l0(float f) {
        P0 p2 = new P0(f);
        if (M.p.f1418a.e() != null) {
            P0 p3 = new P0(f);
            p3.f1365a = 1;
            p2.f1366b = p3;
        }
        this.f474e = p2;
    }

    @Override // M.z
    public final void a(M.B b2) {
        w1.i.c(b2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        this.f474e = (P0) b2;
    }

    @Override // M.z
    public final M.B b() {
        return this.f474e;
    }

    @Override // M.z
    public final M.B c(M.B b2, M.B b3, M.B b4) {
        if (((P0) b3).f396c == ((P0) b4).f396c) {
            return b3;
        }
        return null;
    }

    @Override // M.q
    public final S0 d() {
        return C0005c0.f448i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final void g(float f) {
        M.h hVarK;
        P0 p2 = (P0) M.p.i(this.f474e);
        if (p2.f396c == f) {
            return;
        }
        P0 p3 = this.f474e;
        synchronized (M.p.f1419b) {
            hVarK = M.p.k();
            ((P0) M.p.o(p3, this, hVarK, p2)).f396c = f;
        }
        M.p.n(hVarK, this);
    }

    @Override // C.X0
    public Object getValue() {
        return Float.valueOf(((P0) M.p.t(this.f474e, this)).f396c);
    }

    @Override // C.InterfaceC0017i0
    public void setValue(Object obj) {
        g(((Number) obj).floatValue());
    }

    public final String toString() {
        return "MutableFloatState(value=" + ((P0) M.p.i(this.f474e)).f396c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeFloat(((P0) M.p.t(this.f474e, this)).f396c);
    }
}
