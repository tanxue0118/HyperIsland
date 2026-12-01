package p019h1;

import android.content.Intent;
import com.subwayisland.ui.LogActivity;
import com.subwayisland.ui.MainActivity;
import p003b.l;
import p025j1.i;
import v1.a;

/* JADX INFO: renamed from: h1.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0145j implements a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2858d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f2859e;

    public /* synthetic */ C0145j(l lVar, int i2) {
        this.f2858d = i2;
        this.f2859e = lVar;
    }

    @Override // v1.a
    public final Object d() {
        Object objK;
        p025j1.l lVar = p025j1.l.f3281a;
        l lVar2 = this.f2859e;
        switch (this.f2858d) {
            case 0:
                ((LogActivity) lVar2).finish();
                break;
            default:
                MainActivity mainActivity = (MainActivity) lVar2;
                try {
                    mainActivity.startActivity(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));
                    objK = lVar;
                } catch (Throwable th) {
                    objK = p000a.a.k(th);
                }
                if (i.a(objK) != null) {
                    int i2 = MainActivity.f2398A;
                    mainActivity.i("这台设备没有通知使用权设置页");
                }
                break;
        }
        return lVar;
    }
}
