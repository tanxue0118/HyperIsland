package C;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: C.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0003b0 extends CancellationException {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f443d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0003b0(String str, int i2) {
        super(str);
        this.f443d = i2;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        switch (this.f443d) {
            case 0:
                setStackTrace(new StackTraceElement[0]);
                break;
            case 1:
                setStackTrace(new StackTraceElement[0]);
                break;
            case 2:
                setStackTrace(O.a.f1521c);
                break;
            case 3:
                setStackTrace(p010d0.q.f2458b);
                break;
            case 4:
                setStackTrace(new StackTraceElement[0]);
                break;
            default:
                setStackTrace(new StackTraceElement[0]);
                break;
        }
        return this;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0003b0() {
        super("The coroutine scope left the composition");
        this.f443d = 0;
    }
}
