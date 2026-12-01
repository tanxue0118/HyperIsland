package p054x;

import p033n.AbstractC0274s;

/* JADX INFO: loaded from: classes.dex */
public final class r implements InterfaceC0338j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r f5334b = new r(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final r f5335c = new r(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0345q f5336d = new C0345q(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0345q f5337e = new C0345q(1);
    public static final C0345q f = new C0345q(2);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0345q f5338g = new C0345q(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5339a;

    public /* synthetic */ r(int i2) {
        this.f5339a = i2;
    }

    @Override // p054x.InterfaceC0338j
    public long a(C0342n c0342n, int i2) {
        switch (this.f5339a) {
            case 0:
                String str = c0342n.f.f4712a.f4703a.f4747a;
                int i3 = i2;
                while (true) {
                    if (i3 <= 0) {
                        i3 = 0;
                    } else if (str.charAt(i3 - 1) != '\n') {
                        i3--;
                    }
                }
                int length = str.length();
                while (i2 < length) {
                    if (str.charAt(i2) == '\n') {
                        return AbstractC0274s.b(i3, i2);
                    }
                    i2++;
                }
                i2 = str.length();
                return AbstractC0274s.b(i3, i2);
            default:
                return c0342n.f.k(i2);
        }
    }
}
