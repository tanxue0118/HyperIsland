package D0;

import java.util.ArrayList;
import p028k1.w;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f664b = new h(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f665c = new h(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f666a;

    public h(int i2) {
        this.f666a = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h) {
            return this.f666a == ((h) obj).f666a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f666a;
    }

    public final String toString() {
        int i2 = this.f666a;
        if (i2 == 0) {
            return "TextDecoration.None";
        }
        ArrayList arrayList = new ArrayList();
        if ((i2 & 1) != 0) {
            arrayList.add("Underline");
        }
        if ((i2 & 2) != 0) {
            arrayList.add("LineThrough");
        }
        if (arrayList.size() == 1) {
            return "TextDecoration." + ((String) arrayList.get(0));
        }
        return "TextDecoration[" + w.z(arrayList, ", ") + ']';
    }
}
