package p003b;

import A0.n;
import M.g;
import android.app.NotificationManager;
import com.subwayisland.ui.MainActivity;
import java.util.List;
import p000a.a;
import p011e.d;
import p016g1.B;
import p016g1.I;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2292d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2293e;
    public final /* synthetic */ Object f;

    public /* synthetic */ j(k kVar, int i2, n nVar) {
        this.f = kVar;
        this.f2293e = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2292d) {
            case 0:
                k kVar = (k) this.f;
                i.e(kVar, "this$0");
                Boolean bool = Boolean.TRUE;
                String str = (String) kVar.f2294a.get(Integer.valueOf(this.f2293e));
                if (str != null) {
                    d dVar = (d) kVar.f2298e.get(str);
                    if ((dVar != null ? dVar.f2502a : null) != null) {
                        g gVar = dVar.f2502a;
                        if (kVar.f2297d.remove(str)) {
                            gVar.b(bool);
                        }
                    } else {
                        kVar.f2299g.remove(str);
                        kVar.f.put(str, bool);
                    }
                    break;
                }
                break;
            default:
                MainActivity mainActivity = (MainActivity) this.f;
                int i2 = this.f2293e;
                List list = B.f2567a;
                try {
                    Object systemService = mainActivity.getSystemService("notification");
                    i.c(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
                    ((NotificationManager) systemService).cancel(i2);
                    boolean z2 = I.f2592a;
                    I.d("SELF-04", "expire|cancel|id=" + i2);
                } catch (Throwable th) {
                    a.k(th);
                }
                break;
        }
    }

    public /* synthetic */ j(MainActivity mainActivity, int i2) {
        List list = B.f2567a;
        this.f = mainActivity;
        this.f2293e = i2;
    }
}
