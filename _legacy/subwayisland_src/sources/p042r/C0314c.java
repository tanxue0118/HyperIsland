package p042r;

import E0.j;
import p018h0.p;

/* JADX INFO: renamed from: r.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0314c implements InterfaceC0315d, InterfaceC0318g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f4625b;

    public C0314c(int i2) {
        this.f4624a = i2;
        switch (i2) {
            case 1:
                this.f4625b = 0;
                break;
            case 2:
                this.f4625b = 0;
                break;
            case 3:
                this.f4625b = 0;
                break;
            default:
                this.f4625b = 0;
                break;
        }
    }

    @Override // p042r.InterfaceC0315d, p042r.InterfaceC0318g
    public final float a() {
        switch (this.f4624a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return this.f4625b;
    }

    @Override // p042r.InterfaceC0315d
    public final void b(p pVar, int i2, int[] iArr, j jVar, int[] iArr2) {
        switch (this.f4624a) {
            case 0:
                if (jVar != j.f732d) {
                    AbstractC0320i.a(i2, iArr, iArr2, true);
                } else {
                    AbstractC0320i.a(i2, iArr, iArr2, false);
                }
                break;
            case 1:
                if (jVar != j.f732d) {
                    AbstractC0320i.d(i2, iArr, iArr2, true);
                } else {
                    AbstractC0320i.d(i2, iArr, iArr2, false);
                }
                break;
            case 2:
                if (jVar != j.f732d) {
                    AbstractC0320i.e(i2, iArr, iArr2, true);
                } else {
                    AbstractC0320i.e(i2, iArr, iArr2, false);
                }
                break;
            default:
                if (jVar != j.f732d) {
                    AbstractC0320i.f(i2, iArr, iArr2, true);
                } else {
                    AbstractC0320i.f(i2, iArr, iArr2, false);
                }
                break;
        }
    }

    @Override // p042r.InterfaceC0318g
    public final void c(int i2, p pVar, int[] iArr, int[] iArr2) {
        switch (this.f4624a) {
            case 0:
                AbstractC0320i.a(i2, iArr, iArr2, false);
                break;
            case 1:
                AbstractC0320i.d(i2, iArr, iArr2, false);
                break;
            case 2:
                AbstractC0320i.e(i2, iArr, iArr2, false);
                break;
            default:
                AbstractC0320i.f(i2, iArr, iArr2, false);
                break;
        }
    }

    public final String toString() {
        switch (this.f4624a) {
            case 0:
                return "Arrangement#Center";
            case 1:
                return "Arrangement#SpaceAround";
            case 2:
                return "Arrangement#SpaceBetween";
            default:
                return "Arrangement#SpaceEvenly";
        }
    }
}
