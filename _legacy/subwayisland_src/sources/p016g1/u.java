package p016g1;

import java.util.HashMap;
import p004b0.c;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f2705a = new u();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f2706b = new HashMap();

    public final synchronized Integer a(p pVar) {
        int i2;
        String str = pVar.f2672a;
        if (pVar.f2688r) {
            f2706b.remove(str);
            return 100;
        }
        Integer num = pVar.f2692v;
        int size = pVar.f2691u.size();
        Integer num2 = pVar.f2678h;
        boolean z2 = num2 != null && size < num2.intValue();
        if (num != null && size >= 2 && !z2) {
            int iS = (c.s(num.intValue(), 0, size - 1) * 100) / size;
            f2706b.put(str, new t(size - num.intValue(), pVar.f2689s, pVar.f2673b));
            return Integer.valueOf(c.s(iS, 0, 99));
        }
        Integer num3 = pVar.f2676e;
        if (num3 == null) {
            return pVar.f2679i;
        }
        int iIntValue = num3.intValue();
        Integer num4 = pVar.f2678h;
        if (num4 != null && num4.intValue() > 1) {
            int iS2 = c.s(iIntValue, 0, num4.intValue());
            int iIntValue2 = ((num4.intValue() - iS2) * 100) / num4.intValue();
            f2706b.put(str, new t(iS2, pVar.f2689s, pVar.f2673b));
            return Integer.valueOf(c.s(iIntValue2, 0, 99));
        }
        long j2 = pVar.f2689s;
        Long lValueOf = Long.valueOf(j2);
        if (j2 <= 0) {
            lValueOf = null;
        }
        long jLongValue = lValueOf != null ? lValueOf.longValue() : System.currentTimeMillis();
        HashMap map = f2706b;
        t tVar = (t) map.get(str);
        if (tVar != null && jLongValue - tVar.f2704c <= 600000 && i.a(tVar.f2702a, pVar.f2673b) && iIntValue <= (i2 = tVar.f2703b)) {
            tVar.f2704c = jLongValue;
            int iMax = Math.max(i2, iIntValue);
            tVar.f2703b = iMax;
            if (iMax <= 0) {
                return null;
            }
            int i3 = iMax - iIntValue;
            if (i3 < 0) {
                i3 = 0;
            }
            return Integer.valueOf(c.s((i3 * 100) / iMax, 0, 99));
        }
        map.put(str, new t(iIntValue, jLongValue, pVar.f2673b));
        return 0;
    }
}
