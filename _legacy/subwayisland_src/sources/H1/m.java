package H1;

import C.AbstractC0026n;
import F1.C0068o;
import F1.t0;
import java.lang.reflect.InvocationTargetException;
import w1.u;

/* JADX INFO: loaded from: classes.dex */
public final class m extends b {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f1028o;

    public m(int i2, int i3, v1.c cVar) {
        super(i2, cVar);
        this.f1028o = i3;
        if (i3 != 1) {
            if (i2 < 1) {
                throw new IllegalArgumentException(AbstractC0026n.f("Buffered channel capacity must be at least 1, but ", i2, " was specified").toString());
            }
        } else {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + u.a(b.class).b() + " instead").toString());
        }
    }

    public final Object F(Object obj, boolean z2) throws IllegalAccessException, InvocationTargetException {
        j jVar;
        v1.c cVar;
        C0068o c0068oA;
        p025j1.l lVar = p025j1.l.f3281a;
        if (this.f1028o == 3) {
            Object objX = super.x(obj);
            if (!(objX instanceof h) || (objX instanceof g)) {
                return objX;
            }
            if (!z2 || (cVar = this.f1001e) == null || (c0068oA = K1.a.a(cVar, obj, null)) == null) {
                return lVar;
            }
            throw c0068oA;
        }
        Object obj2 = d.f1006d;
        j jVar2 = (j) b.f995j.get(this);
        while (true) {
            long andIncrement = b.f.getAndIncrement(this);
            long j2 = andIncrement & 1152921504606846975L;
            boolean zT = t(andIncrement, false);
            int i2 = d.f1004b;
            long j3 = i2;
            long j4 = j2 / j3;
            int i3 = (int) (j2 % j3);
            if (jVar2.f != j4) {
                j jVarB = b.b(this, j4, jVar2);
                if (jVarB != null) {
                    jVar = jVarB;
                } else if (zT) {
                    return new g(p());
                }
            } else {
                jVar = jVar2;
            }
            int iD = b.d(this, jVar, i3, obj, j2, obj2, zT);
            if (iD == 0) {
                jVar.a();
                return lVar;
            }
            if (iD == 1) {
                return lVar;
            }
            if (iD == 2) {
                if (zT) {
                    jVar.h();
                    return new g(p());
                }
                t0 t0Var = obj2 instanceof t0 ? (t0) obj2 : null;
                if (t0Var != null) {
                    t0Var.a(jVar, i3 + i2);
                }
                k((jVar.f * j3) + ((long) i3));
                return lVar;
            }
            if (iD == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iD == 4) {
                if (j2 < b.f992g.get(this)) {
                    jVar.a();
                }
                return new g(p());
            }
            if (iD == 5) {
                jVar.a();
            }
            jVar2 = jVar;
        }
    }

    @Override // H1.b, H1.q
    public final Object g(Object obj, p035n1.d dVar) throws Throwable {
        C0068o c0068oA;
        if (!(F(obj, true) instanceof g)) {
            return p025j1.l.f3281a;
        }
        v1.c cVar = this.f1001e;
        if (cVar == null || (c0068oA = K1.a.a(cVar, obj, null)) == null) {
            throw p();
        }
        p004b0.c.m(c0068oA, p());
        throw c0068oA;
    }

    @Override // H1.b
    public final boolean u() {
        return this.f1028o == 2;
    }

    @Override // H1.b, H1.q
    public final Object x(Object obj) {
        return F(obj, false);
    }
}
