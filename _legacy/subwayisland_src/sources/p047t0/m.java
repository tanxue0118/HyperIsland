package p047t0;

import android.os.Build;
import android.text.StaticLayout;

/* JADX INFO: loaded from: classes.dex */
public final class m implements r {
    @Override // p047t0.r
    public StaticLayout a(s sVar) {
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(sVar.f4900a, sVar.f4901b, sVar.f4902c, sVar.f4903d, sVar.f4904e);
        builderObtain.setTextDirection(sVar.f);
        builderObtain.setAlignment(sVar.f4905g);
        builderObtain.setMaxLines(sVar.f4906h);
        builderObtain.setEllipsize(sVar.f4907i);
        builderObtain.setEllipsizedWidth(sVar.f4908j);
        builderObtain.setLineSpacing(sVar.f4910l, sVar.f4909k);
        builderObtain.setIncludePad(sVar.f4912n);
        builderObtain.setBreakStrategy(sVar.f4914p);
        builderObtain.setHyphenationFrequency(sVar.f4917s);
        builderObtain.setIndents(sVar.f4918t, sVar.f4919u);
        int i2 = Build.VERSION.SDK_INT;
        n.a(builderObtain, sVar.f4911m);
        o.a(builderObtain, sVar.f4913o);
        if (i2 >= 33) {
            p.b(builderObtain, sVar.f4915q, sVar.f4916r);
        }
        return builderObtain.build();
    }
}
