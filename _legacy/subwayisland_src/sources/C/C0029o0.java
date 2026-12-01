package C;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: C.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0029o0 extends M.A implements Parcelable, M.q {
    public static final Parcelable.Creator<C0029o0> CREATOR = new C0027n0();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final S0 f478e;
    public R0 f;

    public C0029o0(Object obj, S0 s2) {
        this.f478e = s2;
        R0 r2 = new R0(obj);
        if (M.p.f1418a.e() != null) {
            R0 r3 = new R0(obj);
            r3.f1365a = 1;
            r2.f1366b = r3;
        }
        this.f = r2;
    }

    @Override // M.z
    public final void a(M.B b2) {
        w1.i.c(b2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        this.f = (R0) b2;
    }

    @Override // M.z
    public final M.B b() {
        return this.f;
    }

    @Override // M.z
    public final M.B c(M.B b2, M.B b3, M.B b4) {
        if (this.f478e.a(((R0) b3).f401c, ((R0) b4).f401c)) {
            return b3;
        }
        return null;
    }

    @Override // M.q
    public final S0 d() {
        return this.f478e;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // C.X0
    public final Object getValue() {
        return ((R0) M.p.t(this.f, this)).f401c;
    }

    @Override // C.InterfaceC0017i0
    public final void setValue(Object obj) {
        M.h hVarK;
        R0 r2 = (R0) M.p.i(this.f);
        if (this.f478e.a(r2.f401c, obj)) {
            return;
        }
        R0 r3 = this.f;
        synchronized (M.p.f1419b) {
            hVarK = M.p.k();
            ((R0) M.p.o(r3, this, hVarK, r2)).f401c = obj;
        }
        M.p.n(hVarK, this);
    }

    public final String toString() {
        return "MutableState(value=" + ((R0) M.p.i(this.f)).f401c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int i3;
        parcel.writeValue(getValue());
        C0005c0 c0005c0 = C0005c0.f;
        S0 s2 = this.f478e;
        if (w1.i.a(s2, c0005c0)) {
            i3 = 0;
        } else if (w1.i.a(s2, C0005c0.f448i)) {
            i3 = 1;
        } else {
            if (!w1.i.a(s2, C0005c0.f446g)) {
                throw new IllegalStateException("Only known types of MutableState's SnapshotMutationPolicy are supported");
            }
            i3 = 2;
        }
        parcel.writeInt(i3);
    }
}
