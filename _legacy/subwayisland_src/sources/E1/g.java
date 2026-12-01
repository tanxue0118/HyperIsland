package E1;

import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g extends w1.g implements v1.c {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final g f757l = new g(1, e.class, "next", "next()Lkotlin/text/MatchResult;", 0);

    @Override // v1.c
    public final Object j(Object obj) {
        e eVar = (e) obj;
        w1.i.e(eVar, "p0");
        Matcher matcher = eVar.f752a;
        int iEnd = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        String str = eVar.f753b;
        if (iEnd > str.length()) {
            return null;
        }
        Matcher matcher2 = matcher.pattern().matcher(str);
        w1.i.d(matcher2, "matcher(...)");
        if (matcher2.find(iEnd)) {
            return new e(matcher2, str);
        }
        return null;
    }
}
