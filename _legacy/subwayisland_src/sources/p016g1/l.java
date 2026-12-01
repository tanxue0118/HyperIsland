package p016g1;

import C.AbstractC0026n;
import D1.f;
import D1.g;
import E1.p;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p000a.a;
import p025j1.h;
import p028k1.m;
import p032m1.b;
import p033n.AbstractC0278w;
import v1.c;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f2642a = m.Y("/system/bin/su", "/debug_ramdisk/su", "/data/adb/ksu/bin/su", "/sbin/su", "/system/xbin/su", "su");

    public static j a() {
        String str;
        String str2;
        Object objK;
        List list = f2642a;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                str = null;
                break;
            }
            str = (String) it.next();
            if (!i.a(str, "su")) {
                try {
                    objK = Boolean.valueOf(new File(str).exists());
                } catch (Throwable th) {
                    objK = a.k(th);
                }
                Object obj = Boolean.FALSE;
                if (objK instanceof h) {
                    objK = obj;
                }
                if (!((Boolean) objK).booleanValue()) {
                    continue;
                }
            }
            k kVarB = b(str, "id", 20000L);
            int i2 = kVarB.f2641b;
            if (i2 != -1) {
                boolean z2 = I.f2592a;
                I.a("LOG-01", "su|" + str + "|code=" + i2 + "|root=" + E1.i.f0(kVarB.f2640a, "uid=0", false));
                break;
            }
        }
        String str3 = "none";
        if (str == null) {
            return new j("", "none", AbstractC0026n.f("找不到可用的 su（试过 ", list.size(), " 个常见路径）。\n\n可以在 LSPosed 管理器 → 日志 里手动搜索 SubwayIsland；\n或者把「系统界面」自检结果贴给我——那条通道不需要 root。"));
        }
        k kVarB2 = b(str, "id", 20000L);
        int i3 = kVarB2.f2641b;
        if (i3 == -1) {
            return new j("", "none", "su 存在但无法执行：" + str + "\n\n可能被系统安全策略拦截，或该路径对普通应用不可执行。");
        }
        if (i3 == -2) {
            return new j("", "none", "等待 su 授权超时。\n\n请留意屏幕上的 Magisk / KernelSU 授权弹窗，给「地铁岛」点允许后再刷新。");
        }
        String str4 = kVarB2.f2640a;
        if (!E1.i.f0(str4, "uid=0", false)) {
            String strZ0 = E1.i.z0(E1.i.A0(str4).toString(), 120);
            if (E1.i.o0(strZ0)) {
                strZ0 = "(空)";
            }
            return new j("", "none", "su 没有拿到 root 权限（返回码 " + i3 + "）。\n\n请到 Magisk / KernelSU 里给「地铁岛」授予 root，然后点「刷新」。\n返回内容：" + ((Object) strZ0));
        }
        k kVarB3 = b(str, "echo '@@LS:'$(ls -1 /data/adb/lspd/log >/dev/null 2>&1 && echo ok || echo no)\nfor f in /data/adb/lspd/log/*.log /data/adb/lspd/log/*/*.log; do\n  if [ -f \"$f\" ]; then\n    echo \"@@FILE:$f\"\n    tail -n 5000 \"$f\" 2>/dev/null | grep -a SubwayIsland | tail -n 600\n  fi\ndone\necho '@@LOGCAT'\nlogcat -d -v time -t 6000 2>/dev/null | grep -a SubwayIsland | tail -n 600", 30000L);
        String str5 = kVarB3.f2640a;
        int i4 = kVarB3.f2641b;
        if (i4 != 0 && E1.i.o0(str5)) {
            return new j("", "none", AbstractC0026n.f("已拿到 root，但读取日志的命令执行失败（返回码 ", i4, "）。"));
        }
        ArrayList arrayList = new ArrayList(600);
        f fVarQ0 = E1.i.q0(str5);
        Iterator it2 = ((g) fVarQ0.f691b).iterator();
        boolean z3 = false;
        boolean zA = false;
        while (it2.hasNext()) {
            String str6 = (String) ((c) fVarQ0.f692c).j(it2.next());
            if (p.d0(str6, "@@LS:")) {
                zA = i.a(E1.i.A0(E1.i.s0(str6, "@@LS:")).toString(), "ok");
            } else if (p.d0(str6, "@@FILE:")) {
                z3 = true;
            } else if (!p.d0(str6, "@@") && E1.i.f0(str6, "SubwayIsland", false)) {
                arrayList.add(E1.i.A0(str6).toString());
            }
        }
        if (arrayList.isEmpty()) {
            if (zA) {
                str2 = z3 ? "日志文件存在，但里面没有 SubwayIsland 的记录。\n说明模块还没有被任何作用域进程加载：\n1) LSPosed 里确认「启用模块」总开关已打开（不是只勾作用域）；\n2) 作用域至少勾选 com.android.systemui；\n3) 强制停止「系统界面」或重启手机后再看。" : "日志目录存在但没有 .log 文件，logcat 里也没有匹配项。";
            } else {
                str2 = "没找到 /data/adb/lspd/log 目录。\n可能是 LSPosed 版本把日志放到了别处，或模块日志功能被关闭。";
            }
            return new j("", "none", str2);
        }
        if (z3) {
            str3 = "lspd";
        } else if (E1.i.f0(str5, "@@LOGCAT", false)) {
            str3 = "logcat";
        }
        return new j(p028k1.l.k0(arrayList, "\n", null, null, null, 62), str3, null);
    }

    public static k b(String str, String str2, long j2) {
        Object objK;
        try {
            Process processStart = new ProcessBuilder(str, "-c", str2).redirectErrorStream(true).start();
            InputStream inputStream = processStart.getInputStream();
            i.d(inputStream, "getInputStream(...)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, E1.a.f740a), 8192);
            try {
                String strL = AbstractC0278w.l(bufferedReader);
                bufferedReader.close();
                if (!processStart.waitFor(j2, TimeUnit.MILLISECONDS)) {
                    processStart.destroy();
                    return new k(strL, -2);
                }
                objK = new k(strL, processStart.exitValue());
                if (p025j1.i.a(objK) != null) {
                    objK = new k("", -1);
                }
                return (k) objK;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    b.e(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            objK = a.k(th3);
        }
    }
}
