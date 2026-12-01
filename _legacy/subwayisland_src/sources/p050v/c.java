package p050v;

import C.r;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import p027k0.X;
import v1.e;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class c extends j implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f4965e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(int i2) {
        super(2);
        this.f4965e = i2;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        int i2;
        r rVar = (r) obj;
        ((Number) obj2).intValue();
        rVar.Q(-1451087197);
        int i3 = this.f4965e;
        if (i3 == 0) {
            throw null;
        }
        rVar.k(X.f3446a);
        Resources resources = ((Context) rVar.k(X.f3447b)).getResources();
        if (i3 == 1) {
            i2 = R.string.cut;
        } else if (i3 == 2) {
            i2 = R.string.copy;
        } else if (i3 == 3) {
            i2 = R.string.paste;
        } else {
            if (i3 != 4) {
                throw null;
            }
            i2 = R.string.selectAll;
        }
        String string = resources.getString(i2);
        rVar.q(false);
        return string;
    }
}
