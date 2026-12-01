package p027k0;

import java.util.ArrayList;
import p024j0.e0;
import p041q0.f;

/* JADX INFO: loaded from: classes.dex */
public final class B0 implements e0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3299d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f3300e;
    public Float f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Float f3301g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f f3302h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f3303i = null;

    public B0(int i2, ArrayList arrayList) {
        this.f3299d = i2;
        this.f3300e = arrayList;
    }

    @Override // p024j0.e0
    public final boolean e() {
        return this.f3300e.contains(this);
    }
}
