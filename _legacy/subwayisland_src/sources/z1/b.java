package z1;

import java.util.Random;
import p027k0.C0192a0;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a {
    public final C0192a0 f = new C0192a0(1);

    @Override // z1.a
    public final Random a() {
        Object obj = this.f.get();
        i.d(obj, "get(...)");
        return (Random) obj;
    }
}
