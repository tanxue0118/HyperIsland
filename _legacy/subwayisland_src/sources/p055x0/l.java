package p055x0;

import p028k1.m;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Comparable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l f5369e;
    public static final l f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final l f5370g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final l f5371h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final l f5372i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5373d;

    static {
        l lVar = new l(100);
        l lVar2 = new l(200);
        l lVar3 = new l(300);
        l lVar4 = new l(400);
        l lVar5 = new l(500);
        l lVar6 = new l(600);
        f5369e = lVar6;
        l lVar7 = new l(700);
        l lVar8 = new l(800);
        l lVar9 = new l(900);
        f = lVar4;
        f5370g = lVar5;
        f5371h = lVar6;
        f5372i = lVar7;
        m.Y(lVar, lVar2, lVar3, lVar4, lVar5, lVar6, lVar7, lVar8, lVar9);
    }

    public l(int i2) {
        this.f5373d = i2;
        if (1 > i2 || i2 >= 1001) {
            throw new IllegalArgumentException(("Font weight can be in range [1, 1000]. Current value: " + i2).toString());
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return i.f(this.f5373d, ((l) obj).f5373d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l) {
            return this.f5373d == ((l) obj).f5373d;
        }
        return false;
    }

    public final int hashCode() {
        return this.f5373d;
    }

    public final String toString() {
        return "FontWeight(weight=" + this.f5373d + ')';
    }
}
