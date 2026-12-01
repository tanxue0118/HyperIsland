package p028k1;

import java.util.AbstractList;
import java.util.List;
import x1.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class g extends AbstractList implements List, c {
    public abstract int a();

    public abstract Object b(int i2);

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ Object remove(int i2) {
        return b(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return a();
    }
}
