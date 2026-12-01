package p011e;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Parcelable {
    public static final Parcelable.Creator<g> CREATOR = new a(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IntentSender f2507d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Intent f2508e;
    public final int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2509g;

    public g(Parcel parcel) {
        i.e(parcel, "parcel");
        Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
        i.b(parcelable);
        Intent intent = (Intent) parcel.readParcelable(Intent.class.getClassLoader());
        int i2 = parcel.readInt();
        int i3 = parcel.readInt();
        this.f2507d = (IntentSender) parcelable;
        this.f2508e = intent;
        this.f = i2;
        this.f2509g = i3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        i.e(parcel, "dest");
        parcel.writeParcelable(this.f2507d, i2);
        parcel.writeParcelable(this.f2508e, i2);
        parcel.writeInt(this.f);
        parcel.writeInt(this.f2509g);
    }
}
