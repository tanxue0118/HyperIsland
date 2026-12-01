package p016g1;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f2707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Integer f2708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f2709c;

    public v(long j2, int i2) {
        HashMap map = new HashMap();
        j2 = (i2 & 4) != 0 ? 0L : j2;
        this.f2707a = map;
        this.f2708b = null;
        this.f2709c = j2;
    }
}
