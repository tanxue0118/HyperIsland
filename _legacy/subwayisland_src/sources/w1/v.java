package w1;

/* JADX INFO: loaded from: classes.dex */
public final class v {
    public static String a(f fVar) {
        String string = fVar.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }
}
