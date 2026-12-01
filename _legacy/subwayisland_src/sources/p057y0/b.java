package p057y0;

import C.AbstractC0026n;
import p033n.AbstractC0278w;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f5486g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f5489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5491e;
    public final p059z0.b f;

    static {
        new b();
    }

    public b() {
        p059z0.b bVar = p059z0.b.f;
        this.f5487a = false;
        this.f5488b = 0;
        this.f5489c = true;
        this.f5490d = 1;
        this.f5491e = 1;
        this.f = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f5487a == bVar.f5487a && AbstractC0278w.e(this.f5488b, bVar.f5488b) && this.f5489c == bVar.f5489c && p032m1.b.g(this.f5490d, bVar.f5490d) && a.a(this.f5491e, bVar.f5491e) && i.a(null, null) && i.a(this.f, bVar.f);
    }

    public final int hashCode() {
        return this.f.f5701d.hashCode() + AbstractC0026n.b(this.f5491e, AbstractC0026n.b(this.f5490d, AbstractC0026n.c(AbstractC0026n.b(this.f5488b, Boolean.hashCode(this.f5487a) * 31, 31), 31, this.f5489c), 31), 961);
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("ImeOptions(singleLine=");
        sb.append(this.f5487a);
        sb.append(", capitalization=");
        int i2 = this.f5488b;
        String str3 = "None";
        if (AbstractC0278w.e(i2, -1)) {
            str = "Unspecified";
        } else if (AbstractC0278w.e(i2, 0)) {
            str = "None";
        } else if (AbstractC0278w.e(i2, 1)) {
            str = "Characters";
        } else if (AbstractC0278w.e(i2, 2)) {
            str = "Words";
        } else {
            str = AbstractC0278w.e(i2, 3) ? "Sentences" : "Invalid";
        }
        sb.append((Object) str);
        sb.append(", autoCorrect=");
        sb.append(this.f5489c);
        sb.append(", keyboardType=");
        int i3 = this.f5490d;
        if (p032m1.b.g(i3, 0)) {
            str2 = "Unspecified";
        } else if (p032m1.b.g(i3, 1)) {
            str2 = "Text";
        } else if (p032m1.b.g(i3, 2)) {
            str2 = "Ascii";
        } else if (p032m1.b.g(i3, 3)) {
            str2 = "Number";
        } else if (p032m1.b.g(i3, 4)) {
            str2 = "Phone";
        } else if (p032m1.b.g(i3, 5)) {
            str2 = "Uri";
        } else if (p032m1.b.g(i3, 6)) {
            str2 = "Email";
        } else if (p032m1.b.g(i3, 7)) {
            str2 = "Password";
        } else if (p032m1.b.g(i3, 8)) {
            str2 = "NumberPassword";
        } else {
            str2 = p032m1.b.g(i3, 9) ? "Decimal" : "Invalid";
        }
        sb.append((Object) str2);
        sb.append(", imeAction=");
        int i4 = this.f5491e;
        if (a.a(i4, -1)) {
            str3 = "Unspecified";
        } else if (!a.a(i4, 0)) {
            if (a.a(i4, 1)) {
                str3 = "Default";
            } else if (a.a(i4, 2)) {
                str3 = "Go";
            } else if (a.a(i4, 3)) {
                str3 = "Search";
            } else if (a.a(i4, 4)) {
                str3 = "Send";
            } else if (a.a(i4, 5)) {
                str3 = "Previous";
            } else if (a.a(i4, 6)) {
                str3 = "Next";
            } else {
                str3 = a.a(i4, 7) ? "Done" : "Invalid";
            }
        }
        sb.append((Object) str3);
        sb.append(", platformImeOptions=null, hintLocales=");
        sb.append(this.f);
        sb.append(')');
        return sb.toString();
    }
}
