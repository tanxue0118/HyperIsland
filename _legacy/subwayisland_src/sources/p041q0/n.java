package p041q0;

import com.subwayisland.XposedInit;
import java.util.ArrayList;
import java.util.List;
import p025j1.c;
import p028k1.l;
import v1.e;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class n extends j implements e {
    public static final n f = new n(2, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final n f4555g = new n(2, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final n f4556h = new n(2, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final n f4557i = new n(2, 3);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final n f4558j = new n(2, 4);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final n f4559k = new n(2, 5);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final n f4560l = new n(2, 6);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final n f4561m = new n(2, 7);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final n f4562n = new n(2, 8);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final n f4563o = new n(2, 9);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final n f4564p = new n(2, 10);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f4565e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(int i2, int i3) {
        super(i2);
        this.f4565e = i3;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        String str;
        c cVar;
        switch (this.f4565e) {
            case 0:
                List list = (List) obj;
                List list2 = (List) obj2;
                if (list == null) {
                    return list2;
                }
                ArrayList arrayListV0 = l.v0(list);
                arrayListV0.addAll(list2);
                return arrayListV0;
            case 1:
                return (p025j1.l) obj;
            case 2:
                throw new IllegalStateException("merge function called on unmergeable property IsPopup. A popup should not be a child of a clickable/focusable node.");
            case 3:
                throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
            case 4:
                e eVar = (e) obj;
                int i2 = ((e) obj2).f4514a;
                return eVar;
            case 5:
                return (String) obj;
            case 6:
                List list3 = (List) obj;
                List list4 = (List) obj2;
                if (list3 == null) {
                    return list4;
                }
                ArrayList arrayListV1 = l.v0(list3);
                arrayListV1.addAll(list4);
                return arrayListV1;
            case 7:
                Float f2 = (Float) obj;
                ((Number) obj2).floatValue();
                return f2;
            case XposedInit.$stable /* 8 */:
                Boolean bool = (Boolean) obj;
                ((Boolean) obj2).booleanValue();
                return bool;
            case 9:
                a aVar = (a) obj;
                a aVar2 = (a) obj2;
                if (aVar == null || (str = aVar.f4507a) == null) {
                    str = aVar2.f4507a;
                }
                if (aVar == null || (cVar = aVar.f4508b) == null) {
                    cVar = aVar2.f4508b;
                }
                return new a(str, cVar);
            default:
                return obj == null ? obj2 : obj;
        }
    }
}
