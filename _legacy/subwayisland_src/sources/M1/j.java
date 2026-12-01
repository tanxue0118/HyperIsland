package M1;

import F1.AbstractC0077y;

/* JADX INFO: loaded from: classes.dex */
public final class j extends h {
    public final Runnable f;

    public j(Runnable runnable, long j2, i iVar) {
        super(j2, iVar);
        this.f = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f.run();
        } finally {
            this.f1484e.getClass();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.f;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(AbstractC0077y.g(runnable));
        sb.append(", ");
        sb.append(this.f1483d);
        sb.append(", ");
        sb.append(this.f1484e);
        sb.append(']');
        return sb.toString();
    }
}
