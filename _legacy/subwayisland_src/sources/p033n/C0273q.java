package p033n;

import p024j0.B;
import p025j1.l;
import v1.c;
import w1.j;

/* JADX INFO: renamed from: n.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0273q extends j implements c {
    public static final C0273q f = new C0273q(1, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0273q f4041g = new C0273q(1, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0273q f4042h = new C0273q(1, 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f4043e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0273q(int i2, int i3) {
        super(i2);
        this.f4043e = i3;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        switch (this.f4043e) {
            case 0:
                ((B) obj).b();
                return l.f3281a;
            case 1:
                ((Number) obj).longValue();
                return l.f3281a;
            default:
                return new n0(((Number) obj).intValue());
        }
    }
}
