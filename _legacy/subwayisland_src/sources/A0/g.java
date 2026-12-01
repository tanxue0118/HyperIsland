package A0;

import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class g extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p045s0.j f29a;

    public g(p045s0.j jVar) {
        this.f29a = jVar;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        this.f29a.getClass();
    }
}
