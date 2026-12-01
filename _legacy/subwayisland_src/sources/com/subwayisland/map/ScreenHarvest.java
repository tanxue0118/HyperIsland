package com.subwayisland.map;

import C.AbstractC0026n;
import E1.d;
import E1.e;
import E1.h;
import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p004b0.c;
import p016g1.A;
import p016g1.C0128b;
import p016g1.D;
import p016g1.H;
import p016g1.I;
import p016g1.o;
import p016g1.p;
import p016g1.x;
import p016g1.y;
import p016g1.z;
import p028k1.k;
import p028k1.l;
import p028k1.m;
import p028k1.n;
import p028k1.t;
import w1.i;
import w1.r;

/* JADX INFO: loaded from: classes.dex */
public final class ScreenHarvest {
    private static final long FLUSH_MS = 2000;
    private static final int MAX_DEPTH = 24;
    private static final int MAX_NODES = 600;
    private static final long WINDOW_MS = 25000;
    private static volatile p base;
    private static volatile WeakReference<Activity> currentActivity;
    private static volatile boolean installed;
    private static volatile long lastFlushAt;
    private static volatile y lastScreen;
    private static volatile long lastScreenAt;
    private static volatile long lastSnapshotAt;
    private static volatile long windowUntil;
    public static final ScreenHarvest INSTANCE = new ScreenHarvest();
    private static final Object lock = new Object();
    private static final int MAX_TEXTS = 160;
    private static final LinkedHashMap<String, Entry> buffer = new LinkedHashMap<>(MAX_TEXTS);
    private static final Handler handler = new Handler(Looper.getMainLooper());
    private static volatile String pkg = "";
    private static volatile String lastSignature = "";
    private static volatile String lastLegFingerprint = "";
    private static final ScreenHarvest$flushTask$1 flushTask = new Runnable() { // from class: com.subwayisland.map.ScreenHarvest$flushTask$1
        @Override // java.lang.Runnable
        public void run() {
            List list = C0128b.f2601a;
            if (C0128b.f2607h) {
                if (System.currentTimeMillis() > ScreenHarvest.windowUntil) {
                    ScreenHarvest.INSTANCE.clear();
                } else {
                    ScreenHarvest.INSTANCE.flush();
                    ScreenHarvest.handler.postDelayed(this, 2000L);
                }
            }
        }
    };
    public static final int $stable = 8;

    public static final class Entry {
        private final long at;
        private final String idName;
        private final String text;

        public Entry(String str, String str2, long j2) {
            i.e(str, "text");
            i.e(str2, "idName");
            this.text = str;
            this.idName = str2;
            this.at = j2;
        }

        public final long getAt() {
            return this.at;
        }

        public final String getIdName() {
            return this.idName;
        }

        public final String getText() {
            return this.text;
        }
    }

    private ScreenHarvest() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clear() {
        synchronized (lock) {
            buffer.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:253:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:256:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:258:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:261:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:263:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:265:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:268:0x0500  */
    /* JADX WARN: Code duplicated, block: B:279:0x0517  */
    /* JADX WARN: Code duplicated, block: B:282:0x0521  */
    /* JADX WARN: Code duplicated, block: B:289:0x0538  */
    /* JADX WARN: Code duplicated, block: B:290:0x053b  */
    /* JADX WARN: Code duplicated, block: B:292:0x0543  */
    /* JADX WARN: Code duplicated, block: B:294:0x0548  */
    /* JADX WARN: Code duplicated, block: B:300:0x0563  */
    /* JADX WARN: Code duplicated, block: B:316:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:319:0x05c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:320:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:321:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:322:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:335:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:336:0x05fc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:338:0x0601  */
    /* JADX WARN: Code duplicated, block: B:344:0x061f  */
    /* JADX WARN: Code duplicated, block: B:349:0x0636  */
    /* JADX WARN: Code duplicated, block: B:353:0x0643  */
    /* JADX WARN: Code duplicated, block: B:359:0x0666  */
    /* JADX WARN: Code duplicated, block: B:361:0x0689  */
    /* JADX WARN: Code duplicated, block: B:362:0x068c  */
    /* JADX WARN: Code duplicated, block: B:364:0x0694  */
    /* JADX WARN: Code duplicated, block: B:367:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:369:0x06ae  */
    /* JADX WARN: Code duplicated, block: B:374:0x06ca  */
    /* JADX WARN: Code duplicated, block: B:375:0x06cc  */
    /* JADX WARN: Code duplicated, block: B:377:0x06cf  */
    /* JADX WARN: Code duplicated, block: B:379:0x06da  */
    /* JADX WARN: Code duplicated, block: B:380:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:382:0x06df  */
    /* JADX WARN: Code duplicated, block: B:387:0x06fb  */
    /* JADX WARN: Code duplicated, block: B:393:0x0718  */
    /* JADX WARN: Code duplicated, block: B:400:0x0736  */
    /* JADX WARN: Code duplicated, block: B:403:0x0740  */
    /* JADX WARN: Code duplicated, block: B:409:0x0755  */
    /* JADX WARN: Code duplicated, block: B:414:0x0771  */
    /* JADX WARN: Code duplicated, block: B:424:0x0798  */
    /* JADX WARN: Code duplicated, block: B:428:0x07a9  */
    /* JADX WARN: Code duplicated, block: B:433:0x07c2  */
    /* JADX WARN: Code duplicated, block: B:438:0x07d2  */
    /* JADX WARN: Code duplicated, block: B:440:0x07d7  */
    /* JADX WARN: Code duplicated, block: B:444:0x07e3  */
    /* JADX WARN: Code duplicated, block: B:446:0x07e7  */
    /* JADX WARN: Code duplicated, block: B:448:0x07ee  */
    /* JADX WARN: Code duplicated, block: B:452:0x07f8  */
    /* JADX WARN: Code duplicated, block: B:454:0x07fc  */
    /* JADX WARN: Code duplicated, block: B:459:0x0809  */
    /* JADX WARN: Code duplicated, block: B:461:0x080d  */
    /* JADX WARN: Code duplicated, block: B:466:0x081c  */
    /* JADX WARN: Code duplicated, block: B:478:0x0887  */
    /* JADX WARN: Code duplicated, block: B:480:0x0893  */
    /* JADX WARN: Code duplicated, block: B:489:0x08dc  */
    /* JADX WARN: Code duplicated, block: B:497:0x08fa  */
    /* JADX WARN: Code duplicated, block: B:499:0x08fe  */
    /* JADX WARN: Code duplicated, block: B:501:0x090c  */
    /* JADX WARN: Code duplicated, block: B:507:0x0926  */
    /* JADX WARN: Code duplicated, block: B:518:0x0949  */
    /* JADX WARN: Code duplicated, block: B:521:0x0955  */
    /* JADX WARN: Code duplicated, block: B:523:0x0960  */
    /* JADX WARN: Code duplicated, block: B:524:0x0963  */
    /* JADX WARN: Code duplicated, block: B:525:0x0966  */
    /* JADX WARN: Code duplicated, block: B:528:0x096c  */
    /* JADX WARN: Code duplicated, block: B:530:0x0974  */
    /* JADX WARN: Code duplicated, block: B:532:0x0979  */
    /* JADX WARN: Code duplicated, block: B:535:0x0983  */
    /* JADX WARN: Code duplicated, block: B:536:0x0986  */
    /* JADX WARN: Code duplicated, block: B:539:0x0990  */
    /* JADX WARN: Code duplicated, block: B:540:0x0993  */
    /* JADX WARN: Code duplicated, block: B:543:0x09cf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:552:0x09e3  */
    /* JADX WARN: Code duplicated, block: B:555:0x0a21 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:556:0x0a22  */
    /* JADX WARN: Code duplicated, block: B:558:0x0a4a  */
    /* JADX WARN: Code duplicated, block: B:566:0x0b60  */
    /* JADX WARN: Code duplicated, block: B:569:0x0b84  */
    /* JADX WARN: Code duplicated, block: B:577:0x09d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:622:0x065f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:626:0x07b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:628:0x07a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:630:0x0750 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:633:0x0531 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:634:0x052e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:637:0x051b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x014c  */
    /* JADX WARN: Code duplicated, block: B:663:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:359:0x0666, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:566:0x0b60, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v55, types: [g1.x] */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v39, types: [g1.p] */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void flush() {
        ArrayList<z> arrayList;
        boolean z2;
        List list;
        char c2;
        int i2;
        int i3;
        y yVar;
        y yVar2;
        y yVarM;
        int i4;
        List list2;
        ArrayList arrayListC;
        e eVarB;
        String strJ;
        e eVarB2;
        String str;
        Iterator it;
        Object next;
        String str2;
        H h2;
        H h3;
        String str3;
        e eVarB3;
        String strB;
        String strD;
        String str4;
        e eVarB4;
        String str5;
        e eVarB5;
        Integer numE0;
        Integer numE1;
        Iterator it2;
        boolean zHasNext;
        h hVar;
        Object next2;
        String str6;
        e eVarB6;
        String strConcat;
        String str7;
        Integer numE2;
        e eVarB7;
        Integer numE3;
        e eVarB8;
        Iterator it3;
        Object next3;
        String str8;
        Integer numE4;
        e eVarB9;
        String str9;
        e eVarB10;
        String str10;
        ArrayList arrayList2;
        int i5;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        Integer num5;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        int iIntValue5;
        String str11;
        String strB2;
        String str12;
        String str13;
        e eVarB11;
        String str14;
        int size;
        Integer numValueOf;
        e eVarB12;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        String strB3;
        String str21;
        String strJ2;
        String str22;
        String strB4;
        y yVar3;
        String strLegFingerprint;
        p pVar;
        A a2;
        int i6;
        String str23;
        String str24;
        ArrayList arrayListL;
        String str25;
        Integer num6;
        Integer numE;
        Integer num7;
        H h4;
        List list3;
        Integer num8;
        y yVar4;
        ?? pVar2;
        int size2;
        Integer numValueOf2;
        p pVarH;
        Object objK;
        p pVarB;
        String strK0;
        Object obj;
        Object objK2;
        Throwable thA;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - lastFlushAt < 1800) {
            return;
        }
        lastFlushAt = jCurrentTimeMillis;
        synchronized (lock) {
            long j2 = jCurrentTimeMillis - WINDOW_MS;
            try {
                Iterator<Map.Entry<String, Entry>> it4 = buffer.entrySet().iterator();
                while (it4.hasNext()) {
                    if (it4.next().getValue().getAt() < j2) {
                        it4.remove();
                    }
                }
                Collection<Entry> collectionValues = buffer.values();
                i.d(collectionValues, "<get-values>(...)");
                Collection<Entry> collection = collectionValues;
                arrayList = new ArrayList(n.b0(collection, 10));
                for (Entry entry : collection) {
                    arrayList.add(new z(entry.getText(), entry.getIdName(), entry.getAt()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (arrayList.size() < 3) {
            return;
        }
        A a3 = A.f2542a;
        if (arrayList.isEmpty()) {
            yVar3 = new y((String) null, (H) null, (String) null, (String) null, (String) null, (String) null, (List) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (Integer) null, (Integer) null, 0, 0, 131071);
        } else {
            if (arrayList.isEmpty()) {
                z2 = false;
                break;
            }
            Iterator it5 = arrayList.iterator();
            while (true) {
                if (it5.hasNext()) {
                    if (A.f(((z) it5.next()).f2732a)) {
                        z2 = true;
                        break;
                    }
                } else {
                    z2 = false;
                    break;
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            for (z zVar : arrayList) {
                List list4 = A.f2566z;
                if (list4 == null || !list4.isEmpty()) {
                    Iterator it6 = list4.iterator();
                    while (true) {
                        if (it6.hasNext()) {
                            if (E1.i.f0(zVar.f2732a, (String) it6.next(), false)) {
                                if (!arrayList4.isEmpty()) {
                                    arrayList3.add(arrayList4);
                                }
                                arrayList4 = new ArrayList();
                            }
                        }
                    }
                }
                if (!A.f2533A.a(zVar.f2732a)) {
                    arrayList4.add(zVar);
                }
            }
            if (!arrayList4.isEmpty()) {
                arrayList3.add(arrayList4);
            }
            boolean zIsEmpty = arrayList3.isEmpty();
            List listL = t.f3712d;
            List list5 = A.f2534B;
            if (zIsEmpty) {
                list = listL;
            } else {
                ArrayList arrayList5 = new ArrayList();
                for (Object obj2 : arrayList3) {
                    List list6 = (List) obj2;
                    if (list6 == null || !list6.isEmpty()) {
                        Iterator it7 = list6.iterator();
                        while (it7.hasNext()) {
                            String str26 = ((z) it7.next()).f2732a;
                            if (list5 == null || !list5.isEmpty()) {
                                Iterator it8 = list5.iterator();
                                while (it8.hasNext()) {
                                    if (E1.i.f0(str26, (String) it8.next(), false)) {
                                        arrayList5.add(obj2);
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                if (!arrayList5.isEmpty()) {
                    list = (List) l.l0(arrayList5);
                } else if (z2) {
                    list = listL;
                } else {
                    list = (List) l.l0(arrayList3);
                }
            }
            if (!list.isEmpty()) {
                ArrayList arrayList6 = new ArrayList(n.b0(list, 10));
                Iterator it9 = list.iterator();
                while (it9.hasNext()) {
                    arrayList6.add(E1.i.A0(((z) it9.next()).f2732a).toString());
                }
                ArrayList arrayList7 = new ArrayList();
                Iterator it10 = arrayList6.iterator();
                while (true) {
                    c2 = '=';
                    if (!it10.hasNext()) {
                        break;
                    }
                    Object next4 = it10.next();
                    int length = ((String) next4).length();
                    if (2 <= length && length < 61) {
                        arrayList7.add(next4);
                    }
                }
                if (arrayList7.isEmpty()) {
                    yVar3 = new y((String) null, (H) null, (String) null, (String) null, (String) null, (String) null, (List) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (Integer) null, (Integer) null, list.size(), 0, 114687);
                } else {
                    String strK1 = l.k0(arrayList7, " | ", null, null, null, 62);
                    List list7 = A.f2540H;
                    if (list7 == null || !list7.isEmpty()) {
                        Iterator it11 = list7.iterator();
                        i2 = 0;
                        while (it11.hasNext()) {
                            if (E1.i.f0(strK1, (String) it11.next(), false) && (i2 = i2 + 1) < 0) {
                                throw new ArithmeticException("Count overflow has happened.");
                            }
                        }
                    } else {
                        i2 = 0;
                    }
                    boolean z3 = A.f2546e.a(strK1) || A.f.a(strK1);
                    boolean z4 = E1.i.f0(strK1, "方向", false) || E1.i.f0(strK1, "开往", false) || E1.i.f0(strK1, "换乘", false) || E1.i.f0(strK1, "发车", false) || E1.i.f0(strK1, "下车", false);
                    if (i2 < 2 || !(z3 || z4)) {
                        i3 = 1;
                        yVar = new y((String) null, (H) null, (String) null, (String) null, (String) null, (String) null, (List) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (Integer) null, (Integer) null, arrayList7.size(), 0, 114687);
                    } else {
                        if (list.isEmpty()) {
                            i3 = 1;
                            yVarM = A.m(list, arrayList7, strK1);
                        } else {
                            Iterator it12 = list.iterator();
                            while (true) {
                                if (it12.hasNext()) {
                                    z zVar2 = (z) it12.next();
                                    if (list5 == null || !list5.isEmpty()) {
                                        Iterator it13 = list5.iterator();
                                        while (true) {
                                            if (it13.hasNext()) {
                                                if (E1.i.f0(zVar2.f2732a, (String) it13.next(), false)) {
                                                    if (!list.isEmpty()) {
                                                        Iterator it14 = list.iterator();
                                                        while (true) {
                                                            if (it14.hasNext()) {
                                                                z zVar3 = (z) it14.next();
                                                                List list8 = A.f2535C;
                                                                if (list8 == null || !list8.isEmpty()) {
                                                                    Iterator it15 = list8.iterator();
                                                                    while (true) {
                                                                        if (it15.hasNext()) {
                                                                            if (E1.i.f0(zVar3.f2732a, (String) it15.next(), false)) {
                                                                                ArrayList arrayList8 = new ArrayList(12);
                                                                                int size3 = arrayList7.size();
                                                                                int size4 = arrayList7.size();
                                                                                loop10: for (int i7 = 0; i7 < size4; i7++) {
                                                                                    String str27 = (String) arrayList7.get(i7);
                                                                                    List list9 = A.f2536D;
                                                                                    if (list9 == null || !list9.isEmpty()) {
                                                                                        Iterator it16 = list9.iterator();
                                                                                        while (it16.hasNext()) {
                                                                                            if (E1.i.f0(str27, (String) it16.next(), false)) {
                                                                                                size3 = i7;
                                                                                                break loop10;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    h hVar2 = A.f2565y;
                                                                                    hVar2.getClass();
                                                                                    i.e(str27, "input");
                                                                                    if (hVar2.f758d.matcher(str27).matches() && (E1.p.Z(str27, "站") || str27.length() <= 6)) {
                                                                                        List list10 = A.f2538F;
                                                                                        if (list10 == null || !list10.isEmpty()) {
                                                                                            Iterator it17 = list10.iterator();
                                                                                            while (true) {
                                                                                                if (!it17.hasNext()) {
                                                                                                    strB4 = A.b(str27);
                                                                                                    if (A.g(strB4) && !arrayList8.contains(strB4)) {
                                                                                                        arrayList8.add(strB4);
                                                                                                    }
                                                                                                } else if (E1.i.f0(str27, (String) it17.next(), false)) {
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            strB4 = A.b(str27);
                                                                                            if (A.g(strB4)) {
                                                                                                arrayList8.add(strB4);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                if (arrayList8.size() >= 2) {
                                                                                    ArrayList arrayList9 = new ArrayList();
                                                                                    for (Object obj3 : arrayList8) {
                                                                                        if (E1.p.Z((String) obj3, "站")) {
                                                                                            arrayList9.add(obj3);
                                                                                        }
                                                                                    }
                                                                                    if (!arrayList9.isEmpty()) {
                                                                                        arrayList8 = arrayList9;
                                                                                    }
                                                                                }
                                                                                String strK2 = l.k0(l.r0(size3, arrayList7), " | ", null, null, null, 62);
                                                                                ArrayList arrayListC2 = A.c(l.r0(size3, arrayList7));
                                                                                if (size3 < 0) {
                                                                                    throw new IllegalArgumentException(AbstractC0026n.f("Requested element count ", size3, " is less than zero.").toString());
                                                                                }
                                                                                if (size3 == 0) {
                                                                                    listL = l.u0(arrayList7);
                                                                                } else {
                                                                                    int size5 = arrayList7.size() - size3;
                                                                                    if (size5 > 0) {
                                                                                        if (size5 == 1) {
                                                                                            listL = c.L(l.l0(arrayList7));
                                                                                        } else {
                                                                                            ArrayList arrayList10 = new ArrayList(size5);
                                                                                            int size6 = arrayList7.size();
                                                                                            while (size3 < size6) {
                                                                                                arrayList10.add(arrayList7.get(size3));
                                                                                                size3++;
                                                                                            }
                                                                                            i4 = 1;
                                                                                            list2 = arrayList10;
                                                                                        }
                                                                                    }
                                                                                    arrayListC = A.c(list2);
                                                                                    eVarB = h.b(A.f2547g, strK2);
                                                                                    if (eVarB != null || (str22 = (String) ((d) eVarB.a()).get(i4)) == null || (strJ = A.j(str22)) == null) {
                                                                                        strJ = (String) l.h0(arrayListC2);
                                                                                    }
                                                                                    eVarB2 = h.b(A.f2548h, l.k0(list2, " | ", null, null, null, 62));
                                                                                    if (eVarB2 == null) {
                                                                                        str = null;
                                                                                    } else {
                                                                                        str = (String) l.i0(1, eVarB2.a());
                                                                                        if (str == null) {
                                                                                            str = (String) l.i0(2, eVarB2.a());
                                                                                            if (str != null || E1.i.o0(str)) {
                                                                                                str = null;
                                                                                            }
                                                                                        } else {
                                                                                            if (E1.i.o0(str)) {
                                                                                                str = null;
                                                                                            }
                                                                                            if (str == null) {
                                                                                                str = (String) l.i0(2, eVarB2.a());
                                                                                                if (str != null) {
                                                                                                    str = null;
                                                                                                } else {
                                                                                                    str = null;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    if (str != null || (strJ2 = A.j(str)) == null) {
                                                                                        it = arrayListC.iterator();
                                                                                        while (true) {
                                                                                            if (it.hasNext()) {
                                                                                                next = null;
                                                                                                break;
                                                                                            }
                                                                                            next = it.next();
                                                                                            if (i.a((String) next, strJ) && strJ != null) {
                                                                                                break;
                                                                                            }
                                                                                        }
                                                                                        str2 = (String) next;
                                                                                    } else {
                                                                                        if (strJ2.equals(strJ)) {
                                                                                            strJ2 = null;
                                                                                        }
                                                                                        if (strJ2 == null) {
                                                                                            it = arrayListC.iterator();
                                                                                            while (true) {
                                                                                                if (it.hasNext()) {
                                                                                                    next = null;
                                                                                                    break;
                                                                                                } else {
                                                                                                    next = it.next();
                                                                                                    if (i.a((String) next, strJ)) {
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            str2 = (String) next;
                                                                                        } else {
                                                                                            str2 = strJ2;
                                                                                        }
                                                                                    }
                                                                                    if (strJ == null) {
                                                                                        h3 = null;
                                                                                    } else {
                                                                                        if (strJ.endsWith("路")) {
                                                                                            h2 = H.f2591e;
                                                                                        } else {
                                                                                            h2 = H.f2590d;
                                                                                        }
                                                                                        h3 = h2;
                                                                                    }
                                                                                    String str28 = (String) l.h0(arrayList8);
                                                                                    str3 = (String) l.m0(arrayList8);
                                                                                    if (str3 != null || arrayList8.size() < 2) {
                                                                                        str3 = null;
                                                                                    }
                                                                                    eVarB3 = h.b(A.f2563w, strK1);
                                                                                    if (eVarB3 != null || (str21 = (String) ((d) eVarB3.a()).get(1)) == null) {
                                                                                        strB = null;
                                                                                    } else {
                                                                                        String strB0 = E1.i.B0(E1.i.A0(str21).toString(), 183, 65306, ':', 65292, ',', ' ', 12289, '(', ')', 65288, 65289);
                                                                                        String str29 = (String) l.h0(E1.i.v0(strB0, new char[]{'-', 65293, 8212, '~', 65374}));
                                                                                        if (str29 == null) {
                                                                                            str29 = "";
                                                                                        }
                                                                                        String string = E1.i.A0(str29).toString();
                                                                                        if (string.length() >= 2) {
                                                                                            strB0 = string;
                                                                                        }
                                                                                        strB = A.b(strB0);
                                                                                        if (strB == null || !A.g(strB)) {
                                                                                            strB = null;
                                                                                        }
                                                                                    }
                                                                                    strD = A.d(arrayList7, list);
                                                                                    if (str3 == null) {
                                                                                        str4 = str3;
                                                                                    } else if (strB == null) {
                                                                                        str4 = strD;
                                                                                    } else {
                                                                                        str4 = strB;
                                                                                    }
                                                                                    eVarB4 = h.b(A.f2553m, strK1);
                                                                                    if (eVarB4 == null && (str20 = (String) ((d) eVarB4.a()).get(1)) != null && (strB3 = A.b(str20)) != null) {
                                                                                        if (!A.g(strB3)) {
                                                                                            strB3 = null;
                                                                                        }
                                                                                        if (strB3 != null) {
                                                                                            str5 = strB3;
                                                                                        } else if (str3 != null) {
                                                                                            str5 = null;
                                                                                        } else {
                                                                                            str5 = null;
                                                                                        }
                                                                                    } else if (str3 != null || str2 == null) {
                                                                                        str5 = null;
                                                                                    } else {
                                                                                        str5 = str3;
                                                                                    }
                                                                                    eVarB5 = h.b(A.f2562v, strK1);
                                                                                    if (eVarB5 != null || (str19 = (String) ((d) eVarB5.a()).get(1)) == null) {
                                                                                        numE0 = null;
                                                                                    } else {
                                                                                        numE0 = E1.p.e0(str19);
                                                                                    }
                                                                                    if (eVarB5 != null || (str18 = (String) ((d) eVarB5.a()).get(2)) == null) {
                                                                                        numE1 = null;
                                                                                    } else {
                                                                                        numE1 = E1.p.e0(str18);
                                                                                    }
                                                                                    it2 = arrayList7.iterator();
                                                                                    do {
                                                                                        zHasNext = it2.hasNext();
                                                                                        hVar = A.f2558r;
                                                                                        if (zHasNext) {
                                                                                            next2 = null;
                                                                                            break;
                                                                                        }
                                                                                        next2 = it2.next();
                                                                                        str17 = (String) next2;
                                                                                        hVar.getClass();
                                                                                        i.e(str17, "input");
                                                                                    } while (!hVar.f758d.matcher(str17).matches());
                                                                                    str6 = (String) next2;
                                                                                    if (str6 != null) {
                                                                                        e eVarB13 = h.b(hVar, str6);
                                                                                        i.b(eVarB13);
                                                                                        str16 = ((d) eVarB13.a()).get(1) + " 到达";
                                                                                        if (str16 != null) {
                                                                                            strConcat = str16;
                                                                                        } else {
                                                                                            eVarB6 = h.b(A.f2557q, strK1);
                                                                                            if (eVarB6 != null || (str7 = (String) ((d) eVarB6.a()).get(1)) == null) {
                                                                                                strConcat = null;
                                                                                            } else {
                                                                                                strConcat = str7.concat(" 到达");
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        eVarB6 = h.b(A.f2557q, strK1);
                                                                                        if (eVarB6 != null) {
                                                                                            strConcat = null;
                                                                                        } else {
                                                                                            strConcat = null;
                                                                                        }
                                                                                    }
                                                                                    if (numE0 == null) {
                                                                                        eVarB12 = h.b(A.f2555o, strK1);
                                                                                        if (eVarB12 != null || (str15 = (String) ((d) eVarB12.a()).get(1)) == null) {
                                                                                            numE2 = null;
                                                                                        } else {
                                                                                            numE2 = E1.p.e0(str15);
                                                                                        }
                                                                                    } else {
                                                                                        numE2 = numE0;
                                                                                    }
                                                                                    if (numE0 == null) {
                                                                                        size = arrayList8.size();
                                                                                        numValueOf = Integer.valueOf(size);
                                                                                        if (size >= 2) {
                                                                                            numE0 = numValueOf;
                                                                                        } else {
                                                                                            numE0 = null;
                                                                                        }
                                                                                    }
                                                                                    if (numE1 == null) {
                                                                                        eVarB11 = h.b(A.f2554n, strK1);
                                                                                        if (eVarB11 != null || (str14 = (String) ((d) eVarB11.a()).get(1)) == null) {
                                                                                            numE1 = null;
                                                                                        } else {
                                                                                            numE1 = E1.p.e0(str14);
                                                                                        }
                                                                                    }
                                                                                    eVarB7 = h.b(A.f2560t, strK1);
                                                                                    if (eVarB7 != null || (str13 = (String) ((d) eVarB7.a()).get(1)) == null) {
                                                                                        numE3 = null;
                                                                                    } else {
                                                                                        numE3 = E1.p.e0(str13);
                                                                                    }
                                                                                    eVarB8 = h.b(A.f2559s, strK1);
                                                                                    if (eVarB8 != null || (str12 = (String) ((d) eVarB8.a()).get(1)) == null || (numE4 = E1.p.e0(str12)) == null) {
                                                                                        it3 = arrayList7.iterator();
                                                                                        do {
                                                                                            if (!it3.hasNext()) {
                                                                                                next3 = null;
                                                                                                break;
                                                                                            }
                                                                                            next3 = it3.next();
                                                                                        } while (!E1.i.f0((String) next3, "步行", false));
                                                                                        str8 = (String) next3;
                                                                                        if (str8 != null || (eVarB9 = h.b(A.f2561u, str8)) == null || (str9 = (String) ((d) eVarB9.a()).get(1)) == null) {
                                                                                            numE4 = null;
                                                                                        } else {
                                                                                            numE4 = E1.p.e0(str9);
                                                                                        }
                                                                                    }
                                                                                    eVarB10 = h.b(A.f2552l, strK1);
                                                                                    if (eVarB10 != null || (str11 = (String) ((d) eVarB10.a()).get(1)) == null || (strB2 = A.b(str11)) == null || !A.g(strB2)) {
                                                                                        str10 = null;
                                                                                    } else {
                                                                                        str10 = strB2;
                                                                                    }
                                                                                    arrayList2 = new ArrayList();
                                                                                    for (Object obj4 : arrayList8) {
                                                                                        if (A.g((String) obj4)) {
                                                                                            arrayList2.add(obj4);
                                                                                        }
                                                                                    }
                                                                                    List listR0 = l.r0(60, arrayList2);
                                                                                    if (numE2 != null) {
                                                                                        iIntValue5 = numE2.intValue();
                                                                                        i5 = 61;
                                                                                        if (iIntValue5 < 0 && iIntValue5 < 61) {
                                                                                            num = numE2;
                                                                                        }
                                                                                        if (numE0 != null || 2 > (iIntValue4 = numE0.intValue()) || iIntValue4 >= i5) {
                                                                                            num2 = null;
                                                                                        } else {
                                                                                            num2 = numE0;
                                                                                        }
                                                                                        if (numE1 != null) {
                                                                                            iIntValue3 = numE1.intValue();
                                                                                            i3 = 1;
                                                                                            if (1 > iIntValue3 && iIntValue3 < 301) {
                                                                                                num3 = numE1;
                                                                                            }
                                                                                            if (numE4 != null || i3 > (iIntValue2 = numE4.intValue()) || iIntValue2 >= 31) {
                                                                                                num4 = null;
                                                                                            } else {
                                                                                                num4 = numE4;
                                                                                            }
                                                                                            if (numE3 != null || 20 > (iIntValue = numE3.intValue()) || iIntValue >= 3001) {
                                                                                                num5 = null;
                                                                                            } else {
                                                                                                num5 = numE3;
                                                                                            }
                                                                                            yVarM = new y(strJ, h3, str28, str10, str4, str5, listR0, num, num2, num3, strConcat, str2, num4, num5, arrayList7.size(), arrayList8.size(), true);
                                                                                        } else {
                                                                                            i3 = 1;
                                                                                        }
                                                                                        num3 = null;
                                                                                        if (numE4 != null) {
                                                                                            num4 = null;
                                                                                        } else {
                                                                                            num4 = null;
                                                                                        }
                                                                                        if (numE3 != null) {
                                                                                            num5 = null;
                                                                                        } else {
                                                                                            num5 = null;
                                                                                        }
                                                                                        yVarM = new y(strJ, h3, str28, str10, str4, str5, listR0, num, num2, num3, strConcat, str2, num4, num5, arrayList7.size(), arrayList8.size(), true);
                                                                                    } else {
                                                                                        i5 = 61;
                                                                                    }
                                                                                    num = null;
                                                                                    if (numE0 != null) {
                                                                                        num2 = null;
                                                                                    } else {
                                                                                        num2 = null;
                                                                                    }
                                                                                    if (numE1 != null) {
                                                                                        iIntValue3 = numE1.intValue();
                                                                                        i3 = 1;
                                                                                        if (1 > iIntValue3) {
                                                                                        }
                                                                                        if (numE4 != null) {
                                                                                            num4 = null;
                                                                                        } else {
                                                                                            num4 = null;
                                                                                        }
                                                                                        if (numE3 != null) {
                                                                                            num5 = null;
                                                                                        } else {
                                                                                            num5 = null;
                                                                                        }
                                                                                        yVarM = new y(strJ, h3, str28, str10, str4, str5, listR0, num, num2, num3, strConcat, str2, num4, num5, arrayList7.size(), arrayList8.size(), true);
                                                                                    } else {
                                                                                        i3 = 1;
                                                                                    }
                                                                                    num3 = null;
                                                                                    if (numE4 != null) {
                                                                                        num4 = null;
                                                                                    } else {
                                                                                        num4 = null;
                                                                                    }
                                                                                    if (numE3 != null) {
                                                                                        num5 = null;
                                                                                    } else {
                                                                                        num5 = null;
                                                                                    }
                                                                                    yVarM = new y(strJ, h3, str28, str10, str4, str5, listR0, num, num2, num3, strConcat, str2, num4, num5, arrayList7.size(), arrayList8.size(), true);
                                                                                }
                                                                                list2 = listL;
                                                                                i4 = 1;
                                                                                arrayListC = A.c(list2);
                                                                                eVarB = h.b(A.f2547g, strK2);
                                                                                if (eVarB != null) {
                                                                                    strJ = (String) l.h0(arrayListC2);
                                                                                } else {
                                                                                    strJ = (String) l.h0(arrayListC2);
                                                                                }
                                                                                eVarB2 = h.b(A.f2548h, l.k0(list2, " | ", null, null, null, 62));
                                                                                if (eVarB2 == null) {
                                                                                    str = null;
                                                                                } else {
                                                                                    str = (String) l.i0(1, eVarB2.a());
                                                                                    if (str == null) {
                                                                                        str = (String) l.i0(2, eVarB2.a());
                                                                                        if (str != null) {
                                                                                            str = null;
                                                                                        } else {
                                                                                            str = null;
                                                                                        }
                                                                                    } else {
                                                                                        if (E1.i.o0(str)) {
                                                                                            str = null;
                                                                                        }
                                                                                        if (str == null) {
                                                                                            str = (String) l.i0(2, eVarB2.a());
                                                                                            if (str != null) {
                                                                                                str = null;
                                                                                            } else {
                                                                                                str = null;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                if (str != null) {
                                                                                    it = arrayListC.iterator();
                                                                                    while (true) {
                                                                                        if (it.hasNext()) {
                                                                                            next = null;
                                                                                            break;
                                                                                        } else {
                                                                                            next = it.next();
                                                                                            if (i.a((String) next, strJ)) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    str2 = (String) next;
                                                                                } else {
                                                                                    it = arrayListC.iterator();
                                                                                    while (true) {
                                                                                        if (it.hasNext()) {
                                                                                            next = null;
                                                                                            break;
                                                                                        } else {
                                                                                            next = it.next();
                                                                                            if (i.a((String) next, strJ)) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    str2 = (String) next;
                                                                                }
                                                                                if (strJ == null) {
                                                                                    h3 = null;
                                                                                } else {
                                                                                    if (strJ.endsWith("路")) {
                                                                                        h2 = H.f2591e;
                                                                                    } else {
                                                                                        h2 = H.f2590d;
                                                                                    }
                                                                                    h3 = h2;
                                                                                }
                                                                                String str210 = (String) l.h0(arrayList8);
                                                                                str3 = (String) l.m0(arrayList8);
                                                                                if (str3 != null) {
                                                                                    str3 = null;
                                                                                } else {
                                                                                    str3 = null;
                                                                                }
                                                                                eVarB3 = h.b(A.f2563w, strK1);
                                                                                if (eVarB3 != null) {
                                                                                    strB = null;
                                                                                } else {
                                                                                    strB = null;
                                                                                }
                                                                                strD = A.d(arrayList7, list);
                                                                                if (str3 == null) {
                                                                                    str4 = str3;
                                                                                } else if (strB == null) {
                                                                                    str4 = strD;
                                                                                } else {
                                                                                    str4 = strB;
                                                                                }
                                                                                eVarB4 = h.b(A.f2553m, strK1);
                                                                                if (eVarB4 == null) {
                                                                                    if (str3 != null) {
                                                                                        str5 = null;
                                                                                    } else {
                                                                                        str5 = null;
                                                                                    }
                                                                                } else if (str3 != null) {
                                                                                    str5 = null;
                                                                                } else {
                                                                                    str5 = null;
                                                                                }
                                                                                eVarB5 = h.b(A.f2562v, strK1);
                                                                                if (eVarB5 != null) {
                                                                                    numE0 = null;
                                                                                } else {
                                                                                    numE0 = null;
                                                                                }
                                                                                if (eVarB5 != null) {
                                                                                    numE1 = null;
                                                                                } else {
                                                                                    numE1 = null;
                                                                                }
                                                                                it2 = arrayList7.iterator();
                                                                                do {
                                                                                    zHasNext = it2.hasNext();
                                                                                    hVar = A.f2558r;
                                                                                    if (zHasNext) {
                                                                                        next2 = null;
                                                                                        break;
                                                                                    }
                                                                                    next2 = it2.next();
                                                                                    str17 = (String) next2;
                                                                                    hVar.getClass();
                                                                                    i.e(str17, "input");
                                                                                } while (!hVar.f758d.matcher(str17).matches());
                                                                                str6 = (String) next2;
                                                                                if (str6 != null) {
                                                                                    e eVarB14 = h.b(hVar, str6);
                                                                                    i.b(eVarB14);
                                                                                    str16 = ((d) eVarB14.a()).get(1) + " 到达";
                                                                                    if (str16 != null) {
                                                                                        strConcat = str16;
                                                                                    } else {
                                                                                        eVarB6 = h.b(A.f2557q, strK1);
                                                                                        if (eVarB6 != null) {
                                                                                            strConcat = null;
                                                                                        } else {
                                                                                            strConcat = null;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    eVarB6 = h.b(A.f2557q, strK1);
                                                                                    if (eVarB6 != null) {
                                                                                        strConcat = null;
                                                                                    } else {
                                                                                        strConcat = null;
                                                                                    }
                                                                                }
                                                                                if (numE0 == null) {
                                                                                    eVarB12 = h.b(A.f2555o, strK1);
                                                                                    if (eVarB12 != null) {
                                                                                        numE2 = null;
                                                                                    } else {
                                                                                        numE2 = null;
                                                                                    }
                                                                                } else {
                                                                                    numE2 = numE0;
                                                                                }
                                                                                if (numE0 == null) {
                                                                                    size = arrayList8.size();
                                                                                    numValueOf = Integer.valueOf(size);
                                                                                    if (size >= 2) {
                                                                                        numE0 = numValueOf;
                                                                                    } else {
                                                                                        numE0 = null;
                                                                                    }
                                                                                }
                                                                                if (numE1 == null) {
                                                                                    eVarB11 = h.b(A.f2554n, strK1);
                                                                                    if (eVarB11 != null) {
                                                                                        numE1 = null;
                                                                                    } else {
                                                                                        numE1 = null;
                                                                                    }
                                                                                }
                                                                                eVarB7 = h.b(A.f2560t, strK1);
                                                                                if (eVarB7 != null) {
                                                                                    numE3 = null;
                                                                                } else {
                                                                                    numE3 = null;
                                                                                }
                                                                                eVarB8 = h.b(A.f2559s, strK1);
                                                                                if (eVarB8 != null) {
                                                                                    it3 = arrayList7.iterator();
                                                                                    do {
                                                                                        if (!it3.hasNext()) {
                                                                                            next3 = null;
                                                                                            break;
                                                                                        }
                                                                                        next3 = it3.next();
                                                                                    } while (!E1.i.f0((String) next3, "步行", false));
                                                                                    str8 = (String) next3;
                                                                                    if (str8 != null) {
                                                                                        numE4 = null;
                                                                                    } else {
                                                                                        numE4 = null;
                                                                                    }
                                                                                } else {
                                                                                    it3 = arrayList7.iterator();
                                                                                    do {
                                                                                        if (!it3.hasNext()) {
                                                                                            next3 = null;
                                                                                            break;
                                                                                        }
                                                                                        next3 = it3.next();
                                                                                    } while (!E1.i.f0((String) next3, "步行", false));
                                                                                    str8 = (String) next3;
                                                                                    if (str8 != null) {
                                                                                        numE4 = null;
                                                                                    } else {
                                                                                        numE4 = null;
                                                                                    }
                                                                                }
                                                                                eVarB10 = h.b(A.f2552l, strK1);
                                                                                if (eVarB10 != null) {
                                                                                    str10 = null;
                                                                                } else {
                                                                                    str10 = null;
                                                                                }
                                                                                arrayList2 = new ArrayList();
                                                                                while (r13.hasNext()) {
                                                                                    if (A.g((String) obj4)) {
                                                                                        arrayList2.add(obj4);
                                                                                    }
                                                                                }
                                                                                List listR1 = l.r0(60, arrayList2);
                                                                                if (numE2 != null) {
                                                                                    iIntValue5 = numE2.intValue();
                                                                                    i5 = 61;
                                                                                    if (iIntValue5 < 0) {
                                                                                    }
                                                                                    if (numE0 != null) {
                                                                                        num2 = null;
                                                                                    } else {
                                                                                        num2 = null;
                                                                                    }
                                                                                    if (numE1 != null) {
                                                                                        iIntValue3 = numE1.intValue();
                                                                                        i3 = 1;
                                                                                        if (1 > iIntValue3) {
                                                                                        }
                                                                                        if (numE4 != null) {
                                                                                            num4 = null;
                                                                                        } else {
                                                                                            num4 = null;
                                                                                        }
                                                                                        if (numE3 != null) {
                                                                                            num5 = null;
                                                                                        } else {
                                                                                            num5 = null;
                                                                                        }
                                                                                        yVarM = new y(strJ, h3, str210, str10, str4, str5, listR1, num, num2, num3, strConcat, str2, num4, num5, arrayList7.size(), arrayList8.size(), true);
                                                                                    } else {
                                                                                        i3 = 1;
                                                                                    }
                                                                                    num3 = null;
                                                                                    if (numE4 != null) {
                                                                                        num4 = null;
                                                                                    } else {
                                                                                        num4 = null;
                                                                                    }
                                                                                    if (numE3 != null) {
                                                                                        num5 = null;
                                                                                    } else {
                                                                                        num5 = null;
                                                                                    }
                                                                                    yVarM = new y(strJ, h3, str210, str10, str4, str5, listR1, num, num2, num3, strConcat, str2, num4, num5, arrayList7.size(), arrayList8.size(), true);
                                                                                } else {
                                                                                    i5 = 61;
                                                                                }
                                                                                num = null;
                                                                                if (numE0 != null) {
                                                                                    num2 = null;
                                                                                } else {
                                                                                    num2 = null;
                                                                                }
                                                                                if (numE1 != null) {
                                                                                    iIntValue3 = numE1.intValue();
                                                                                    i3 = 1;
                                                                                    if (1 > iIntValue3) {
                                                                                    }
                                                                                    if (numE4 != null) {
                                                                                        num4 = null;
                                                                                    } else {
                                                                                        num4 = null;
                                                                                    }
                                                                                    if (numE3 != null) {
                                                                                        num5 = null;
                                                                                    } else {
                                                                                        num5 = null;
                                                                                    }
                                                                                    yVarM = new y(strJ, h3, str210, str10, str4, str5, listR1, num, num2, num3, strConcat, str2, num4, num5, arrayList7.size(), arrayList8.size(), true);
                                                                                } else {
                                                                                    i3 = 1;
                                                                                }
                                                                                num3 = null;
                                                                                if (numE4 != null) {
                                                                                    num4 = null;
                                                                                } else {
                                                                                    num4 = null;
                                                                                }
                                                                                if (numE3 != null) {
                                                                                    num5 = null;
                                                                                } else {
                                                                                    num5 = null;
                                                                                }
                                                                                yVarM = new y(strJ, h3, str210, str10, str4, str5, listR1, num, num2, num3, strConcat, str2, num4, num5, arrayList7.size(), arrayList8.size(), true);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                c2 = c2;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    c2 = c2;
                                }
                                i3 = 1;
                                yVarM = A.m(list, arrayList7, strK1);
                            }
                        }
                        yVar = yVarM;
                    }
                    yVar2 = yVar;
                }
                if (!yVar2.a()) {
                    lastScreen = null;
                    lastScreenAt = 0L;
                    lastSignature = "";
                    return;
                }
                strLegFingerprint = legFingerprint(yVar2);
                if (strLegFingerprint.length() > 0 && lastLegFingerprint.length() > 0 && !i.a(strLegFingerprint, lastLegFingerprint)) {
                    boolean z5 = I.f2592a;
                    I.d("SCR-02", "new_leg|" + lastLegFingerprint + " -> " + strLegFingerprint);
                    clear();
                    lastSignature = "";
                }
                if (strLegFingerprint.length() > 0) {
                    lastLegFingerprint = strLegFingerprint;
                }
                lastScreen = yVar2;
                lastScreenAt = jCurrentTimeMillis;
                pVar = base;
                a2 = A.f2542a;
                if (yVar2.f2731q || yVar2.f2716a == null || yVar2.f2721g.size() < 2) {
                    i6 = 0;
                } else {
                    i6 = i3;
                }
                if (i6 != 0) {
                    if (pVar == null && pVar.g()) {
                        pVarH = a2.h(pVar, yVar2, jCurrentTimeMillis);
                    } else {
                        str23 = pkg;
                        i.e(str23, "pkg");
                        if (yVar2.a() || (str24 = yVar2.f2716a) == null || (yVar2.f2721g.size() < 2 && yVar2.f2720e == null)) {
                            pVar2 = 0;
                            yVar4 = yVar2;
                        } else {
                            arrayListL = A.l(yVar2, yVar2.f2721g);
                            str25 = yVar2.f2719d;
                            if (str25 == null) {
                                str25 = yVar2.f2718c;
                            }
                            Integer num9 = yVar2.f2722h;
                            num6 = yVar2.f2723i;
                            numE = A.e(arrayListL, str25, num9, num6);
                            if (num6 == null) {
                                size2 = arrayListL.size();
                                numValueOf2 = Integer.valueOf(size2);
                                if (size2 >= 2) {
                                    num7 = numValueOf2;
                                } else {
                                    num7 = null;
                                }
                            } else {
                                num7 = num6;
                            }
                            h4 = yVar2.f2717b;
                            if (h4 == null) {
                                if (E1.p.Z(str24, "路")) {
                                    h4 = H.f2591e;
                                } else {
                                    h4 = H.f2590d;
                                }
                            }
                            H h5 = h4;
                            if (arrayListL.size() >= 2) {
                                list3 = arrayListL;
                            } else {
                                list3 = t.f3712d;
                            }
                            if (arrayListL.size() >= 2) {
                                num8 = numE;
                            } else {
                                num8 = null;
                            }
                            y yVar5 = yVar2;
                            yVar4 = yVar5;
                            pVar2 = new p(str23, str24, str25, yVar2.f2720e, yVar2.f2722h, yVar2.f2724j, yVar2.f2725k, num7, null, h5, yVar2.f2726l, yVar2.f, yVar2.f2728n, yVar5.f2727m, null, null, null, false, jCurrentTimeMillis, "screen", list3, num8, 246016);
                        }
                        if (pVar2 == 0) {
                            return;
                        }
                    }
                    if (i6 == 0) {
                        try {
                            objK = x.f2711a.d(pVar2);
                        } catch (Throwable th2) {
                            objK = p000a.a.k(th2);
                        }
                        if (!(objK instanceof p025j1.h)) {
                            pVar2 = objK;
                        }
                    }
                    o oVar = o.f2647a;
                    pVarB = o.b((p) pVar2);
                    strK0 = l.k0(m.Y(pVarB.f2673b, pVarB.f2674c, pVarB.f2675d, pVarB.f2676e, pVarB.f, pVarB.f2677g, Integer.valueOf(pVarB.f2691u.size()), pVarB.f2692v, pVarB.f2681k), "|", null, null, null, 62);
                    if (i.a(strK0, lastSignature)) {
                        return;
                    }
                    lastSignature = strK0;
                    boolean z6 = I.f2592a;
                    String str30 = pkg;
                    String str31 = pVarB.f2673b;
                    String str32 = pVarB.f2674c;
                    String str33 = pVarB.f2675d;
                    int size7 = pVarB.f2691u.size();
                    Object objH0 = l.h0(pVarB.f2691u);
                    Object objM0 = l.m0(pVarB.f2691u);
                    Integer num10 = pVarB.f2692v;
                    Integer num11 = pVarB.f2676e;
                    obj = pVarB.f2677g;
                    if (obj == null) {
                        obj = pVarB.f;
                    }
                    String str34 = pVarB.f2681k;
                    boolean z7 = yVar4.f2731q;
                    int i8 = yVar4.f2729o;
                    y yVar6 = yVar4;
                    StringBuilder sbI = AbstractC0026n.i("state|pkg=", str30, "|line=", str31, "|next=");
                    sbI.append(str32);
                    sbI.append("|dest=");
                    sbI.append(str33);
                    sbI.append("|stations=");
                    sbI.append(size7);
                    sbI.append("|first=");
                    sbI.append(objH0);
                    sbI.append("|last=");
                    sbI.append(objM0);
                    sbI.append("|idx=");
                    sbI.append(num10);
                    sbI.append("|remain=");
                    sbI.append(num11);
                    sbI.append("|eta=");
                    sbI.append(obj);
                    sbI.append("|transfer=");
                    sbI.append(str34);
                    sbI.append("|leg=");
                    sbI.append(z7);
                    sbI.append("|samples=");
                    sbI.append(i8);
                    I.d("SCR-03", sbI.toString());
                    D d2 = D.f2571a;
                    String str35 = pkg;
                    String str36 = pVarB.f2673b;
                    String str37 = pVarB.f2674c;
                    String str38 = pVarB.f2675d;
                    int size8 = pVarB.f2691u.size();
                    Object objH1 = l.h0(pVarB.f2691u);
                    Object objM1 = l.m0(pVarB.f2691u);
                    Integer num12 = pVarB.f2692v;
                    boolean z8 = yVar6.f2731q;
                    String strZ0 = E1.i.z0(l.k0(l.r0(8, arrayList), "¦", null, null, new b(0), 30), 240);
                    StringBuilder sbI2 = AbstractC0026n.i("pkg=", str35, "|line=", str36, "|next=");
                    sbI2.append(str37);
                    sbI2.append("|dest=");
                    sbI2.append(str38);
                    sbI2.append("|stations=");
                    sbI2.append(size8);
                    sbI2.append("|first=");
                    sbI2.append(objH1);
                    sbI2.append("|last=");
                    sbI2.append(objM1);
                    sbI2.append("|idx=");
                    sbI2.append(num12);
                    sbI2.append("|leg=");
                    sbI2.append(z8);
                    sbI2.append("|src=screen|raw=");
                    sbI2.append(strZ0);
                    D.f("screen_harvest", sbI2.toString());
                    try {
                        p016g1.n.b(pVarB);
                        objK2 = p025j1.l.f3281a;
                    } catch (Throwable th3) {
                        objK2 = p000a.a.k(th3);
                    }
                    if (!(objK2 instanceof p025j1.h)) {
                        boolean z9 = I.f2592a;
                        I.a("SCR-04", "publish|ok|stations=" + pVarB.f2691u.size());
                    }
                    thA = p025j1.i.a(objK2);
                    if (thA != null) {
                        boolean z10 = I.f2592a;
                        AbstractC0026n.n("publish|fail|", thA.getMessage(), "SCR-04");
                    }
                }
                pVarH = a2.a(pVar, yVar2, pkg, jCurrentTimeMillis);
                pVar2 = pVarH;
                arrayList = arrayList;
                yVar4 = yVar2;
                if (i6 == 0) {
                    objK = x.f2711a.d(pVar2);
                    if (!(objK instanceof p025j1.h)) {
                        pVar2 = objK;
                    }
                }
                o oVar2 = o.f2647a;
                pVarB = o.b((p) pVar2);
                strK0 = l.k0(m.Y(pVarB.f2673b, pVarB.f2674c, pVarB.f2675d, pVarB.f2676e, pVarB.f, pVarB.f2677g, Integer.valueOf(pVarB.f2691u.size()), pVarB.f2692v, pVarB.f2681k), "|", null, null, null, 62);
                if (i.a(strK0, lastSignature)) {
                    return;
                }
                lastSignature = strK0;
                boolean z11 = I.f2592a;
                String str39 = pkg;
                String str310 = pVarB.f2673b;
                String str311 = pVarB.f2674c;
                String str312 = pVarB.f2675d;
                int size9 = pVarB.f2691u.size();
                Object objH2 = l.h0(pVarB.f2691u);
                Object objM2 = l.m0(pVarB.f2691u);
                Integer num13 = pVarB.f2692v;
                Integer num14 = pVarB.f2676e;
                obj = pVarB.f2677g;
                if (obj == null) {
                    obj = pVarB.f;
                }
                String str313 = pVarB.f2681k;
                boolean z12 = yVar4.f2731q;
                int i9 = yVar4.f2729o;
                y yVar7 = yVar4;
                StringBuilder sbI3 = AbstractC0026n.i("state|pkg=", str39, "|line=", str310, "|next=");
                sbI3.append(str311);
                sbI3.append("|dest=");
                sbI3.append(str312);
                sbI3.append("|stations=");
                sbI3.append(size9);
                sbI3.append("|first=");
                sbI3.append(objH2);
                sbI3.append("|last=");
                sbI3.append(objM2);
                sbI3.append("|idx=");
                sbI3.append(num13);
                sbI3.append("|remain=");
                sbI3.append(num14);
                sbI3.append("|eta=");
                sbI3.append(obj);
                sbI3.append("|transfer=");
                sbI3.append(str313);
                sbI3.append("|leg=");
                sbI3.append(z12);
                sbI3.append("|samples=");
                sbI3.append(i9);
                I.d("SCR-03", sbI3.toString());
                D d3 = D.f2571a;
                String str314 = pkg;
                String str315 = pVarB.f2673b;
                String str316 = pVarB.f2674c;
                String str317 = pVarB.f2675d;
                int size10 = pVarB.f2691u.size();
                Object objH3 = l.h0(pVarB.f2691u);
                Object objM3 = l.m0(pVarB.f2691u);
                Integer num15 = pVarB.f2692v;
                boolean z13 = yVar7.f2731q;
                String strZ1 = E1.i.z0(l.k0(l.r0(8, arrayList), "¦", null, null, new b(0), 30), 240);
                StringBuilder sbI4 = AbstractC0026n.i("pkg=", str314, "|line=", str315, "|next=");
                sbI4.append(str316);
                sbI4.append("|dest=");
                sbI4.append(str317);
                sbI4.append("|stations=");
                sbI4.append(size10);
                sbI4.append("|first=");
                sbI4.append(objH3);
                sbI4.append("|last=");
                sbI4.append(objM3);
                sbI4.append("|idx=");
                sbI4.append(num15);
                sbI4.append("|leg=");
                sbI4.append(z13);
                sbI4.append("|src=screen|raw=");
                sbI4.append(strZ1);
                D.f("screen_harvest", sbI4.toString());
                p016g1.n.b(pVarB);
                objK2 = p025j1.l.f3281a;
                if (!(objK2 instanceof p025j1.h)) {
                    boolean z14 = I.f2592a;
                    I.a("SCR-04", "publish|ok|stations=" + pVarB.f2691u.size());
                }
                thA = p025j1.i.a(objK2);
                if (thA != null) {
                    boolean z15 = I.f2592a;
                    AbstractC0026n.n("publish|fail|", thA.getMessage(), "SCR-04");
                }
            }
            yVar3 = new y((String) null, (H) null, (String) null, (String) null, (String) null, (String) null, (List) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (Integer) null, (Integer) null, arrayList.size(), 0, 114687);
        }
        yVar2 = yVar3;
        i3 = 1;
        if (!yVar2.a()) {
            lastScreen = null;
            lastScreenAt = 0L;
            lastSignature = "";
            return;
        }
        strLegFingerprint = legFingerprint(yVar2);
        if (strLegFingerprint.length() > 0) {
            boolean z16 = I.f2592a;
            I.d("SCR-02", "new_leg|" + lastLegFingerprint + " -> " + strLegFingerprint);
            clear();
            lastSignature = "";
        }
        if (strLegFingerprint.length() > 0) {
            lastLegFingerprint = strLegFingerprint;
        }
        lastScreen = yVar2;
        lastScreenAt = jCurrentTimeMillis;
        pVar = base;
        a2 = A.f2542a;
        if (yVar2.f2731q) {
            i6 = 0;
        } else {
            i6 = 0;
        }
        if (i6 != 0) {
            if (pVar == null) {
            }
            str23 = pkg;
            i.e(str23, "pkg");
            if (yVar2.a()) {
                pVar2 = 0;
                yVar4 = yVar2;
            } else {
                arrayListL = A.l(yVar2, yVar2.f2721g);
                str25 = yVar2.f2719d;
                if (str25 == null) {
                    str25 = yVar2.f2718c;
                }
                Integer num16 = yVar2.f2722h;
                num6 = yVar2.f2723i;
                numE = A.e(arrayListL, str25, num16, num6);
                if (num6 == null) {
                    size2 = arrayListL.size();
                    numValueOf2 = Integer.valueOf(size2);
                    if (size2 >= 2) {
                        num7 = numValueOf2;
                    } else {
                        num7 = null;
                    }
                } else {
                    num7 = num6;
                }
                h4 = yVar2.f2717b;
                if (h4 == null) {
                    if (E1.p.Z(str24, "路")) {
                        h4 = H.f2591e;
                    } else {
                        h4 = H.f2590d;
                    }
                }
                H h6 = h4;
                if (arrayListL.size() >= 2) {
                    list3 = arrayListL;
                } else {
                    list3 = t.f3712d;
                }
                if (arrayListL.size() >= 2) {
                    num8 = numE;
                } else {
                    num8 = null;
                }
                y yVar8 = yVar2;
                yVar4 = yVar8;
                pVar2 = new p(str23, str24, str25, yVar2.f2720e, yVar2.f2722h, yVar2.f2724j, yVar2.f2725k, num7, null, h6, yVar2.f2726l, yVar2.f, yVar2.f2728n, yVar8.f2727m, null, null, null, false, jCurrentTimeMillis, "screen", list3, num8, 246016);
            }
            if (pVar2 == 0) {
                return;
            }
            if (i6 == 0) {
                objK = x.f2711a.d(pVar2);
                if (!(objK instanceof p025j1.h)) {
                    pVar2 = objK;
                }
            }
            o oVar3 = o.f2647a;
            pVarB = o.b((p) pVar2);
            strK0 = l.k0(m.Y(pVarB.f2673b, pVarB.f2674c, pVarB.f2675d, pVarB.f2676e, pVarB.f, pVarB.f2677g, Integer.valueOf(pVarB.f2691u.size()), pVarB.f2692v, pVarB.f2681k), "|", null, null, null, 62);
            if (i.a(strK0, lastSignature)) {
                return;
            }
            lastSignature = strK0;
            boolean z17 = I.f2592a;
            String str318 = pkg;
            String str319 = pVarB.f2673b;
            String str3110 = pVarB.f2674c;
            String str3111 = pVarB.f2675d;
            int size11 = pVarB.f2691u.size();
            Object objH4 = l.h0(pVarB.f2691u);
            Object objM4 = l.m0(pVarB.f2691u);
            Integer num17 = pVarB.f2692v;
            Integer num18 = pVarB.f2676e;
            obj = pVarB.f2677g;
            if (obj == null) {
                obj = pVarB.f;
            }
            String str3112 = pVarB.f2681k;
            boolean z18 = yVar4.f2731q;
            int i10 = yVar4.f2729o;
            y yVar9 = yVar4;
            StringBuilder sbI5 = AbstractC0026n.i("state|pkg=", str318, "|line=", str319, "|next=");
            sbI5.append(str3110);
            sbI5.append("|dest=");
            sbI5.append(str3111);
            sbI5.append("|stations=");
            sbI5.append(size11);
            sbI5.append("|first=");
            sbI5.append(objH4);
            sbI5.append("|last=");
            sbI5.append(objM4);
            sbI5.append("|idx=");
            sbI5.append(num17);
            sbI5.append("|remain=");
            sbI5.append(num18);
            sbI5.append("|eta=");
            sbI5.append(obj);
            sbI5.append("|transfer=");
            sbI5.append(str3112);
            sbI5.append("|leg=");
            sbI5.append(z18);
            sbI5.append("|samples=");
            sbI5.append(i10);
            I.d("SCR-03", sbI5.toString());
            D d4 = D.f2571a;
            String str3113 = pkg;
            String str3114 = pVarB.f2673b;
            String str3115 = pVarB.f2674c;
            String str3116 = pVarB.f2675d;
            int size12 = pVarB.f2691u.size();
            Object objH5 = l.h0(pVarB.f2691u);
            Object objM5 = l.m0(pVarB.f2691u);
            Integer num19 = pVarB.f2692v;
            boolean z19 = yVar9.f2731q;
            String strZ2 = E1.i.z0(l.k0(l.r0(8, arrayList), "¦", null, null, new b(0), 30), 240);
            StringBuilder sbI6 = AbstractC0026n.i("pkg=", str3113, "|line=", str3114, "|next=");
            sbI6.append(str3115);
            sbI6.append("|dest=");
            sbI6.append(str3116);
            sbI6.append("|stations=");
            sbI6.append(size12);
            sbI6.append("|first=");
            sbI6.append(objH5);
            sbI6.append("|last=");
            sbI6.append(objM5);
            sbI6.append("|idx=");
            sbI6.append(num19);
            sbI6.append("|leg=");
            sbI6.append(z19);
            sbI6.append("|src=screen|raw=");
            sbI6.append(strZ2);
            D.f("screen_harvest", sbI6.toString());
            p016g1.n.b(pVarB);
            objK2 = p025j1.l.f3281a;
            if (!(objK2 instanceof p025j1.h)) {
                boolean z110 = I.f2592a;
                I.a("SCR-04", "publish|ok|stations=" + pVarB.f2691u.size());
            }
            thA = p025j1.i.a(objK2);
            if (thA != null) {
                boolean z111 = I.f2592a;
                AbstractC0026n.n("publish|fail|", thA.getMessage(), "SCR-04");
            }
        }
        pVarH = a2.a(pVar, yVar2, pkg, jCurrentTimeMillis);
        pVar2 = pVarH;
        arrayList = arrayList;
        yVar4 = yVar2;
        if (i6 == 0) {
            objK = x.f2711a.d(pVar2);
            if (!(objK instanceof p025j1.h)) {
                pVar2 = objK;
            }
        }
        o oVar4 = o.f2647a;
        pVarB = o.b((p) pVar2);
        strK0 = l.k0(m.Y(pVarB.f2673b, pVarB.f2674c, pVarB.f2675d, pVarB.f2676e, pVarB.f, pVarB.f2677g, Integer.valueOf(pVarB.f2691u.size()), pVarB.f2692v, pVarB.f2681k), "|", null, null, null, 62);
        if (i.a(strK0, lastSignature)) {
            return;
        }
        lastSignature = strK0;
        boolean z112 = I.f2592a;
        String str3117 = pkg;
        String str3118 = pVarB.f2673b;
        String str3119 = pVarB.f2674c;
        String str31110 = pVarB.f2675d;
        int size13 = pVarB.f2691u.size();
        Object objH6 = l.h0(pVarB.f2691u);
        Object objM6 = l.m0(pVarB.f2691u);
        Integer num110 = pVarB.f2692v;
        Integer num111 = pVarB.f2676e;
        obj = pVarB.f2677g;
        if (obj == null) {
            obj = pVarB.f;
        }
        String str31111 = pVarB.f2681k;
        boolean z113 = yVar4.f2731q;
        int i11 = yVar4.f2729o;
        y yVar10 = yVar4;
        StringBuilder sbI7 = AbstractC0026n.i("state|pkg=", str3117, "|line=", str3118, "|next=");
        sbI7.append(str3119);
        sbI7.append("|dest=");
        sbI7.append(str31110);
        sbI7.append("|stations=");
        sbI7.append(size13);
        sbI7.append("|first=");
        sbI7.append(objH6);
        sbI7.append("|last=");
        sbI7.append(objM6);
        sbI7.append("|idx=");
        sbI7.append(num110);
        sbI7.append("|remain=");
        sbI7.append(num111);
        sbI7.append("|eta=");
        sbI7.append(obj);
        sbI7.append("|transfer=");
        sbI7.append(str31111);
        sbI7.append("|leg=");
        sbI7.append(z113);
        sbI7.append("|samples=");
        sbI7.append(i11);
        I.d("SCR-03", sbI7.toString());
        D d5 = D.f2571a;
        String str31112 = pkg;
        String str31113 = pVarB.f2673b;
        String str31114 = pVarB.f2674c;
        String str31115 = pVarB.f2675d;
        int size14 = pVarB.f2691u.size();
        Object objH7 = l.h0(pVarB.f2691u);
        Object objM7 = l.m0(pVarB.f2691u);
        Integer num112 = pVarB.f2692v;
        boolean z114 = yVar10.f2731q;
        String strZ3 = E1.i.z0(l.k0(l.r0(8, arrayList), "¦", null, null, new b(0), 30), 240);
        StringBuilder sbI8 = AbstractC0026n.i("pkg=", str31112, "|line=", str31113, "|next=");
        sbI8.append(str31114);
        sbI8.append("|dest=");
        sbI8.append(str31115);
        sbI8.append("|stations=");
        sbI8.append(size14);
        sbI8.append("|first=");
        sbI8.append(objH7);
        sbI8.append("|last=");
        sbI8.append(objM7);
        sbI8.append("|idx=");
        sbI8.append(num112);
        sbI8.append("|leg=");
        sbI8.append(z114);
        sbI8.append("|src=screen|raw=");
        sbI8.append(strZ3);
        D.f("screen_harvest", sbI8.toString());
        p016g1.n.b(pVarB);
        objK2 = p025j1.l.f3281a;
        if (!(objK2 instanceof p025j1.h)) {
            boolean z115 = I.f2592a;
            I.a("SCR-04", "publish|ok|stations=" + pVarB.f2691u.size());
        }
        thA = p025j1.i.a(objK2);
        if (thA != null) {
            boolean z116 = I.f2592a;
            AbstractC0026n.n("publish|fail|", thA.getMessage(), "SCR-04");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence flush$lambda$13(z zVar) {
        i.e(zVar, "it");
        return E1.i.z0(zVar.f2732a, 18);
    }

    private final void hookActivityResume() {
        XC_MethodHook.Unhook unhookK;
        try {
            unhookK = XposedHelpers.findAndHookMethod(Activity.class, "onResume", new Object[]{new XC_MethodHook() { // from class: com.subwayisland.map.ScreenHarvest$hookActivityResume$1$1
                public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                    i.e(methodHookParam, "param");
                    Object obj = methodHookParam.thisObject;
                    Activity activity = obj instanceof Activity ? (Activity) obj : null;
                    if (activity == null) {
                        return;
                    }
                    ScreenHarvest.currentActivity = new WeakReference(activity);
                    if (this.$this_runCatching.windowOpen()) {
                        this.$this_runCatching.requestSnapshot();
                    }
                }
            }});
        } catch (Throwable th) {
            unhookK = p000a.a.k(th);
        }
        Throwable thA = p025j1.i.a(unhookK);
        if (thA != null) {
            boolean z2 = I.f2592a;
            AbstractC0026n.n("hook|onResume|fail|", thA.getMessage(), "SCR-06");
        }
    }

    private final void hookContentDescription() {
        XC_MethodHook.Unhook unhookK;
        try {
            unhookK = XposedHelpers.findAndHookMethod(View.class, "setContentDescription", new Object[]{CharSequence.class, new XC_MethodHook() { // from class: com.subwayisland.map.ScreenHarvest$hookContentDescription$1$1
                public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                    i.e(methodHookParam, "param");
                    if (this.$this_runCatching.windowOpen()) {
                        Object obj = methodHookParam.thisObject;
                        View view = obj instanceof View ? (View) obj : null;
                        if (view == null) {
                            return;
                        }
                        Object[] objArr = methodHookParam.args;
                        i.d(objArr, "args");
                        Object objH0 = k.h0(objArr, 0);
                        CharSequence charSequence = objH0 instanceof CharSequence ? (CharSequence) objH0 : null;
                        if (charSequence == null) {
                            return;
                        }
                        this.$this_runCatching.offer(view, charSequence);
                    }
                }
            }});
        } catch (Throwable th) {
            unhookK = p000a.a.k(th);
        }
        Throwable thA = p025j1.i.a(unhookK);
        if (thA != null) {
            boolean z2 = I.f2592a;
            AbstractC0026n.n("hook|contentDescription|fail|", thA.getMessage(), "SCR-06");
        }
    }

    private final void hookSetText() {
        XC_MethodHook.Unhook unhookK;
        try {
            unhookK = XposedHelpers.findAndHookMethod(TextView.class, "setText", new Object[]{CharSequence.class, new XC_MethodHook() { // from class: com.subwayisland.map.ScreenHarvest$hookSetText$1$1
                public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                    i.e(methodHookParam, "param");
                    if (this.$this_runCatching.windowOpen()) {
                        Object obj = methodHookParam.thisObject;
                        TextView textView = obj instanceof TextView ? (TextView) obj : null;
                        if (textView == null) {
                            return;
                        }
                        Object[] objArr = methodHookParam.args;
                        i.d(objArr, "args");
                        Object objH0 = k.h0(objArr, 0);
                        CharSequence charSequence = objH0 instanceof CharSequence ? (CharSequence) objH0 : null;
                        if (charSequence == null) {
                            return;
                        }
                        this.$this_runCatching.offer(textView, charSequence);
                    }
                }
            }});
        } catch (Throwable th) {
            unhookK = p000a.a.k(th);
        }
        Throwable thA = p025j1.i.a(unhookK);
        if (thA != null) {
            boolean z2 = I.f2592a;
            AbstractC0026n.n("hook|setText|fail|", thA.getMessage(), "SCR-06");
        }
    }

    private final String idNameOf(View view) {
        Object objK;
        try {
            int id = view.getId();
            if (id == -1 || (objK = view.getResources().getResourceEntryName(id)) == null) {
                objK = "";
            }
        } catch (Throwable th) {
            objK = p000a.a.k(th);
        }
        return (String) (objK instanceof p025j1.h ? "" : objK);
    }

    private final String legFingerprint(y yVar) {
        if (!yVar.f2731q || yVar.f2721g.size() < 2) {
            return "";
        }
        return yVar.f2716a + "|" + yVar.f2718c + "|" + yVar.f2720e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void offer(View view, CharSequence charSequence) {
        String string = E1.i.A0(charSequence.toString()).toString();
        int length = string.length();
        if (2 > length || length >= 61) {
            return;
        }
        for (int i2 = 0; i2 < string.length(); i2++) {
            if (Character.isLetterOrDigit(string.charAt(i2))) {
                String strIdNameOf = idNameOf(view);
                String str = string + "|" + strIdNameOf;
                synchronized (lock) {
                    LinkedHashMap<String, Entry> linkedHashMap = buffer;
                    if (linkedHashMap.containsKey(str)) {
                        linkedHashMap.put(str, new Entry(string, strIdNameOf, System.currentTimeMillis()));
                        return;
                    }
                    if (linkedHashMap.size() >= MAX_TEXTS) {
                        Set<String> setKeySet = linkedHashMap.keySet();
                        i.d(setKeySet, "<get-keys>(...)");
                        Set<String> set = setKeySet;
                        Object next = null;
                        if (set instanceof List) {
                            List list = (List) set;
                            if (!list.isEmpty()) {
                                next = list.get(0);
                            }
                        } else {
                            Iterator<T> it = set.iterator();
                            if (it.hasNext()) {
                                next = it.next();
                            }
                        }
                        String str2 = (String) next;
                        if (str2 != null) {
                            linkedHashMap.remove(str2);
                        }
                    }
                    linkedHashMap.put(str, new Entry(string, strIdNameOf, System.currentTimeMillis()));
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestSnapshot() {
        if (windowOpen()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - lastSnapshotAt < 3000) {
                return;
            }
            lastSnapshotAt = jCurrentTimeMillis;
            handler.post(new a(1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestSnapshot$lambda$9() {
        WeakReference<Activity> weakReference;
        Activity activity;
        Window window;
        View decorView;
        if (!INSTANCE.windowOpen() || (weakReference = currentActivity) == null || (activity = weakReference.get()) == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        r rVar = new r();
        requestSnapshot$lambda$9$walk(rVar, decorView, 0);
        boolean z2 = I.f2592a;
        I.a("SCR-05", "snapshot|nodes=" + rVar.f5163d + "|texts=" + buffer.size());
    }

    private static final void requestSnapshot$lambda$9$walk(r rVar, View view, int i2) {
        int i3;
        CharSequence text;
        if (i2 > MAX_DEPTH || (i3 = rVar.f5163d) >= MAX_NODES) {
            return;
        }
        rVar.f5163d = i3 + 1;
        if ((view instanceof TextView) && (text = ((TextView) view).getText()) != null && !E1.i.o0(text)) {
            INSTANCE.offer(view, text);
        }
        CharSequence contentDescription = view.getContentDescription();
        if (contentDescription != null && !E1.i.o0(contentDescription) && !(view instanceof TextView)) {
            INSTANCE.offer(view, contentDescription);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = viewGroup.getChildAt(i4);
                if (childAt != null) {
                    requestSnapshot$lambda$9$walk(rVar, childAt, i2 + 1);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean windowOpen() {
        List list = C0128b.f2601a;
        return C0128b.f2607h && System.currentTimeMillis() <= windowUntil;
    }

    public final boolean active() {
        return windowOpen();
    }

    public final void arm(p pVar) {
        List list = C0128b.f2601a;
        if (C0128b.f2607h) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean z2 = jCurrentTimeMillis <= windowUntil;
            windowUntil = jCurrentTimeMillis + WINDOW_MS;
            if (pVar != null && pVar.g()) {
                base = pVar;
            }
            if (!z2) {
                clear();
                lastScreen = null;
                lastScreenAt = 0L;
                lastSignature = "";
                lastLegFingerprint = "";
                boolean z3 = I.f2592a;
                String str = pkg;
                p pVar2 = base;
                String str2 = pVar2 != null ? pVar2.f2673b : null;
                p pVar3 = base;
                String str3 = pVar3 != null ? pVar3.f2674c : null;
                StringBuilder sbI = AbstractC0026n.i("arm|pkg=", str, "|base=", str2, "/");
                sbI.append(str3);
                I.d("SCR-02", sbI.toString());
                Handler handler2 = handler;
                ScreenHarvest$flushTask$1 screenHarvest$flushTask$1 = flushTask;
                handler2.removeCallbacks(screenHarvest$flushTask$1);
                handler2.postDelayed(screenHarvest$flushTask$1, FLUSH_MS);
            }
            requestSnapshot();
        }
    }

    public final int buffered() {
        int size;
        synchronized (lock) {
            size = buffer.size();
        }
        return size;
    }

    public final p decorate(p pVar) {
        y yVar;
        i.e(pVar, "state");
        List list = C0128b.f2601a;
        return (C0128b.f2607h && (yVar = lastScreen) != null && System.currentTimeMillis() - lastScreenAt <= 60000) ? A.f2542a.h(pVar, yVar, System.currentTimeMillis()) : pVar;
    }

    public final void disarm(String str) {
        i.e(str, "reason");
        windowUntil = 0L;
        base = null;
        lastSignature = "";
        lastLegFingerprint = "";
        clear();
        handler.removeCallbacks(flushTask);
        boolean z2 = I.f2592a;
        I.d("SCR-02", "disarm|reason=" + str + "|pkg=" + pkg);
    }

    public final void install(XC_LoadPackage.LoadPackageParam loadPackageParam) {
        i.e(loadPackageParam, "lpparam");
        List list = C0128b.f2601a;
        if (!C0128b.f2607h) {
            boolean z2 = I.f2592a;
            I.d("SCR-01", "install|skip|off|pkg=" + loadPackageParam.packageName);
            return;
        }
        if (installed) {
            return;
        }
        installed = true;
        pkg = loadPackageParam.packageName;
        hookSetText();
        hookContentDescription();
        hookActivityResume();
        boolean z3 = I.f2592a;
        I.d("SCR-01", "install|ok|pkg=" + pkg + "|window=25000ms|flush=2000ms");
    }
}
