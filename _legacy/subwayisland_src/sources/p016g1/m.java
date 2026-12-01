package p016g1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Map;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class m extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        p pVarA;
        if (intent == null || !i.a(intent.getAction(), "com.subwayisland.action.NAV_STATE") || (pVarA = n.a(intent)) == null) {
            return;
        }
        Map map = n.f2643a;
        i.d(map, "cache");
        String str = pVarA.f2672a;
        map.put(str, pVarA);
        boolean z2 = I.f2592a;
        I.a("BUS-03", "recv|" + str + "|mode=" + pVarA.f2680j + "|line=" + pVarA.f2673b + "|next=" + pVarA.f2674c + "|remain=" + pVarA.f2676e + "|transfer=" + pVarA.f2681k + "|stations=" + pVarA.f2691u.size() + "|idx=" + pVarA.f2692v);
    }
}
