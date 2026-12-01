package p044s;

import p024j0.X;
import v1.a;
import w1.g;
import w1.h;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b extends g implements a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ f f4680l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ X f4681m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ j f4682n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public b(f fVar, X x2, a aVar) {
        super(0, h.class, "localRect", "bringChildIntoView$localRect(Landroidx/compose/foundation/relocation/BringIntoViewResponderNode;Landroidx/compose/ui/layout/LayoutCoordinates;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/geometry/Rect;", 0);
        this.f4680l = fVar;
        this.f4681m = x2;
        this.f4682n = (j) aVar;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [v1.a, w1.j] */
    @Override // v1.a
    public final Object d() {
        ?? r2 = this.f4682n;
        return f.v0(this.f4680l, this.f4681m, r2);
    }
}
