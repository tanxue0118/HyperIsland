package p027k0;

import Q.e;
import android.view.View;
import android.view.translation.ViewTranslationCallback;
import java.util.LinkedHashMap;
import p023j.s;
import p041q0.g;
import p041q0.h;
import p041q0.o;
import p041q0.r;
import v1.a;
import v1.c;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class L implements ViewTranslationCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final L f3387a = new L();

    /* JADX WARN: Code duplicated, block: B:26:0x007b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x007d A[LOOP:0: B:5:0x001d->B:27:0x007d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0080 A[EDGE_INSN: B:30:0x0080->B:28:0x0080 BREAK  A[LOOP:0: B:5:0x001d->B:27:0x007d], SYNTHETIC] */
    public final boolean onClearTranslation(View view) {
        a aVar;
        i.c(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        e contentCaptureManager$ui_release = ((C0234w) view).getContentCaptureManager$ui_release();
        contentCaptureManager$ui_release.f1588j = 1;
        s sVarF = contentCaptureManager$ui_release.f();
        Object[] objArr = sVarF.f2987c;
        long[] jArr = sVarF.f2985a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j2 = jArr[i2];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i2 != length) {
                        break;
                        break;
                    }
                    i2++;
                } else {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j2) < 128) {
                            h hVar = ((D0) objArr[(i2 << 3) + i4]).f3310a.f4550d;
                            r rVar = o.f4590v;
                            LinkedHashMap linkedHashMap = hVar.f4542d;
                            Object obj = linkedHashMap.get(rVar);
                            if (obj == null) {
                                obj = null;
                            }
                            if (obj != null) {
                                Object obj2 = linkedHashMap.get(g.f4527k);
                                p041q0.a aVar2 = (p041q0.a) (obj2 != null ? obj2 : null);
                                if (aVar2 != null && (aVar = (a) aVar2.f4508b) != null) {
                                }
                            }
                        }
                        j2 >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    }
                    if (i2 != length) {
                        break;
                    }
                    i2++;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0083 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0085 A[LOOP:0: B:5:0x001d->B:28:0x0085, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0088 A[EDGE_INSN: B:31:0x0088->B:29:0x0088 BREAK  A[LOOP:0: B:5:0x001d->B:28:0x0085], SYNTHETIC] */
    public final boolean onHideTranslation(View view) {
        c cVar;
        i.c(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        e contentCaptureManager$ui_release = ((C0234w) view).getContentCaptureManager$ui_release();
        contentCaptureManager$ui_release.f1588j = 1;
        s sVarF = contentCaptureManager$ui_release.f();
        Object[] objArr = sVarF.f2987c;
        long[] jArr = sVarF.f2985a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j2 = jArr[i2];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i2 != length) {
                        break;
                        break;
                    }
                    i2++;
                } else {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j2) < 128) {
                            h hVar = ((D0) objArr[(i2 << 3) + i4]).f3310a.f4550d;
                            r rVar = o.f4590v;
                            LinkedHashMap linkedHashMap = hVar.f4542d;
                            Object obj = linkedHashMap.get(rVar);
                            if (obj == null) {
                                obj = null;
                            }
                            if (i.a(obj, Boolean.TRUE)) {
                                Object obj2 = linkedHashMap.get(g.f4526j);
                                p041q0.a aVar = (p041q0.a) (obj2 != null ? obj2 : null);
                                if (aVar != null && (cVar = (c) aVar.f4508b) != null) {
                                }
                            }
                        }
                        j2 >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    }
                    if (i2 != length) {
                        break;
                    }
                    i2++;
                }
            }
        }
        return true;
    }

    public final boolean onShowTranslation(View view) {
        c cVar;
        i.c(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        e contentCaptureManager$ui_release = ((C0234w) view).getContentCaptureManager$ui_release();
        contentCaptureManager$ui_release.f1588j = 2;
        s sVarF = contentCaptureManager$ui_release.f();
        Object[] objArr = sVarF.f2987c;
        long[] jArr = sVarF.f2985a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i2 = 0;
        while (true) {
            long j2 = jArr[i2];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i2 - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((255 & j2) < 128) {
                        h hVar = ((D0) objArr[(i2 << 3) + i4]).f3310a.f4550d;
                        r rVar = o.f4590v;
                        LinkedHashMap linkedHashMap = hVar.f4542d;
                        Object obj = linkedHashMap.get(rVar);
                        if (obj == null) {
                            obj = null;
                        }
                        if (i.a(obj, Boolean.FALSE)) {
                            Object obj2 = linkedHashMap.get(g.f4526j);
                            p041q0.a aVar = (p041q0.a) (obj2 != null ? obj2 : null);
                            if (aVar != null && (cVar = (c) aVar.f4508b) != null) {
                            }
                        }
                    }
                    j2 >>= 8;
                }
                if (i3 != 8) {
                    return true;
                }
            }
            if (i2 == length) {
                return true;
            }
            i2++;
        }
    }
}
