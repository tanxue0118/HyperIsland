package p002a1;

import android.content.Intent;
import android.content.IntentSender;
import java.io.Serializable;
import p003b.k;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2004d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2005e;
    public final /* synthetic */ Object f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Serializable f2006g;

    public /* synthetic */ a(Object obj, int i2, Serializable serializable, int i3) {
        this.f2004d = i3;
        this.f = obj;
        this.f2005e = i2;
        this.f2006g = serializable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2004d) {
            case 0:
                ((b) this.f).f2008b.d(this.f2005e, this.f2006g);
                break;
            default:
                k kVar = (k) this.f;
                i.e(kVar, "this$0");
                IntentSender.SendIntentException sendIntentException = (IntentSender.SendIntentException) this.f2006g;
                i.e(sendIntentException, "$e");
                kVar.a(this.f2005e, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", sendIntentException));
                break;
        }
    }
}
