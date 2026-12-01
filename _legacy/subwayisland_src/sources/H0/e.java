package H0;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import p024j0.C0190z;
import p028k1.u;

/* JADX INFO: loaded from: classes.dex */
public final class e implements p018h0.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0190z f923b;

    public e(t tVar, C0190z c0190z) {
        this.f922a = tVar;
        this.f923b = c0190z;
    }

    @Override // p018h0.n
    public final int a(p018h0.g gVar, List list, int i2) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        t tVar = this.f922a;
        ViewGroup.LayoutParams layoutParams = tVar.getLayoutParams();
        w1.i.b(layoutParams);
        tVar.measure(iMakeMeasureSpec, k.d(tVar, 0, i2, layoutParams.height));
        return tVar.getMeasuredWidth();
    }

    @Override // p018h0.n
    public final int c(p018h0.g gVar, List list, int i2) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        t tVar = this.f922a;
        ViewGroup.LayoutParams layoutParams = tVar.getLayoutParams();
        w1.i.b(layoutParams);
        tVar.measure(iMakeMeasureSpec, k.d(tVar, 0, i2, layoutParams.height));
        return tVar.getMeasuredWidth();
    }

    @Override // p018h0.n
    public final p018h0.o e(p018h0.p pVar, List list, long j2) {
        t tVar = this.f922a;
        int childCount = tVar.getChildCount();
        u uVar = u.f3713d;
        if (childCount == 0) {
            return pVar.b0(E0.a.j(j2), E0.a.i(j2), uVar, b.f915g);
        }
        if (E0.a.j(j2) != 0) {
            tVar.getChildAt(0).setMinimumWidth(E0.a.j(j2));
        }
        if (E0.a.i(j2) != 0) {
            tVar.getChildAt(0).setMinimumHeight(E0.a.i(j2));
        }
        int iJ = E0.a.j(j2);
        int iH = E0.a.h(j2);
        ViewGroup.LayoutParams layoutParams = tVar.getLayoutParams();
        w1.i.b(layoutParams);
        int iD = k.d(tVar, iJ, iH, layoutParams.width);
        int i2 = E0.a.i(j2);
        int iG = E0.a.g(j2);
        ViewGroup.LayoutParams layoutParams2 = tVar.getLayoutParams();
        w1.i.b(layoutParams2);
        tVar.measure(iD, k.d(tVar, i2, iG, layoutParams2.height));
        return pVar.b0(tVar.getMeasuredWidth(), tVar.getMeasuredHeight(), uVar, new c(tVar, this.f923b, 1));
    }

    @Override // p018h0.n
    public final int f(p018h0.g gVar, List list, int i2) {
        t tVar = this.f922a;
        ViewGroup.LayoutParams layoutParams = tVar.getLayoutParams();
        w1.i.b(layoutParams);
        tVar.measure(k.d(tVar, 0, i2, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return tVar.getMeasuredHeight();
    }

    @Override // p018h0.n
    public final int g(p018h0.g gVar, List list, int i2) {
        t tVar = this.f922a;
        ViewGroup.LayoutParams layoutParams = tVar.getLayoutParams();
        w1.i.b(layoutParams);
        tVar.measure(k.d(tVar, 0, i2, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return tVar.getMeasuredHeight();
    }
}
