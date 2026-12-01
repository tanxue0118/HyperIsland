package V0;

import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;
import androidx.lifecycle.InterfaceC0112e;

/* JADX INFO: loaded from: classes.dex */
public final class i implements InterfaceC0112e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.v f1807d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EmojiCompatInitializer f1808e;

    public i(EmojiCompatInitializer emojiCompatInitializer, androidx.lifecycle.v vVar) {
        this.f1808e = emojiCompatInitializer;
        this.f1807d = vVar;
    }

    @Override // androidx.lifecycle.InterfaceC0112e
    public final void a(androidx.lifecycle.t tVar) {
        this.f1808e.getClass();
        b.a(Looper.getMainLooper()).postDelayed(new l(0), 500L);
        this.f1807d.f(this);
    }
}
