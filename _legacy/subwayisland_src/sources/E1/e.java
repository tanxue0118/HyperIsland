package E1;

import java.util.List;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matcher f752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f754c;

    public e(Matcher matcher, String str) {
        w1.i.e(str, "input");
        this.f752a = matcher;
        this.f753b = str;
    }

    public final List a() {
        if (this.f754c == null) {
            this.f754c = new d(this);
        }
        d dVar = this.f754c;
        w1.i.b(dVar);
        return dVar;
    }
}
