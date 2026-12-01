package p027k0;

import C.InterfaceC0017i0;
import android.content.res.Configuration;
import p025j1.l;
import p054x.C0344p;
import v1.c;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class S extends j implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3427e;
    public final /* synthetic */ InterfaceC0017i0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ S(InterfaceC0017i0 interfaceC0017i0, int i2) {
        super(1);
        this.f3427e = i2;
        this.f = interfaceC0017i0;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        switch (this.f3427e) {
            case 0:
                this.f.setValue(new Configuration((Configuration) obj));
                break;
            default:
                this.f.setValue((C0344p) obj);
                break;
        }
        return l.f3281a;
    }
}
