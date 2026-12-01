package p041q0;

import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f4598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4599c;

    public r(String str, e eVar) {
        this.f4597a = str;
        this.f4598b = eVar;
    }

    public final void a(h hVar, Object obj) {
        hVar.c(this, obj);
    }

    public final String toString() {
        return "AccessibilityKey: " + this.f4597a;
    }

    public /* synthetic */ r(String str) {
        this(str, n.f4564p);
    }

    public r(String str, boolean z2, e eVar) {
        this(str, eVar);
        this.f4599c = z2;
    }
}
