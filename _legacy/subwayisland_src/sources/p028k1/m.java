package p028k1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p004b0.c;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class m extends c {
    public static ArrayList W(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new i(objArr, true));
    }

    public static int X(List list) {
        i.e(list, "<this>");
        return list.size() - 1;
    }

    public static List Y(Object... objArr) {
        if (objArr.length <= 0) {
            return t.f3712d;
        }
        List listAsList = Arrays.asList(objArr);
        i.d(listAsList, "asList(...)");
        return listAsList;
    }

    public static ArrayList Z(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new i(objArr, true));
    }

    public static void a0() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
