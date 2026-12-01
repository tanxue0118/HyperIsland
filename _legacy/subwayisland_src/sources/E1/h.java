package E1;

import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Pattern f758d;

    public h(String str) {
        Pattern patternCompile = Pattern.compile(str);
        w1.i.d(patternCompile, "compile(...)");
        this.f758d = patternCompile;
    }

    public static e b(h hVar, String str) {
        hVar.getClass();
        w1.i.e(str, "input");
        Matcher matcher = hVar.f758d.matcher(str);
        w1.i.d(matcher, "matcher(...)");
        if (matcher.find(0)) {
            return new e(matcher, str);
        }
        return null;
    }

    public static D1.f c(h hVar, String str) {
        hVar.getClass();
        w1.i.e(str, "input");
        if (str.length() >= 0) {
            return new D1.f(new f(hVar, str, 0), g.f757l);
        }
        throw new IndexOutOfBoundsException("Start index out of bounds: 0, input length: " + str.length());
    }

    public final boolean a(String str) {
        w1.i.e(str, "input");
        return this.f758d.matcher(str).find();
    }

    public final String toString() {
        String string = this.f758d.toString();
        w1.i.d(string, "toString(...)");
        return string;
    }
}
