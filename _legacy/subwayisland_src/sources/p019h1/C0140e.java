package p019h1;

import C.r;
import p000a.a;
import p025j1.l;
import p042r.E;
import p058z.G;
import v1.f;
import w1.i;

/* JADX INFO: renamed from: h1.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0140e implements f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0140e f2839e = new C0140e(0);
    public static final C0140e f = new C0140e(1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0140e f2840g = new C0140e(2);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0140e f2841h = new C0140e(3);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0140e f2842i = new C0140e(4);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2843d;

    public /* synthetic */ C0140e(int i2) {
        this.f2843d = i2;
    }

    @Override // v1.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        switch (this.f2843d) {
            case 0:
                r rVar = (r) obj2;
                int iIntValue = ((Number) obj3).intValue();
                i.e((E) obj, "$this$Button");
                if ((iIntValue & 17) == 16 && rVar.y()) {
                    rVar.L();
                } else {
                    G.b("自测地铁", null, 0L, a.w(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, rVar, 3078, 0, 131062);
                }
                break;
            case 1:
                r rVar2 = (r) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                i.e((E) obj, "$this$Button");
                if ((iIntValue2 & 17) == 16 && rVar2.y()) {
                    rVar2.L();
                } else {
                    G.b("自测公交", null, 0L, a.w(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, rVar2, 3078, 0, 131062);
                }
                break;
            case 2:
                r rVar3 = (r) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                i.e((E) obj, "$this$Button");
                if ((iIntValue3 & 17) == 16 && rVar3.y()) {
                    rVar3.L();
                } else {
                    G.b("结束自测", null, 0L, a.w(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, rVar3, 3078, 0, 131062);
                }
                break;
            case 3:
                r rVar4 = (r) obj2;
                int iIntValue4 = ((Number) obj3).intValue();
                i.e((E) obj, "$this$Button");
                if ((iIntValue4 & 17) == 16 && rVar4.y()) {
                    rVar4.L();
                } else {
                    G.b("查看日志", null, 0L, a.w(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, rVar4, 3078, 0, 131062);
                }
                break;
            default:
                r rVar5 = (r) obj2;
                int iIntValue5 = ((Number) obj3).intValue();
                i.e((E) obj, "$this$Button");
                if ((iIntValue5 & 17) == 16 && rVar5.y()) {
                    rVar5.L();
                } else {
                    G.b("复制环境", null, 0L, a.w(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, rVar5, 3078, 0, 131062);
                }
                break;
        }
        return l.f3281a;
    }
}
