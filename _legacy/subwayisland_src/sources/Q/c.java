package Q;

import android.os.Build;
import android.os.Looper;
import android.util.LongSparseArray;
import android.view.translation.TranslationRequestValue;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import java.util.List;
import java.util.function.Consumer;
import p027k0.D0;
import p028k1.w;
import p041q0.g;
import p041q0.l;
import p041q0.o;
import p045s0.C0325e;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f1577a = new c();

    public static void a(e eVar, LongSparseArray longSparseArray) {
        TranslationResponseValue value;
        CharSequence text;
        D0 d1;
        l lVar;
        v1.c cVar;
        int i2 = 0;
        while (i2 < longSparseArray.size()) {
            int i3 = i2 + 1;
            long jKeyAt = longSparseArray.keyAt(i2);
            ViewTranslationResponse viewTranslationResponseJ = a.j(longSparseArray.get(jKeyAt));
            if (viewTranslationResponseJ != null && (value = viewTranslationResponseJ.getValue("android:text")) != null && (text = value.getText()) != null && (d1 = (D0) eVar.f().e((int) jKeyAt)) != null && (lVar = d1.f3310a) != null) {
                Object obj = lVar.f4550d.f4542d.get(g.f4525i);
                if (obj == null) {
                    obj = null;
                }
                p041q0.a aVar = (p041q0.a) obj;
                if (aVar != null && (cVar = (v1.c) aVar.f4508b) != null) {
                }
            }
            i2 = i3;
        }
    }

    public final void b(e eVar, long[] jArr, int[] iArr, Consumer<ViewTranslationRequest> consumer) {
        l lVar;
        String strZ;
        for (long j2 : jArr) {
            D0 d1 = (D0) eVar.f().e((int) j2);
            if (d1 != null && (lVar = d1.f3310a) != null) {
                a.l();
                ViewTranslationRequest.Builder builderH = a.h(eVar.f1583d.getAutofillId(), lVar.f4552g);
                Object obj = lVar.f4550d.f4542d.get(o.f4588t);
                if (obj == null) {
                    obj = null;
                }
                List list = (List) obj;
                if (list != null && (strZ = w.z(list, "\n")) != null) {
                    builderH.setValue("android:text", TranslationRequestValue.forText(new C0325e(strZ, null, null, null)));
                    consumer.accept(builderH.build());
                }
            }
        }
    }

    public final void c(e eVar, LongSparseArray<ViewTranslationResponse> longSparseArray) {
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        if (i.a(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            a(eVar, longSparseArray);
        } else {
            eVar.f1583d.post(new b(eVar, 0, longSparseArray));
        }
    }
}
