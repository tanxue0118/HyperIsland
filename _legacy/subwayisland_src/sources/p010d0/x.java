package p010d0;

import p025j1.l;
import v1.c;

/* JADX INFO: loaded from: classes.dex */
public final class x implements c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public v f2490d;

    @Override // v1.c
    public final Object j(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        v vVar = this.f2490d;
        if (vVar != null) {
            vVar.f2487c = zBooleanValue;
        }
        return l.f3281a;
    }
}
