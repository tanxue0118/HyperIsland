package p039p0;

import o1.a;
import p025j1.l;
import p1.c;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f4484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f4485c;

    public j(int i2, e eVar) {
        this.f4483a = i2;
        this.f4484b = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(float f, c cVar) throws Throwable {
        i iVar;
        if (cVar instanceof i) {
            iVar = (i) cVar;
            int i2 = iVar.f4482j;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                iVar.f4482j = i2 - Integer.MIN_VALUE;
            } else {
                iVar = new i(this, cVar);
            }
        } else {
            iVar = new i(this, cVar);
        }
        Object objG = iVar.f4480h;
        a aVar = a.f4158d;
        int i3 = iVar.f4482j;
        if (i3 == 0) {
            p000a.a.V(objG);
            Float f2 = new Float(f);
            iVar.f4479g = this;
            iVar.f4482j = 1;
            objG = this.f4484b.g(f2, iVar);
            if (objG == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = iVar.f4479g;
            p000a.a.V(objG);
        }
        this.f4485c += ((Number) objG).floatValue();
        return l.f3281a;
    }
}
