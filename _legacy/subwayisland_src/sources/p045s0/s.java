package p045s0;

import D0.e;
import D0.g;
import D0.i;
import D0.n;
import E0.l;
import E0.m;
import p000a.a;
import p004b0.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f4796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f4797b = 0;

    static {
        m[] mVarArr = l.f735b;
        f4796a = l.f736c;
    }

    public static final r a(r rVar, int i2, int i3, long j2, D0.m mVar, t tVar, e eVar, int i4, int i5, n nVar) {
        long j3;
        int i6 = i2;
        int i7 = i3;
        D0.m mVar2 = mVar;
        t tVar2 = tVar;
        e eVar2 = eVar;
        int i8 = i4;
        int i9 = i5;
        n nVar2 = nVar;
        if (g.a(i2, Integer.MIN_VALUE) || g.a(i2, rVar.f4788a)) {
            if (a.B(j2)) {
                j3 = j2;
            } else {
                j3 = j2;
                if (l.a(j3, rVar.f4790c)) {
                }
            }
            if ((mVar2 == null || mVar2.equals(rVar.f4791d)) && ((i.a(i7, Integer.MIN_VALUE) || i.a(i7, rVar.f4789b)) && ((tVar2 == null || tVar2.equals(rVar.f4792e)) && ((eVar2 == null || eVar2.equals(rVar.f)) && ((i8 == 0 || i8 == rVar.f4793g) && ((c.z(i9, Integer.MIN_VALUE) || c.z(i9, rVar.f4794h)) && (nVar2 == null || nVar2.equals(rVar.f4795i)))))))) {
                return rVar;
            }
        } else {
            j3 = j2;
        }
        long j4 = a.B(j2) ? rVar.f4790c : j3;
        if (mVar2 == null) {
            mVar2 = rVar.f4791d;
        }
        if (g.a(i2, Integer.MIN_VALUE)) {
            i6 = rVar.f4788a;
        }
        if (i.a(i7, Integer.MIN_VALUE)) {
            i7 = rVar.f4789b;
        }
        t tVar3 = rVar.f4792e;
        if (tVar3 != null && tVar2 == null) {
            tVar2 = tVar3;
        }
        if (eVar2 == null) {
            eVar2 = rVar.f;
        }
        if (i8 == 0) {
            i8 = rVar.f4793g;
        }
        if (c.z(i9, Integer.MIN_VALUE)) {
            i9 = rVar.f4794h;
        }
        if (nVar2 == null) {
            nVar2 = rVar.f4795i;
        }
        return new r(i6, i7, j4, mVar2, tVar2, eVar2, i8, i9, nVar2);
    }
}
