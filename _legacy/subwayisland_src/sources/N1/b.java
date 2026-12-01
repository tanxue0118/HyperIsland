package N1;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p025j1.l;

/* JADX INFO: loaded from: classes.dex */
public final class b extends w1.j implements v1.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1500e;
    public final /* synthetic */ d f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c f1501g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(d dVar, c cVar, int i2) {
        super(1);
        this.f1500e = i2;
        this.f = dVar;
        this.f1501g = cVar;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        switch (this.f1500e) {
            case 0:
                this.f.d(this.f1501g.f1503e);
                break;
            default:
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d.f1504g;
                c cVar = this.f1501g;
                Object obj2 = cVar.f1503e;
                d dVar = this.f;
                atomicReferenceFieldUpdater.set(dVar, obj2);
                dVar.d(cVar.f1503e);
                break;
        }
        return l.f3281a;
    }
}
