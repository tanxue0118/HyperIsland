package p005b1;

import android.os.Bundle;
import androidx.lifecycle.C0118k;
import p020i.c;
import p020i.f;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f2357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f2359e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f2355a = new f();
    public boolean f = true;

    public final Bundle a(String str) {
        i.e(str, "key");
        if (!this.f2358d) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        }
        Bundle bundle = this.f2357c;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle.getBundle(str);
        Bundle bundle3 = this.f2357c;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = this.f2357c;
        if (bundle4 == null || bundle4.isEmpty()) {
            this.f2357c = null;
        }
        return bundle2;
    }

    public final void b(String str, d dVar) {
        Object obj;
        i.e(dVar, "provider");
        f fVar = this.f2355a;
        c cVarA = fVar.a(str);
        if (cVarA != null) {
            obj = cVarA.f2904e;
        } else {
            c cVar = new c(str, dVar);
            fVar.f2910g++;
            c cVar2 = fVar.f2909e;
            if (cVar2 == null) {
                fVar.f2908d = cVar;
                fVar.f2909e = cVar;
            } else {
                cVar2.f = cVar;
                cVar.f2905g = cVar2;
                fVar.f2909e = cVar;
            }
            obj = null;
        }
        if (((d) obj) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    public final void c() {
        if (!this.f) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        a aVar = this.f2359e;
        if (aVar == null) {
            aVar = new a(this);
        }
        this.f2359e = aVar;
        try {
            C0118k.class.getDeclaredConstructor(null);
            a aVar2 = this.f2359e;
            if (aVar2 != null) {
                aVar2.f2352a.add(C0118k.class.getName());
            }
        } catch (NoSuchMethodException e2) {
            throw new IllegalArgumentException("Class " + C0118k.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
        }
    }
}
