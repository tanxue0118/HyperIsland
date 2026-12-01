package p002a1;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f2007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f2008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f2009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File f2010d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f2011e;
    public boolean f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c[] f2012g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f2013h;

    public b(AssetManager assetManager, Executor executor, e eVar, String str, File file) {
        this.f2007a = executor;
        this.f2008b = eVar;
        this.f2011e = str;
        this.f2010d = file;
        int i2 = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i2 <= 34) {
            switch (i2) {
                case 29:
                case 30:
                    bArr = f.f2026e;
                    break;
                case 31:
                case 32:
                case 33:
                case 34:
                    bArr = f.f2025d;
                    break;
            }
        }
        this.f2009c = bArr;
    }

    public final FileInputStream a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e2) {
            String message = e2.getMessage();
            if (message != null && message.contains("compressed")) {
                this.f2008b.h();
            }
            return null;
        }
    }

    public final void b(int i2, Serializable serializable) {
        this.f2007a.execute(new a(this, i2, serializable, 0));
    }
}
