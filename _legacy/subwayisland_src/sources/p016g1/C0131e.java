package p016g1;

import android.app.Application;
import android.os.Build;
import java.util.Locale;
import p025j1.h;
import v1.a;
import w1.i;

/* JADX INFO: renamed from: g1.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0131e implements a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2618d;

    public /* synthetic */ C0131e(int i2) {
        this.f2618d = i2;
    }

    @Override // v1.a
    public final Object d() {
        Object objK;
        Object objK2;
        switch (this.f2618d) {
            case 0:
                String str = Build.MANUFACTURER + " " + Build.BRAND;
                Locale locale = Locale.ROOT;
                i.d(locale, "ROOT");
                String lowerCase = str.toLowerCase(locale);
                i.d(lowerCase, "toLowerCase(...)");
                return Boolean.valueOf(E1.i.f0(lowerCase, "xiaomi", false) || E1.i.f0(lowerCase, "redmi", false) || E1.i.f0(lowerCase, "poco", false));
            case 1:
                try {
                    objK2 = Application.getProcessName();
                    break;
                } catch (Throwable th) {
                    objK2 = p000a.a.k(th);
                }
                if (objK2 instanceof h) {
                    objK2 = null;
                }
                String str2 = (String) objK2;
                String string = str2 != null ? E1.i.A0(str2).toString() : null;
                if (string == null) {
                    string = "";
                }
                if (string.length() == 0) {
                    return "?";
                }
                if (string.equals("com.android.systemui")) {
                    return "sysui";
                }
                if (string.equals("com.subwayisland")) {
                    return "app";
                }
                int iP0 = E1.i.p0(string, ':');
                if (iP0 <= 0 || iP0 >= string.length() - 1) {
                    return E1.i.x0(string);
                }
                String strSubstring = string.substring(0, iP0);
                i.d(strSubstring, "substring(...)");
                String strX0 = E1.i.x0(strSubstring);
                String strSubstring2 = string.substring(iP0);
                i.d(strSubstring2, "substring(...)");
                return strX0.concat(strSubstring2);
            default:
                try {
                    Class.forName("de.robv.android.xposed.XposedBridge");
                    objK = Boolean.TRUE;
                    break;
                } catch (Throwable th2) {
                    objK = p000a.a.k(th2);
                }
                Object obj = Boolean.FALSE;
                if (objK instanceof h) {
                    objK = obj;
                }
                return (Boolean) objK;
        }
    }
}
