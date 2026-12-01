package G;

import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b extends w1.j implements v1.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f858e;
    public final /* synthetic */ Collection f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i2, Collection collection) {
        super(1);
        this.f858e = i2;
        this.f = collection;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        switch (this.f858e) {
            case 0:
                return Boolean.valueOf(this.f.contains(obj));
            case 1:
                return Boolean.valueOf(this.f.contains(obj));
            default:
                return Boolean.valueOf(((List) obj).retainAll(this.f));
        }
    }
}
