package p059z0;

import java.util.Locale;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Locale f5700a;

    public a(Locale locale) {
        this.f5700a = locale;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof a)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return i.a(this.f5700a.toLanguageTag(), ((a) obj).f5700a.toLanguageTag());
    }

    public final int hashCode() {
        return this.f5700a.toLanguageTag().hashCode();
    }

    public final String toString() {
        return this.f5700a.toLanguageTag();
    }
}
