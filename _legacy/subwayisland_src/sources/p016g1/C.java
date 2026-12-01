package p016g1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import p028k1.k;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class C extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ D f2570a;

    public C(D d2) {
        this.f2570a = d2;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        CharSequence charSequenceSubSequence;
        if (context == null && (context = D.f2572b) == null) {
            return;
        }
        String str = D.f2576g;
        if (str == null) {
            str = "loaded";
        }
        D d2 = this.f2570a;
        String str2 = D.f2577h + "|by=ping";
        char[] cArr = {'|'};
        i.e(str2, "<this>");
        int length = str2.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (!k.Z(cArr, str2.charAt(i2))) {
                charSequenceSubSequence = str2.subSequence(i2, str2.length());
                String string = charSequenceSubSequence.toString();
                d2.getClass();
                D.g(context, str, string);
            }
        }
        charSequenceSubSequence = "";
        String string2 = charSequenceSubSequence.toString();
        d2.getClass();
        D.g(context, str, string2);
    }
}
