package w1;

import F1.C0076x;

/* JADX INFO: loaded from: classes.dex */
public final class k extends l implements C1.c, v1.c {
    public k(String str, String str2) {
        super(a.f5146d, p041q0.q.class, str, str2, 1);
    }

    @Override // w1.b
    public final C1.a a() {
        u.f5166a.getClass();
        return this;
    }

    public final void e() {
        if (this.f5160j) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        C1.a aVarC = c();
        if (aVarC == this) {
            throw new C0076x("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
        }
        ((k) ((C1.c) aVarC)).e();
    }

    @Override // v1.c
    public final Object j(Object obj) {
        e();
        throw null;
    }
}
