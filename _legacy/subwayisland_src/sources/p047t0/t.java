package p047t0;

import android.text.Layout;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Layout.Alignment f4920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Layout.Alignment f4921b;

    static {
        Layout.Alignment[] alignmentArrValues = Layout.Alignment.values();
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        Layout.Alignment alignment2 = alignment;
        for (Layout.Alignment alignment3 : alignmentArrValues) {
            if (i.a(alignment3.name(), "ALIGN_LEFT")) {
                alignment = alignment3;
            } else if (i.a(alignment3.name(), "ALIGN_RIGHT")) {
                alignment2 = alignment3;
            }
        }
        f4920a = alignment;
        f4921b = alignment2;
    }
}
