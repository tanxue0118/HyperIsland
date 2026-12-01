package p013e1;

import android.os.Parcel;
import android.util.SparseIntArray;
import p023j.C0162f;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseIntArray f2525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Parcel f2526e;
    public final int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2527g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f2528h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2529i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2530j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2531k;

    public b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new C0162f(), new C0162f(), new C0162f());
    }

    @Override // p013e1.a
    public final b a() {
        Parcel parcel = this.f2526e;
        int iDataPosition = parcel.dataPosition();
        int i2 = this.f2530j;
        if (i2 == this.f) {
            i2 = this.f2527g;
        }
        return new b(parcel, iDataPosition, i2, this.f2528h + "  ", this.f2522a, this.f2523b, this.f2524c);
    }

    @Override // p013e1.a
    public final boolean e(int i2) {
        while (this.f2530j < this.f2527g) {
            int i3 = this.f2531k;
            if (i3 == i2) {
                return true;
            }
            if (String.valueOf(i3).compareTo(String.valueOf(i2)) > 0) {
                return false;
            }
            int i4 = this.f2530j;
            Parcel parcel = this.f2526e;
            parcel.setDataPosition(i4);
            int i5 = parcel.readInt();
            this.f2531k = parcel.readInt();
            this.f2530j += i5;
        }
        return this.f2531k == i2;
    }

    @Override // p013e1.a
    public final void h(int i2) {
        int i3 = this.f2529i;
        SparseIntArray sparseIntArray = this.f2525d;
        Parcel parcel = this.f2526e;
        if (i3 >= 0) {
            int i4 = sparseIntArray.get(i3);
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i4);
            parcel.writeInt(iDataPosition - i4);
            parcel.setDataPosition(iDataPosition);
        }
        this.f2529i = i2;
        sparseIntArray.put(i2, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i2);
    }

    public b(Parcel parcel, int i2, int i3, String str, C0162f c0162f, C0162f c0162f2, C0162f c0162f3) {
        super(c0162f, c0162f2, c0162f3);
        this.f2525d = new SparseIntArray();
        this.f2529i = -1;
        this.f2531k = -1;
        this.f2526e = parcel;
        this.f = i2;
        this.f2527g = i3;
        this.f2530j = i2;
        this.f2528h = str;
    }
}
