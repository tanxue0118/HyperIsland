package S0;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f1617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1618c;

    public a(int i2, j jVar, int i3) {
        this.f1616a = i2;
        this.f1617b = jVar;
        this.f1618c = i3;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f1616a);
        this.f1617b.f1628a.performAction(this.f1618c, bundle);
    }
}
