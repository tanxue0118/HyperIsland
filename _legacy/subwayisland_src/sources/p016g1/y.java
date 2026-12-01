package p016g1;

import C.AbstractC0026n;
import java.util.List;
import p028k1.t;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final H f2717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2718c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f2719d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f2720e;
    public final String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f2721g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f2722h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f2723i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Integer f2724j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f2725k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f2726l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Integer f2727m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Integer f2728n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f2729o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f2730p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f2731q;

    public y(String str, H h2, String str2, String str3, String str4, String str5, List list, Integer num, Integer num2, Integer num3, String str6, String str7, Integer num4, Integer num5, int i2, int i3, boolean z2) {
        i.e(list, "stations");
        this.f2716a = str;
        this.f2717b = h2;
        this.f2718c = str2;
        this.f2719d = str3;
        this.f2720e = str4;
        this.f = str5;
        this.f2721g = list;
        this.f2722h = num;
        this.f2723i = num2;
        this.f2724j = num3;
        this.f2725k = str6;
        this.f2726l = str7;
        this.f2727m = num4;
        this.f2728n = num5;
        this.f2729o = i2;
        this.f2730p = i3;
        this.f2731q = z2;
    }

    public final boolean a() {
        return (this.f2721g.size() < 2 && this.f2720e == null && this.f2718c == null) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return i.a(this.f2716a, yVar.f2716a) && this.f2717b == yVar.f2717b && i.a(this.f2718c, yVar.f2718c) && i.a(this.f2719d, yVar.f2719d) && i.a(this.f2720e, yVar.f2720e) && i.a(this.f, yVar.f) && i.a(this.f2721g, yVar.f2721g) && i.a(this.f2722h, yVar.f2722h) && i.a(this.f2723i, yVar.f2723i) && i.a(this.f2724j, yVar.f2724j) && i.a(this.f2725k, yVar.f2725k) && i.a(this.f2726l, yVar.f2726l) && i.a(this.f2727m, yVar.f2727m) && i.a(this.f2728n, yVar.f2728n) && this.f2729o == yVar.f2729o && this.f2730p == yVar.f2730p && this.f2731q == yVar.f2731q;
    }

    public final int hashCode() {
        String str = this.f2716a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        H h2 = this.f2717b;
        int iHashCode2 = (iHashCode + (h2 == null ? 0 : h2.hashCode())) * 31;
        String str2 = this.f2718c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f2719d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f2720e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f;
        int iHashCode6 = (this.f2721g.hashCode() + ((iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31)) * 31;
        Integer num = this.f2722h;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f2723i;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f2724j;
        int iHashCode9 = (iHashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str6 = this.f2725k;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f2726l;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num4 = this.f2727m;
        int iHashCode12 = (iHashCode11 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.f2728n;
        return Boolean.hashCode(this.f2731q) + AbstractC0026n.b(this.f2730p, AbstractC0026n.b(this.f2729o, (iHashCode12 + (num5 != null ? num5.hashCode() : 0)) * 31, 31), 31);
    }

    public final String toString() {
        return "ScreenNav(lineName=" + this.f2716a + ", mode=" + this.f2717b + ", boardStation=" + this.f2718c + ", nextStation=" + this.f2719d + ", destination=" + this.f2720e + ", transferStation=" + this.f + ", stations=" + this.f2721g + ", remainStations=" + this.f2722h + ", totalStations=" + this.f2723i + ", etaMinutes=" + this.f2724j + ", etaClock=" + this.f2725k + ", transferLine=" + this.f2726l + ", transferWalkMinutes=" + this.f2727m + ", transferWalkMeters=" + this.f2728n + ", sampleCount=" + this.f2729o + ", stationCount=" + this.f2730p + ", legMode=" + this.f2731q + ")";
    }

    public /* synthetic */ y(String str, H h2, String str2, String str3, String str4, String str5, List list, Integer num, Integer num2, Integer num3, String str6, String str7, Integer num4, Integer num5, int i2, int i3, int i4) {
        this((i4 & 1) != 0 ? null : str, (i4 & 2) != 0 ? null : h2, (i4 & 4) != 0 ? null : str2, (i4 & 8) != 0 ? null : str3, (i4 & 16) != 0 ? null : str4, (i4 & 32) != 0 ? null : str5, (i4 & 64) != 0 ? t.f3712d : list, (i4 & 128) != 0 ? null : num, (i4 & 256) != 0 ? null : num2, (i4 & 512) != 0 ? null : num3, (i4 & 1024) != 0 ? null : str6, (i4 & 2048) != 0 ? null : str7, (i4 & 4096) != 0 ? null : num4, (i4 & 8192) != 0 ? null : num5, (i4 & 16384) != 0 ? 0 : i2, (i4 & 32768) != 0 ? 0 : i3, false);
    }
}
