package p039p0;

import E0.h;
import p025j1.l;
import v1.c;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class d extends j implements c {
    public static final d f = new d(1, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final d f4465g = new d(1, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final d f4466h = new d(1, 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f4467e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(int i2, int i3) {
        super(i2);
        this.f4467e = i3;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        switch (this.f4467e) {
            case 0:
                ((Number) obj).longValue();
                return l.f3281a;
            case 1:
                return Integer.valueOf(((m) obj).f4489b);
            default:
                h hVar = ((m) obj).f4490c;
                return Integer.valueOf(hVar.f730d - hVar.f728b);
        }
    }
}
