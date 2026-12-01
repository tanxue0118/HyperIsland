package p019h1;

import C.InterfaceC0017i0;
import F1.AbstractC0077y;
import K1.d;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.widget.Toast;
import com.subwayisland.ui.LogActivity;
import com.subwayisland.ui.MainActivity;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import p003b.l;
import p016g1.AbstractC0127a;
import p016g1.B;
import p016g1.D;
import p016g1.j;
import p025j1.h;
import p033n.AbstractC0274s;
import v1.a;
import w1.i;

/* JADX INFO: renamed from: h1.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0144i implements a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0017i0 f2856e;
    public final /* synthetic */ l f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f2857g;

    public /* synthetic */ C0144i(l lVar, Object obj, InterfaceC0017i0 interfaceC0017i0, int i2) {
        this.f2855d = i2;
        this.f = lVar;
        this.f2857g = obj;
        this.f2856e = interfaceC0017i0;
    }

    @Override // v1.a
    public final Object d() {
        Object objK;
        switch (this.f2855d) {
            case 0:
                LogActivity logActivity = (LogActivity) this.f;
                LogActivity logActivity2 = (LogActivity) this.f2857g;
                j jVar = (j) this.f2856e.getValue();
                i.e(logActivity, "ctx");
                StringBuilder sb = new StringBuilder();
                String str = "===== 地铁岛反馈 0.10.1 =====\n" + AbstractC0127a.s(logActivity) + "\n----------------------------------------\n";
                i.d(str, "toString(...)");
                sb.append(str);
                sb.append("\n--- 运行状态（SystemUI 回报）---\n");
                sb.append(AbstractC0127a.g(logActivity));
                sb.append("\n\n--- 本机操作日志 ---\n");
                File file = AbstractC0127a.f2596a;
                String str2 = "";
                String str3 = str2;
                if (file != null) {
                    try {
                        ArrayList arrayListL = AbstractC0274s.l(file);
                        objK = arrayListL.size() <= 800 ? p028k1.l.k0(arrayListL, "\n", null, null, null, 62) : p028k1.l.k0(p028k1.l.s0(800, arrayListL), "\n", null, null, null, 62);
                    } catch (Throwable th) {
                        objK = p000a.a.k(th);
                    }
                    Object obj = str2;
                    if (!(objK instanceof h)) {
                        obj = objK;
                    }
                    str3 = (String) obj;
                }
                boolean zO0 = E1.i.o0(str3);
                String str4 = str3;
                if (zO0) {
                    str4 = "(暂无)";
                }
                sb.append(str4);
                sb.append("\n\n--- 跨进程自采（地图 / 系统界面进程）---\n");
                String strQ = AbstractC0127a.q(logActivity, 600);
                if (E1.i.o0(strQ)) {
                    strQ = "(暂无：地图进程还没回报，或模块没进那个进程)";
                }
                sb.append(strQ);
                sb.append("\n\n--- 系统日志 ---\n");
                if (jVar == null) {
                    sb.append("(未读取)");
                } else if (E1.i.o0(jVar.f2637a)) {
                    String str5 = jVar.f2639c;
                    if (str5 == null) {
                        str5 = "(空)";
                    }
                    sb.append(str5);
                } else {
                    sb.append("来源: ");
                    sb.append(jVar.f2638b);
                    sb.append('\n');
                    sb.append(jVar.f2637a);
                }
                String string = sb.toString();
                i.d(string, "toString(...)");
                Object systemService = logActivity2.getSystemService("clipboard");
                i.c(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("SubwayIsland feedback", string));
                int i2 = 0;
                for (int i3 = 0; i3 < string.length(); i3++) {
                    if (string.charAt(i3) == '\n') {
                        i2++;
                    }
                }
                Toast.makeText(logActivity, "已复制 " + (i2 + 1) + " 行（含环境与运行状态）", 1).show();
                break;
            case 1:
                D d2 = D.f2571a;
                MainActivity mainActivity = (MainActivity) this.f;
                D.d(mainActivity);
                AbstractC0077y.o((d) this.f2857g, null, 0, new C(mainActivity, this.f2856e, null), 3);
                break;
            default:
                List list = B.f2567a;
                B.b((MainActivity) this.f);
                int i4 = MainActivity.f2398A;
                ((MainActivity) this.f2857g).i("已取消自测通知");
                InterfaceC0017i0 interfaceC0017i0 = this.f2856e;
                interfaceC0017i0.setValue(Integer.valueOf(((Number) interfaceC0017i0.getValue()).intValue() + 1));
                break;
        }
        return p025j1.l.f3281a;
    }
}
