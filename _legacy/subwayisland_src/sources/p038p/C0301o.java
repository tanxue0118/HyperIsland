package p038p;

import C.C0029o0;
import C.G;
import p031m0.b;

/* JADX INFO: renamed from: p.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0301o implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f4368a;

    public C0301o(b bVar) {
        this.f4368a = bVar;
    }

    @Override // p038p.Q
    public final float a(float f) {
        if (Float.isNaN(f)) {
            return 0.0f;
        }
        b bVar = this.f4368a;
        float fFloatValue = ((Number) ((G) bVar.f3868a).j(Float.valueOf(f))).floatValue();
        ((C0029o0) bVar.f3872e).setValue(Boolean.valueOf(fFloatValue > 0.0f));
        ((C0029o0) bVar.f).setValue(Boolean.valueOf(fFloatValue < 0.0f));
        return fFloatValue;
    }
}
