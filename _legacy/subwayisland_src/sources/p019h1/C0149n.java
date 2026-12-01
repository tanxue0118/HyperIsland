package p019h1;

import C.AbstractC0026n;
import C.InterfaceC0017i0;
import F1.AbstractC0077y;
import F1.E;
import F1.InterfaceC0075w;
import M1.c;
import com.subwayisland.ui.LogActivity;
import o1.a;
import p016g1.AbstractC0127a;
import p016g1.D;
import p016g1.j;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: renamed from: h1.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0149n extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j f2863h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2864i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ LogActivity f2865j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ LogActivity f2866k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0017i0 f2867l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0017i0 f2868m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0149n(LogActivity logActivity, LogActivity logActivity2, InterfaceC0017i0 interfaceC0017i0, InterfaceC0017i0 interfaceC0017i1, d dVar) {
        super(2, dVar);
        this.f2865j = logActivity;
        this.f2866k = logActivity2;
        this.f2867l = interfaceC0017i0;
        this.f2868m = interfaceC0017i1;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new C0149n(this.f2865j, this.f2866k, this.f2867l, this.f2868m, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((C0149n) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0063  */
    /* JADX WARN: Code duplicated, block: B:22:0x006d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0074  */
    /* JADX WARN: Code duplicated, block: B:28:0x0089  */
    /* JADX WARN: Code duplicated, block: B:29:0x008c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0094  */
    /* JADX WARN: Code duplicated, block: B:34:0x009d  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:58:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ad A[SYNTHETIC] */
    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        j jVar;
        String str;
        boolean zO0;
        String str2;
        String str3;
        StringBuilder sb;
        int i2;
        int i3;
        String str4;
        String strF;
        int i4;
        int i5;
        a aVar = a.f4158d;
        int i6 = this.f2864i;
        LogActivity logActivity = this.f2865j;
        if (i6 != 0) {
            if (i6 == 1) {
                p000a.a.V(obj);
            } else {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jVar = this.f2863h;
                p000a.a.V(obj);
            }
            str = (String) obj;
            this.f2867l.setValue(jVar);
            zO0 = E1.i.o0(jVar.f2637a);
            str2 = jVar.f2637a;
            if (zO0) {
                str3 = "系统日志未取到";
            } else {
                i3 = 0;
                for (i2 = 0; i2 < str2.length(); i2++) {
                    if (str2.charAt(i2) == '\n') {
                        i3++;
                    }
                }
                int i7 = i3 + 1;
                int i8 = LogActivity.f2397w;
                this.f2866k.getClass();
                str4 = jVar.f2638b;
                if (str4.equals("lspd")) {
                    str4 = "LSPosed 日志";
                } else if (str4.equals("logcat")) {
                    str4 = "logcat";
                }
                if (E1.i.o0(str)) {
                    strF = "";
                } else {
                    i5 = 0;
                    for (i4 = 0; i4 < str.length(); i4++) {
                        if (str.charAt(i4) == '\n') {
                            i5++;
                        }
                    }
                    strF = AbstractC0026n.f(" · 跨进程 ", i5 + 1, " 行");
                }
                str3 = "来源=" + str4 + " · " + i7 + " 行" + strF;
            }
            String strG = AbstractC0127a.g(logActivity);
            sb = new StringBuilder();
            if (E1.i.o0(str2) && (str2 = jVar.f2639c) == null) {
                str2 = "";
            }
            sb.append(str2);
            if (!E1.i.o0(str)) {
                sb.append("\n──── 跨进程自采（地图 / 系统界面进程）────\n");
                sb.append(str);
            }
            String string = sb.toString();
            w1.i.d(string, "toString(...)");
            this.f2868m.setValue(new C0155u(false, str3, strG, string));
            return l.f3281a;
        }
        p000a.a.V(obj);
        D d2 = D.f2571a;
        D.d(logActivity);
        c cVar = E.f772b;
        C0148m c0148m = new C0148m(2, null);
        this.f2864i = 1;
        obj = AbstractC0077y.v(cVar, c0148m, this);
        if (obj == aVar) {
            return aVar;
        }
        j jVar2 = (j) obj;
        c cVar2 = E.f772b;
        C0147l c0147l = new C0147l(logActivity, null);
        this.f2863h = jVar2;
        this.f2864i = 2;
        Object objV = AbstractC0077y.v(cVar2, c0147l, this);
        if (objV == aVar) {
            return aVar;
        }
        jVar = jVar2;
        obj = objV;
        str = (String) obj;
        this.f2867l.setValue(jVar);
        zO0 = E1.i.o0(jVar.f2637a);
        str2 = jVar.f2637a;
        if (zO0) {
            i3 = 0;
            while (i2 < str2.length()) {
                if (str2.charAt(i2) == '\n') {
                    i3++;
                }
            }
            int i9 = i3 + 1;
            int i10 = LogActivity.f2397w;
            this.f2866k.getClass();
            str4 = jVar.f2638b;
            if (str4.equals("lspd")) {
                str4 = "LSPosed 日志";
            } else if (str4.equals("logcat")) {
                str4 = "logcat";
            }
            if (E1.i.o0(str)) {
                i5 = 0;
                while (i4 < str.length()) {
                    if (str.charAt(i4) == '\n') {
                        i5++;
                    }
                }
                strF = AbstractC0026n.f(" · 跨进程 ", i5 + 1, " 行");
            } else {
                strF = "";
            }
            str3 = "来源=" + str4 + " · " + i9 + " 行" + strF;
        } else {
            str3 = "系统日志未取到";
        }
        String strG2 = AbstractC0127a.g(logActivity);
        sb = new StringBuilder();
        if (E1.i.o0(str2)) {
            str2 = "";
        }
        sb.append(str2);
        if (!E1.i.o0(str)) {
            sb.append("\n──── 跨进程自采（地图 / 系统界面进程）────\n");
            sb.append(str);
        }
        String string2 = sb.toString();
        w1.i.d(string2, "toString(...)");
        this.f2868m.setValue(new C0155u(false, str3, strG2, string2));
        return l.f3281a;
    }
}
