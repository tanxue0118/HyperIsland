package C0;

import A0.l;
import C.C0005c0;
import C.C0006d;
import C.C0029o0;
import C.C0034r0;
import C.L;
import U.f;
import V.G;
import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* JADX INFO: loaded from: classes.dex */
public final class b extends CharacterStyle implements UpdateAppearance {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G f594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0029o0 f596c = C0006d.E(new f(9205357640488583168L), C0005c0.f448i);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final L f597d = C0006d.y(new C0034r0(2, this));

    public b(G g2, float f) {
        this.f594a = g2;
        this.f595b = f;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        l.b(textPaint, this.f595b);
        textPaint.setShader((Shader) this.f597d.getValue());
    }
}
