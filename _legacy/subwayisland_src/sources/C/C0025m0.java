package C;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: C.m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0025m0 extends M.A implements Parcelable, M.q, InterfaceC0017i0, X0 {
    public static final Parcelable.Creator<C0025m0> CREATOR = new C0021k0(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Q0 f476e;

    public C0025m0(int i2) {
        Q0 q2 = new Q0(i2);
        if (M.p.f1418a.e() != null) {
            Q0 q3 = new Q0(i2);
            q3.f1365a = 1;
            q2.f1366b = q3;
        }
        this.f476e = q2;
    }

    @Override // M.z
    public final void a(M.B b2) {
        w1.i.c(b2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        this.f476e = (Q0) b2;
    }

    @Override // M.z
    public final M.B b() {
        return this.f476e;
    }

    @Override // M.z
    public final M.B c(M.B b2, M.B b3, M.B b4) {
        if (((Q0) b3).f400c == ((Q0) b4).f400c) {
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

    public final void g(int i2) {
        M.h hVarK;
        Q0 q2 = (Q0) M.p.i(this.f476e);
        if (q2.f400c != i2) {
            Q0 q3 = this.f476e;
            synchronized (M.p.f1419b) {
                hVarK = M.p.k();
                ((Q0) M.p.o(q3, this, hVarK, q2)).f400c = i2;
            }
            M.p.n(hVarK, this);
        }
    }

    @Override // C.X0
    public Object getValue() {
        return Integer.valueOf(((Q0) M.p.t(this.f476e, this)).f400c);
    }

    @Override // C.InterfaceC0017i0
    public void setValue(Object obj) {
        g(((Number) obj).intValue());
    }

    public final String toString() {
        return "MutableIntState(value=" + ((Q0) M.p.i(this.f476e)).f400c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(((Q0) M.p.t(this.f476e, this)).f400c);
    }
}
