package V0;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p023j.C0163g;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Object f1797j = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static volatile h f1798k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReentrantReadWriteLock f1799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0163g f1800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f1801c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f1802d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f1803e;
    public final g f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final A0.n f1804g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1805h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c f1806i;

    public h(r rVar) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f1799a = reentrantReadWriteLock;
        this.f1801c = 3;
        g gVar = rVar.f1830a;
        this.f = gVar;
        int i2 = rVar.f1831b;
        this.f1805h = i2;
        this.f1806i = rVar.f1832c;
        this.f1802d = new Handler(Looper.getMainLooper());
        this.f1800b = new C0163g();
        this.f1804g = new A0.n(10, false);
        e eVar = new e(this);
        this.f1803e = eVar;
        reentrantReadWriteLock.writeLock().lock();
        if (i2 == 0) {
            try {
                this.f1801c = 0;
            } catch (Throwable th) {
                this.f1799a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (b() == 0) {
            try {
                gVar.b(new d(eVar));
            } catch (Throwable th2) {
                d(th2);
            }
        }
    }

    public static h a() {
        h hVar;
        synchronized (f1797j) {
            try {
                hVar = f1798k;
                if (!(hVar != null)) {
                    throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return hVar;
    }

    public final int b() {
        this.f1799a.readLock().lock();
        try {
            return this.f1801c;
        } finally {
            this.f1799a.readLock().unlock();
        }
    }

    public final void c() {
        if (!(this.f1805h == 1)) {
            throw new IllegalStateException("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        }
        if (b() == 1) {
            return;
        }
        this.f1799a.writeLock().lock();
        try {
            if (this.f1801c == 0) {
                this.f1799a.writeLock().unlock();
                return;
            }
            this.f1801c = 0;
            this.f1799a.writeLock().unlock();
            e eVar = this.f1803e;
            h hVar = eVar.f1792a;
            try {
                hVar.f.b(new d(eVar));
            } catch (Throwable th) {
                hVar.d(th);
            }
        } catch (Throwable th2) {
            this.f1799a.writeLock().unlock();
            throw th2;
        }
    }

    public final void d(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f1799a.writeLock().lock();
        try {
            this.f1801c = 2;
            arrayList.addAll(this.f1800b);
            this.f1800b.clear();
            this.f1799a.writeLock().unlock();
            this.f1802d.post(new f(arrayList, this.f1801c, th));
        } catch (Throwable th2) {
            this.f1799a.writeLock().unlock();
            throw th2;
        }
    }
}
