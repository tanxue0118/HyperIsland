package androidx.lifecycle;

/* JADX INFO: renamed from: androidx.lifecycle.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0119l {
    public static EnumC0121n a(EnumC0122o enumC0122o) {
        w1.i.e(enumC0122o, "state");
        int iOrdinal = enumC0122o.ordinal();
        if (iOrdinal == 1) {
            return EnumC0121n.ON_CREATE;
        }
        if (iOrdinal == 2) {
            return EnumC0121n.ON_START;
        }
        if (iOrdinal != 3) {
            return null;
        }
        return EnumC0121n.ON_RESUME;
    }
}
