package p003b;

import H0.a;
import android.os.Build;
import android.window.OnBackInvokedCallback;
import java.util.ListIterator;
import p028k1.j;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f2330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f2331b = new j();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final OnBackInvokedCallback f2332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2333d;

    public s(a aVar) {
        this.f2330a = aVar;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            this.f2332c = i2 >= 34 ? r.f2329a.a(new n(this, 0), new n(this, 1), new o(this, 0), new o(this, 1)) : p.f2324a.a(new o(this, 2));
        }
    }

    public final void a() {
        j jVar = this.f2331b;
        ListIterator listIterator = jVar.listIterator(jVar.a());
        if (listIterator.hasPrevious()) {
            listIterator.previous().getClass();
            throw new ClassCastException();
        }
        this.f2330a.run();
    }
}
