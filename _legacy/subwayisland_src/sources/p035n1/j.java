package p035n1;

import java.io.Serializable;
import v1.e;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class j implements i, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j f4096d = new j();

    public final int hashCode() {
        return 0;
    }

    @Override // p035n1.i
    public final g k(h hVar) {
        i.e(hVar, "key");
        return null;
    }

    @Override // p035n1.i
    public final i o(h hVar) {
        i.e(hVar, "key");
        return this;
    }

    @Override // p035n1.i
    public final Object s(Object obj, e eVar) {
        return obj;
    }

    @Override // p035n1.i
    public final i t(i iVar) {
        i.e(iVar, "context");
        return iVar;
    }

    public final String toString() {
        return "EmptyCoroutineContext";
    }
}
