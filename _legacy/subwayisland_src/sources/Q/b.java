package Q;

import android.content.Context;
import android.os.Looper;
import android.util.LongSparseArray;
import androidx.profileinstaller.ProfileInstallerInitializer;
import java.util.Random;
import p002a1.g;
import p002a1.j;
import p003b.f;
import p003b.l;
import p003b.s;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1575d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f1576e;
    public final /* synthetic */ Object f;

    public /* synthetic */ b(Object obj, int i2, Object obj2) {
        this.f1575d = i2;
        this.f1576e = obj;
        this.f = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f;
        Object obj2 = this.f1576e;
        switch (this.f1575d) {
            case 0:
                c.a((e) obj2, (LongSparseArray) obj);
                break;
            case 1:
                ((ProfileInstallerInitializer) obj2).getClass();
                j.a(Looper.getMainLooper()).postDelayed(new g((Context) obj, 0), new Random().nextInt(Math.max(1000, 1)) + 5000);
                break;
            default:
                l lVar = (l) obj2;
                i.e(lVar, "this$0");
                int i2 = l.f2301v;
                lVar.f2302d.a(new f((s) obj, lVar));
                break;
        }
    }
}
