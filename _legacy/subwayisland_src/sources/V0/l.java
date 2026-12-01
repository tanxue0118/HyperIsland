package V0;

import android.os.SystemClock;
import android.os.Trace;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1813d;

    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1813d) {
            case 0:
                try {
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (h.f1798k != null) {
                        h.a().c();
                        break;
                    }
                    return;
                } finally {
                    Trace.endSection();
                }
            default:
                int iS = 0;
                p016g1.s.f2700g = false;
                com.subwayisland.map.b bVar = p016g1.s.f2696b;
                if (bVar == null) {
                    return;
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime() - p016g1.s.f2698d;
                long j2 = p016g1.s.f2699e;
                if (j2 <= 0) {
                    iS = 100;
                } else if (jElapsedRealtime > 0) {
                    if (jElapsedRealtime >= j2) {
                        iS = 100;
                    } else {
                        iS = p004b0.c.s((int) ((jElapsedRealtime * ((long) 100)) / j2), 0, 100);
                    }
                }
                if (iS != p016g1.s.f) {
                    p016g1.s.f = iS;
                    bVar.j(Integer.valueOf(iS));
                }
                if (p016g1.s.f2700g) {
                    return;
                }
                p016g1.s.f2700g = true;
                p016g1.s.f2695a.postDelayed(p016g1.s.f2701h, 2000L);
                return;
        }
    }
}
