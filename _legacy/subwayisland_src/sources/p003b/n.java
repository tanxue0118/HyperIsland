package p003b;

import java.util.ListIterator;
import p025j1.l;
import v1.c;
import w1.i;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class n extends j implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2322e;
    public final /* synthetic */ s f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(s sVar, int i2) {
        super(1);
        this.f2322e = i2;
        this.f = sVar;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        switch (this.f2322e) {
            case 0:
                i.e((b) obj, "backEvent");
                p028k1.j jVar = this.f.f2331b;
                ListIterator listIterator = jVar.listIterator(jVar.a());
                if (!listIterator.hasPrevious()) {
                    return l.f3281a;
                }
                listIterator.previous().getClass();
                throw new ClassCastException();
            default:
                i.e((b) obj, "backEvent");
                p028k1.j jVar2 = this.f.f2331b;
                ListIterator listIterator2 = jVar2.listIterator(jVar2.a());
                if (!listIterator2.hasPrevious()) {
                    return l.f3281a;
                }
                listIterator2.previous().getClass();
                throw new ClassCastException();
        }
    }
}
