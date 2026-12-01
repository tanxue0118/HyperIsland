package H0;

import java.util.HashMap;
import p024j0.C0190z;
import p024j0.d0;
import p027k0.C0215m;
import p027k0.C0234w;

/* JADX INFO: loaded from: classes.dex */
public final class c extends w1.j implements v1.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f919e;
    public final /* synthetic */ t f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0190z f920g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(t tVar, C0190z c0190z, int i2) {
        super(1);
        this.f919e = i2;
        this.f = tVar;
        this.f920g = c0190z;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        switch (this.f919e) {
            case 0:
                d0 d0Var = (d0) obj;
                C0234w c0234w = d0Var instanceof C0234w ? (C0234w) d0Var : null;
                t tVar = this.f;
                if (c0234w != null) {
                    HashMap<k, C0190z> holderToLayoutNode = c0234w.getAndroidViewsHandler$ui_release().getHolderToLayoutNode();
                    C0190z c0190z = this.f920g;
                    holderToLayoutNode.put(tVar, c0190z);
                    c0234w.getAndroidViewsHandler$ui_release().addView(tVar);
                    c0234w.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().put(c0190z, tVar);
                    tVar.setImportantForAccessibility(1);
                    R0.g.a(tVar, new C0215m(c0234w, c0190z, c0234w));
                }
                if (tVar.getView().getParent() != tVar) {
                    tVar.addView(tVar.getView());
                }
                break;
            case 1:
                l.d(this.f, this.f920g);
                break;
            default:
                t tVar2 = this.f;
                l.d(tVar2, this.f920g);
                ((C0234w) tVar2.f).f3677x = true;
                break;
        }
        return p025j1.l.f3281a;
    }
}
