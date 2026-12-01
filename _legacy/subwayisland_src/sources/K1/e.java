package K1;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f1309a;

    static {
        try {
            Iterator it = Arrays.asList(new G1.b()).iterator();
            w1.i.e(it, "<this>");
            f1309a = D1.i.a0(D1.i.W(new D1.k(0, it)));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
