package p017h;

import java.util.concurrent.Executors;
import p004b0.c;

/* JADX INFO: loaded from: classes.dex */
public final class a extends c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile a f2735e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f2736d;

    public a(int i2) {
        switch (i2) {
            case 1:
                this.f2736d = new Object();
                Executors.newFixedThreadPool(4, new b());
                break;
            default:
                this.f2736d = new a(1);
                break;
        }
    }
}
