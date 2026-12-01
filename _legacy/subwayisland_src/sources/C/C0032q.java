package C;

/* JADX INFO: renamed from: C.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0032q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f491b;

    public /* synthetic */ C0032q(int i2, Object obj) {
        this.f490a = i2;
        this.f491b = obj;
    }

    public final void a() {
        switch (this.f490a) {
            case 0:
                ((r) this.f491b).f530x--;
                break;
            default:
                ((M.v) this.f491b).f1442j--;
                break;
        }
    }

    public final void b() {
        switch (this.f490a) {
            case 0:
                ((r) this.f491b).f530x++;
                break;
            default:
                ((M.v) this.f491b).f1442j++;
                break;
        }
    }
}
