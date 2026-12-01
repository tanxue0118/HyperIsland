package A1;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class a extends z1.a {
    @Override // z1.a
    public final Random a() {
        ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
        i.d(threadLocalRandomCurrent, "current(...)");
        return threadLocalRandomCurrent;
    }
}
