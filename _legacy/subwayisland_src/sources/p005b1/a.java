package p005b1;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f2352a;

    public a(e eVar) {
        i.e(eVar, "registry");
        this.f2352a = new LinkedHashSet();
        eVar.b("androidx.savedstate.Restarter", this);
    }

    @Override // p005b1.d
    public final Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("classes_to_restore", new ArrayList<>(this.f2352a));
        return bundle;
    }
}
