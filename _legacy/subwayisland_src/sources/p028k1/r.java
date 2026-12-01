package p028k1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class r extends q {
    public static void d0(ArrayList arrayList, Iterable iterable) {
        i.e(arrayList, "<this>");
        i.e(iterable, "elements");
        if (iterable instanceof Collection) {
            arrayList.addAll((Collection) iterable);
            return;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
    }
}
