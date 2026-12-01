package p003b;

import A0.i;
import A0.n;
import R0.g;
import android.app.Activity;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Trace;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.B;
import androidx.lifecycle.C0111d;
import androidx.lifecycle.D;
import androidx.lifecycle.EnumC0122o;
import androidx.lifecycle.H;
import androidx.lifecycle.I;
import androidx.lifecycle.InterfaceC0117j;
import androidx.lifecycle.J;
import androidx.lifecycle.N;
import androidx.lifecycle.t;
import androidx.lifecycle.v;
import com.subwayisland.R;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import p004b0.c;
import p005b1.b;
import p005b1.d;
import p005b1.e;
import p005b1.f;
import p009d.a;
import p025j1.j;
import p028k1.w;

/* JADX INFO: loaded from: classes.dex */
public abstract class l extends Activity implements N, InterfaceC0117j, f, t {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f2301v = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v f2302d = new v(this);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f2303e;
    public final i f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final T.t f2304g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public i f2305h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final i f2306i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final j f2307j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AtomicInteger f2308k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final k f2309l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final CopyOnWriteArrayList f2310m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final CopyOnWriteArrayList f2311n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final CopyOnWriteArrayList f2312o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final CopyOnWriteArrayList f2313p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final CopyOnWriteArrayList f2314q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final CopyOnWriteArrayList f2315r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f2316s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f2317t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final j f2318u;

    public l() {
        d dVar;
        String str;
        a aVar = new a();
        this.f2303e = aVar;
        this.f = new i(8);
        T.t tVar = new T.t(this);
        this.f2304g = tVar;
        this.f2306i = new i(this);
        this.f2307j = w.G(new I(this, 3));
        this.f2308k = new AtomicInteger();
        this.f2309l = new k(this);
        this.f2310m = new CopyOnWriteArrayList();
        this.f2311n = new CopyOnWriteArrayList();
        this.f2312o = new CopyOnWriteArrayList();
        this.f2313p = new CopyOnWriteArrayList();
        this.f2314q = new CopyOnWriteArrayList();
        this.f2315r = new CopyOnWriteArrayList();
        v vVar = this.f2302d;
        if (vVar == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        vVar.a(new c(0, this));
        this.f2302d.a(new c(1, this));
        this.f2302d.a(new b(this, 1));
        tVar.d();
        v vVar2 = this.f2302d;
        EnumC0122o enumC0122o = vVar2.f2266c;
        if (enumC0122o != EnumC0122o.f2257e && enumC0122o != EnumC0122o.f) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        Iterator it = ((e) tVar.f1672c).f2355a.iterator();
        do {
            p020i.b bVar = (p020i.b) it;
            if (!bVar.hasNext()) {
                dVar = null;
                break;
            }
            Map.Entry entry = (Map.Entry) bVar.next();
            w1.i.d(entry, "components");
            str = (String) entry.getKey();
            dVar = (d) entry.getValue();
        } while (!w1.i.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        if (dVar == null) {
            J j2 = new J((e) tVar.f1672c, this);
            ((e) tVar.f1672c).b("androidx.lifecycle.internal.SavedStateHandlesProvider", j2);
            vVar2.a(new C0111d(1, j2));
        }
        ((e) tVar.f1672c).b("android:support:activity-result", new d(0, this));
        e eVar = new e(this);
        l lVar = aVar.f2404b;
        if (lVar != null) {
            eVar.a(lVar);
        }
        aVar.f2403a.add(eVar);
        w.G(new I(this, 1));
        this.f2318u = w.G(new I(this, 4));
    }

    @Override // androidx.lifecycle.t
    public final v a() {
        return this.f2302d;
    }

    @Override // android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        d();
        View decorView = getWindow().getDecorView();
        w1.i.d(decorView, "window.decorView");
        this.f2306i.a(decorView);
        super.addContentView(view, layoutParams);
    }

    public final i c() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        if (this.f2305h == null) {
            h hVar = (h) getLastNonConfigurationInstance();
            if (hVar != null) {
                this.f2305h = hVar.f2288a;
            }
            if (this.f2305h == null) {
                this.f2305h = new i(16);
            }
        }
        i iVar = this.f2305h;
        w1.i.b(iVar);
        return iVar;
    }

    public final void d() {
        View decorView = getWindow().getDecorView();
        w1.i.d(decorView, "window.decorView");
        H.c(decorView, this);
        View decorView2 = getWindow().getDecorView();
        w1.i.d(decorView2, "window.decorView");
        decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        w1.i.d(decorView3, "window.decorView");
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        View decorView4 = getWindow().getDecorView();
        w1.i.d(decorView4, "window.decorView");
        decorView4.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        View decorView5 = getWindow().getDecorView();
        w1.i.d(decorView5, "window.decorView");
        decorView5.setTag(R.id.report_drawn, this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        w1.i.e(keyEvent, "event");
        w1.i.d(getWindow().getDecorView(), "window.decorView");
        int i2 = g.f1606a;
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        w1.i.e(keyEvent, "event");
        w1.i.d(getWindow().getDecorView(), "window.decorView");
        int i2 = g.f1606a;
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    public final void e(Bundle bundle) {
        super.onCreate(bundle);
        int i2 = D.f2224d;
        B.b(this);
    }

    public final void f(Bundle bundle) {
        w1.i.e(bundle, "outState");
        EnumC0122o enumC0122o = EnumC0122o.f;
        v vVar = this.f2302d;
        vVar.c("setCurrentState");
        vVar.e(enumC0122o);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        if (this.f2309l.a(i2, i3, intent)) {
            return;
        }
        super.onActivityResult(i2, i3, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        ((s) this.f2318u.getValue()).a();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        w1.i.e(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        Iterator it = this.f2310m.iterator();
        while (it.hasNext()) {
            ((Q0.a) it.next()).a(configuration);
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        T.t tVar = this.f2304g;
        if (!tVar.f1670a) {
            tVar.d();
        }
        v vVar = ((l) tVar.f1671b).f2302d;
        if (vVar.f2266c.compareTo(EnumC0122o.f2258g) >= 0) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + vVar.f2266c).toString());
        }
        e eVar = (e) tVar.f1672c;
        if (!eVar.f2356b) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).");
        }
        if (eVar.f2358d) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        eVar.f2357c = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        eVar.f2358d = true;
        a aVar = this.f2303e;
        aVar.getClass();
        aVar.f2404b = this;
        Iterator it = aVar.f2403a.iterator();
        while (it.hasNext()) {
            ((e) it.next()).a(this);
        }
        e(bundle);
        int i2 = D.f2224d;
        B.b(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i2, Menu menu) {
        w1.i.e(menu, "menu");
        if (i2 != 0) {
            return true;
        }
        super.onCreatePanelMenu(i2, menu);
        getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.f.f33e).iterator();
        if (!it.hasNext()) {
            return true;
        }
        it.next().getClass();
        throw new ClassCastException();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i2, MenuItem menuItem) {
        w1.i.e(menuItem, "item");
        if (super.onMenuItemSelected(i2, menuItem)) {
            return true;
        }
        if (i2 != 0) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) this.f.f33e).iterator();
        if (!it.hasNext()) {
            return false;
        }
        it.next().getClass();
        throw new ClassCastException();
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z2) {
        if (this.f2316s) {
            return;
        }
        Iterator it = this.f2313p.iterator();
        while (it.hasNext()) {
            ((Q0.a) it.next()).a(new n(3, false));
        }
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        w1.i.e(intent, "intent");
        super.onNewIntent(intent);
        Iterator it = this.f2312o.iterator();
        while (it.hasNext()) {
            ((Q0.a) it.next()).a(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onPanelClosed(int i2, Menu menu) {
        w1.i.e(menu, "menu");
        Iterator it = ((CopyOnWriteArrayList) this.f.f33e).iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
        super.onPanelClosed(i2, menu);
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z2) {
        if (this.f2317t) {
            return;
        }
        Iterator it = this.f2314q.iterator();
        while (it.hasNext()) {
            ((Q0.a) it.next()).a(new n(4, false));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i2, View view, Menu menu) {
        w1.i.e(menu, "menu");
        if (i2 != 0) {
            return true;
        }
        super.onPreparePanel(i2, view, menu);
        Iterator it = ((CopyOnWriteArrayList) this.f.f33e).iterator();
        if (!it.hasNext()) {
            return true;
        }
        it.next().getClass();
        throw new ClassCastException();
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        w1.i.e(strArr, "permissions");
        w1.i.e(iArr, "grantResults");
        if (this.f2309l.a(i2, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i2, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        h hVar;
        i iVar = this.f2305h;
        if (iVar == null && (hVar = (h) getLastNonConfigurationInstance()) != null) {
            iVar = hVar.f2288a;
        }
        if (iVar == null) {
            return null;
        }
        h hVar2 = new h();
        hVar2.f2288a = iVar;
        return hVar2;
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        w1.i.e(bundle, "outState");
        v vVar = this.f2302d;
        if (vVar != null) {
            EnumC0122o enumC0122o = EnumC0122o.f;
            vVar.c("setCurrentState");
            vVar.e(enumC0122o);
        }
        f(bundle);
        T.t tVar = this.f2304g;
        tVar.getClass();
        e eVar = (e) tVar.f1672c;
        eVar.getClass();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = eVar.f2357c;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        p020i.f fVar = eVar.f2355a;
        fVar.getClass();
        p020i.d dVar = new p020i.d(fVar);
        fVar.f.put(dVar, Boolean.FALSE);
        while (dVar.hasNext()) {
            Map.Entry entry = (Map.Entry) dVar.next();
            bundle2.putBundle((String) entry.getKey(), ((d) entry.getValue()).a());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i2) {
        super.onTrimMemory(i2);
        Iterator it = this.f2311n.iterator();
        while (it.hasNext()) {
            ((Q0.a) it.next()).a(Integer.valueOf(i2));
        }
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator it = this.f2315r.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (c.I()) {
                Trace.beginSection("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            m mVar = (m) this.f2307j.getValue();
            synchronized (mVar.f2319a) {
                try {
                    mVar.f2320b = true;
                    Iterator it = mVar.f2321c.iterator();
                    while (it.hasNext()) {
                        ((v1.a) it.next()).d();
                    }
                    mVar.f2321c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            Trace.endSection();
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    @Override // android.app.Activity
    public final void setContentView(int i2) {
        d();
        View decorView = getWindow().getDecorView();
        w1.i.d(decorView, "window.decorView");
        this.f2306i.a(decorView);
        super.setContentView(i2);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i2) {
        w1.i.e(intent, "intent");
        super.startActivityForResult(intent, i2);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5) throws IntentSender.SendIntentException {
        w1.i.e(intentSender, "intent");
        super.startIntentSenderForResult(intentSender, i2, intent, i3, i4, i5);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i2, Bundle bundle) {
        w1.i.e(intent, "intent");
        super.startActivityForResult(intent, i2, bundle);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5, Bundle bundle) throws IntentSender.SendIntentException {
        w1.i.e(intentSender, "intent");
        super.startIntentSenderForResult(intentSender, i2, intent, i3, i4, i5, bundle);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        d();
        View decorView = getWindow().getDecorView();
        w1.i.d(decorView, "window.decorView");
        this.f2306i.a(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z2, Configuration configuration) {
        w1.i.e(configuration, "newConfig");
        this.f2316s = true;
        try {
            super.onMultiWindowModeChanged(z2, configuration);
            this.f2316s = false;
            Iterator it = this.f2313p.iterator();
            while (it.hasNext()) {
                ((Q0.a) it.next()).a(new n(3, false));
            }
        } catch (Throwable th) {
            this.f2316s = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z2, Configuration configuration) {
        w1.i.e(configuration, "newConfig");
        this.f2317t = true;
        try {
            super.onPictureInPictureModeChanged(z2, configuration);
            this.f2317t = false;
            Iterator it = this.f2314q.iterator();
            while (it.hasNext()) {
                ((Q0.a) it.next()).a(new n(4, false));
            }
        } catch (Throwable th) {
            this.f2317t = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        d();
        View decorView = getWindow().getDecorView();
        w1.i.d(decorView, "window.decorView");
        this.f2306i.a(decorView);
        super.setContentView(view, layoutParams);
    }
}
