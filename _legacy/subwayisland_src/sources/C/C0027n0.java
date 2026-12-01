package C;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: C.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0027n0 implements Parcelable.ClassLoaderCreator {
    public static C0029o0 a(Parcel parcel, ClassLoader classLoader) {
        C0005c0 c0005c0;
        if (classLoader == null) {
            classLoader = C0027n0.class.getClassLoader();
        }
        Object value = parcel.readValue(classLoader);
        int i2 = parcel.readInt();
        if (i2 == 0) {
            c0005c0 = C0005c0.f;
        } else if (i2 == 1) {
            c0005c0 = C0005c0.f448i;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException(AbstractC0026n.f("Unsupported MutableState policy ", i2, " was restored"));
            }
            c0005c0 = C0005c0.f446g;
        }
        return new C0029o0(value, c0005c0);
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return a(parcel, classLoader);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new C0029o0[i2];
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        return a(parcel, null);
    }
}
