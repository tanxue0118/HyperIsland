package p025j1;

import java.io.Serializable;
import v1.a;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class j implements d, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f3278d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Object f3279e;
    public final Object f;

    public j(a aVar) {
        i.e(aVar, "initializer");
        this.f3278d = aVar;
        this.f3279e = k.f3280a;
        this.f = this;
    }

    @Override // p025j1.d
    public final Object getValue() {
        Object objD;
        Object obj = this.f3279e;
        k kVar = k.f3280a;
        if (obj != kVar) {
            return obj;
        }
        synchronized (this.f) {
            objD = this.f3279e;
            if (objD == kVar) {
                a aVar = this.f3278d;
                i.b(aVar);
                objD = aVar.d();
                this.f3279e = objD;
                this.f3278d = null;
            }
        }
        return objD;
    }

    public final String toString() {
        return this.f3279e != k.f3280a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
