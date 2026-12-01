package androidx.compose.ui.layout;

import O.o;
import v1.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final o a(o oVar, c cVar) {
        return oVar.d(new OnGloballyPositionedElement(cVar));
    }

    public static final o b(o oVar, c cVar) {
        return oVar.d(new OnSizeChangedModifier(cVar));
    }
}
