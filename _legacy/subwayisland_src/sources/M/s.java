package M;

import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class s extends w1.j implements v1.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1431e;
    public final /* synthetic */ Collection f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(int i2, Collection collection) {
        super(1);
        this.f1431e = i2;
        this.f = collection;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        return Boolean.valueOf(((List) obj).addAll(this.f1431e, this.f));
    }
}
