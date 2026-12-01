package p056y;

import V.q;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;

/* JADX INFO: loaded from: classes.dex */
public final class E extends RippleDrawable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f5397d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public q f5398e;
    public Integer f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f5399g;

    public E(boolean z2) {
        super(ColorStateList.valueOf(-16777216), null, z2 ? new ColorDrawable(-1) : null);
        this.f5397d = z2;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.Drawable
    public final Rect getDirtyBounds() {
        if (!this.f5397d) {
            this.f5399g = true;
        }
        Rect dirtyBounds = super.getDirtyBounds();
        this.f5399g = false;
        return dirtyBounds;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final boolean isProjected() {
        return this.f5399g;
    }
}
