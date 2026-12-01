package p027k0;

import C.AbstractC0039u;
import F1.m0;
import H1.b;
import H1.i;
import I1.D;
import I1.E;
import I1.w;
import K1.n;
import M1.d;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import com.subwayisland.R;
import java.util.LinkedHashMap;
import p033n.AbstractC0274s;

/* JADX INFO: loaded from: classes.dex */
public abstract class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashMap f3486a = new LinkedHashMap();

    public static final E a(Context context) {
        E e2;
        LinkedHashMap linkedHashMap = f3486a;
        synchronized (linkedHashMap) {
            try {
                Object objE = linkedHashMap.get(context);
                if (objE == null) {
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                    b bVarA = i.a(-1, 0, 6);
                    A0.i iVar = new A0.i(new Z0(contentResolver, uriFor, new a1(bVarA, Handler.createAsync(Looper.getMainLooper())), bVarA, context, null));
                    m0 m0Var = new m0(null);
                    d dVar = F1.E.f771a;
                    objE = w.e(iVar, new K1.d(AbstractC0274s.k(m0Var, n.f1331a)), new D(0L, Long.MAX_VALUE), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                    linkedHashMap.put(context, objE);
                }
                e2 = (E) objE;
            } catch (Throwable th) {
                throw th;
            }
        }
        return e2;
    }

    public static final AbstractC0039u b(View view) {
        Object tag = view.getTag(R.id.androidx_compose_ui_view_composition_context);
        if (tag instanceof AbstractC0039u) {
            return (AbstractC0039u) tag;
        }
        return null;
    }
}
