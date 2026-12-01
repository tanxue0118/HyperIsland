package E1;

import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes.dex */
public final class f extends w1.j implements v1.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f755e;
    public final /* synthetic */ String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f756g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar, String str, int i2) {
        super(0);
        this.f755e = hVar;
        this.f = str;
        this.f756g = i2;
    }

    @Override // v1.a
    public final Object d() {
        h hVar = this.f755e;
        hVar.getClass();
        String str = this.f;
        w1.i.e(str, "input");
        Matcher matcher = hVar.f758d.matcher(str);
        w1.i.d(matcher, "matcher(...)");
        if (matcher.find(this.f756g)) {
            return new e(matcher, str);
        }
        return null;
    }
}
