package R;

import A0.i;
import p010d0.m;
import p024j0.m0;
import p025j1.l;
import p054x.C0342n;
import w1.j;
import w1.p;

/* JADX INFO: loaded from: classes.dex */
public final class c extends j implements v1.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1600e;
    public final /* synthetic */ p f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(i iVar, e eVar, p pVar) {
        super(1);
        this.f1600e = 0;
        this.f = pVar;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        switch (this.f1600e) {
            case 0:
                if (!((e) obj).f1557p) {
                    return m0.f3214e;
                }
                p pVar = this.f;
                pVar.f5161d = pVar.f5161d;
                return m0.f3213d;
            case 1:
                if (!((m) obj).f2454r) {
                    return m0.f3213d;
                }
                this.f.f5161d = false;
                return m0.f;
            default:
                if (((C0342n) obj).f.f4712a.f4703a.f4747a.length() > 0) {
                    this.f.f5161d = false;
                }
                return l.f3281a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(p pVar, int i2) {
        super(1);
        this.f1600e = i2;
        this.f = pVar;
    }
}
