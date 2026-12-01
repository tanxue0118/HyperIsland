package C;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: C.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0021k0 implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f472a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f472a) {
            case 0:
                return new C0023l0(parcel.readFloat());
            default:
                return new C0025m0(parcel.readInt());
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        switch (this.f472a) {
            case 0:
                return new C0023l0[i2];
            default:
                return new C0025m0[i2];
        }
    }
}
