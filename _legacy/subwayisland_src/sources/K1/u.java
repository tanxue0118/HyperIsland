package K1;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class u implements V0.n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1336d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f1337e;

    public /* synthetic */ u(String str, int i2) {
        this.f1336d = i2;
        this.f1337e = str;
    }

    @Override // V0.n
    public Object a() {
        return this;
    }

    @Override // V0.n
    public boolean c(CharSequence charSequence, int i2, int i3, V0.t tVar) {
        if (!TextUtils.equals(charSequence.subSequence(i2, i3), this.f1337e)) {
            return true;
        }
        tVar.f1838c = (tVar.f1838c & 3) | 4;
        return false;
    }

    public String toString() {
        switch (this.f1336d) {
            case 0:
                return "<" + this.f1337e + '>';
            default:
                return super.toString();
        }
    }
}
