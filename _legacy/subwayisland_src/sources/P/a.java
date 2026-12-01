package P;

import android.view.autofill.AutofillManager;
import p027k0.C0234w;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0234w f1558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f1559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AutofillManager f1560c;

    public a(C0234w c0234w, f fVar) {
        this.f1558a = c0234w;
        this.f1559b = fVar;
        AutofillManager autofillManager = (AutofillManager) c0234w.getContext().getSystemService(AutofillManager.class);
        if (autofillManager == null) {
            throw new IllegalStateException("Autofill service could not be located.");
        }
        this.f1560c = autofillManager;
        c0234w.setImportantForAutofill(1);
    }
}
