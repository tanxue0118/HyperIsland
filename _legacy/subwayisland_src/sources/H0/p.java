package H0;

import C.C0030p;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import p024j0.d0;

/* JADX INFO: loaded from: classes.dex */
public final class p extends w1.j implements v1.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f977e;
    public final /* synthetic */ v1.c f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0030p f978g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ L.d f979h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f980i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ View f981j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Context context, v1.c cVar, C0030p c0030p, L.d dVar, int i2, View view) {
        super(0);
        this.f977e = context;
        this.f = cVar;
        this.f978g = c0030p;
        this.f979h = dVar;
        this.f980i = i2;
        this.f981j = view;
    }

    @Override // v1.a
    public final Object d() {
        KeyEvent.Callback callback = this.f981j;
        w1.i.c(callback, "null cannot be cast to non-null type androidx.compose.ui.node.Owner");
        d0 d0Var = (d0) callback;
        return new t(this.f977e, this.f, this.f978g, this.f979h, this.f980i, d0Var).getLayoutNode();
    }
}
