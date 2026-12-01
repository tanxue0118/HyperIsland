package D1;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class k implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f696b;

    public /* synthetic */ k(int i2, Object obj) {
        this.f695a = i2;
        this.f696b = obj;
    }

    @Override // D1.g
    public final Iterator iterator() {
        switch (this.f695a) {
            case 0:
                return (Iterator) this.f696b;
            default:
                return new t1.a(this);
        }
    }
}
