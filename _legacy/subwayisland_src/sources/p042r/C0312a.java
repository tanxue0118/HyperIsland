package p042r;

import E0.j;
import p018h0.p;

/* JADX INFO: renamed from: r.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0312a implements InterfaceC0315d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4621a;

    @Override // p042r.InterfaceC0315d
    public final void b(p pVar, int i2, int[] iArr, j jVar, int[] iArr2) {
        switch (this.f4621a) {
            case 0:
                AbstractC0320i.b(iArr, iArr2, false);
                break;
            case 1:
                AbstractC0320i.c(i2, iArr, iArr2, false);
                break;
            default:
                if (jVar != j.f732d) {
                    AbstractC0320i.c(i2, iArr, iArr2, true);
                } else {
                    AbstractC0320i.b(iArr, iArr2, false);
                }
                break;
        }
    }

    public final String toString() {
        switch (this.f4621a) {
            case 0:
                return "AbsoluteArrangement#Left";
            case 1:
                return "AbsoluteArrangement#Right";
            default:
                return "Arrangement#Start";
        }
    }
}
