package p010d0;

import p024j0.m0;
import v1.c;
import w1.j;
import w1.t;

/* JADX INFO: loaded from: classes.dex */
public final class l extends j implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2452e;
    public final /* synthetic */ t f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(t tVar, int i2) {
        super(1);
        this.f2452e = i2;
        this.f = tVar;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        switch (this.f2452e) {
            case 0:
                m mVar = (m) obj;
                t tVar = this.f;
                Object obj2 = tVar.f5165d;
                if (obj2 == null && mVar.f2454r) {
                    tVar.f5165d = mVar;
                } else if (obj2 != null && mVar.f2453q && mVar.f2454r) {
                    tVar.f5165d = mVar;
                }
                return Boolean.TRUE;
            case 1:
                m mVar2 = (m) obj;
                m0 m0Var = m0.f3213d;
                if (!mVar2.f2454r) {
                    return m0Var;
                }
                this.f.f5165d = mVar2;
                return mVar2.f2453q ? m0.f3214e : m0Var;
            default:
                m mVar3 = (m) obj;
                if (mVar3.f2453q && mVar3.f2454r) {
                    this.f.f5165d = mVar3;
                }
                return Boolean.TRUE;
        }
    }
}
