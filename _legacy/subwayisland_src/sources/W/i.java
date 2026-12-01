package W;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p023j.s f1883a;

    static {
        r rVar = e.f1859c;
        int i2 = rVar.f1855c;
        f fVar = new f(rVar, rVar, 1);
        m mVar = e.f1875t;
        int i3 = mVar.f1855c << 6;
        int i4 = rVar.f1855c;
        int i5 = i3 | i4;
        h hVar = new h(rVar, mVar, 0);
        int i6 = (i4 << 6) | mVar.f1855c;
        h hVar2 = new h(mVar, rVar, 0);
        p023j.s sVar = p023j.j.f2967a;
        p023j.s sVar2 = new p023j.s();
        sVar2.h(i2 | (i2 << 6), fVar);
        sVar2.h(i5, hVar);
        sVar2.h(i6, hVar2);
        f1883a = sVar2;
    }
}
