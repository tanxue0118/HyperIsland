package M;

import android.view.MotionEvent;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f1454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f1455c;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    public void a(p010d0.i iVar) {
        ?? r2 = iVar.f2445a;
        int size = r2.size();
        int i2 = 0;
        while (true) {
            p010d0.v vVar = (p010d0.v) this.f1455c;
            if (i2 >= size) {
                p018h0.j jVar = (p018h0.j) this.f1454b;
                if (jVar == null) {
                    throw new IllegalStateException("layoutCoordinates not set");
                }
                long jN = jVar.n(0L);
                MotionEvent motionEventA = iVar.a();
                if (motionEventA == null) {
                    throw new IllegalArgumentException("The PointerEvent receiver cannot have a null MotionEvent.");
                }
                int action = motionEventA.getAction();
                motionEventA.offsetLocation(-U.c.d(jN), -U.c.e(jN));
                if (motionEventA.getActionMasked() == 0) {
                    this.f1453a = ((Boolean) ((H0.d) vVar.e()).j(motionEventA)).booleanValue() ? 2 : 3;
                } else {
                    ((H0.d) vVar.e()).j(motionEventA);
                }
                motionEventA.offsetLocation(U.c.d(jN), U.c.e(jN));
                motionEventA.setAction(action);
                if (this.f1453a == 2) {
                    int size2 = r2.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        ((p010d0.s) r2.get(i3)).a();
                    }
                    T.t tVar = iVar.f2446b;
                    if (tVar == null) {
                        return;
                    }
                    tVar.f1670a = !vVar.f2487c;
                    return;
                }
                return;
            }
            if (((p010d0.s) r2.get(i2)).b()) {
                if (this.f1453a == 2) {
                    p018h0.j jVar2 = (p018h0.j) this.f1454b;
                    if (jVar2 == null) {
                        throw new IllegalStateException("layoutCoordinates not set");
                    }
                    long jN2 = jVar2.n(0L);
                    MotionEvent motionEventA2 = iVar.a();
                    if (motionEventA2 == null) {
                        throw new IllegalArgumentException("The PointerEvent receiver cannot have a null MotionEvent.");
                    }
                    int action2 = motionEventA2.getAction();
                    motionEventA2.setAction(3);
                    motionEventA2.offsetLocation(-U.c.d(jN2), -U.c.e(jN2));
                    ((H0.d) vVar.e()).j(motionEventA2);
                    motionEventA2.offsetLocation(U.c.d(jN2), U.c.e(jN2));
                    motionEventA2.setAction(action2);
                }
                this.f1453a = 3;
                return;
            }
            i2++;
        }
    }
}
