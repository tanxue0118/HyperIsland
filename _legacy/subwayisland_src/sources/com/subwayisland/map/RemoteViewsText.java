package com.subwayisland.map;

import E1.i;
import android.app.Notification;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RemoteViews;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import p016g1.I;

/* JADX INFO: loaded from: classes.dex */
public final class RemoteViewsText {
    private static final int MAX_CHARS = 600;
    public static final RemoteViewsText INSTANCE = new RemoteViewsText();
    private static String lastLogged = "";
    public static final int $stable = 8;

    private RemoteViewsText() {
    }

    private final String collect(View view) {
        String string;
        if (view == null) {
            return "";
        }
        if (view instanceof TextView) {
            CharSequence text = ((TextView) view).getText();
            String strConcat = null;
            if (text != null && (string = text.toString()) != null) {
                if (i.o0(string)) {
                    string = null;
                }
                if (string != null) {
                    strConcat = string.concat("\n");
                }
            }
            return strConcat == null ? "" : strConcat;
        }
        if (!(view instanceof ViewGroup)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            sb.append(INSTANCE.collect(viewGroup.getChildAt(i2)));
        }
        String string2 = sb.toString();
        w1.i.d(string2, "toString(...)");
        return string2;
    }

    private final String dump(Context context, RemoteViews remoteViews) {
        View viewApply = remoteViews.apply(context, null);
        return viewApply == null ? "" : i.A0(collect(viewApply)).toString();
    }

    public final String extract(Context context, Notification notification) {
        Object objK;
        if (context == null || notification == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        RemoteViews[] remoteViewsArr = {notification.contentView, notification.bigContentView, notification.headsUpContentView};
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 3; i2++) {
            RemoteViews remoteViews = remoteViewsArr[i2];
            if (remoteViews != null) {
                arrayList.add(remoteViews);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                objK = INSTANCE.dump(context, (RemoteViews) it.next());
            } catch (Throwable th) {
                objK = p000a.a.k(th);
            }
            if (p025j1.i.a(objK) != null) {
                objK = "";
            }
            String str = (String) objK;
            if (!i.o0(str) && !i.f0(sb, str, false)) {
                sb.append(str);
                sb.append((char) 65372);
            }
        }
        String string = sb.toString();
        w1.i.d(string, "toString(...)");
        String strB0 = i.B0(string, 65372);
        if (i.o0(strB0)) {
            return "";
        }
        if (!strB0.equals(lastLogged)) {
            lastLogged = strB0;
            boolean z2 = I.f2592a;
            I.a("RVT-01", "text|len=" + strB0.length() + "|" + i.z0(strB0, MAX_CHARS));
        }
        return i.z0(strB0, MAX_CHARS);
    }
}
