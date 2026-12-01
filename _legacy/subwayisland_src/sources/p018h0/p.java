package p018h0;

import java.util.Map;
import v1.c;

/* JADX INFO: loaded from: classes.dex */
public interface p extends g {
    o I(int i2, int i3, Map map, c cVar);

    default o b0(int i2, int i3, Map map, c cVar) {
        return I(i2, i3, map, cVar);
    }
}
