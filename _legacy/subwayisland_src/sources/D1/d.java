package D1;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class d implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v1.c f686c;

    public d(f fVar, boolean z2, v1.c cVar) {
        this.f684a = fVar;
        this.f685b = z2;
        this.f686c = cVar;
    }

    @Override // D1.g
    public final Iterator iterator() {
        return new c(this);
    }
}
