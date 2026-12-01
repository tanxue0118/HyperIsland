package androidx.core.graphics.drawable;

import N0.a;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Parcelable;
import androidx.versionedparcelable.CustomVersionedParcelable;

/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final PorterDuff.Mode f2207k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2209b;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f2216j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2208a = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f2210c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Parcelable f2211d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2212e = 0;
    public int f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f2213g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f2214h = f2207k;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f2215i = null;

    public final String toString() {
        String str;
        int iA;
        if (this.f2208a == -1) {
            return String.valueOf(this.f2209b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        switch (this.f2208a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb.append(str);
        switch (this.f2208a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f2209b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f2209b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f2216j);
                sb.append(" id=");
                int i2 = this.f2208a;
                if (i2 == -1) {
                    iA = a.a(this.f2209b);
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("called getResId() on " + this);
                    }
                    iA = this.f2212e;
                }
                sb.append(String.format("0x%08x", Integer.valueOf(iA)));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f2212e);
                if (this.f != 0) {
                    sb.append(" off=");
                    sb.append(this.f);
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f2209b);
                break;
        }
        if (this.f2213g != null) {
            sb.append(" tint=");
            sb.append(this.f2213g);
        }
        if (this.f2214h != f2207k) {
            sb.append(" mode=");
            sb.append(this.f2214h);
        }
        sb.append(")");
        return sb.toString();
    }
}
