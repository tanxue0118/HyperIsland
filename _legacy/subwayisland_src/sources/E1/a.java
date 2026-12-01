package E1;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f740a;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        w1.i.d(charsetForName, "forName(...)");
        f740a = charsetForName;
        w1.i.d(Charset.forName("UTF-16"), "forName(...)");
        w1.i.d(Charset.forName("UTF-16BE"), "forName(...)");
        w1.i.d(Charset.forName("UTF-16LE"), "forName(...)");
        w1.i.d(Charset.forName("US-ASCII"), "forName(...)");
        w1.i.d(Charset.forName("ISO-8859-1"), "forName(...)");
    }
}
