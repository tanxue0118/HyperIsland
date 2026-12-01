package F1;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class W extends CancellationException {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient e0 f793d;

    public W(String str, Throwable th, e0 e0Var) {
        super(str);
        this.f793d = e0Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof W) {
                W w2 = (W) obj;
                if (!w1.i.a(w2.getMessage(), getMessage()) || !w1.i.a(w2.f793d, this.f793d) || !w1.i.a(w2.getCause(), getCause())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String message = getMessage();
        w1.i.b(message);
        int iHashCode = (this.f793d.hashCode() + (message.hashCode() * 31)) * 31;
        Throwable cause = getCause();
        return iHashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return super.toString() + "; job=" + this.f793d;
    }
}
