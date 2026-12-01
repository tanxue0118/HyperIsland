package androidx.lifecycle;

import android.os.Bundle;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class J implements p005b1.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p005b1.e f2229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f2231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p025j1.j f2232d;

    public J(p005b1.e eVar, p003b.l lVar) {
        w1.i.e(eVar, "savedStateRegistry");
        this.f2229a = eVar;
        this.f2232d = p028k1.w.G(new I(lVar, 0));
    }

    @Override // p005b1.d
    public final Bundle a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f2231c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        Iterator it = ((K) this.f2232d.getValue()).f2234b.entrySet().iterator();
        if (!it.hasNext()) {
            this.f2230b = false;
            return bundle;
        }
        Map.Entry entry = (Map.Entry) it.next();
        ((E) entry.getValue()).getClass();
        throw null;
    }
}
