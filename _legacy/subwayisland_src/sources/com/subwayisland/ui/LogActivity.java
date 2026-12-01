package com.subwayisland.ui;

import android.os.Bundle;
import java.io.File;
import p003b.l;
import p006c.a;
import p016g1.AbstractC0127a;
import p019h1.C0150o;

/* JADX INFO: loaded from: classes.dex */
public final class LogActivity extends l {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ int f2397w = 0;

    @Override // p003b.l, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (AbstractC0127a.f2596a == null) {
            AbstractC0127a.f2596a = new File(getFilesDir(), "app.log");
        }
        a.a(this, new K.a(-1615793155, new C0150o(this, this, 1), true));
    }
}
