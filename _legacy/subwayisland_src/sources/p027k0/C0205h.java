package p027k0;

import android.content.ClipboardManager;
import android.content.Context;
import w1.i;

/* JADX INFO: renamed from: k0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0205h implements InterfaceC0206h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ClipboardManager f3522a;

    public C0205h(Context context) {
        Object systemService = context.getSystemService("clipboard");
        i.c(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        this.f3522a = (ClipboardManager) systemService;
    }
}
