package p054x;

import C.InterfaceC0017i0;
import E0.b;
import E0.f;
import E0.i;
import androidx.compose.foundation.MagnifierElement;
import p025j1.l;
import p028k1.w;
import p033n.e0;
import p041q0.r;
import v1.a;
import v1.c;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends j implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f5260e;
    public final /* synthetic */ b f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0017i0 f5261g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a0(b bVar, InterfaceC0017i0 interfaceC0017i0, int i2) {
        super(1);
        this.f5260e = i2;
        this.f = bVar;
        this.f5261g = interfaceC0017i0;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        InterfaceC0017i0 interfaceC0017i0 = this.f5261g;
        b bVar = this.f;
        switch (this.f5260e) {
            case 0:
                long j2 = ((f) obj).f724a;
                interfaceC0017i0.setValue(new i(w.b(bVar.l(Float.intBitsToFloat((int) (j2 >> 32))), bVar.l(Float.intBitsToFloat((int) (j2 & 4294967295L))))));
                return l.f3281a;
            default:
                U u2 = new U(1, (a) obj);
                a0 a0Var = new a0(bVar, interfaceC0017i0, 0);
                r rVar = p033n.a0.f3946a;
                return new MagnifierElement(u2, null, a0Var, Float.NaN, true, 9205357640488583168L, Float.NaN, Float.NaN, true, e0.f3980g);
        }
    }
}
