package p028k1;

import java.util.Collection;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class n extends m {
    public static int b0(Iterable iterable, int i2) {
        i.e(iterable, "<this>");
        return iterable instanceof Collection ? ((Collection) iterable).size() : i2;
    }
}
