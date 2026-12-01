package p003b;

import java.util.ListIterator;
import p025j1.l;
import v1.a;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class o extends j implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2323e;
    public final /* synthetic */ s f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(s sVar, int i2) {
        super(0);
        this.f2323e = i2;
        this.f = sVar;
    }

    @Override // v1.a
    public final Object d() {
        switch (this.f2323e) {
            case 0:
                this.f.a();
                return l.f3281a;
            case 1:
                p028k1.j jVar = this.f.f2331b;
                ListIterator listIterator = jVar.listIterator(jVar.a());
                if (!listIterator.hasPrevious()) {
                    return l.f3281a;
                }
                listIterator.previous().getClass();
                throw new ClassCastException();
            default:
                this.f.a();
                return l.f3281a;
        }
    }
}
