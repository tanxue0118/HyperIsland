package M;

import com.subwayisland.ui.MainActivity;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f1396a;

    public void a() {
        w1.j jVar = (w1.j) this.f1396a;
        synchronized (p.f1419b) {
            try {
                List list = (List) p.f1423g;
                w1.i.e(list, "<this>");
                ArrayList arrayList = new ArrayList(p028k1.n.b0(list, 10));
                boolean z2 = false;
                for (Object obj : list) {
                    boolean z3 = true;
                    if (!z2 && w1.i.a(obj, jVar)) {
                        z2 = true;
                        z3 = false;
                    }
                    if (z3) {
                        arrayList.add(obj);
                    }
                }
                p.f1423g = arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        MainActivity mainActivity = (MainActivity) this.f1396a;
        if (zBooleanValue) {
            mainActivity.h(mainActivity.f2400x);
        } else {
            int i2 = MainActivity.f2398A;
            mainActivity.i("需要通知权限才能自测");
        }
    }
}
