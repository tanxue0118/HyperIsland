package H1;

import F1.InterfaceC0058e;
import K1.u;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f1003a = new j(-1, null, null, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f1004b = K1.a.k("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f1005c = K1.a.k("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 0, 0, 12);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u f1006d = new u("BUFFERED", 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final u f1007e = new u("SHOULD_BUFFER", 0);
    public static final u f = new u("S_RESUMING_BY_RCV", 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final u f1008g = new u("RESUMING_BY_EB", 0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final u f1009h = new u("POISONED", 0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final u f1010i = new u("DONE_RCV", 0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final u f1011j = new u("INTERRUPTED_SEND", 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final u f1012k = new u("INTERRUPTED_RCV", 0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final u f1013l = new u("CHANNEL_CLOSED", 0);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final u f1014m = new u("SUSPEND", 0);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final u f1015n = new u("SUSPEND_NO_WAITER", 0);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final u f1016o = new u("FAILED", 0);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final u f1017p = new u("NO_RECEIVE_RESULT", 0);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final u f1018q = new u("CLOSE_HANDLER_CLOSED", 0);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final u f1019r = new u("CLOSE_HANDLER_INVOKED", 0);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final u f1020s = new u("NO_CLOSE_CAUSE", 0);

    public static final boolean a(InterfaceC0058e interfaceC0058e, Object obj, v1.c cVar) {
        u uVarU = interfaceC0058e.u(obj, cVar);
        if (uVarU == null) {
            return false;
        }
        interfaceC0058e.z(uVarU);
        return true;
    }
}
