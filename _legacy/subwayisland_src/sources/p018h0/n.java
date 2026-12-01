package p018h0;

import java.util.ArrayList;
import java.util.List;
import p004b0.c;

/* JADX INFO: loaded from: classes.dex */
public interface n {
    default int a(g gVar, List list, int i2) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            int i4 = 1;
            arrayList.add(new d((m) list.get(i3), i4, i4, 0));
        }
        return e(new i(gVar, gVar.getLayoutDirection()), arrayList, c.b(0, i2, 7)).h();
    }

    default int c(g gVar, List list, int i2) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.add(new d((m) list.get(i3), 2, 1, 0));
        }
        return e(new i(gVar, gVar.getLayoutDirection()), arrayList, c.b(0, i2, 7)).h();
    }

    o e(p pVar, List list, long j2);

    default int f(g gVar, List list, int i2) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            int i4 = 2;
            arrayList.add(new d((m) list.get(i3), i4, i4, 0));
        }
        return e(new i(gVar, gVar.getLayoutDirection()), arrayList, c.b(i2, 0, 13)).k();
    }

    default int g(g gVar, List list, int i2) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.add(new d((m) list.get(i3), 1, 2, 0));
        }
        return e(new i(gVar, gVar.getLayoutDirection()), arrayList, c.b(i2, 0, 13)).k();
    }
}
