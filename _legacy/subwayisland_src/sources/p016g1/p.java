package p016g1;

import C.AbstractC0026n;
import java.util.List;
import p028k1.l;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f2675d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f2676e;
    public final Integer f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f2677g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f2678h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f2679i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final H f2680j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f2681k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f2682l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Integer f2683m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Integer f2684n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f2685o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String f2686p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Integer f2687q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f2688r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final long f2689s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final String f2690t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final List f2691u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Integer f2692v;

    public p(String str, String str2, String str3, String str4, Integer num, Integer num2, String str5, Integer num3, Integer num4, H h2, String str6, String str7, Integer num5, Integer num6, String str8, String str9, Integer num7, boolean z2, long j2, String str10, List list, Integer num8) {
        i.e(str, "pkg");
        i.e(h2, "mode");
        i.e(str10, "source");
        i.e(list, "stations");
        this.f2672a = str;
        this.f2673b = str2;
        this.f2674c = str3;
        this.f2675d = str4;
        this.f2676e = num;
        this.f = num2;
        this.f2677g = str5;
        this.f2678h = num3;
        this.f2679i = num4;
        this.f2680j = h2;
        this.f2681k = str6;
        this.f2682l = str7;
        this.f2683m = num5;
        this.f2684n = num6;
        this.f2685o = str8;
        this.f2686p = str9;
        this.f2687q = num7;
        this.f2688r = z2;
        this.f2689s = j2;
        this.f2690t = str10;
        this.f2691u = list;
        this.f2692v = num8;
    }

    public static p a(p pVar, String str, String str2, String str3, Integer num, Integer num2, String str4, Integer num3, Integer num4, H h2, String str5, String str6, Integer num5, Integer num6, String str7, String str8, Integer num7, boolean z2, long j2, String str9, List list, Integer num8, int i2) {
        String str10 = pVar.f2672a;
        String str11 = (i2 & 2) != 0 ? pVar.f2673b : str;
        String str12 = (i2 & 4) != 0 ? pVar.f2674c : str2;
        String str13 = (i2 & 8) != 0 ? pVar.f2675d : str3;
        Integer num9 = (i2 & 16) != 0 ? pVar.f2676e : num;
        Integer num10 = (i2 & 32) != 0 ? pVar.f : num2;
        String str14 = (i2 & 64) != 0 ? pVar.f2677g : str4;
        Integer num11 = (i2 & 128) != 0 ? pVar.f2678h : num3;
        Integer num12 = (i2 & 256) != 0 ? pVar.f2679i : num4;
        H h3 = (i2 & 512) != 0 ? pVar.f2680j : h2;
        String str15 = (i2 & 1024) != 0 ? pVar.f2681k : str5;
        String str16 = (i2 & 2048) != 0 ? pVar.f2682l : str6;
        Integer num13 = (i2 & 4096) != 0 ? pVar.f2683m : num5;
        Integer num14 = (i2 & 8192) != 0 ? pVar.f2684n : num6;
        String str17 = (i2 & 16384) != 0 ? pVar.f2685o : str7;
        String str18 = (i2 & 32768) != 0 ? pVar.f2686p : str8;
        Integer num15 = (i2 & 65536) != 0 ? pVar.f2687q : num7;
        boolean z3 = (i2 & 131072) != 0 ? pVar.f2688r : z2;
        long j3 = (i2 & 262144) != 0 ? pVar.f2689s : j2;
        String str19 = (i2 & 524288) != 0 ? pVar.f2690t : str9;
        List list2 = (1048576 & i2) != 0 ? pVar.f2691u : list;
        Integer num16 = (i2 & 2097152) != 0 ? pVar.f2692v : num8;
        pVar.getClass();
        i.e(str10, "pkg");
        i.e(h3, "mode");
        i.e(str19, "source");
        i.e(list2, "stations");
        return new p(str10, str11, str12, str13, num9, num10, str14, num11, num12, h3, str15, str16, num13, num14, str17, str18, num15, z3, j3, str19, list2, num16);
    }

    public final String b() {
        String str;
        Integer num = this.f2692v;
        return (num == null || (str = (String) l.i0(num.intValue(), this.f2691u)) == null) ? this.f2674c : str;
    }

    public final p c(p pVar) {
        if (pVar == null) {
            return this;
        }
        String str = this.f2673b;
        String str2 = str == null ? pVar.f2673b : str;
        String str3 = this.f2674c;
        if (str3 == null) {
            str3 = pVar.f2674c;
        }
        String str4 = this.f2675d;
        if (str4 == null) {
            str4 = pVar.f2675d;
        }
        Integer num = this.f2676e;
        if (num == null) {
            num = pVar.f2676e;
        }
        Integer num2 = this.f;
        if (num2 == null) {
            num2 = pVar.f;
        }
        String str5 = this.f2677g;
        if (str5 == null) {
            str5 = pVar.f2677g;
        }
        String str6 = str5;
        Integer num3 = this.f2678h;
        if (num3 == null) {
            num3 = pVar.f2678h;
        }
        Integer num4 = num3;
        String str7 = this.f2681k;
        if (str7 == null) {
            str7 = pVar.f2681k;
        }
        String str8 = str7;
        String str9 = this.f2682l;
        if (str9 == null) {
            str9 = pVar.f2682l;
        }
        String str10 = str9;
        Integer num5 = this.f2683m;
        if (num5 == null) {
            num5 = pVar.f2683m;
        }
        Integer num6 = num5;
        Integer num7 = this.f2684n;
        if (num7 == null) {
            num7 = pVar.f2684n;
        }
        Integer num8 = num7;
        String str11 = this.f2685o;
        if (str11 == null) {
            str11 = pVar.f2685o;
        }
        String str12 = str11;
        String str13 = this.f2686p;
        if (str13 == null) {
            str13 = pVar.f2686p;
        }
        String str14 = str13;
        Integer num9 = this.f2687q;
        if (num9 == null) {
            num9 = pVar.f2687q;
        }
        Integer num10 = num9;
        List list = this.f2691u;
        int size = list.size();
        List list2 = pVar.f2691u;
        List list3 = size >= list2.size() ? list : list2;
        Integer num11 = this.f2692v;
        if (num11 == null) {
            num11 = pVar.f2692v;
        }
        return a(this, str2, str3, str4, num, num2, str6, num4, null, str == null ? pVar.f2680j : this.f2680j, str8, str10, num6, num8, str12, str14, num10, this.f2688r || pVar.f2688r, 0L, null, list3, num11, 786689);
    }

    public final boolean d() {
        String str;
        String str2;
        return (this.f2688r || this.f2681k == null || (str = this.f2682l) == null || (str2 = this.f2674c) == null || !E1.i.f0(str2, str, false)) ? false : true;
    }

    public final boolean e() {
        return (this.f2683m == null && this.f2684n == null) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return i.a(this.f2672a, pVar.f2672a) && i.a(this.f2673b, pVar.f2673b) && i.a(this.f2674c, pVar.f2674c) && i.a(this.f2675d, pVar.f2675d) && i.a(this.f2676e, pVar.f2676e) && i.a(this.f, pVar.f) && i.a(this.f2677g, pVar.f2677g) && i.a(this.f2678h, pVar.f2678h) && i.a(this.f2679i, pVar.f2679i) && this.f2680j == pVar.f2680j && i.a(this.f2681k, pVar.f2681k) && i.a(this.f2682l, pVar.f2682l) && i.a(this.f2683m, pVar.f2683m) && i.a(this.f2684n, pVar.f2684n) && i.a(this.f2685o, pVar.f2685o) && i.a(this.f2686p, pVar.f2686p) && i.a(this.f2687q, pVar.f2687q) && this.f2688r == pVar.f2688r && this.f2689s == pVar.f2689s && i.a(this.f2690t, pVar.f2690t) && i.a(this.f2691u, pVar.f2691u) && i.a(this.f2692v, pVar.f2692v);
    }

    public final String f() {
        String str = this.f2674c;
        String str2 = this.f2673b;
        if (str2 == null || str == null) {
            if (str2 != null) {
                return str2;
            }
            return str != null ? str : this.f2680j.a().concat("导航");
        }
        return str2 + " · " + str;
    }

    public final boolean g() {
        return (this.f2688r || (this.f2673b == null && this.f2674c == null)) ? false : true;
    }

    public final String h() {
        Integer num = this.f2683m;
        if (num != null) {
            return "步行 " + num + " 米";
        }
        Integer num2 = this.f2684n;
        if (num2 == null) {
            return null;
        }
        return "步行约 " + num2 + " 分钟";
    }

    public final int hashCode() {
        int iHashCode = this.f2672a.hashCode() * 31;
        String str = this.f2673b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f2674c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f2675d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.f2676e;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.f2677g;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num3 = this.f2678h;
        int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.f2679i;
        int iHashCode9 = (this.f2680j.hashCode() + ((iHashCode8 + (num4 == null ? 0 : num4.hashCode())) * 31)) * 31;
        String str5 = this.f2681k;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f2682l;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num5 = this.f2683m;
        int iHashCode12 = (iHashCode11 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.f2684n;
        int iHashCode13 = (iHashCode12 + (num6 == null ? 0 : num6.hashCode())) * 31;
        String str7 = this.f2685o;
        int iHashCode14 = (iHashCode13 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f2686p;
        int iHashCode15 = (iHashCode14 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num7 = this.f2687q;
        int iHashCode16 = (this.f2691u.hashCode() + ((this.f2690t.hashCode() + AbstractC0026n.d(this.f2689s, AbstractC0026n.c((iHashCode15 + (num7 == null ? 0 : num7.hashCode())) * 31, 31, this.f2688r), 31)) * 31)) * 31;
        Integer num8 = this.f2692v;
        return iHashCode16 + (num8 != null ? num8.hashCode() : 0);
    }

    public final String i() {
        String strH;
        String str = this.f2681k;
        if (str == null || (strH = h()) == null) {
            return null;
        }
        return strH + "换乘" + str;
    }

    public final String toString() {
        return "NavState(pkg=" + this.f2672a + ", lineName=" + this.f2673b + ", nextStation=" + this.f2674c + ", destination=" + this.f2675d + ", remainStations=" + this.f2676e + ", etaMinutes=" + this.f + ", etaText=" + this.f2677g + ", totalStations=" + this.f2678h + ", progressPercent=" + this.f2679i + ", mode=" + this.f2680j + ", transferLine=" + this.f2681k + ", transferStation=" + this.f2682l + ", transferWalkMeters=" + this.f2683m + ", transferWalkMinutes=" + this.f2684n + ", walkTo=" + this.f2685o + ", exitPort=" + this.f2686p + ", waitMinutes=" + this.f2687q + ", terminal=" + this.f2688r + ", updatedAt=" + this.f2689s + ", source=" + this.f2690t + ", stations=" + this.f2691u + ", stationIndex=" + this.f2692v + ")";
    }

    public /* synthetic */ p(String str, String str2, String str3, String str4, Integer num, Integer num2, String str5, Integer num3, Integer num4, H h2, String str6, String str7, Integer num5, Integer num6, String str8, String str9, Integer num7, boolean z2, long j2, String str10, List list, Integer num8, int i2) {
        this(str, str2, str3, str4, num, (i2 & 32) != 0 ? null : num2, (i2 & 64) != 0 ? null : str5, num3, (i2 & 256) != 0 ? null : num4, h2, (i2 & 1024) != 0 ? null : str6, (i2 & 2048) != 0 ? null : str7, (i2 & 4096) != 0 ? null : num5, (i2 & 8192) != 0 ? null : num6, (i2 & 16384) != 0 ? null : str8, (32768 & i2) != 0 ? null : str9, (65536 & i2) != 0 ? null : num7, (131072 & i2) != 0 ? false : z2, (i2 & 262144) != 0 ? System.currentTimeMillis() : j2, str10, list, num8);
    }
}
