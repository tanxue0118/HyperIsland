package p027k0;

import A0.o;
import C.A0;
import C.C0035s;
import F1.C0068o;
import H0.a;
import R0.b;
import S0.j;
import U.d;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.subwayisland.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import p023j.AbstractC0165i;
import p023j.C0163g;
import p023j.I;
import p023j.q;
import p023j.r;
import p023j.s;
import p023j.t;
import p024j0.C0190z;
import p024j0.X;
import p025j1.c;
import p028k1.k;
import p028k1.m;
import p028k1.w;
import p033n.j0;
import p041q0.e;
import p041q0.f;
import p041q0.g;
import p041q0.h;
import p041q0.l;
import p045s0.C;
import p045s0.C0325e;
import p045s0.E;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class J extends b {

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final r f3331N;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public s f3332A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final t f3333B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final q f3334C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final q f3335D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final String f3336E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final String f3337F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final o f3338G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final s f3339H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public C0 f3340I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public boolean f3341J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final a f3342K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final ArrayList f3343L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final G f3344M;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0234w f3345d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3346e = Integer.MIN_VALUE;
    public final G f = new G(this, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AccessibilityManager f3347g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f3348h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AccessibilityManagerAccessibilityStateChangeListenerC0236x f3349i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AccessibilityManagerTouchExplorationStateChangeListenerC0238y f3350j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List f3351k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Handler f3352l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C f3353m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3354n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public j f3355o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f3356p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final s f3357q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final s f3358r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final I f3359s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final I f3360t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f3361u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Integer f3362v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final C0163g f3363w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final H1.b f3364x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f3365y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public E f3366z;

    static {
        int[] iArr = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
        int i2 = AbstractC0165i.f2966a;
        r rVar = new r(32);
        int i3 = rVar.f2984b;
        if (i3 < 0) {
            throw new IndexOutOfBoundsException("Index " + i3 + " must be in 0.." + rVar.f2984b);
        }
        int i4 = i3 + 32;
        int[] iArr2 = rVar.f2983a;
        if (iArr2.length < i4) {
            int[] iArrCopyOf = Arrays.copyOf(iArr2, Math.max(i4, (iArr2.length * 3) / 2));
            i.d(iArrCopyOf, "copyOf(this, newSize)");
            rVar.f2983a = iArrCopyOf;
        }
        int[] iArr3 = rVar.f2983a;
        int i5 = rVar.f2984b;
        if (i3 != i5) {
            k.a0(iArr3, iArr3, i4, i3, i5);
        }
        k.c0(iArr, iArr3, i3, 0, 12);
        rVar.f2984b += 32;
        f3331N = rVar;
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [k0.x] */
    /* JADX WARN: Type inference failed for: r2v5, types: [k0.y] */
    public J(C0234w c0234w) {
        this.f3345d = c0234w;
        Object systemService = c0234w.getContext().getSystemService("accessibility");
        i.c(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        this.f3347g = accessibilityManager;
        this.f3348h = 100L;
        this.f3349i = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: k0.x
            @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
            public final void onAccessibilityStateChanged(boolean z2) {
                J j2 = this.f3684a;
                j2.f3351k = z2 ? j2.f3347g.getEnabledAccessibilityServiceList(-1) : p028k1.t.f3712d;
            }
        };
        this.f3350j = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: k0.y
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z2) {
                J j2 = this.f3696a;
                j2.f3351k = j2.f3347g.getEnabledAccessibilityServiceList(-1);
            }
        };
        this.f3351k = accessibilityManager.getEnabledAccessibilityServiceList(-1);
        this.f3352l = new Handler(Looper.getMainLooper());
        this.f3353m = new C(this);
        this.f3354n = Integer.MIN_VALUE;
        this.f3357q = new s();
        this.f3358r = new s();
        this.f3359s = new I();
        this.f3360t = new I();
        this.f3361u = -1;
        this.f3363w = new C0163g();
        this.f3364x = H1.i.a(1, 0, 6);
        this.f3365y = true;
        s sVar = p023j.j.f2967a;
        i.c(sVar, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f3332A = sVar;
        this.f3333B = new t();
        this.f3334C = new q();
        this.f3335D = new q();
        this.f3336E = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.f3337F = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.f3338G = new o(1);
        this.f3339H = new s();
        l lVarA = c0234w.getSemanticsOwner().a();
        i.c(sVar, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f3340I = new C0(lVarA, sVar);
        c0234w.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0240z(0, this));
        this.f3342K = new a(8, this);
        this.f3343L = new ArrayList();
        this.f3344M = new G(this, 1);
    }

    public static /* synthetic */ void B(J j2, int i2, int i3, Integer num, int i4) {
        if ((i4 & 4) != 0) {
            num = null;
        }
        j2.A(i2, i3, num, null);
    }

    public static CharSequence J(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            int i2 = 100000;
            if (charSequence.length() > 100000) {
                if (Character.isHighSurrogate(charSequence.charAt(99999)) && Character.isLowSurrogate(charSequence.charAt(100000))) {
                    i2 = 99999;
                }
                CharSequence charSequenceSubSequence = charSequence.subSequence(0, i2);
                i.c(charSequenceSubSequence, "null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize");
                return charSequenceSubSequence;
            }
        }
        return charSequence;
    }

    public static boolean n(l lVar) {
        Object obj = lVar.f4550d.f4542d.get(p041q0.o.f4594z);
        if (obj == null) {
            obj = null;
        }
        p043r0.a aVar = (p043r0.a) obj;
        p041q0.r rVar = p041q0.o.f4586r;
        LinkedHashMap linkedHashMap = lVar.f4550d.f4542d;
        Object obj2 = linkedHashMap.get(rVar);
        if (obj2 == null) {
            obj2 = null;
        }
        e eVar = (e) obj2;
        boolean z2 = aVar != null;
        Object obj3 = linkedHashMap.get(p041q0.o.f4593y);
        if (((Boolean) (obj3 != null ? obj3 : null)) != null) {
            return eVar != null ? e.a(eVar.f4514a, 4) : false ? z2 : true;
        }
        return z2;
    }

    public static C0325e p(l lVar) {
        Object obj = lVar.f4550d.f4542d.get(p041q0.o.f4591w);
        if (obj == null) {
            obj = null;
        }
        C0325e c0325e = (C0325e) obj;
        Object obj2 = lVar.f4550d.f4542d.get(p041q0.o.f4588t);
        if (obj2 == null) {
            obj2 = null;
        }
        List list = (List) obj2;
        return c0325e == null ? list != null ? (C0325e) p028k1.l.h0(list) : null : c0325e;
    }

    public static String q(l lVar) {
        C0325e c0325e;
        if (lVar == null) {
            return null;
        }
        p041q0.r rVar = p041q0.o.f4570a;
        h hVar = lVar.f4550d;
        LinkedHashMap linkedHashMap = hVar.f4542d;
        if (linkedHashMap.containsKey(rVar)) {
            return w.z((List) hVar.b(rVar), ",");
        }
        p041q0.r rVar2 = p041q0.o.f4591w;
        if (linkedHashMap.containsKey(rVar2)) {
            Object obj = linkedHashMap.get(rVar2);
            if (obj == null) {
                obj = null;
            }
            C0325e c0325e2 = (C0325e) obj;
            if (c0325e2 != null) {
                return c0325e2.f4747a;
            }
            return null;
        }
        Object obj2 = linkedHashMap.get(p041q0.o.f4588t);
        if (obj2 == null) {
            obj2 = null;
        }
        List list = (List) obj2;
        if (list == null || (c0325e = (C0325e) p028k1.l.h0(list)) == null) {
            return null;
        }
        return c0325e.f4747a;
    }

    public static final boolean u(f fVar, float f) {
        j0 j0Var = fVar.f4515a;
        return (f < 0.0f && ((Number) j0Var.d()).floatValue() > 0.0f) || (f > 0.0f && ((Number) j0Var.d()).floatValue() < ((Number) fVar.f4516b.d()).floatValue());
    }

    public static final boolean v(f fVar) {
        j0 j0Var = fVar.f4515a;
        float fFloatValue = ((Number) j0Var.d()).floatValue();
        boolean z2 = fVar.f4517c;
        return (fFloatValue > 0.0f && !z2) || (((Number) j0Var.d()).floatValue() < ((Number) fVar.f4516b.d()).floatValue() && z2);
    }

    public static final boolean w(f fVar) {
        j0 j0Var = fVar.f4515a;
        float fFloatValue = ((Number) j0Var.d()).floatValue();
        float fFloatValue2 = ((Number) fVar.f4516b.d()).floatValue();
        boolean z2 = fVar.f4517c;
        return (fFloatValue < fFloatValue2 && !z2) || (((Number) j0Var.d()).floatValue() > 0.0f && z2);
    }

    public final boolean A(int i2, int i3, Integer num, List list) {
        if (i2 == Integer.MIN_VALUE || !r()) {
            return false;
        }
        AccessibilityEvent accessibilityEventH = h(i2, i3);
        if (num != null) {
            accessibilityEventH.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            accessibilityEventH.setContentDescription(w.z(list, ","));
        }
        Trace.beginSection("sendEvent");
        try {
            return z(accessibilityEventH);
        } finally {
            Trace.endSection();
        }
    }

    public final void C(int i2, int i3, String str) {
        AccessibilityEvent accessibilityEventH = h(x(i2), 32);
        accessibilityEventH.setContentChangeTypes(i3);
        if (str != null) {
            accessibilityEventH.getText().add(str);
        }
        z(accessibilityEventH);
    }

    public final void D(int i2) {
        E e2 = this.f3366z;
        if (e2 != null) {
            l lVar = e2.f3312a;
            if (i2 != lVar.f4552g) {
                return;
            }
            if (SystemClock.uptimeMillis() - e2.f <= 1000) {
                AccessibilityEvent accessibilityEventH = h(x(lVar.f4552g), 131072);
                accessibilityEventH.setFromIndex(e2.f3315d);
                accessibilityEventH.setToIndex(e2.f3316e);
                accessibilityEventH.setAction(e2.f3313b);
                accessibilityEventH.setMovementGranularity(e2.f3314c);
                accessibilityEventH.getText().add(q(lVar));
                z(accessibilityEventH);
            }
        }
        this.f3366z = null;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0268  */
    /* JADX WARN: Code duplicated, block: B:102:0x0284  */
    /* JADX WARN: Code duplicated, block: B:105:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:109:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:111:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:115:0x02db  */
    /* JADX WARN: Code duplicated, block: B:118:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:122:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:125:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:126:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:130:0x0304  */
    /* JADX WARN: Code duplicated, block: B:133:0x0311 A[LOOP:4: B:128:0x0300->B:133:0x0311, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:138:0x031f  */
    /* JADX WARN: Code duplicated, block: B:141:0x0333 A[LOOP:5: B:136:0x031b->B:141:0x0333, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:144:0x034f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:147:0x0355  */
    /* JADX WARN: Code duplicated, block: B:149:0x0358 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:152:0x035f  */
    /* JADX WARN: Code duplicated, block: B:154:0x0363 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:157:0x038f  */
    /* JADX WARN: Code duplicated, block: B:160:0x03be A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:163:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:164:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:165:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:169:0x041b  */
    /* JADX WARN: Code duplicated, block: B:172:0x0421  */
    /* JADX WARN: Code duplicated, block: B:177:0x0465  */
    /* JADX WARN: Code duplicated, block: B:179:0x046f  */
    /* JADX WARN: Code duplicated, block: B:180:0x0471  */
    /* JADX WARN: Code duplicated, block: B:184:0x0483  */
    /* JADX WARN: Code duplicated, block: B:187:0x0494 A[LOOP:3: B:183:0x0481->B:187:0x0494, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:191:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:194:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:198:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:199:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:203:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:205:0x0507  */
    /* JADX WARN: Code duplicated, block: B:207:0x050f  */
    /* JADX WARN: Code duplicated, block: B:209:0x051b  */
    /* JADX WARN: Code duplicated, block: B:214:0x052c  */
    /* JADX WARN: Code duplicated, block: B:216:0x0537  */
    /* JADX WARN: Code duplicated, block: B:218:0x053d  */
    /* JADX WARN: Code duplicated, block: B:221:0x0544  */
    /* JADX WARN: Code duplicated, block: B:228:0x0579  */
    /* JADX WARN: Code duplicated, block: B:233:0x059d  */
    /* JADX WARN: Code duplicated, block: B:235:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:237:0x05b8  */
    /* JADX WARN: Code duplicated, block: B:238:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:241:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:244:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:246:0x05d3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:248:0x05d6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:267:0x0631  */
    /* JADX WARN: Code duplicated, block: B:277:0x056b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:278:0x055d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:286:0x057f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:287:0x0415 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:288:0x00e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:289:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:290:0x0479 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:291:0x0142 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:292:0x017c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:293:0x01b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:294:0x04dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:295:0x0595 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:296:0x0521 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:297:0x0549 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:298:0x028f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:299:0x02c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:303:0x0497 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:304:0x048d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:305:0x0318 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:306:0x031a A[EDGE_INSN: B:306:0x031a->B:135:0x031a BREAK  A[LOOP:4: B:128:0x0300->B:133:0x0311], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:308:0x0338 A[EDGE_INSN: B:308:0x0338->B:142:0x0338 BREAK  A[LOOP:5: B:136:0x031b->B:141:0x0333], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:44:0x00df  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:53:0x0119  */
    /* JADX WARN: Code duplicated, block: B:54:0x012e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0136  */
    /* JADX WARN: Code duplicated, block: B:57:0x0138  */
    /* JADX WARN: Code duplicated, block: B:61:0x016e  */
    /* JADX WARN: Code duplicated, block: B:65:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:69:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:72:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:73:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:75:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:80:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:82:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:85:0x0206  */
    /* JADX WARN: Code duplicated, block: B:86:0x020b  */
    /* JADX WARN: Code duplicated, block: B:89:0x021b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0221  */
    /* JADX WARN: Code duplicated, block: B:93:0x0226  */
    /* JADX WARN: Code duplicated, block: B:95:0x022a  */
    /* JADX WARN: Code duplicated, block: B:97:0x022f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0249  */
    /* JADX WARN: Not found block with instruction: 0x02fd: MOVE (r0v20 ?? I:??[OBJECT, ARRAY]) A[DONT_GENERATE, REMOVE] */
    public final void E(s sVar) {
        ArrayList arrayList;
        int[] iArr;
        long[] jArr;
        int i2;
        int i3;
        int i4;
        ArrayList arrayList2;
        int[] iArr2;
        long[] jArr2;
        int i5;
        int i6;
        int i7;
        B0 b2;
        boolean z2;
        LinkedHashMap linkedHashMap;
        p041q0.r rVar;
        p041q0.r rVar2;
        String str;
        char c2;
        boolean zA;
        int i8;
        int i9;
        p041q0.r rVar3;
        boolean zA2;
        C0190z c0190z;
        LinkedHashMap linkedHashMap2;
        Object obj;
        e eVar;
        boolean zA3;
        char c3;
        Object obj2;
        AccessibilityEvent accessibilityEventH;
        Object obj3;
        List list;
        String strZ;
        Object obj4;
        List list2;
        String strZ2;
        char c4;
        p041q0.r rVar4;
        String str2;
        Object obj5;
        C0325e c0325e;
        Object obj6;
        CharSequence charSequence;
        CharSequence charSequenceJ;
        int length;
        int length2;
        int i10;
        int i11;
        int i12;
        boolean zContainsKey;
        boolean z3;
        boolean z4;
        AccessibilityEvent accessibilityEventI;
        int i13;
        p041q0.r rVar5;
        boolean zA4;
        int i14;
        Object obj7;
        C0325e c0325e2;
        String str3;
        boolean zA5;
        int size;
        int i15;
        B0 b3;
        Object obj8;
        Object obj9;
        Object value;
        p041q0.r rVar6;
        p041q0.a aVar;
        Object obj10;
        p041q0.a aVar2;
        boolean z5;
        List list3;
        Object obj11;
        List list4;
        LinkedHashSet linkedHashSet;
        LinkedHashSet linkedHashSet2;
        Object value2;
        Object obj12;
        s sVar2 = sVar;
        ArrayList arrayList3 = this.f3343L;
        ArrayList arrayList4 = new ArrayList(arrayList3);
        arrayList3.clear();
        int[] iArr3 = sVar2.f2986b;
        long[] jArr3 = sVar2.f2985a;
        int length3 = jArr3.length - 2;
        if (length3 < 0) {
            return;
        }
        int i16 = 0;
        while (true) {
            long j2 = jArr3[i16];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i17 = 8;
                int i18 = 8 - ((~(i16 - length3)) >>> 31);
                long j3 = j2;
                int i19 = 0;
                while (i19 < i18) {
                    if ((j3 & 255) < 128) {
                        int i20 = iArr3[(i16 << 3) + i19];
                        C0 c5 = (C0) this.f3339H.e(i20);
                        if (c5 == null) {
                            i3 = i19;
                            i4 = i18;
                            arrayList2 = arrayList4;
                            iArr2 = iArr3;
                            jArr2 = jArr3;
                            i5 = length3;
                            i6 = i17;
                        } else {
                            D0 d1 = (D0) sVar2.e(i20);
                            l lVar = d1 != null ? d1.f3310a : null;
                            if (lVar == null) {
                                p000a.a.U("no value for specified key");
                                throw null;
                            }
                            h hVar = lVar.f4550d;
                            Iterator it = hVar.iterator();
                            boolean z6 = false;
                            while (true) {
                                boolean zHasNext = it.hasNext();
                                h hVar2 = c5.f3304a;
                                if (!zHasNext) {
                                    int i21 = i20;
                                    i3 = i19;
                                    arrayList2 = arrayList4;
                                    iArr2 = iArr3;
                                    jArr2 = jArr3;
                                    i5 = length3;
                                    i6 = 8;
                                    l lVar2 = lVar;
                                    i4 = i18;
                                    if (!z6) {
                                        Iterator it2 = hVar2.iterator();
                                        while (true) {
                                            if (!it2.hasNext()) {
                                                z6 = false;
                                                break;
                                            }
                                            if (!lVar2.i().f4542d.containsKey((p041q0.r) ((Map.Entry) it2.next()).getKey())) {
                                                z6 = true;
                                                break;
                                            }
                                        }
                                    }
                                    if (!z6) {
                                        break;
                                    }
                                    B(this, x(i21), 2048, 0, 8);
                                    break;
                                }
                                Map.Entry entry = (Map.Entry) it.next();
                                Object key = entry.getKey();
                                C0 c6 = c5;
                                p041q0.r rVar7 = p041q0.o.f4583o;
                                if (i.a(key, rVar7)) {
                                    i7 = i19;
                                } else {
                                    i7 = i19;
                                    if (!i.a(entry.getKey(), p041q0.o.f4584p)) {
                                        z2 = false;
                                    }
                                    linkedHashMap = hVar2.f4542d;
                                    if (z2) {
                                        rVar = (p041q0.r) entry.getKey();
                                        rVar2 = p041q0.o.f4573d;
                                        if (i.a(rVar, rVar2)) {
                                            Object value3 = entry.getValue();
                                            i.c(value3, "null cannot be cast to non-null type kotlin.String");
                                            str = (String) value3;
                                            if (linkedHashMap.containsKey(rVar2)) {
                                                C(i20, 8, str);
                                                c2 = '\b';
                                            } else {
                                                c2 = '\b';
                                            }
                                        } else {
                                            if (i.a(rVar, p041q0.o.f4571b)) {
                                                zA = true;
                                            } else {
                                                zA = i.a(rVar, p041q0.o.f4594z);
                                            }
                                            if (zA) {
                                                B(this, x(i20), 2048, 64, 8);
                                                B(this, x(i20), 2048, 0, 8);
                                                c2 = '\b';
                                            } else {
                                                i8 = i18;
                                                if (i.a(rVar, p041q0.o.f4572c)) {
                                                    B(this, x(i20), 2048, 64, 8);
                                                    B(this, x(i20), 2048, 0, 8);
                                                    arrayList4 = arrayList4;
                                                    iArr3 = iArr3;
                                                    c2 = '\b';
                                                } else {
                                                    rVar3 = p041q0.o.f4593y;
                                                    zA2 = i.a(rVar, rVar3);
                                                    c0190z = lVar.f4549c;
                                                    arrayList4 = arrayList4;
                                                    linkedHashMap2 = hVar.f4542d;
                                                    iArr3 = iArr3;
                                                    if (zA2) {
                                                        obj = linkedHashMap2.get(p041q0.o.f4586r);
                                                        if (obj == null) {
                                                            obj = null;
                                                        }
                                                        eVar = (e) obj;
                                                        if (eVar == null) {
                                                            zA3 = false;
                                                        } else {
                                                            zA3 = e.a(eVar.f4514a, 4);
                                                        }
                                                        if (zA3) {
                                                            obj2 = linkedHashMap2.get(rVar3);
                                                            if (obj2 == null) {
                                                                obj2 = null;
                                                            }
                                                            if (i.a(obj2, Boolean.TRUE)) {
                                                                accessibilityEventH = h(x(i20), 4);
                                                                l lVar3 = new l(lVar.f4547a, true, c0190z, hVar);
                                                                obj3 = lVar3.i().f4542d.get(p041q0.o.f4570a);
                                                                if (obj3 == null) {
                                                                    obj3 = null;
                                                                }
                                                                list = (List) obj3;
                                                                if (list != null) {
                                                                    strZ = w.z(list, ",");
                                                                } else {
                                                                    strZ = null;
                                                                }
                                                                obj4 = lVar3.i().f4542d.get(p041q0.o.f4588t);
                                                                if (obj4 == null) {
                                                                    obj4 = null;
                                                                }
                                                                list2 = (List) obj4;
                                                                if (list2 != null) {
                                                                    strZ2 = w.z(list2, ",");
                                                                } else {
                                                                    strZ2 = null;
                                                                }
                                                                if (strZ != null) {
                                                                    accessibilityEventH.setContentDescription(strZ);
                                                                }
                                                                if (strZ2 != null) {
                                                                    accessibilityEventH.getText().add(strZ2);
                                                                }
                                                                z(accessibilityEventH);
                                                                lVar = lVar;
                                                                i20 = i20;
                                                                jArr3 = jArr3;
                                                                length3 = length3;
                                                                c6 = c6;
                                                                i7 = i7;
                                                                i9 = i8;
                                                                c2 = '\b';
                                                            } else {
                                                                c3 = '\b';
                                                                B(this, x(i20), 2048, 0, 8);
                                                            }
                                                        } else {
                                                            c3 = '\b';
                                                            B(this, x(i20), 2048, 64, 8);
                                                            B(this, x(i20), 2048, 0, 8);
                                                        }
                                                        lVar = lVar;
                                                        i20 = i20;
                                                        jArr3 = jArr3;
                                                        length3 = length3;
                                                        c6 = c6;
                                                        i7 = i7;
                                                        i9 = i8;
                                                        c2 = c3;
                                                    } else {
                                                        c4 = '\b';
                                                        if (i.a(rVar, p041q0.o.f4570a)) {
                                                            int iX = x(i20);
                                                            Object value4 = entry.getValue();
                                                            i.c(value4, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                                            A(iX, 2048, 4, (List) value4);
                                                            c2 = '\b';
                                                        } else {
                                                            rVar4 = p041q0.o.f4591w;
                                                            str2 = "";
                                                            if (i.a(rVar, rVar4)) {
                                                                if (linkedHashMap2.containsKey(g.f4524h)) {
                                                                    obj5 = linkedHashMap.get(rVar4);
                                                                    if (obj5 == null) {
                                                                        obj5 = null;
                                                                    }
                                                                    c0325e = (C0325e) obj5;
                                                                    if (c0325e == null) {
                                                                        c0325e = "";
                                                                    }
                                                                    obj6 = linkedHashMap2.get(rVar4);
                                                                    if (obj6 == null) {
                                                                        obj6 = null;
                                                                    }
                                                                    charSequence = (C0325e) obj6;
                                                                    if (charSequence == null) {
                                                                        charSequence = "";
                                                                    }
                                                                    charSequenceJ = J(charSequence);
                                                                    length = c0325e.length();
                                                                    length2 = charSequence.length();
                                                                    if (length > length2) {
                                                                        i10 = length2;
                                                                    } else {
                                                                        i10 = length;
                                                                    }
                                                                    i11 = 0;
                                                                    while (true) {
                                                                        jArr3 = jArr3;
                                                                        if (i11 < i10) {
                                                                            length3 = length3;
                                                                            break;
                                                                        }
                                                                        length3 = length3;
                                                                        if (c0325e.charAt(i11) != charSequence.charAt(i11)) {
                                                                            break;
                                                                            break;
                                                                        } else {
                                                                            i11++;
                                                                            jArr3 = jArr3;
                                                                            length3 = length3;
                                                                        }
                                                                    }
                                                                    i12 = 0;
                                                                    while (i12 < i10 - i11) {
                                                                        i13 = i10;
                                                                        if (c0325e.charAt((length - 1) - i12) != charSequence.charAt((length2 - 1) - i12)) {
                                                                            break;
                                                                            break;
                                                                        } else {
                                                                            i12++;
                                                                            i10 = i13;
                                                                        }
                                                                    }
                                                                    int i22 = (length - i12) - i11;
                                                                    int i23 = (length2 - i12) - i11;
                                                                    p041q0.r rVar8 = p041q0.o.f4566A;
                                                                    boolean zContainsKey2 = linkedHashMap.containsKey(rVar8);
                                                                    boolean zContainsKey3 = linkedHashMap2.containsKey(rVar8);
                                                                    zContainsKey = linkedHashMap.containsKey(p041q0.o.f4591w);
                                                                    if (zContainsKey) {
                                                                        z3 = false;
                                                                    } else {
                                                                        z3 = false;
                                                                    }
                                                                    if (zContainsKey) {
                                                                        z4 = false;
                                                                    } else {
                                                                        z4 = false;
                                                                    }
                                                                    if (z3) {
                                                                        accessibilityEventI = i(x(i20), 0, 0, Integer.valueOf(length2), charSequenceJ);
                                                                    } else {
                                                                        accessibilityEventI = i(x(i20), 0, 0, Integer.valueOf(length2), charSequenceJ);
                                                                    }
                                                                    accessibilityEventI.setClassName("android.widget.EditText");
                                                                    z(accessibilityEventI);
                                                                    if (z3) {
                                                                        long j4 = ((E) hVar.b(p041q0.o.f4592x)).f4723a;
                                                                        accessibilityEventI.setFromIndex((int) (j4 >> 32));
                                                                        accessibilityEventI.setToIndex((int) (j4 & 4294967295L));
                                                                        z(accessibilityEventI);
                                                                    } else {
                                                                        long j5 = ((E) hVar.b(p041q0.o.f4592x)).f4723a;
                                                                        accessibilityEventI.setFromIndex((int) (j5 >> 32));
                                                                        accessibilityEventI.setToIndex((int) (j5 & 4294967295L));
                                                                        z(accessibilityEventI);
                                                                    }
                                                                } else {
                                                                    i20 = i20;
                                                                    jArr3 = jArr3;
                                                                    length3 = length3;
                                                                    c4 = '\b';
                                                                    c6 = c6;
                                                                    i7 = i7;
                                                                    i8 = i8;
                                                                    B(this, x(i20), 2048, 2, 8);
                                                                }
                                                                i9 = i8;
                                                                c6 = c6;
                                                                c2 = c4;
                                                            } else {
                                                                lVar = lVar;
                                                                i20 = i20;
                                                                jArr3 = jArr3;
                                                                length3 = length3;
                                                                i7 = i7;
                                                                i9 = i8;
                                                                rVar5 = p041q0.o.f4592x;
                                                                zA4 = i.a(rVar, rVar5);
                                                                i14 = lVar.f4552g;
                                                                if (zA4) {
                                                                    obj7 = linkedHashMap2.get(rVar4);
                                                                    if (obj7 == null) {
                                                                        obj7 = null;
                                                                    }
                                                                    c0325e2 = (C0325e) obj7;
                                                                    if (c0325e2 != null) {
                                                                        str2 = str3;
                                                                    }
                                                                    E e2 = (E) hVar.b(rVar5);
                                                                    int iX2 = x(i20);
                                                                    long j6 = e2.f4723a;
                                                                    c6 = c6;
                                                                    c2 = '\b';
                                                                    z(i(iX2, Integer.valueOf((int) (j6 >> 32)), Integer.valueOf((int) (j6 & 4294967295L)), Integer.valueOf(str2.length()), J(str2)));
                                                                    D(i14);
                                                                    i9 = i9;
                                                                } else {
                                                                    c6 = c6;
                                                                    c2 = '\b';
                                                                    if (i.a(rVar, rVar7)) {
                                                                        zA5 = true;
                                                                    } else {
                                                                        zA5 = i.a(rVar, p041q0.o.f4584p);
                                                                    }
                                                                    if (zA5) {
                                                                        t(c0190z);
                                                                        size = arrayList3.size();
                                                                        i15 = 0;
                                                                        while (true) {
                                                                            if (i15 < size) {
                                                                                b3 = null;
                                                                                break;
                                                                            } else {
                                                                                if (((B0) arrayList3.get(i15)).f3299d == i20) {
                                                                                    b3 = (B0) arrayList3.get(i15);
                                                                                    break;
                                                                                }
                                                                                i15++;
                                                                            }
                                                                        }
                                                                        i.b(b3);
                                                                        obj8 = linkedHashMap2.get(rVar7);
                                                                        if (obj8 == null) {
                                                                            obj8 = null;
                                                                        }
                                                                        b3.f3302h = (f) obj8;
                                                                        obj9 = linkedHashMap2.get(p041q0.o.f4584p);
                                                                        if (obj9 == null) {
                                                                            obj9 = null;
                                                                        }
                                                                        b3.f3303i = (f) obj9;
                                                                        if (b3.f3300e.contains(b3)) {
                                                                            this.f3345d.getSnapshotObserver().a(b3, this.f3344M, new A0(b3, 8, this));
                                                                        }
                                                                    } else if (i.a(rVar, p041q0.o.f4579k)) {
                                                                        value = entry.getValue();
                                                                        i.c(value, "null cannot be cast to non-null type kotlin.Boolean");
                                                                        if (((Boolean) value).booleanValue()) {
                                                                            z(h(x(i14), 8));
                                                                        }
                                                                        B(this, x(i14), 2048, 0, 8);
                                                                    } else {
                                                                        rVar6 = g.f4536t;
                                                                        if (i.a(rVar, rVar6)) {
                                                                            list3 = (List) hVar.b(rVar6);
                                                                            obj11 = linkedHashMap.get(rVar6);
                                                                            if (obj11 == null) {
                                                                                obj11 = null;
                                                                            }
                                                                            list4 = (List) obj11;
                                                                            if (list4 != null) {
                                                                                linkedHashSet = new LinkedHashSet();
                                                                                if (list3.size() <= 0) {
                                                                                    list3.get(0).getClass();
                                                                                    throw new ClassCastException();
                                                                                }
                                                                                linkedHashSet2 = new LinkedHashSet();
                                                                                if (list4.size() <= 0) {
                                                                                    list4.get(0).getClass();
                                                                                    throw new ClassCastException();
                                                                                }
                                                                                if (linkedHashSet.containsAll(linkedHashSet2)) {
                                                                                }
                                                                                z6 = true;
                                                                            } else if (!list3.isEmpty()) {
                                                                                i18 = i9;
                                                                                lVar = lVar;
                                                                                i20 = i20;
                                                                                c5 = c6;
                                                                                i19 = i7;
                                                                                arrayList4 = arrayList4;
                                                                                iArr3 = iArr3;
                                                                                jArr3 = jArr3;
                                                                                length3 = length3;
                                                                                z6 = true;
                                                                            }
                                                                        } else {
                                                                            if (entry.getValue() instanceof p041q0.a) {
                                                                                Object value5 = entry.getValue();
                                                                                i.c(value5, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                                                                                aVar = (p041q0.a) value5;
                                                                                obj10 = linkedHashMap.get((p041q0.r) entry.getKey());
                                                                                if (obj10 == null) {
                                                                                    obj10 = null;
                                                                                }
                                                                                if (aVar != obj10) {
                                                                                    if (obj10 instanceof p041q0.a) {
                                                                                        aVar2 = (p041q0.a) obj10;
                                                                                        if (i.a(aVar.f4507a, aVar2.f4507a)) {
                                                                                            c cVar = aVar2.f4508b;
                                                                                            c cVar2 = aVar.f4508b;
                                                                                            if (cVar2 == null) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                if (!z5) {
                                                                                    z6 = false;
                                                                                }
                                                                            }
                                                                            z6 = true;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    i18 = i9;
                                                    lVar = lVar;
                                                    i20 = i20;
                                                    c5 = c6;
                                                    i19 = i7;
                                                    arrayList4 = arrayList4;
                                                    iArr3 = iArr3;
                                                    jArr3 = jArr3;
                                                    length3 = length3;
                                                }
                                                i9 = i8;
                                                i18 = i9;
                                                lVar = lVar;
                                                i20 = i20;
                                                c5 = c6;
                                                i19 = i7;
                                                arrayList4 = arrayList4;
                                                iArr3 = iArr3;
                                                jArr3 = jArr3;
                                                length3 = length3;
                                            }
                                        }
                                        i9 = i18;
                                        i18 = i9;
                                        lVar = lVar;
                                        i20 = i20;
                                        c5 = c6;
                                        i19 = i7;
                                        arrayList4 = arrayList4;
                                        iArr3 = iArr3;
                                        jArr3 = jArr3;
                                        length3 = length3;
                                    } else {
                                        value2 = entry.getValue();
                                        obj12 = linkedHashMap.get((p041q0.r) entry.getKey());
                                        if (obj12 == null) {
                                            obj12 = null;
                                        }
                                        if (i.a(value2, obj12)) {
                                            rVar = (p041q0.r) entry.getKey();
                                            rVar2 = p041q0.o.f4573d;
                                            if (i.a(rVar, rVar2)) {
                                                Object value6 = entry.getValue();
                                                i.c(value6, "null cannot be cast to non-null type kotlin.String");
                                                str = (String) value6;
                                                if (linkedHashMap.containsKey(rVar2)) {
                                                    C(i20, 8, str);
                                                    c2 = '\b';
                                                }
                                            } else {
                                                if (i.a(rVar, p041q0.o.f4571b)) {
                                                    zA = true;
                                                } else {
                                                    zA = i.a(rVar, p041q0.o.f4594z);
                                                }
                                                if (zA) {
                                                    B(this, x(i20), 2048, 64, 8);
                                                    B(this, x(i20), 2048, 0, 8);
                                                    c2 = '\b';
                                                } else {
                                                    i8 = i18;
                                                    if (i.a(rVar, p041q0.o.f4572c)) {
                                                        B(this, x(i20), 2048, 64, 8);
                                                        B(this, x(i20), 2048, 0, 8);
                                                        arrayList4 = arrayList4;
                                                        iArr3 = iArr3;
                                                        c2 = '\b';
                                                    } else {
                                                        rVar3 = p041q0.o.f4593y;
                                                        zA2 = i.a(rVar, rVar3);
                                                        c0190z = lVar.f4549c;
                                                        arrayList4 = arrayList4;
                                                        linkedHashMap2 = hVar.f4542d;
                                                        iArr3 = iArr3;
                                                        if (zA2) {
                                                            obj = linkedHashMap2.get(p041q0.o.f4586r);
                                                            if (obj == null) {
                                                                obj = null;
                                                            }
                                                            eVar = (e) obj;
                                                            if (eVar == null) {
                                                                zA3 = false;
                                                            } else {
                                                                zA3 = e.a(eVar.f4514a, 4);
                                                            }
                                                            if (zA3) {
                                                                obj2 = linkedHashMap2.get(rVar3);
                                                                if (obj2 == null) {
                                                                    obj2 = null;
                                                                }
                                                                if (i.a(obj2, Boolean.TRUE)) {
                                                                    accessibilityEventH = h(x(i20), 4);
                                                                    l lVar4 = new l(lVar.f4547a, true, c0190z, hVar);
                                                                    obj3 = lVar4.i().f4542d.get(p041q0.o.f4570a);
                                                                    if (obj3 == null) {
                                                                        obj3 = null;
                                                                    }
                                                                    list = (List) obj3;
                                                                    if (list != null) {
                                                                        strZ = w.z(list, ",");
                                                                    } else {
                                                                        strZ = null;
                                                                    }
                                                                    obj4 = lVar4.i().f4542d.get(p041q0.o.f4588t);
                                                                    if (obj4 == null) {
                                                                        obj4 = null;
                                                                    }
                                                                    list2 = (List) obj4;
                                                                    if (list2 != null) {
                                                                        strZ2 = w.z(list2, ",");
                                                                    } else {
                                                                        strZ2 = null;
                                                                    }
                                                                    if (strZ != null) {
                                                                        accessibilityEventH.setContentDescription(strZ);
                                                                    }
                                                                    if (strZ2 != null) {
                                                                        accessibilityEventH.getText().add(strZ2);
                                                                    }
                                                                    z(accessibilityEventH);
                                                                    lVar = lVar;
                                                                    i20 = i20;
                                                                    jArr3 = jArr3;
                                                                    length3 = length3;
                                                                    c6 = c6;
                                                                    i7 = i7;
                                                                    i9 = i8;
                                                                    c2 = '\b';
                                                                } else {
                                                                    c3 = '\b';
                                                                    B(this, x(i20), 2048, 0, 8);
                                                                }
                                                            } else {
                                                                c3 = '\b';
                                                                B(this, x(i20), 2048, 64, 8);
                                                                B(this, x(i20), 2048, 0, 8);
                                                            }
                                                            lVar = lVar;
                                                            i20 = i20;
                                                            jArr3 = jArr3;
                                                            length3 = length3;
                                                            c6 = c6;
                                                            i7 = i7;
                                                            i9 = i8;
                                                            c2 = c3;
                                                        } else {
                                                            c4 = '\b';
                                                            if (i.a(rVar, p041q0.o.f4570a)) {
                                                                int iX3 = x(i20);
                                                                Object value7 = entry.getValue();
                                                                i.c(value7, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                                                A(iX3, 2048, 4, (List) value7);
                                                                c2 = '\b';
                                                            } else {
                                                                rVar4 = p041q0.o.f4591w;
                                                                str2 = "";
                                                                if (i.a(rVar, rVar4)) {
                                                                    if (linkedHashMap2.containsKey(g.f4524h)) {
                                                                        obj5 = linkedHashMap.get(rVar4);
                                                                        if (obj5 == null) {
                                                                            obj5 = null;
                                                                        }
                                                                        c0325e = (C0325e) obj5;
                                                                        if (c0325e == null) {
                                                                            c0325e = "";
                                                                        }
                                                                        obj6 = linkedHashMap2.get(rVar4);
                                                                        if (obj6 == null) {
                                                                            obj6 = null;
                                                                        }
                                                                        charSequence = (C0325e) obj6;
                                                                        if (charSequence == null) {
                                                                            charSequence = "";
                                                                        }
                                                                        charSequenceJ = J(charSequence);
                                                                        length = c0325e.length();
                                                                        length2 = charSequence.length();
                                                                        if (length > length2) {
                                                                            i10 = length2;
                                                                        } else {
                                                                            i10 = length;
                                                                        }
                                                                        i11 = 0;
                                                                        while (true) {
                                                                            jArr3 = jArr3;
                                                                            if (i11 < i10) {
                                                                                length3 = length3;
                                                                                break;
                                                                            }
                                                                            length3 = length3;
                                                                            if (c0325e.charAt(i11) != charSequence.charAt(i11)) {
                                                                                break;
                                                                            }
                                                                            i11++;
                                                                            jArr3 = jArr3;
                                                                            length3 = length3;
                                                                        }
                                                                        i12 = 0;
                                                                        while (i12 < i10 - i11) {
                                                                            i13 = i10;
                                                                            if (c0325e.charAt((length - 1) - i12) != charSequence.charAt((length2 - 1) - i12)) {
                                                                                break;
                                                                            }
                                                                            i12++;
                                                                            i10 = i13;
                                                                        }
                                                                        int i24 = (length - i12) - i11;
                                                                        int i25 = (length2 - i12) - i11;
                                                                        p041q0.r rVar9 = p041q0.o.f4566A;
                                                                        boolean zContainsKey4 = linkedHashMap.containsKey(rVar9);
                                                                        boolean zContainsKey5 = linkedHashMap2.containsKey(rVar9);
                                                                        zContainsKey = linkedHashMap.containsKey(p041q0.o.f4591w);
                                                                        if (zContainsKey || zContainsKey4 || !zContainsKey5) {
                                                                            z3 = false;
                                                                        } else {
                                                                            z3 = true;
                                                                        }
                                                                        if (zContainsKey || !zContainsKey4 || zContainsKey5) {
                                                                            z4 = false;
                                                                        } else {
                                                                            z4 = true;
                                                                        }
                                                                        if (z3 || z4) {
                                                                            accessibilityEventI = i(x(i20), 0, 0, Integer.valueOf(length2), charSequenceJ);
                                                                        } else {
                                                                            accessibilityEventI = h(x(i20), 16);
                                                                            accessibilityEventI.setFromIndex(i11);
                                                                            accessibilityEventI.setRemovedCount(i24);
                                                                            accessibilityEventI.setAddedCount(i25);
                                                                            accessibilityEventI.setBeforeText(c0325e);
                                                                            accessibilityEventI.getText().add(charSequenceJ);
                                                                        }
                                                                        accessibilityEventI.setClassName("android.widget.EditText");
                                                                        z(accessibilityEventI);
                                                                        if (z3 || z4) {
                                                                            long j7 = ((E) hVar.b(p041q0.o.f4592x)).f4723a;
                                                                            accessibilityEventI.setFromIndex((int) (j7 >> 32));
                                                                            accessibilityEventI.setToIndex((int) (j7 & 4294967295L));
                                                                            z(accessibilityEventI);
                                                                        }
                                                                    } else {
                                                                        i20 = i20;
                                                                        jArr3 = jArr3;
                                                                        length3 = length3;
                                                                        c4 = '\b';
                                                                        c6 = c6;
                                                                        i7 = i7;
                                                                        i8 = i8;
                                                                        B(this, x(i20), 2048, 2, 8);
                                                                    }
                                                                    i9 = i8;
                                                                    c6 = c6;
                                                                    c2 = c4;
                                                                } else {
                                                                    lVar = lVar;
                                                                    i20 = i20;
                                                                    jArr3 = jArr3;
                                                                    length3 = length3;
                                                                    i7 = i7;
                                                                    i9 = i8;
                                                                    rVar5 = p041q0.o.f4592x;
                                                                    zA4 = i.a(rVar, rVar5);
                                                                    i14 = lVar.f4552g;
                                                                    if (zA4) {
                                                                        obj7 = linkedHashMap2.get(rVar4);
                                                                        if (obj7 == null) {
                                                                            obj7 = null;
                                                                        }
                                                                        c0325e2 = (C0325e) obj7;
                                                                        if (c0325e2 != null && (str3 = c0325e2.f4747a) != null) {
                                                                            str2 = str3;
                                                                        }
                                                                        E e3 = (E) hVar.b(rVar5);
                                                                        int iX4 = x(i20);
                                                                        long j8 = e3.f4723a;
                                                                        c6 = c6;
                                                                        c2 = '\b';
                                                                        z(i(iX4, Integer.valueOf((int) (j8 >> 32)), Integer.valueOf((int) (j8 & 4294967295L)), Integer.valueOf(str2.length()), J(str2)));
                                                                        D(i14);
                                                                        i9 = i9;
                                                                    } else {
                                                                        c6 = c6;
                                                                        c2 = '\b';
                                                                        if (i.a(rVar, rVar7)) {
                                                                            zA5 = true;
                                                                        } else {
                                                                            zA5 = i.a(rVar, p041q0.o.f4584p);
                                                                        }
                                                                        if (zA5) {
                                                                            t(c0190z);
                                                                            size = arrayList3.size();
                                                                            i15 = 0;
                                                                            while (true) {
                                                                                if (i15 < size) {
                                                                                    b3 = null;
                                                                                    break;
                                                                                } else {
                                                                                    if (((B0) arrayList3.get(i15)).f3299d == i20) {
                                                                                        b3 = (B0) arrayList3.get(i15);
                                                                                        break;
                                                                                    }
                                                                                    i15++;
                                                                                }
                                                                            }
                                                                            i.b(b3);
                                                                            obj8 = linkedHashMap2.get(rVar7);
                                                                            if (obj8 == null) {
                                                                                obj8 = null;
                                                                            }
                                                                            b3.f3302h = (f) obj8;
                                                                            obj9 = linkedHashMap2.get(p041q0.o.f4584p);
                                                                            if (obj9 == null) {
                                                                                obj9 = null;
                                                                            }
                                                                            b3.f3303i = (f) obj9;
                                                                            if (b3.f3300e.contains(b3)) {
                                                                                this.f3345d.getSnapshotObserver().a(b3, this.f3344M, new A0(b3, 8, this));
                                                                            }
                                                                        } else if (i.a(rVar, p041q0.o.f4579k)) {
                                                                            value = entry.getValue();
                                                                            i.c(value, "null cannot be cast to non-null type kotlin.Boolean");
                                                                            if (((Boolean) value).booleanValue()) {
                                                                                z(h(x(i14), 8));
                                                                            }
                                                                            B(this, x(i14), 2048, 0, 8);
                                                                        } else {
                                                                            rVar6 = g.f4536t;
                                                                            if (i.a(rVar, rVar6)) {
                                                                                list3 = (List) hVar.b(rVar6);
                                                                                obj11 = linkedHashMap.get(rVar6);
                                                                                if (obj11 == null) {
                                                                                    obj11 = null;
                                                                                }
                                                                                list4 = (List) obj11;
                                                                                if (list4 != null) {
                                                                                    linkedHashSet = new LinkedHashSet();
                                                                                    if (list3.size() <= 0) {
                                                                                        list3.get(0).getClass();
                                                                                        throw new ClassCastException();
                                                                                    }
                                                                                    linkedHashSet2 = new LinkedHashSet();
                                                                                    if (list4.size() <= 0) {
                                                                                        list4.get(0).getClass();
                                                                                        throw new ClassCastException();
                                                                                    }
                                                                                    if (linkedHashSet.containsAll(linkedHashSet2) || !linkedHashSet2.containsAll(linkedHashSet)) {
                                                                                        z6 = true;
                                                                                    } else {
                                                                                        z6 = false;
                                                                                    }
                                                                                } else if (!list3.isEmpty()) {
                                                                                    i18 = i9;
                                                                                    lVar = lVar;
                                                                                    i20 = i20;
                                                                                    c5 = c6;
                                                                                    i19 = i7;
                                                                                    arrayList4 = arrayList4;
                                                                                    iArr3 = iArr3;
                                                                                    jArr3 = jArr3;
                                                                                    length3 = length3;
                                                                                    z6 = true;
                                                                                }
                                                                            } else {
                                                                                if (entry.getValue() instanceof p041q0.a) {
                                                                                    Object value8 = entry.getValue();
                                                                                    i.c(value8, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                                                                                    aVar = (p041q0.a) value8;
                                                                                    obj10 = linkedHashMap.get((p041q0.r) entry.getKey());
                                                                                    if (obj10 == null) {
                                                                                        obj10 = null;
                                                                                    }
                                                                                    if (aVar != obj10) {
                                                                                        if (obj10 instanceof p041q0.a) {
                                                                                            aVar2 = (p041q0.a) obj10;
                                                                                            if (i.a(aVar.f4507a, aVar2.f4507a)) {
                                                                                                c cVar3 = aVar2.f4508b;
                                                                                                c cVar4 = aVar.f4508b;
                                                                                                z5 = (cVar4 == null || cVar3 == null) && (cVar4 == null || cVar3 != null);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    if (!z5) {
                                                                                        z6 = false;
                                                                                    }
                                                                                }
                                                                                z6 = true;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        i18 = i9;
                                                        lVar = lVar;
                                                        i20 = i20;
                                                        c5 = c6;
                                                        i19 = i7;
                                                        arrayList4 = arrayList4;
                                                        iArr3 = iArr3;
                                                        jArr3 = jArr3;
                                                        length3 = length3;
                                                    }
                                                    i9 = i8;
                                                    i18 = i9;
                                                    lVar = lVar;
                                                    i20 = i20;
                                                    c5 = c6;
                                                    i19 = i7;
                                                    arrayList4 = arrayList4;
                                                    iArr3 = iArr3;
                                                    jArr3 = jArr3;
                                                    length3 = length3;
                                                }
                                            }
                                            i9 = i18;
                                            i18 = i9;
                                            lVar = lVar;
                                            i20 = i20;
                                            c5 = c6;
                                            i19 = i7;
                                            arrayList4 = arrayList4;
                                            iArr3 = iArr3;
                                            jArr3 = jArr3;
                                            length3 = length3;
                                        }
                                        c2 = '\b';
                                        i9 = i18;
                                        i18 = i9;
                                        lVar = lVar;
                                        i20 = i20;
                                        c5 = c6;
                                        i19 = i7;
                                        arrayList4 = arrayList4;
                                        iArr3 = iArr3;
                                        jArr3 = jArr3;
                                        length3 = length3;
                                    }
                                }
                                int size2 = arrayList4.size();
                                int i26 = 0;
                                while (true) {
                                    if (i26 >= size2) {
                                        b2 = null;
                                        break;
                                    }
                                    int i27 = size2;
                                    if (((B0) arrayList4.get(i26)).f3299d == i20) {
                                        b2 = (B0) arrayList4.get(i26);
                                        break;
                                    } else {
                                        i26++;
                                        size2 = i27;
                                    }
                                }
                                if (b2 != null) {
                                    z2 = false;
                                } else {
                                    b2 = new B0(i20, arrayList3);
                                    z2 = true;
                                }
                                arrayList3.add(b2);
                                linkedHashMap = hVar2.f4542d;
                                if (z2) {
                                    value2 = entry.getValue();
                                    obj12 = linkedHashMap.get((p041q0.r) entry.getKey());
                                    if (obj12 == null) {
                                        obj12 = null;
                                    }
                                    if (i.a(value2, obj12)) {
                                        rVar = (p041q0.r) entry.getKey();
                                        rVar2 = p041q0.o.f4573d;
                                        if (i.a(rVar, rVar2)) {
                                            Object value9 = entry.getValue();
                                            i.c(value9, "null cannot be cast to non-null type kotlin.String");
                                            str = (String) value9;
                                            if (linkedHashMap.containsKey(rVar2)) {
                                                C(i20, 8, str);
                                                c2 = '\b';
                                            }
                                        } else {
                                            if (i.a(rVar, p041q0.o.f4571b)) {
                                                zA = true;
                                            } else {
                                                zA = i.a(rVar, p041q0.o.f4594z);
                                            }
                                            if (zA) {
                                                B(this, x(i20), 2048, 64, 8);
                                                B(this, x(i20), 2048, 0, 8);
                                                c2 = '\b';
                                            } else {
                                                i8 = i18;
                                                if (i.a(rVar, p041q0.o.f4572c)) {
                                                    B(this, x(i20), 2048, 64, 8);
                                                    B(this, x(i20), 2048, 0, 8);
                                                    arrayList4 = arrayList4;
                                                    iArr3 = iArr3;
                                                    c2 = '\b';
                                                } else {
                                                    rVar3 = p041q0.o.f4593y;
                                                    zA2 = i.a(rVar, rVar3);
                                                    c0190z = lVar.f4549c;
                                                    arrayList4 = arrayList4;
                                                    linkedHashMap2 = hVar.f4542d;
                                                    iArr3 = iArr3;
                                                    if (zA2) {
                                                        obj = linkedHashMap2.get(p041q0.o.f4586r);
                                                        if (obj == null) {
                                                            obj = null;
                                                        }
                                                        eVar = (e) obj;
                                                        if (eVar == null) {
                                                            zA3 = false;
                                                        } else {
                                                            zA3 = e.a(eVar.f4514a, 4);
                                                        }
                                                        if (zA3) {
                                                            obj2 = linkedHashMap2.get(rVar3);
                                                            if (obj2 == null) {
                                                                obj2 = null;
                                                            }
                                                            if (i.a(obj2, Boolean.TRUE)) {
                                                                accessibilityEventH = h(x(i20), 4);
                                                                l lVar5 = new l(lVar.f4547a, true, c0190z, hVar);
                                                                obj3 = lVar5.i().f4542d.get(p041q0.o.f4570a);
                                                                if (obj3 == null) {
                                                                    obj3 = null;
                                                                }
                                                                list = (List) obj3;
                                                                if (list != null) {
                                                                    strZ = w.z(list, ",");
                                                                } else {
                                                                    strZ = null;
                                                                }
                                                                obj4 = lVar5.i().f4542d.get(p041q0.o.f4588t);
                                                                if (obj4 == null) {
                                                                    obj4 = null;
                                                                }
                                                                list2 = (List) obj4;
                                                                if (list2 != null) {
                                                                    strZ2 = w.z(list2, ",");
                                                                } else {
                                                                    strZ2 = null;
                                                                }
                                                                if (strZ != null) {
                                                                    accessibilityEventH.setContentDescription(strZ);
                                                                }
                                                                if (strZ2 != null) {
                                                                    accessibilityEventH.getText().add(strZ2);
                                                                }
                                                                z(accessibilityEventH);
                                                                lVar = lVar;
                                                                i20 = i20;
                                                                jArr3 = jArr3;
                                                                length3 = length3;
                                                                c6 = c6;
                                                                i7 = i7;
                                                                i9 = i8;
                                                                c2 = '\b';
                                                            } else {
                                                                c3 = '\b';
                                                                B(this, x(i20), 2048, 0, 8);
                                                            }
                                                        } else {
                                                            c3 = '\b';
                                                            B(this, x(i20), 2048, 64, 8);
                                                            B(this, x(i20), 2048, 0, 8);
                                                        }
                                                        lVar = lVar;
                                                        i20 = i20;
                                                        jArr3 = jArr3;
                                                        length3 = length3;
                                                        c6 = c6;
                                                        i7 = i7;
                                                        i9 = i8;
                                                        c2 = c3;
                                                    } else {
                                                        c4 = '\b';
                                                        if (i.a(rVar, p041q0.o.f4570a)) {
                                                            int iX5 = x(i20);
                                                            Object value10 = entry.getValue();
                                                            i.c(value10, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                                            A(iX5, 2048, 4, (List) value10);
                                                            c2 = '\b';
                                                        } else {
                                                            rVar4 = p041q0.o.f4591w;
                                                            str2 = "";
                                                            if (i.a(rVar, rVar4)) {
                                                                if (linkedHashMap2.containsKey(g.f4524h)) {
                                                                    obj5 = linkedHashMap.get(rVar4);
                                                                    if (obj5 == null) {
                                                                        obj5 = null;
                                                                    }
                                                                    c0325e = (C0325e) obj5;
                                                                    if (c0325e == null) {
                                                                        c0325e = "";
                                                                    }
                                                                    obj6 = linkedHashMap2.get(rVar4);
                                                                    if (obj6 == null) {
                                                                        obj6 = null;
                                                                    }
                                                                    charSequence = (C0325e) obj6;
                                                                    if (charSequence == null) {
                                                                        charSequence = "";
                                                                    }
                                                                    charSequenceJ = J(charSequence);
                                                                    length = c0325e.length();
                                                                    length2 = charSequence.length();
                                                                    if (length > length2) {
                                                                        i10 = length2;
                                                                    } else {
                                                                        i10 = length;
                                                                    }
                                                                    i11 = 0;
                                                                    while (true) {
                                                                        jArr3 = jArr3;
                                                                        if (i11 < i10) {
                                                                            length3 = length3;
                                                                            break;
                                                                        }
                                                                        length3 = length3;
                                                                        if (c0325e.charAt(i11) != charSequence.charAt(i11)) {
                                                                            break;
                                                                            break;
                                                                        } else {
                                                                            i11++;
                                                                            jArr3 = jArr3;
                                                                            length3 = length3;
                                                                        }
                                                                    }
                                                                    i12 = 0;
                                                                    while (i12 < i10 - i11) {
                                                                        i13 = i10;
                                                                        if (c0325e.charAt((length - 1) - i12) != charSequence.charAt((length2 - 1) - i12)) {
                                                                            break;
                                                                            break;
                                                                        } else {
                                                                            i12++;
                                                                            i10 = i13;
                                                                        }
                                                                    }
                                                                    int i28 = (length - i12) - i11;
                                                                    int i29 = (length2 - i12) - i11;
                                                                    p041q0.r rVar10 = p041q0.o.f4566A;
                                                                    boolean zContainsKey6 = linkedHashMap.containsKey(rVar10);
                                                                    boolean zContainsKey7 = linkedHashMap2.containsKey(rVar10);
                                                                    zContainsKey = linkedHashMap.containsKey(p041q0.o.f4591w);
                                                                    if (zContainsKey) {
                                                                        z3 = false;
                                                                    } else {
                                                                        z3 = false;
                                                                    }
                                                                    if (zContainsKey) {
                                                                        z4 = false;
                                                                    } else {
                                                                        z4 = false;
                                                                    }
                                                                    if (z3) {
                                                                        accessibilityEventI = i(x(i20), 0, 0, Integer.valueOf(length2), charSequenceJ);
                                                                    } else {
                                                                        accessibilityEventI = i(x(i20), 0, 0, Integer.valueOf(length2), charSequenceJ);
                                                                    }
                                                                    accessibilityEventI.setClassName("android.widget.EditText");
                                                                    z(accessibilityEventI);
                                                                    if (z3) {
                                                                        long j9 = ((E) hVar.b(p041q0.o.f4592x)).f4723a;
                                                                        accessibilityEventI.setFromIndex((int) (j9 >> 32));
                                                                        accessibilityEventI.setToIndex((int) (j9 & 4294967295L));
                                                                        z(accessibilityEventI);
                                                                    } else {
                                                                        long j10 = ((E) hVar.b(p041q0.o.f4592x)).f4723a;
                                                                        accessibilityEventI.setFromIndex((int) (j10 >> 32));
                                                                        accessibilityEventI.setToIndex((int) (j10 & 4294967295L));
                                                                        z(accessibilityEventI);
                                                                    }
                                                                } else {
                                                                    i20 = i20;
                                                                    jArr3 = jArr3;
                                                                    length3 = length3;
                                                                    c4 = '\b';
                                                                    c6 = c6;
                                                                    i7 = i7;
                                                                    i8 = i8;
                                                                    B(this, x(i20), 2048, 2, 8);
                                                                }
                                                                i9 = i8;
                                                                c6 = c6;
                                                                c2 = c4;
                                                            } else {
                                                                lVar = lVar;
                                                                i20 = i20;
                                                                jArr3 = jArr3;
                                                                length3 = length3;
                                                                i7 = i7;
                                                                i9 = i8;
                                                                rVar5 = p041q0.o.f4592x;
                                                                zA4 = i.a(rVar, rVar5);
                                                                i14 = lVar.f4552g;
                                                                if (zA4) {
                                                                    obj7 = linkedHashMap2.get(rVar4);
                                                                    if (obj7 == null) {
                                                                        obj7 = null;
                                                                    }
                                                                    c0325e2 = (C0325e) obj7;
                                                                    if (c0325e2 != null) {
                                                                        str2 = str3;
                                                                    }
                                                                    E e4 = (E) hVar.b(rVar5);
                                                                    int iX6 = x(i20);
                                                                    long j11 = e4.f4723a;
                                                                    c6 = c6;
                                                                    c2 = '\b';
                                                                    z(i(iX6, Integer.valueOf((int) (j11 >> 32)), Integer.valueOf((int) (j11 & 4294967295L)), Integer.valueOf(str2.length()), J(str2)));
                                                                    D(i14);
                                                                    i9 = i9;
                                                                } else {
                                                                    c6 = c6;
                                                                    c2 = '\b';
                                                                    if (i.a(rVar, rVar7)) {
                                                                        zA5 = true;
                                                                    } else {
                                                                        zA5 = i.a(rVar, p041q0.o.f4584p);
                                                                    }
                                                                    if (zA5) {
                                                                        t(c0190z);
                                                                        size = arrayList3.size();
                                                                        i15 = 0;
                                                                        while (true) {
                                                                            if (i15 < size) {
                                                                                b3 = null;
                                                                                break;
                                                                            } else {
                                                                                if (((B0) arrayList3.get(i15)).f3299d == i20) {
                                                                                    b3 = (B0) arrayList3.get(i15);
                                                                                    break;
                                                                                }
                                                                                i15++;
                                                                            }
                                                                        }
                                                                        i.b(b3);
                                                                        obj8 = linkedHashMap2.get(rVar7);
                                                                        if (obj8 == null) {
                                                                            obj8 = null;
                                                                        }
                                                                        b3.f3302h = (f) obj8;
                                                                        obj9 = linkedHashMap2.get(p041q0.o.f4584p);
                                                                        if (obj9 == null) {
                                                                            obj9 = null;
                                                                        }
                                                                        b3.f3303i = (f) obj9;
                                                                        if (b3.f3300e.contains(b3)) {
                                                                            this.f3345d.getSnapshotObserver().a(b3, this.f3344M, new A0(b3, 8, this));
                                                                        }
                                                                    } else if (i.a(rVar, p041q0.o.f4579k)) {
                                                                        value = entry.getValue();
                                                                        i.c(value, "null cannot be cast to non-null type kotlin.Boolean");
                                                                        if (((Boolean) value).booleanValue()) {
                                                                            z(h(x(i14), 8));
                                                                        }
                                                                        B(this, x(i14), 2048, 0, 8);
                                                                    } else {
                                                                        rVar6 = g.f4536t;
                                                                        if (i.a(rVar, rVar6)) {
                                                                            list3 = (List) hVar.b(rVar6);
                                                                            obj11 = linkedHashMap.get(rVar6);
                                                                            if (obj11 == null) {
                                                                                obj11 = null;
                                                                            }
                                                                            list4 = (List) obj11;
                                                                            if (list4 != null) {
                                                                                linkedHashSet = new LinkedHashSet();
                                                                                if (list3.size() <= 0) {
                                                                                    list3.get(0).getClass();
                                                                                    throw new ClassCastException();
                                                                                }
                                                                                linkedHashSet2 = new LinkedHashSet();
                                                                                if (list4.size() <= 0) {
                                                                                    list4.get(0).getClass();
                                                                                    throw new ClassCastException();
                                                                                }
                                                                                if (linkedHashSet.containsAll(linkedHashSet2)) {
                                                                                }
                                                                                z6 = true;
                                                                            } else if (!list3.isEmpty()) {
                                                                                i18 = i9;
                                                                                lVar = lVar;
                                                                                i20 = i20;
                                                                                c5 = c6;
                                                                                i19 = i7;
                                                                                arrayList4 = arrayList4;
                                                                                iArr3 = iArr3;
                                                                                jArr3 = jArr3;
                                                                                length3 = length3;
                                                                                z6 = true;
                                                                            }
                                                                        } else {
                                                                            if (entry.getValue() instanceof p041q0.a) {
                                                                                Object value11 = entry.getValue();
                                                                                i.c(value11, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                                                                                aVar = (p041q0.a) value11;
                                                                                obj10 = linkedHashMap.get((p041q0.r) entry.getKey());
                                                                                if (obj10 == null) {
                                                                                    obj10 = null;
                                                                                }
                                                                                if (aVar != obj10) {
                                                                                    if (obj10 instanceof p041q0.a) {
                                                                                        aVar2 = (p041q0.a) obj10;
                                                                                        if (i.a(aVar.f4507a, aVar2.f4507a)) {
                                                                                            c cVar5 = aVar2.f4508b;
                                                                                            c cVar6 = aVar.f4508b;
                                                                                            if (cVar6 == null) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                if (!z5) {
                                                                                    z6 = false;
                                                                                }
                                                                            }
                                                                            z6 = true;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    i18 = i9;
                                                    lVar = lVar;
                                                    i20 = i20;
                                                    c5 = c6;
                                                    i19 = i7;
                                                    arrayList4 = arrayList4;
                                                    iArr3 = iArr3;
                                                    jArr3 = jArr3;
                                                    length3 = length3;
                                                }
                                                i9 = i8;
                                                i18 = i9;
                                                lVar = lVar;
                                                i20 = i20;
                                                c5 = c6;
                                                i19 = i7;
                                                arrayList4 = arrayList4;
                                                iArr3 = iArr3;
                                                jArr3 = jArr3;
                                                length3 = length3;
                                            }
                                        }
                                        i9 = i18;
                                        i18 = i9;
                                        lVar = lVar;
                                        i20 = i20;
                                        c5 = c6;
                                        i19 = i7;
                                        arrayList4 = arrayList4;
                                        iArr3 = iArr3;
                                        jArr3 = jArr3;
                                        length3 = length3;
                                    }
                                    c2 = '\b';
                                    i9 = i18;
                                    i18 = i9;
                                    lVar = lVar;
                                    i20 = i20;
                                    c5 = c6;
                                    i19 = i7;
                                    arrayList4 = arrayList4;
                                    iArr3 = iArr3;
                                    jArr3 = jArr3;
                                    length3 = length3;
                                } else {
                                    rVar = (p041q0.r) entry.getKey();
                                    rVar2 = p041q0.o.f4573d;
                                    if (i.a(rVar, rVar2)) {
                                        Object value12 = entry.getValue();
                                        i.c(value12, "null cannot be cast to non-null type kotlin.String");
                                        str = (String) value12;
                                        if (linkedHashMap.containsKey(rVar2)) {
                                            C(i20, 8, str);
                                            c2 = '\b';
                                        } else {
                                            c2 = '\b';
                                        }
                                    } else {
                                        if (i.a(rVar, p041q0.o.f4571b)) {
                                            zA = true;
                                        } else {
                                            zA = i.a(rVar, p041q0.o.f4594z);
                                        }
                                        if (zA) {
                                            B(this, x(i20), 2048, 64, 8);
                                            B(this, x(i20), 2048, 0, 8);
                                            c2 = '\b';
                                        } else {
                                            i8 = i18;
                                            if (i.a(rVar, p041q0.o.f4572c)) {
                                                B(this, x(i20), 2048, 64, 8);
                                                B(this, x(i20), 2048, 0, 8);
                                                arrayList4 = arrayList4;
                                                iArr3 = iArr3;
                                                c2 = '\b';
                                            } else {
                                                rVar3 = p041q0.o.f4593y;
                                                zA2 = i.a(rVar, rVar3);
                                                c0190z = lVar.f4549c;
                                                arrayList4 = arrayList4;
                                                linkedHashMap2 = hVar.f4542d;
                                                iArr3 = iArr3;
                                                if (zA2) {
                                                    obj = linkedHashMap2.get(p041q0.o.f4586r);
                                                    if (obj == null) {
                                                        obj = null;
                                                    }
                                                    eVar = (e) obj;
                                                    if (eVar == null) {
                                                        zA3 = false;
                                                    } else {
                                                        zA3 = e.a(eVar.f4514a, 4);
                                                    }
                                                    if (zA3) {
                                                        obj2 = linkedHashMap2.get(rVar3);
                                                        if (obj2 == null) {
                                                            obj2 = null;
                                                        }
                                                        if (i.a(obj2, Boolean.TRUE)) {
                                                            accessibilityEventH = h(x(i20), 4);
                                                            l lVar6 = new l(lVar.f4547a, true, c0190z, hVar);
                                                            obj3 = lVar6.i().f4542d.get(p041q0.o.f4570a);
                                                            if (obj3 == null) {
                                                                obj3 = null;
                                                            }
                                                            list = (List) obj3;
                                                            if (list != null) {
                                                                strZ = w.z(list, ",");
                                                            } else {
                                                                strZ = null;
                                                            }
                                                            obj4 = lVar6.i().f4542d.get(p041q0.o.f4588t);
                                                            if (obj4 == null) {
                                                                obj4 = null;
                                                            }
                                                            list2 = (List) obj4;
                                                            if (list2 != null) {
                                                                strZ2 = w.z(list2, ",");
                                                            } else {
                                                                strZ2 = null;
                                                            }
                                                            if (strZ != null) {
                                                                accessibilityEventH.setContentDescription(strZ);
                                                            }
                                                            if (strZ2 != null) {
                                                                accessibilityEventH.getText().add(strZ2);
                                                            }
                                                            z(accessibilityEventH);
                                                            lVar = lVar;
                                                            i20 = i20;
                                                            jArr3 = jArr3;
                                                            length3 = length3;
                                                            c6 = c6;
                                                            i7 = i7;
                                                            i9 = i8;
                                                            c2 = '\b';
                                                        } else {
                                                            c3 = '\b';
                                                            B(this, x(i20), 2048, 0, 8);
                                                        }
                                                    } else {
                                                        c3 = '\b';
                                                        B(this, x(i20), 2048, 64, 8);
                                                        B(this, x(i20), 2048, 0, 8);
                                                    }
                                                    lVar = lVar;
                                                    i20 = i20;
                                                    jArr3 = jArr3;
                                                    length3 = length3;
                                                    c6 = c6;
                                                    i7 = i7;
                                                    i9 = i8;
                                                    c2 = c3;
                                                } else {
                                                    c4 = '\b';
                                                    if (i.a(rVar, p041q0.o.f4570a)) {
                                                        int iX7 = x(i20);
                                                        Object value13 = entry.getValue();
                                                        i.c(value13, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                                        A(iX7, 2048, 4, (List) value13);
                                                        c2 = '\b';
                                                    } else {
                                                        rVar4 = p041q0.o.f4591w;
                                                        str2 = "";
                                                        if (i.a(rVar, rVar4)) {
                                                            if (linkedHashMap2.containsKey(g.f4524h)) {
                                                                obj5 = linkedHashMap.get(rVar4);
                                                                if (obj5 == null) {
                                                                    obj5 = null;
                                                                }
                                                                c0325e = (C0325e) obj5;
                                                                if (c0325e == null) {
                                                                    c0325e = "";
                                                                }
                                                                obj6 = linkedHashMap2.get(rVar4);
                                                                if (obj6 == null) {
                                                                    obj6 = null;
                                                                }
                                                                charSequence = (C0325e) obj6;
                                                                if (charSequence == null) {
                                                                    charSequence = "";
                                                                }
                                                                charSequenceJ = J(charSequence);
                                                                length = c0325e.length();
                                                                length2 = charSequence.length();
                                                                if (length > length2) {
                                                                    i10 = length2;
                                                                } else {
                                                                    i10 = length;
                                                                }
                                                                i11 = 0;
                                                                while (true) {
                                                                    jArr3 = jArr3;
                                                                    if (i11 < i10) {
                                                                        length3 = length3;
                                                                        break;
                                                                    }
                                                                    length3 = length3;
                                                                    if (c0325e.charAt(i11) != charSequence.charAt(i11)) {
                                                                        break;
                                                                        break;
                                                                    } else {
                                                                        i11++;
                                                                        jArr3 = jArr3;
                                                                        length3 = length3;
                                                                    }
                                                                }
                                                                i12 = 0;
                                                                while (i12 < i10 - i11) {
                                                                    i13 = i10;
                                                                    if (c0325e.charAt((length - 1) - i12) != charSequence.charAt((length2 - 1) - i12)) {
                                                                        break;
                                                                        break;
                                                                    } else {
                                                                        i12++;
                                                                        i10 = i13;
                                                                    }
                                                                }
                                                                int i210 = (length - i12) - i11;
                                                                int i211 = (length2 - i12) - i11;
                                                                p041q0.r rVar11 = p041q0.o.f4566A;
                                                                boolean zContainsKey8 = linkedHashMap.containsKey(rVar11);
                                                                boolean zContainsKey9 = linkedHashMap2.containsKey(rVar11);
                                                                zContainsKey = linkedHashMap.containsKey(p041q0.o.f4591w);
                                                                if (zContainsKey) {
                                                                    z3 = false;
                                                                } else {
                                                                    z3 = false;
                                                                }
                                                                if (zContainsKey) {
                                                                    z4 = false;
                                                                } else {
                                                                    z4 = false;
                                                                }
                                                                if (z3) {
                                                                    accessibilityEventI = i(x(i20), 0, 0, Integer.valueOf(length2), charSequenceJ);
                                                                } else {
                                                                    accessibilityEventI = i(x(i20), 0, 0, Integer.valueOf(length2), charSequenceJ);
                                                                }
                                                                accessibilityEventI.setClassName("android.widget.EditText");
                                                                z(accessibilityEventI);
                                                                if (z3) {
                                                                    long j12 = ((E) hVar.b(p041q0.o.f4592x)).f4723a;
                                                                    accessibilityEventI.setFromIndex((int) (j12 >> 32));
                                                                    accessibilityEventI.setToIndex((int) (j12 & 4294967295L));
                                                                    z(accessibilityEventI);
                                                                } else {
                                                                    long j13 = ((E) hVar.b(p041q0.o.f4592x)).f4723a;
                                                                    accessibilityEventI.setFromIndex((int) (j13 >> 32));
                                                                    accessibilityEventI.setToIndex((int) (j13 & 4294967295L));
                                                                    z(accessibilityEventI);
                                                                }
                                                            } else {
                                                                i20 = i20;
                                                                jArr3 = jArr3;
                                                                length3 = length3;
                                                                c4 = '\b';
                                                                c6 = c6;
                                                                i7 = i7;
                                                                i8 = i8;
                                                                B(this, x(i20), 2048, 2, 8);
                                                            }
                                                            i9 = i8;
                                                            c6 = c6;
                                                            c2 = c4;
                                                        } else {
                                                            lVar = lVar;
                                                            i20 = i20;
                                                            jArr3 = jArr3;
                                                            length3 = length3;
                                                            i7 = i7;
                                                            i9 = i8;
                                                            rVar5 = p041q0.o.f4592x;
                                                            zA4 = i.a(rVar, rVar5);
                                                            i14 = lVar.f4552g;
                                                            if (zA4) {
                                                                obj7 = linkedHashMap2.get(rVar4);
                                                                if (obj7 == null) {
                                                                    obj7 = null;
                                                                }
                                                                c0325e2 = (C0325e) obj7;
                                                                if (c0325e2 != null) {
                                                                    str2 = str3;
                                                                }
                                                                E e5 = (E) hVar.b(rVar5);
                                                                int iX8 = x(i20);
                                                                long j14 = e5.f4723a;
                                                                c6 = c6;
                                                                c2 = '\b';
                                                                z(i(iX8, Integer.valueOf((int) (j14 >> 32)), Integer.valueOf((int) (j14 & 4294967295L)), Integer.valueOf(str2.length()), J(str2)));
                                                                D(i14);
                                                                i9 = i9;
                                                            } else {
                                                                c6 = c6;
                                                                c2 = '\b';
                                                                if (i.a(rVar, rVar7)) {
                                                                    zA5 = true;
                                                                } else {
                                                                    zA5 = i.a(rVar, p041q0.o.f4584p);
                                                                }
                                                                if (zA5) {
                                                                    t(c0190z);
                                                                    size = arrayList3.size();
                                                                    i15 = 0;
                                                                    while (true) {
                                                                        if (i15 < size) {
                                                                            b3 = null;
                                                                            break;
                                                                        } else {
                                                                            if (((B0) arrayList3.get(i15)).f3299d == i20) {
                                                                                b3 = (B0) arrayList3.get(i15);
                                                                                break;
                                                                            }
                                                                            i15++;
                                                                        }
                                                                    }
                                                                    i.b(b3);
                                                                    obj8 = linkedHashMap2.get(rVar7);
                                                                    if (obj8 == null) {
                                                                        obj8 = null;
                                                                    }
                                                                    b3.f3302h = (f) obj8;
                                                                    obj9 = linkedHashMap2.get(p041q0.o.f4584p);
                                                                    if (obj9 == null) {
                                                                        obj9 = null;
                                                                    }
                                                                    b3.f3303i = (f) obj9;
                                                                    if (b3.f3300e.contains(b3)) {
                                                                        this.f3345d.getSnapshotObserver().a(b3, this.f3344M, new A0(b3, 8, this));
                                                                    }
                                                                } else if (i.a(rVar, p041q0.o.f4579k)) {
                                                                    value = entry.getValue();
                                                                    i.c(value, "null cannot be cast to non-null type kotlin.Boolean");
                                                                    if (((Boolean) value).booleanValue()) {
                                                                        z(h(x(i14), 8));
                                                                    }
                                                                    B(this, x(i14), 2048, 0, 8);
                                                                } else {
                                                                    rVar6 = g.f4536t;
                                                                    if (i.a(rVar, rVar6)) {
                                                                        list3 = (List) hVar.b(rVar6);
                                                                        obj11 = linkedHashMap.get(rVar6);
                                                                        if (obj11 == null) {
                                                                            obj11 = null;
                                                                        }
                                                                        list4 = (List) obj11;
                                                                        if (list4 != null) {
                                                                            linkedHashSet = new LinkedHashSet();
                                                                            if (list3.size() <= 0) {
                                                                                list3.get(0).getClass();
                                                                                throw new ClassCastException();
                                                                            }
                                                                            linkedHashSet2 = new LinkedHashSet();
                                                                            if (list4.size() <= 0) {
                                                                                list4.get(0).getClass();
                                                                                throw new ClassCastException();
                                                                            }
                                                                            if (linkedHashSet.containsAll(linkedHashSet2)) {
                                                                            }
                                                                            z6 = true;
                                                                        } else if (!list3.isEmpty()) {
                                                                            i18 = i9;
                                                                            lVar = lVar;
                                                                            i20 = i20;
                                                                            c5 = c6;
                                                                            i19 = i7;
                                                                            arrayList4 = arrayList4;
                                                                            iArr3 = iArr3;
                                                                            jArr3 = jArr3;
                                                                            length3 = length3;
                                                                            z6 = true;
                                                                        }
                                                                    } else {
                                                                        if (entry.getValue() instanceof p041q0.a) {
                                                                            Object value14 = entry.getValue();
                                                                            i.c(value14, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                                                                            aVar = (p041q0.a) value14;
                                                                            obj10 = linkedHashMap.get((p041q0.r) entry.getKey());
                                                                            if (obj10 == null) {
                                                                                obj10 = null;
                                                                            }
                                                                            if (aVar != obj10) {
                                                                                if (obj10 instanceof p041q0.a) {
                                                                                    aVar2 = (p041q0.a) obj10;
                                                                                    if (i.a(aVar.f4507a, aVar2.f4507a)) {
                                                                                        c cVar7 = aVar2.f4508b;
                                                                                        c cVar8 = aVar.f4508b;
                                                                                        if (cVar8 == null) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            if (!z5) {
                                                                                z6 = false;
                                                                            }
                                                                        }
                                                                        z6 = true;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                i18 = i9;
                                                lVar = lVar;
                                                i20 = i20;
                                                c5 = c6;
                                                i19 = i7;
                                                arrayList4 = arrayList4;
                                                iArr3 = iArr3;
                                                jArr3 = jArr3;
                                                length3 = length3;
                                            }
                                            i9 = i8;
                                            i18 = i9;
                                            lVar = lVar;
                                            i20 = i20;
                                            c5 = c6;
                                            i19 = i7;
                                            arrayList4 = arrayList4;
                                            iArr3 = iArr3;
                                            jArr3 = jArr3;
                                            length3 = length3;
                                        }
                                    }
                                    i9 = i18;
                                    i18 = i9;
                                    lVar = lVar;
                                    i20 = i20;
                                    c5 = c6;
                                    i19 = i7;
                                    arrayList4 = arrayList4;
                                    iArr3 = iArr3;
                                    jArr3 = jArr3;
                                    length3 = length3;
                                }
                            }
                        }
                    } else {
                        i3 = i19;
                        i4 = i18;
                        arrayList2 = arrayList4;
                        iArr2 = iArr3;
                        jArr2 = jArr3;
                        i5 = length3;
                        i6 = i17;
                    }
                    j3 >>= i6;
                    i19 = i3 + 1;
                    sVar2 = sVar;
                    i18 = i4;
                    i17 = i6;
                    arrayList4 = arrayList2;
                    iArr3 = iArr2;
                    jArr3 = jArr2;
                    length3 = i5;
                }
                arrayList = arrayList4;
                iArr = iArr3;
                jArr = jArr3;
                int i30 = length3;
                if (i18 != i17) {
                    return;
                } else {
                    i2 = i30;
                }
            } else {
                arrayList = arrayList4;
                iArr = iArr3;
                jArr = jArr3;
                i2 = length3;
            }
            if (i16 == i2) {
                return;
            }
            i16++;
            sVar2 = sVar;
            length3 = i2;
            arrayList4 = arrayList;
            iArr3 = iArr;
            jArr3 = jArr;
        }
    }

    public final void F(C0190z c0190z, t tVar) {
        h hVarN;
        if (c0190z.A() && !this.f3345d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(c0190z)) {
            C0190z c0190z2 = null;
            if (!c0190z.f3271z.f(8)) {
                c0190z = c0190z.q();
                while (true) {
                    if (c0190z == null) {
                        c0190z = null;
                        break;
                    } else if (c0190z.f3271z.f(8)) {
                        break;
                    } else {
                        c0190z = c0190z.q();
                    }
                }
            }
            if (c0190z == null || (hVarN = c0190z.n()) == null) {
                return;
            }
            if (!hVarN.f4543e) {
                for (C0190z c0190zQ = c0190z.q(); c0190zQ != null; c0190zQ = c0190zQ.q()) {
                    h hVarN2 = c0190zQ.n();
                    if (hVarN2 != null && hVarN2.f4543e) {
                        c0190z2 = c0190zQ;
                        break;
                    }
                }
                if (c0190z2 != null) {
                    c0190z = c0190z2;
                }
            }
            int i2 = c0190z.f3251e;
            if (tVar.a(i2)) {
                B(this, x(i2), 2048, 1, 8);
            }
        }
    }

    public final void G(C0190z c0190z) {
        if (c0190z.A() && !this.f3345d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(c0190z)) {
            int i2 = c0190z.f3251e;
            f fVar = (f) this.f3357q.e(i2);
            f fVar2 = (f) this.f3358r.e(i2);
            if (fVar == null && fVar2 == null) {
                return;
            }
            AccessibilityEvent accessibilityEventH = h(i2, 4096);
            if (fVar != null) {
                accessibilityEventH.setScrollX((int) ((Number) fVar.f4515a.d()).floatValue());
                accessibilityEventH.setMaxScrollX((int) ((Number) fVar.f4516b.d()).floatValue());
            }
            if (fVar2 != null) {
                accessibilityEventH.setScrollY((int) ((Number) fVar2.f4515a.d()).floatValue());
                accessibilityEventH.setMaxScrollY((int) ((Number) fVar2.f4516b.d()).floatValue());
            }
            z(accessibilityEventH);
        }
    }

    public final boolean H(l lVar, int i2, int i3, boolean z2) {
        String strQ;
        h hVar = lVar.f4550d;
        p041q0.r rVar = g.f4523g;
        if (hVar.f4542d.containsKey(rVar) && P.e(lVar)) {
            v1.f fVar = (v1.f) ((p041q0.a) lVar.f4550d.b(rVar)).f4508b;
            if (fVar != null) {
                return ((Boolean) fVar.f(Integer.valueOf(i2), Integer.valueOf(i3), Boolean.valueOf(z2))).booleanValue();
            }
            return false;
        }
        if ((i2 == i3 && i3 == this.f3361u) || (strQ = q(lVar)) == null) {
            return false;
        }
        if (i2 < 0 || i2 != i3 || i3 > strQ.length()) {
            i2 = -1;
        }
        this.f3361u = i2;
        boolean z3 = strQ.length() > 0;
        int i4 = lVar.f4552g;
        z(i(x(i4), z3 ? Integer.valueOf(this.f3361u) : null, z3 ? Integer.valueOf(this.f3361u) : null, z3 ? Integer.valueOf(strQ.length()) : null, strQ));
        D(i4);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00b8 A[EDGE_INSN: B:28:0x00b8->B:29:0x00cc BREAK  A[LOOP:2: B:17:0x0051->B:27:0x00b6]] */
    public final ArrayList I(boolean z2, ArrayList arrayList) {
        int i2 = 1;
        s sVar = p023j.j.f2967a;
        s sVar2 = new s();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            j((l) arrayList.get(i3), arrayList2, sVar2);
        }
        ArrayList arrayList3 = new ArrayList();
        int iX = m.X(arrayList2);
        if (iX >= 0) {
            int i4 = 0;
            while (true) {
                l lVar = (l) arrayList2.get(i4);
                if (i4 == 0) {
                    arrayList3.add(new p025j1.f(lVar.f(), m.Z(lVar)));
                    break;
                }
                d dVarF = lVar.f();
                d dVarF2 = lVar.f();
                float f = dVarF.f1684b;
                float f2 = dVarF2.f1686d;
                boolean z3 = f >= f2;
                int iX2 = m.X(arrayList3);
                if (iX2 < 0) {
                    arrayList3.add(new p025j1.f(lVar.f(), m.Z(lVar)));
                    break;
                }
                int i5 = 0;
                while (true) {
                    d dVar = (d) ((p025j1.f) arrayList3.get(i5)).f3275d;
                    float f3 = dVar.f1684b;
                    float f4 = dVar.f1686d;
                    boolean z4 = f3 >= f4;
                    if (!z3 && !z4 && Math.max(f, f3) < Math.min(f2, f4)) {
                        arrayList3.set(i5, new p025j1.f(new d(Math.max(dVar.f1683a, 0.0f), Math.max(dVar.f1684b, f), Math.min(dVar.f1685c, Float.POSITIVE_INFINITY), Math.min(f4, f2)), ((p025j1.f) arrayList3.get(i5)).f3276e));
                        ((List) ((p025j1.f) arrayList3.get(i5)).f3276e).add(lVar);
                        break;
                    }
                    if (i5 == iX2) {
                        arrayList3.add(new p025j1.f(lVar.f(), m.Z(lVar)));
                        break;
                    }
                    i5++;
                }
                if (i4 == iX) {
                    break;
                }
                i4++;
            }
        }
        p028k1.q.c0(arrayList3, D.f3308d);
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        for (int i6 = 0; i6 < size2; i6++) {
            p025j1.f fVar = (p025j1.f) arrayList3.get(i6);
            p028k1.q.c0((List) fVar.f3276e, new H(i2, new H(z2 ? D.f3307c : D.f3306b)));
            arrayList4.addAll((Collection) fVar.f3276e);
        }
        p028k1.q.c0(arrayList4, new C0035s(3));
        int size3 = 0;
        while (size3 <= m.X(arrayList4)) {
            List list = (List) sVar2.e(((l) arrayList4.get(size3)).f4552g);
            if (list != null) {
                if (s((l) arrayList4.get(size3))) {
                    size3++;
                } else {
                    arrayList4.remove(size3);
                }
                arrayList4.addAll(size3, list);
                size3 += list.size();
            } else {
                size3++;
            }
        }
        return arrayList4;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0062  */
    /* JADX WARN: Code duplicated, block: B:20:0x006d  */
    /* JADX WARN: Code duplicated, block: B:23:0x007a  */
    /* JADX WARN: Code duplicated, block: B:28:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0093 A[LOOP:0: B:5:0x001d->B:29:0x0093, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:91:0x009c A[EDGE_INSN: B:91:0x009c->B:30:0x009c BREAK  A[LOOP:0: B:5:0x001d->B:29:0x0093], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v19, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [k0.J] */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r29v0, types: [k0.J] */
    public final void K() {
        ?? r13;
        long[] jArr;
        int[] iArr;
        long[] jArr2;
        int i2;
        int i3;
        int[] iArr2;
        int iNumberOfTrailingZeros;
        C0 c2;
        t tVar = new t();
        t tVar2 = this.f3333B;
        int[] iArr3 = tVar2.f2991b;
        long[] jArr3 = tVar2.f2990a;
        int length = jArr3.length - 2;
        s sVar = this.f3339H;
        char c3 = 7;
        long j2 = -9187201950435737472L;
        int i4 = 8;
        if (length >= 0) {
            int i5 = 0;
            while (true) {
                long j3 = jArr3[i5];
                if ((((~j3) << c3) & j3 & j2) != j2) {
                    int i6 = 8 - ((~(i5 - length)) >>> 31);
                    for (int i7 = 0; i7 < i6; i7++) {
                        if ((j3 & 255) < 128) {
                            int i8 = iArr3[(i5 << 3) + i7];
                            D0 d1 = (D0) m().e(i8);
                            Object obj = null;
                            l lVar = d1 != null ? d1.f3310a : null;
                            if (lVar == null) {
                                tVar.a(i8);
                                c2 = (C0) sVar.e(i8);
                                if (c2 != null) {
                                    Object obj2 = c2.f3304a.f4542d.get(p041q0.o.f4573d);
                                    obj = (String) (obj2 != null ? obj2 : null);
                                }
                                C(i8, 32, obj);
                            } else if (!lVar.f4550d.f4542d.containsKey(p041q0.o.f4573d)) {
                                tVar.a(i8);
                                c2 = (C0) sVar.e(i8);
                                if (c2 != null) {
                                    Object obj3 = c2.f3304a.f4542d.get(p041q0.o.f4573d);
                                    obj = (String) (obj3 != null ? obj3 : null);
                                }
                                C(i8, 32, obj);
                            }
                        }
                        j3 >>= 8;
                    }
                    if (i6 != 8) {
                        break;
                    }
                    if (i5 != length) {
                        break;
                    }
                    i5++;
                    c3 = 7;
                    j2 = -9187201950435737472L;
                } else if (i5 != length) {
                    break;
                    break;
                } else {
                    i5++;
                    c3 = 7;
                    j2 = -9187201950435737472L;
                }
            }
        }
        int[] iArr4 = tVar.f2991b;
        long[] jArr4 = tVar.f2990a;
        int length2 = jArr4.length - 2;
        if (length2 >= 0) {
            int i9 = 0;
            while (true) {
                long j4 = jArr4[i9];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i10 = 8 - ((~(i9 - length2)) >>> 31);
                    int i11 = 0;
                    while (i11 < i10) {
                        if ((j4 & 255) < 128) {
                            int i12 = iArr4[(i9 << 3) + i11];
                            int iHashCode = Integer.hashCode(i12) * (-862048943);
                            int i13 = iHashCode ^ (iHashCode << 16);
                            int i14 = i13 & 127;
                            int i15 = tVar2.f2992c;
                            int i16 = (i13 >>> 7) & i15;
                            int i17 = 0;
                            while (true) {
                                long[] jArr5 = tVar2.f2990a;
                                int i18 = i16 >> 3;
                                jArr2 = jArr4;
                                int i19 = (i16 & 7) << 3;
                                long j5 = (jArr5[i18] >>> i19) | ((jArr5[i18 + 1] << (64 - i19)) & ((-i19) >> 63));
                                iArr2 = iArr4;
                                i2 = length2;
                                long j6 = (((long) i14) * 72340172838076673L) ^ j5;
                                long j7 = (j6 - 72340172838076673L) & (~j6) & (-9187201950435737472L);
                                while (j7 != 0) {
                                    iNumberOfTrailingZeros = (i16 + (Long.numberOfTrailingZeros(j7) >> 3)) & i15;
                                    int i20 = i14;
                                    if (tVar2.f2991b[iNumberOfTrailingZeros] == i12) {
                                        break;
                                    }
                                    j7 &= j7 - 1;
                                    i14 = i20;
                                }
                                int i21 = i14;
                                if ((j5 & ((~j5) << 6) & (-9187201950435737472L)) != 0) {
                                    iNumberOfTrailingZeros = -1;
                                    break;
                                }
                                i17 += 8;
                                i16 = (i16 + i17) & i15;
                                iArr4 = iArr2;
                                length2 = i2;
                                jArr4 = jArr2;
                                i14 = i21;
                            }
                            int i22 = iNumberOfTrailingZeros;
                            if (i22 >= 0) {
                                tVar2.f(i22);
                            }
                            i3 = 8;
                        } else {
                            jArr2 = jArr4;
                            i2 = length2;
                            i3 = i4;
                            iArr2 = iArr4;
                        }
                        j4 >>= i3;
                        i11++;
                        iArr4 = iArr2;
                        length2 = i2;
                        jArr4 = jArr2;
                        i4 = i3;
                    }
                    jArr = jArr4;
                    int i23 = length2;
                    int i24 = i4;
                    iArr = iArr4;
                    if (i10 != i24) {
                        break;
                    } else {
                        length2 = i23;
                    }
                } else {
                    jArr = jArr4;
                    iArr = iArr4;
                }
                if (i9 == length2) {
                    break;
                }
                i9++;
                iArr4 = iArr;
                jArr4 = jArr;
                i4 = 8;
            }
        }
        sVar.a();
        s sVarM = m();
        int[] iArr5 = sVarM.f2986b;
        Object[] objArr = sVarM.f2987c;
        long[] jArr6 = sVarM.f2985a;
        int length3 = jArr6.length - 2;
        if (length3 >= 0) {
            int i25 = 0;
            while (true) {
                long j8 = jArr6[i25];
                if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i26 = 8 - ((~(i25 - length3)) >>> 31);
                    for (int i27 = 0; i27 < i26; i27++) {
                        if ((j8 & 255) < 128) {
                            int i28 = (i25 << 3) + i27;
                            int i29 = iArr5[i28];
                            D0 d2 = (D0) objArr[i28];
                            h hVar = d2.f3310a.f4550d;
                            p041q0.r rVar = p041q0.o.f4573d;
                            boolean zContainsKey = hVar.f4542d.containsKey(rVar);
                            l lVar2 = d2.f3310a;
                            if (zContainsKey && tVar2.a(i29)) {
                                C(i29, 16, (String) lVar2.f4550d.b(rVar));
                            }
                            sVar.h(i29, new C0(lVar2, m()));
                        }
                        j8 >>= 8;
                    }
                    r13 = this;
                    r13 = r13;
                    if (i26 != 8) {
                        break;
                    }
                } else {
                    r13 = this;
                }
                if (i25 == length3) {
                    break;
                } else {
                    i25++;
                }
            }
        } else {
            r13 = this;
        }
        r13.f3340I = new C0(r13.f3345d.getSemanticsOwner().a(), m());
    }

    @Override // R0.b
    public final A0.i a(View view) {
        return this.f3353m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i2, j jVar, String str, Bundle bundle) {
        l lVar;
        d dVar;
        RectF rectF;
        d dVarD;
        D0 d1 = (D0) m().e(i2);
        if (d1 == null || (lVar = d1.f3310a) == null) {
            return;
        }
        String strQ = q(lVar);
        boolean zA = i.a(str, this.f3336E);
        AccessibilityNodeInfo accessibilityNodeInfo = jVar.f1628a;
        if (zA) {
            int iE = this.f3334C.e(i2);
            if (iE != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iE);
                return;
            }
            return;
        }
        if (i.a(str, this.f3337F)) {
            int iE2 = this.f3335D.e(i2);
            if (iE2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iE2);
                return;
            }
            return;
        }
        p041q0.r rVar = g.f4518a;
        h hVar = lVar.f4550d;
        LinkedHashMap linkedHashMap = hVar.f4542d;
        X x2 = null;
        if (!linkedHashMap.containsKey(rVar) || bundle == null || !i.a(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            p041q0.r rVar2 = p041q0.o.f4587s;
            if (!linkedHashMap.containsKey(rVar2) || bundle == null || !i.a(str, "androidx.compose.ui.semantics.testTag")) {
                if (i.a(str, "androidx.compose.ui.semantics.id")) {
                    accessibilityNodeInfo.getExtras().putInt(str, lVar.f4552g);
                    return;
                }
                return;
            } else {
                Object obj = linkedHashMap.get(rVar2);
                String str2 = (String) (obj == null ? null : obj);
                if (str2 != null) {
                    accessibilityNodeInfo.getExtras().putCharSequence(str, str2);
                    return;
                }
                return;
            }
        }
        int i3 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
        int i4 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
        if (i4 > 0 && i3 >= 0) {
            if (i3 < (strQ != null ? strQ.length() : Integer.MAX_VALUE)) {
                C cJ = P.j(hVar);
                if (cJ == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                int i5 = 0;
                while (i5 < i4) {
                    int i6 = i3 + i5;
                    if (i6 >= cJ.f4712a.f4703a.f4747a.length()) {
                        arrayList.add(x2);
                    } else {
                        d dVarB = cJ.b(i6);
                        X xC = lVar.c();
                        long jN = 0;
                        if (xC != null) {
                            if (!xC.C0().f1557p) {
                                xC = x2;
                            }
                            if (xC != null) {
                                jN = xC.n(0L);
                            }
                        }
                        d dVarF = dVarB.f(jN);
                        d dVarE = lVar.e();
                        if (dVarF.f1685c <= dVarE.f1683a || dVarE.f1685c <= dVarF.f1683a || dVarF.f1686d <= dVarE.f1684b || dVarE.f1686d <= dVarF.f1684b) {
                            dVar = x2;
                        } else {
                            dVarD = dVarF.d(dVarE);
                        }
                        if (dVar != 0) {
                            dVar = dVarD;
                            long jB = p000a.a.b(dVar.f1683a, dVar.f1684b);
                            C0234w c0234w = this.f3345d;
                            long jR = c0234w.r(jB);
                            long jR2 = c0234w.r(p000a.a.b(dVar.f1685c, dVar.f1686d));
                            rectF = new RectF(U.c.d(jR), U.c.e(jR), U.c.d(jR2), U.c.e(jR2));
                        } else {
                            dVar = dVarD;
                            rectF = null;
                        }
                        arrayList.add(rectF);
                    }
                    i5++;
                    x2 = null;
                }
                accessibilityNodeInfo.getExtras().putParcelableArray(str, (Parcelable[]) arrayList.toArray(new RectF[0]));
                return;
            }
        }
        Log.e("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
    }

    public final Rect d(D0 d1) {
        Rect rect = d1.f3311b;
        long jB = p000a.a.b(rect.left, rect.top);
        C0234w c0234w = this.f3345d;
        long jR = c0234w.r(jB);
        long jR2 = c0234w.r(p000a.a.b(rect.right, rect.bottom));
        return new Rect((int) Math.floor(U.c.d(jR)), (int) Math.floor(U.c.e(jR)), (int) Math.ceil(U.c.d(jR2)), (int) Math.ceil(U.c.e(jR2)));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x006d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0078 A[Catch: all -> 0x0097, TRY_LEAVE, TryCatch #1 {all -> 0x0097, blocks: (B:24:0x005e, B:28:0x0070, B:30:0x0078, B:33:0x0083, B:35:0x0088, B:38:0x009b, B:40:0x00a2, B:41:0x00ab, B:23:0x004f), top: B:50:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0083 A[Catch: all -> 0x0097, TRY_ENTER, TryCatch #1 {all -> 0x0097, blocks: (B:24:0x005e, B:28:0x0070, B:30:0x0078, B:33:0x0083, B:35:0x0088, B:38:0x009b, B:40:0x00a2, B:41:0x00ab, B:23:0x004f), top: B:50:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0088 A[Catch: all -> 0x0097, LOOP:0: B:34:0x0086->B:35:0x0088, LOOP_END, TryCatch #1 {all -> 0x0097, blocks: (B:24:0x005e, B:28:0x0070, B:30:0x0078, B:33:0x0083, B:35:0x0088, B:38:0x009b, B:40:0x00a2, B:41:0x00ab, B:23:0x004f), top: B:50:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00a2 A[Catch: all -> 0x0097, TryCatch #1 {all -> 0x0097, blocks: (B:24:0x005e, B:28:0x0070, B:30:0x0078, B:33:0x0083, B:35:0x0088, B:38:0x009b, B:40:0x00a2, B:41:0x00ab, B:23:0x004f), top: B:50:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object e(p1.c r11) {
        /*
            Method dump skipped, instruction units count: 217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p027k0.J.e(p1.c):java.lang.Object");
    }

    public final boolean f(boolean z2, int i2, long j2) {
        p041q0.r rVar;
        long[] jArr;
        Object[] objArr;
        int i3;
        int i4 = 0;
        if (!i.a(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            return false;
        }
        s sVarM = m();
        if (!U.c.b(j2, 9205357640488583168L) && U.c.f(j2)) {
            if (z2) {
                rVar = p041q0.o.f4584p;
            } else {
                if (z2) {
                    throw new C0068o();
                }
                rVar = p041q0.o.f4583o;
            }
            Object[] objArr2 = sVarM.f2987c;
            long[] jArr2 = sVarM.f2985a;
            int length = jArr2.length - 2;
            if (length >= 0) {
                int i5 = 0;
                boolean z3 = false;
                while (true) {
                    long j3 = jArr2[i5];
                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i6 = 8;
                        int i7 = 8 - ((~(i5 - length)) >>> 31);
                        int i8 = i4;
                        while (i8 < i7) {
                            if ((j3 & 255) < 128) {
                                D0 d1 = (D0) objArr2[(i5 << 3) + i8];
                                Rect rect = d1.f3311b;
                                float f = rect.left;
                                float f2 = rect.top;
                                float f3 = rect.right;
                                float f4 = rect.bottom;
                                if (U.c.d(j2) >= f && U.c.d(j2) < f3 && U.c.e(j2) >= f2 && U.c.e(j2) < f4) {
                                    Object obj = d1.f3310a.f4550d.f4542d.get(rVar);
                                    if (obj == null) {
                                        obj = null;
                                    }
                                    f fVar = (f) obj;
                                    if (fVar != null) {
                                        boolean z4 = fVar.f4517c;
                                        int i9 = z4 ? -i2 : i2;
                                        if (i2 == 0 && z4) {
                                            i9 = -1;
                                        }
                                        j0 j0Var = fVar.f4515a;
                                        if (i9 >= 0 ? ((Number) j0Var.d()).floatValue() < ((Number) fVar.f4516b.d()).floatValue() : ((Number) j0Var.d()).floatValue() > 0.0f) {
                                            z3 = true;
                                        }
                                    }
                                }
                                i3 = 8;
                            } else {
                                i3 = i6;
                            }
                            j3 >>= i3;
                            i8++;
                            i6 = i3;
                            jArr2 = jArr2;
                            objArr2 = objArr2;
                        }
                        jArr = jArr2;
                        objArr = objArr2;
                        if (i7 != i6) {
                            break;
                        }
                    } else {
                        jArr = jArr2;
                        objArr = objArr2;
                    }
                    if (i5 == length) {
                        break;
                    }
                    i5++;
                    jArr2 = jArr;
                    objArr2 = objArr;
                    i4 = 0;
                }
                return z3;
            }
        }
        return false;
    }

    public final void g() {
        Trace.beginSection("sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (r()) {
                y(this.f3345d.getSemanticsOwner().a(), this.f3340I);
            }
            Trace.endSection();
            Trace.beginSection("sendSemanticsPropertyChangeEvents");
            try {
                E(m());
                Trace.endSection();
                Trace.beginSection("updateSemanticsNodesCopyAndPanes");
                try {
                    K();
                } finally {
                    Trace.endSection();
                }
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public final AccessibilityEvent h(int i2, int i3) {
        D0 d1;
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i3);
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName("android.view.View");
        C0234w c0234w = this.f3345d;
        accessibilityEventObtain.setPackageName(c0234w.getContext().getPackageName());
        accessibilityEventObtain.setSource(c0234w, i2);
        if (r() && (d1 = (D0) m().e(i2)) != null) {
            accessibilityEventObtain.setPassword(d1.f3310a.f4550d.f4542d.containsKey(p041q0.o.f4566A));
        }
        return accessibilityEventObtain;
    }

    public final AccessibilityEvent i(int i2, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent accessibilityEventH = h(i2, 8192);
        if (num != null) {
            accessibilityEventH.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            accessibilityEventH.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            accessibilityEventH.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            accessibilityEventH.getText().add(charSequence);
        }
        return accessibilityEventH;
    }

    public final void j(l lVar, ArrayList arrayList, s sVar) {
        boolean zF = P.f(lVar);
        Object obj = lVar.f4550d.f4542d.get(p041q0.o.f4580l);
        if (obj == null) {
            obj = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i2 = lVar.f4552g;
        if ((zBooleanValue || s(lVar)) && m().c(i2)) {
            arrayList.add(lVar);
        }
        if (zBooleanValue) {
            sVar.h(i2, I(zF, p028k1.l.v0(l.h(lVar, false, 7))));
            return;
        }
        List listH = l.h(lVar, false, 7);
        int size = listH.size();
        for (int i3 = 0; i3 < size; i3++) {
            j((l) listH.get(i3), arrayList, sVar);
        }
    }

    public final int k(l lVar) {
        h hVar = lVar.f4550d;
        if (!hVar.f4542d.containsKey(p041q0.o.f4570a)) {
            p041q0.r rVar = p041q0.o.f4592x;
            h hVar2 = lVar.f4550d;
            if (hVar2.f4542d.containsKey(rVar)) {
                return (int) (((E) hVar2.b(rVar)).f4723a & 4294967295L);
            }
        }
        return this.f3361u;
    }

    public final int l(l lVar) {
        h hVar = lVar.f4550d;
        if (!hVar.f4542d.containsKey(p041q0.o.f4570a)) {
            p041q0.r rVar = p041q0.o.f4592x;
            h hVar2 = lVar.f4550d;
            if (hVar2.f4542d.containsKey(rVar)) {
                return (int) (((E) hVar2.b(rVar)).f4723a >> 32);
            }
        }
        return this.f3361u;
    }

    public final s m() {
        if (this.f3365y) {
            this.f3365y = false;
            this.f3332A = P.h(this.f3345d.getSemanticsOwner());
            if (r()) {
                q qVar = this.f3334C;
                qVar.a();
                q qVar2 = this.f3335D;
                qVar2.a();
                D0 d1 = (D0) m().e(-1);
                l lVar = d1 != null ? d1.f3310a : null;
                i.b(lVar);
                ArrayList arrayListI = I(P.f(lVar), m.Z(lVar));
                int iX = m.X(arrayListI);
                int i2 = 1;
                if (1 <= iX) {
                    while (true) {
                        int i3 = ((l) arrayListI.get(i2 - 1)).f4552g;
                        int i4 = ((l) arrayListI.get(i2)).f4552g;
                        qVar.g(i3, i4);
                        qVar2.g(i4, i3);
                        if (i2 == iX) {
                            break;
                        }
                        i2++;
                    }
                }
            }
        }
        return this.f3332A;
    }

    public final String o(l lVar) {
        Object string = lVar.f4550d.f4542d.get(p041q0.o.f4571b);
        String string2 = null;
        if (string == null) {
            string = null;
        }
        p041q0.r rVar = p041q0.o.f4594z;
        h hVar = lVar.f4550d;
        LinkedHashMap linkedHashMap = hVar.f4542d;
        Object obj = linkedHashMap.get(rVar);
        if (obj == null) {
            obj = null;
        }
        p043r0.a aVar = (p043r0.a) obj;
        Object obj2 = linkedHashMap.get(p041q0.o.f4586r);
        if (obj2 == null) {
            obj2 = null;
        }
        e eVar = (e) obj2;
        C0234w c0234w = this.f3345d;
        if (aVar != null) {
            int iOrdinal = aVar.ordinal();
            if (iOrdinal == 0) {
                if ((eVar == null ? false : e.a(eVar.f4514a, 2)) && string == null) {
                    string = c0234w.getContext().getResources().getString(R.string.state_on);
                }
            } else if (iOrdinal == 1) {
                if ((eVar == null ? false : e.a(eVar.f4514a, 2)) && string == null) {
                    string = c0234w.getContext().getResources().getString(R.string.state_off);
                }
            } else if (iOrdinal == 2 && string == null) {
                string = c0234w.getContext().getResources().getString(R.string.indeterminate);
            }
        }
        Object obj3 = linkedHashMap.get(p041q0.o.f4593y);
        if (obj3 == null) {
            obj3 = null;
        }
        Boolean bool = (Boolean) obj3;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if (!(eVar == null ? false : e.a(eVar.f4514a, 4)) && string == null) {
                string = zBooleanValue ? c0234w.getContext().getResources().getString(R.string.selected) : c0234w.getContext().getResources().getString(R.string.not_selected);
            }
        }
        Object obj4 = linkedHashMap.get(p041q0.o.f4572c);
        if (obj4 == null) {
            obj4 = null;
        }
        p041q0.d dVar = (p041q0.d) obj4;
        if (dVar != null) {
            if (dVar != p041q0.d.f4511c) {
                if (string == null) {
                    string = c0234w.getContext().getResources().getString(R.string.template_percent, 0);
                }
            } else if (string == null) {
                string = c0234w.getContext().getResources().getString(R.string.in_progress);
            }
        }
        p041q0.r rVar2 = p041q0.o.f4591w;
        if (linkedHashMap.containsKey(rVar2)) {
            h hVarI = new l(lVar.f4547a, true, lVar.f4549c, hVar).i();
            p041q0.r rVar3 = p041q0.o.f4570a;
            LinkedHashMap linkedHashMap2 = hVarI.f4542d;
            Object obj5 = linkedHashMap2.get(rVar3);
            if (obj5 == null) {
                obj5 = null;
            }
            Collection collection = (Collection) obj5;
            if (collection == null || collection.isEmpty()) {
                Object obj6 = linkedHashMap2.get(p041q0.o.f4588t);
                if (obj6 == null) {
                    obj6 = null;
                }
                Collection collection2 = (Collection) obj6;
                if (collection2 == null || collection2.isEmpty()) {
                    Object obj7 = linkedHashMap2.get(rVar2);
                    if (obj7 == null) {
                        obj7 = null;
                    }
                    CharSequence charSequence = (CharSequence) obj7;
                    if (charSequence == null || charSequence.length() == 0) {
                        string2 = c0234w.getContext().getResources().getString(R.string.state_empty);
                    }
                }
            }
            string = string2;
        }
        return (String) string;
    }

    public final boolean r() {
        return this.f3347g.isEnabled() && !this.f3351k.isEmpty();
    }

    public final boolean s(l lVar) {
        Object obj = lVar.f4550d.f4542d.get(p041q0.o.f4570a);
        if (obj == null) {
            obj = null;
        }
        List list = (List) obj;
        boolean z2 = ((list != null ? (String) p028k1.l.h0(list) : null) == null && p(lVar) == null && o(lVar) == null && !n(lVar)) ? false : true;
        if (P.o(lVar)) {
            if (lVar.f4550d.f4543e) {
                return true;
            }
            if (lVar.m() && z2) {
                return true;
            }
        }
        return false;
    }

    public final void t(C0190z c0190z) {
        if (this.f3363w.add(c0190z)) {
            this.f3364x.x(p025j1.l.f3281a);
        }
    }

    public final int x(int i2) {
        if (i2 == this.f3345d.getSemanticsOwner().a().f4552g) {
            return -1;
        }
        return i2;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0088 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x008a A[LOOP:1: B:16:0x004d->B:29:0x008a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x008c A[EDGE_INSN: B:43:0x008c->B:30:0x008c BREAK  A[LOOP:1: B:16:0x004d->B:29:0x008a], SYNTHETIC] */
    public final void y(l lVar, C0 c2) {
        int[] iArr = p023j.k.f2968a;
        t tVar = new t();
        List listH = l.h(lVar, true, 4);
        int size = listH.size();
        int i2 = 0;
        while (true) {
            C0190z c0190z = lVar.f4549c;
            if (i2 >= size) {
                t tVar2 = c2.f3305b;
                int[] iArr2 = tVar2.f2991b;
                long[] jArr = tVar2.f2990a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    while (true) {
                        long j2 = jArr[i3];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i3 != length) {
                                break;
                                break;
                            }
                            i3++;
                        } else {
                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                            for (int i5 = 0; i5 < i4; i5++) {
                                if ((j2 & 255) < 128 && !tVar.c(iArr2[(i3 << 3) + i5])) {
                                    t(c0190z);
                                    return;
                                }
                                j2 >>= 8;
                            }
                            if (i4 != 8) {
                                break;
                            } else if (i3 != length) {
                                break;
                            } else {
                                i3++;
                            }
                        }
                    }
                }
                List listH2 = l.h(lVar, true, 4);
                int size2 = listH2.size();
                for (int i6 = 0; i6 < size2; i6++) {
                    l lVar2 = (l) listH2.get(i6);
                    if (m().b(lVar2.f4552g)) {
                        Object objE = this.f3339H.e(lVar2.f4552g);
                        i.b(objE);
                        y(lVar2, (C0) objE);
                    }
                }
                return;
            }
            l lVar3 = (l) listH.get(i2);
            if (m().b(lVar3.f4552g)) {
                t tVar3 = c2.f3305b;
                int i7 = lVar3.f4552g;
                if (!tVar3.c(i7)) {
                    t(c0190z);
                    return;
                }
                tVar.a(i7);
            }
            i2++;
        }
    }

    public final boolean z(AccessibilityEvent accessibilityEvent) {
        if (!r()) {
            return false;
        }
        if (accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 32768) {
            this.f3356p = true;
        }
        try {
            return ((Boolean) this.f.j(accessibilityEvent)).booleanValue();
        } finally {
            this.f3356p = false;
        }
    }
}
