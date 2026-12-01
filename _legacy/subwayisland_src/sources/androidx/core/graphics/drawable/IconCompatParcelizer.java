package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.charset.Charset;
import p013e1.a;
import p013e1.b;

/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(a aVar) {
        IconCompat iconCompat = new IconCompat();
        int i2 = iconCompat.f2208a;
        if (aVar.e(1)) {
            i2 = ((b) aVar).f2526e.readInt();
        }
        iconCompat.f2208a = i2;
        byte[] bArr = iconCompat.f2210c;
        if (aVar.e(2)) {
            Parcel parcel = ((b) aVar).f2526e;
            int i3 = parcel.readInt();
            if (i3 < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[i3];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.f2210c = bArr;
        iconCompat.f2211d = aVar.f(iconCompat.f2211d, 3);
        int i4 = iconCompat.f2212e;
        if (aVar.e(4)) {
            i4 = ((b) aVar).f2526e.readInt();
        }
        iconCompat.f2212e = i4;
        int i5 = iconCompat.f;
        if (aVar.e(5)) {
            i5 = ((b) aVar).f2526e.readInt();
        }
        iconCompat.f = i5;
        iconCompat.f2213g = (ColorStateList) aVar.f(iconCompat.f2213g, 6);
        String string = iconCompat.f2215i;
        if (aVar.e(7)) {
            string = ((b) aVar).f2526e.readString();
        }
        iconCompat.f2215i = string;
        String string2 = iconCompat.f2216j;
        if (aVar.e(8)) {
            string2 = ((b) aVar).f2526e.readString();
        }
        iconCompat.f2216j = string2;
        iconCompat.f2214h = PorterDuff.Mode.valueOf(iconCompat.f2215i);
        switch (iconCompat.f2208a) {
            case -1:
                Parcelable parcelable = iconCompat.f2211d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.f2209b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.f2211d;
                if (parcelable2 != null) {
                    iconCompat.f2209b = parcelable2;
                } else {
                    byte[] bArr3 = iconCompat.f2210c;
                    iconCompat.f2209b = bArr3;
                    iconCompat.f2208a = 3;
                    iconCompat.f2212e = 0;
                    iconCompat.f = bArr3.length;
                }
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str = new String(iconCompat.f2210c, Charset.forName("UTF-16"));
                iconCompat.f2209b = str;
                if (iconCompat.f2208a == 2 && iconCompat.f2216j == null) {
                    iconCompat.f2216j = str.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f2209b = iconCompat.f2210c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, a aVar) {
        aVar.getClass();
        iconCompat.f2215i = iconCompat.f2214h.name();
        switch (iconCompat.f2208a) {
            case -1:
                iconCompat.f2211d = (Parcelable) iconCompat.f2209b;
                break;
            case 1:
            case 5:
                iconCompat.f2211d = (Parcelable) iconCompat.f2209b;
                break;
            case 2:
                iconCompat.f2210c = ((String) iconCompat.f2209b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f2210c = (byte[]) iconCompat.f2209b;
                break;
            case 4:
            case 6:
                iconCompat.f2210c = iconCompat.f2209b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i2 = iconCompat.f2208a;
        if (-1 != i2) {
            aVar.h(1);
            ((b) aVar).f2526e.writeInt(i2);
        }
        byte[] bArr = iconCompat.f2210c;
        if (bArr != null) {
            aVar.h(2);
            int length = bArr.length;
            Parcel parcel = ((b) aVar).f2526e;
            parcel.writeInt(length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.f2211d;
        if (parcelable != null) {
            aVar.h(3);
            ((b) aVar).f2526e.writeParcelable(parcelable, 0);
        }
        int i3 = iconCompat.f2212e;
        if (i3 != 0) {
            aVar.h(4);
            ((b) aVar).f2526e.writeInt(i3);
        }
        int i4 = iconCompat.f;
        if (i4 != 0) {
            aVar.h(5);
            ((b) aVar).f2526e.writeInt(i4);
        }
        ColorStateList colorStateList = iconCompat.f2213g;
        if (colorStateList != null) {
            aVar.h(6);
            ((b) aVar).f2526e.writeParcelable(colorStateList, 0);
        }
        String str = iconCompat.f2215i;
        if (str != null) {
            aVar.h(7);
            ((b) aVar).f2526e.writeString(str);
        }
        String str2 = iconCompat.f2216j;
        if (str2 != null) {
            aVar.h(8);
            ((b) aVar).f2526e.writeString(str2);
        }
    }
}
