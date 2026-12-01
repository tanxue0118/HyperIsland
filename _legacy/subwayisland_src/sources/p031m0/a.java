package p031m0;

import U.d;
import android.graphics.Rect;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ActionMode.Callback2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f3867a;

    public a(b bVar) {
        this.f3867a = bVar;
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        b bVar = this.f3867a;
        bVar.getClass();
        i.b(menuItem);
        int itemId = menuItem.getItemId();
        if (itemId == 0) {
            v1.a aVar = (v1.a) bVar.f3869b;
            if (aVar != null) {
                aVar.d();
            }
        } else if (itemId == 1) {
            v1.a aVar2 = (v1.a) bVar.f3870c;
            if (aVar2 != null) {
                aVar2.d();
            }
        } else if (itemId == 2) {
            v1.a aVar3 = (v1.a) bVar.f3871d;
            if (aVar3 != null) {
                aVar3.d();
            }
        } else {
            if (itemId != 3) {
                return false;
            }
            v1.a aVar4 = (v1.a) bVar.f3872e;
            if (aVar4 != null) {
                aVar4.d();
            }
        }
        if (actionMode == null) {
            return true;
        }
        actionMode.finish();
        return true;
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        b bVar = this.f3867a;
        bVar.getClass();
        if (menu == null) {
            throw new IllegalArgumentException("onCreateActionMode requires a non-null menu");
        }
        if (actionMode == null) {
            throw new IllegalArgumentException("onCreateActionMode requires a non-null mode");
        }
        if (((v1.a) bVar.f3869b) != null) {
            b.f(1, menu);
        }
        if (((v1.a) bVar.f3870c) != null) {
            b.f(2, menu);
        }
        if (((v1.a) bVar.f3871d) != null) {
            b.f(3, menu);
        }
        if (((v1.a) bVar.f3872e) != null) {
            b.f(4, menu);
        }
        return true;
    }

    @Override // android.view.ActionMode.Callback
    public final void onDestroyActionMode(ActionMode actionMode) {
        v1.a aVar = (v1.a) this.f3867a.f3868a;
        if (aVar != null) {
            aVar.d();
        }
    }

    @Override // android.view.ActionMode.Callback2
    public final void onGetContentRect(ActionMode actionMode, View view, Rect rect) {
        d dVar = (d) this.f3867a.f;
        if (rect != null) {
            rect.set((int) dVar.f1683a, (int) dVar.f1684b, (int) dVar.f1685c, (int) dVar.f1686d);
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        b bVar = this.f3867a;
        bVar.getClass();
        if (actionMode == null || menu == null) {
            return false;
        }
        b.g(menu, 1, (v1.a) bVar.f3869b);
        b.g(menu, 2, (v1.a) bVar.f3870c);
        b.g(menu, 3, (v1.a) bVar.f3871d);
        b.g(menu, 4, (v1.a) bVar.f3872e);
        return true;
    }
}
