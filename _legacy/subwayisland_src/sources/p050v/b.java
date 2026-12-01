package p050v;

import p025j1.l;
import v1.c;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class b extends j implements c {
    public static final b f = new b(1, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f4963g = new b(1, 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f4964e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i2, int i3) {
        super(i2);
        this.f4964e = i3;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        switch (this.f4964e) {
            case 0:
                return Long.valueOf(((Number) obj).longValue());
            default:
                return l.f3281a;
        }
    }
}
