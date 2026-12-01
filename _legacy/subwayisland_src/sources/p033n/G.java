package p033n;

import E0.i;
import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;

/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f3891c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public EdgeEffect f3892d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public EdgeEffect f3893e;
    public EdgeEffect f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public EdgeEffect f3894g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public EdgeEffect f3895h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public EdgeEffect f3896i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public EdgeEffect f3897j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public EdgeEffect f3898k;

    public G(Context context, int i2) {
        this.f3889a = context;
        this.f3890b = i2;
    }

    public static boolean f(EdgeEffect edgeEffect) {
        if (edgeEffect == null) {
            return false;
        }
        return !edgeEffect.isFinished();
    }

    public static boolean g(EdgeEffect edgeEffect) {
        if (edgeEffect == null) {
            return false;
        }
        return !((Build.VERSION.SDK_INT >= 31 ? C0270n.f4017a.b(edgeEffect) : 0.0f) == 0.0f);
    }

    public final EdgeEffect a() {
        int i2 = Build.VERSION.SDK_INT;
        Context context = this.f3889a;
        EdgeEffect edgeEffectA = i2 >= 31 ? C0270n.f4017a.a(context, null) : new P(context);
        edgeEffectA.setColor(this.f3890b);
        if (!i.a(this.f3891c, 0L)) {
            long j2 = this.f3891c;
            edgeEffectA.setSize((int) (j2 >> 32), (int) (j2 & 4294967295L));
        }
        return edgeEffectA;
    }

    public final EdgeEffect b() {
        EdgeEffect edgeEffect = this.f3893e;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectA = a();
        this.f3893e = edgeEffectA;
        return edgeEffectA;
    }

    public final EdgeEffect c() {
        EdgeEffect edgeEffect = this.f;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectA = a();
        this.f = edgeEffectA;
        return edgeEffectA;
    }

    public final EdgeEffect d() {
        EdgeEffect edgeEffect = this.f3894g;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectA = a();
        this.f3894g = edgeEffectA;
        return edgeEffectA;
    }

    public final EdgeEffect e() {
        EdgeEffect edgeEffect = this.f3892d;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectA = a();
        this.f3892d = edgeEffectA;
        return edgeEffectA;
    }
}
