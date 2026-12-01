package p027k0;

import H1.b;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import p025j1.l;

/* JADX INFO: loaded from: classes.dex */
public final class a1 extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f3482a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(b bVar, Handler handler) {
        super(handler);
        this.f3482a = bVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z2, Uri uri) {
        this.f3482a.x(l.f3281a);
    }
}
