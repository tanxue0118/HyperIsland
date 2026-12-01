package com.subwayisland.map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2395d;

    public /* synthetic */ a(int i2) {
        this.f2395d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2395d) {
            case 0:
                NaviBridge.install$lambda$1();
                break;
            default:
                ScreenHarvest.requestSnapshot$lambda$9();
                break;
        }
    }
}
