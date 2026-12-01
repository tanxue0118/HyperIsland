package androidx.lifecycle;

import android.os.Bundle;
import java.util.HashMap;

/* JADX INFO: renamed from: androidx.lifecycle.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0111d implements r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2250d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f2251e;

    public /* synthetic */ C0111d(int i2, Object obj) {
        this.f2250d = i2;
        this.f2251e = obj;
    }

    @Override // androidx.lifecycle.r
    public final void d(t tVar, EnumC0121n enumC0121n) {
        switch (this.f2250d) {
            case 0:
                new HashMap();
                InterfaceC0116i[] interfaceC0116iArr = (InterfaceC0116i[]) this.f2251e;
                if (interfaceC0116iArr.length > 0) {
                    InterfaceC0116i interfaceC0116i = interfaceC0116iArr[0];
                    throw null;
                }
                if (interfaceC0116iArr.length <= 0) {
                    return;
                }
                InterfaceC0116i interfaceC0116i2 = interfaceC0116iArr[0];
                throw null;
            default:
                if (enumC0121n != EnumC0121n.ON_CREATE) {
                    throw new IllegalStateException(("Next event must be ON_CREATE, it was " + enumC0121n).toString());
                }
                tVar.a().f(this);
                J j2 = (J) this.f2251e;
                if (j2.f2230b) {
                    return;
                }
                Bundle bundleA = j2.f2229a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
                Bundle bundle = new Bundle();
                Bundle bundle2 = j2.f2231c;
                if (bundle2 != null) {
                    bundle.putAll(bundle2);
                }
                if (bundleA != null) {
                    bundle.putAll(bundleA);
                }
                j2.f2231c = bundle;
                j2.f2230b = true;
                return;
        }
    }
}
