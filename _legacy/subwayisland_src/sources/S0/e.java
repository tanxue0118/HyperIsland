package S0;

import android.R;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f1619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f1620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f1621e;
    public static final e f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final e f1622g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final e f1623h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final e f1624i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final e f1625j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1627b;

    static {
        new e(null, 1, null, null);
        new e(null, 2, null, null);
        new e(null, 4, null, null);
        new e(null, 8, null, null);
        new e(null, 16, null, null);
        new e(null, 32, null, null);
        f1619c = new e(null, 64, null, null);
        f1620d = new e(null, 128, null, null);
        new e(null, 256, null, l.class);
        new e(null, 512, null, l.class);
        new e(null, 1024, null, m.class);
        new e(null, 2048, null, m.class);
        f1621e = new e(null, 4096, null, null);
        f = new e(null, 8192, null, null);
        new e(null, 16384, null, null);
        new e(null, 32768, null, null);
        new e(null, 65536, null, null);
        new e(null, 131072, null, q.class);
        new e(null, 262144, null, null);
        new e(null, 524288, null, null);
        new e(null, 1048576, null, null);
        new e(null, 2097152, null, r.class);
        int i2 = Build.VERSION.SDK_INT;
        new e(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null);
        new e(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, o.class);
        f1622g = new e(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null);
        f1623h = new e(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null);
        f1624i = new e(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null);
        f1625j = new e(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null);
        new e(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP, R.id.accessibilityActionPageUp, null, null);
        new e(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN, R.id.accessibilityActionPageDown, null, null);
        new e(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT, R.id.accessibilityActionPageLeft, null, null);
        new e(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT, R.id.accessibilityActionPageRight, null, null);
        new e(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null);
        new e(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, p.class);
        new e(AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW, R.id.accessibilityActionMoveWindow, null, n.class);
        new e(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP, R.id.accessibilityActionShowTooltip, null, null);
        new e(AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP, R.id.accessibilityActionHideTooltip, null, null);
        new e(i2 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null);
        new e(i2 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null);
        new e(i2 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null);
        new e(i2 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.accessibilityActionDragDrop, null, null);
        new e(i2 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.accessibilityActionDragCancel, null, null);
        new e(i2 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null);
        new e(i2 >= 34 ? h.a() : null, R.id.accessibilityActionScrollInDirection, null, null);
    }

    public e(String str, int i2) {
        this(null, i2, str, null);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof e)) {
            return false;
        }
        Object obj2 = ((e) obj).f1626a;
        Object obj3 = this.f1626a;
        if (obj3 == null) {
            return obj2 == null;
        }
        return obj3.equals(obj2);
    }

    public final int hashCode() {
        Object obj = this.f1626a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AccessibilityActionCompat: ");
        String strC = j.c(this.f1627b);
        if (strC.equals("ACTION_UNKNOWN")) {
            Object obj = this.f1626a;
            if (((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel() != null) {
                strC = ((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel().toString();
            }
        }
        sb.append(strC);
        return sb.toString();
    }

    public e(Object obj, int i2, String str, Class cls) {
        this.f1627b = i2;
        if (obj == null) {
            this.f1626a = new AccessibilityNodeInfo.AccessibilityAction(i2, str);
        } else {
            this.f1626a = obj;
        }
    }
}
