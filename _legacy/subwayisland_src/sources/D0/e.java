package D0;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f658c = new e(d.f656b, 17);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f660b;

    public e(float f, int i2) {
        this.f659a = f;
        this.f660b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        float f = eVar.f659a;
        float f2 = d.f655a;
        return Float.compare(this.f659a, f) == 0 && this.f660b == eVar.f660b;
    }

    public final int hashCode() {
        float f = d.f655a;
        return Integer.hashCode(this.f660b) + (Float.hashCode(this.f659a) * 31);
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("LineHeightStyle(alignment=");
        float f = this.f659a;
        if (f == 0.0f) {
            float f2 = d.f655a;
            str = "LineHeightStyle.Alignment.Top";
        } else if (f == d.f655a) {
            str = "LineHeightStyle.Alignment.Center";
        } else if (f == d.f656b) {
            str = "LineHeightStyle.Alignment.Proportional";
        } else if (f == d.f657c) {
            str = "LineHeightStyle.Alignment.Bottom";
        } else {
            str = "LineHeightStyle.Alignment(topPercentage = " + f + ')';
        }
        sb.append((Object) str);
        sb.append(", trim=");
        int i2 = this.f660b;
        if (i2 == 1) {
            str2 = "LineHeightStyle.Trim.FirstLineTop";
        } else if (i2 == 16) {
            str2 = "LineHeightStyle.Trim.LastLineBottom";
        } else if (i2 == 17) {
            str2 = "LineHeightStyle.Trim.Both";
        } else {
            str2 = i2 == 0 ? "LineHeightStyle.Trim.None" : "Invalid";
        }
        sb.append((Object) str2);
        sb.append(')');
        return sb.toString();
    }
}
