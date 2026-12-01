package E1;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class c implements D1.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w1.j f749d;

    /* JADX WARN: Multi-variable type inference failed */
    public c(String str, int i2, int i3, v1.e eVar) {
        w1.i.e(str, "input");
        this.f746a = str;
        this.f747b = i2;
        this.f748c = i3;
        this.f749d = (w1.j) eVar;
    }

    @Override // D1.g
    public final Iterator iterator() {
        return new b(this);
    }
}
