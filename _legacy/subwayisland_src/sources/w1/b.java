package w1;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements C1.a, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient C1.a f5147d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f5148e;
    public final Class f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f5149g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f5150h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f5151i;

    public b(Object obj, Class cls, String str, String str2, boolean z2) {
        this.f5148e = obj;
        this.f = cls;
        this.f5149g = str;
        this.f5150h = str2;
        this.f5151i = z2;
    }

    public abstract C1.a a();

    public final c b() {
        Class cls = this.f;
        if (!this.f5151i) {
            return u.a(cls);
        }
        u.f5166a.getClass();
        return new m(cls);
    }
}
