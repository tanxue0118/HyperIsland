package p027k0;

import A0.g;
import A0.i;
import A0.o;
import C.AbstractC0026n;
import D0.c;
import E0.b;
import F1.C0068o;
import H0.k;
import S0.f;
import S0.j;
import V.AbstractC0106m;
import V.q;
import android.content.ClipDescription;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ClickableSpan;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TtsSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.lifecycle.EnumC0122o;
import androidx.lifecycle.v;
import com.subwayisland.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.WeakHashMap;
import p000a.a;
import p023j.E;
import p023j.I;
import p023j.y;
import p024j0.C0190z;
import p028k1.t;
import p041q0.d;
import p041q0.e;
import p041q0.h;
import p041q0.l;
import p041q0.p;
import p041q0.r;
import p045s0.AbstractC0326f;
import p045s0.C0324d;
import p045s0.C0325e;
import p045s0.G;
import p045s0.H;
import p045s0.z;

/* JADX INFO: loaded from: classes.dex */
public final class C extends i {
    public final /* synthetic */ J f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(J j2) {
        super(11);
        this.f = j2;
    }

    @Override // A0.i
    public final void o(int i2, j jVar, String str, Bundle bundle) {
        this.f.c(i2, jVar, str, bundle);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    /* JADX WARN: Code duplicated, block: B:295:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:308:0x05f4  */
    /* JADX WARN: Code duplicated, block: B:391:0x074e  */
    /* JADX WARN: Code duplicated, block: B:392:0x0750  */
    /* JADX WARN: Code duplicated, block: B:394:0x075a  */
    /* JADX WARN: Code duplicated, block: B:397:0x0767 A[LOOP:9: B:393:0x0758->B:397:0x0767, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:400:0x076f  */
    /* JADX WARN: Code duplicated, block: B:402:0x0775  */
    /* JADX WARN: Code duplicated, block: B:404:0x077f  */
    /* JADX WARN: Code duplicated, block: B:406:0x0787  */
    /* JADX WARN: Code duplicated, block: B:498:0x0992  */
    /* JADX WARN: Code duplicated, block: B:528:0x0a11  */
    /* JADX WARN: Code duplicated, block: B:563:0x0a9a  */
    /* JADX WARN: Code duplicated, block: B:613:0x0bfb  */
    /* JADX WARN: Code duplicated, block: B:665:0x076c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:666:0x076d A[EDGE_INSN: B:666:0x076d->B:399:0x076d BREAK  A[LOOP:9: B:393:0x0758->B:397:0x0767], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [k1.t] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v101, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v102, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v89 */
    /* JADX WARN: Type inference failed for: r3v90, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v91 */
    /* JADX WARN: Type inference failed for: r3v92, types: [java.util.List] */
    @Override // A0.i
    public final j p(int i2) {
        C0234w c0234w;
        j jVar;
        AccessibilityNodeInfo accessibilityNodeInfo;
        l lVar;
        h hVar;
        SpannableString spannableString;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        j jVar2;
        int i3;
        C0234w c0234w2;
        k kVarQ;
        boolean z2;
        boolean z3;
        int i4;
        C0217n c0217n;
        C0190z c0190zQ;
        h hVarN;
        boolean zA;
        Object obj;
        boolean z4;
        boolean z5;
        boolean zBooleanValue;
        ?? arrayList;
        ?? arrayList2;
        o oVar;
        int i5;
        int i6;
        v vVarA;
        boolean z6 = true;
        J j2 = this.f;
        C0234w c0234w3 = j2.f3345d;
        C0213l viewTreeOwners = c0234w3.getViewTreeOwners();
        if (((viewTreeOwners == null || (vVarA = viewTreeOwners.f3534a.a()) == null) ? null : vVarA.f2266c) == EnumC0122o.f2256d) {
            i3 = i2;
            jVar2 = null;
        } else {
            AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
            j jVar3 = new j(accessibilityNodeInfoObtain);
            AccessibilityNodeInfo accessibilityNodeInfo3 = jVar3.f1628a;
            D0 d1 = (D0) j2.m().e(i2);
            if (d1 == null) {
                i3 = i2;
                jVar2 = null;
            } else {
                l lVar2 = d1.f3310a;
                if (i2 == -1) {
                    Object parentForAccessibility = c0234w3.getParentForAccessibility();
                    View view = parentForAccessibility instanceof View ? (View) parentForAccessibility : null;
                    jVar3.f1629b = -1;
                    accessibilityNodeInfoObtain.setParent(view);
                } else {
                    l lVarJ = lVar2.j();
                    Integer numValueOf = lVarJ != null ? Integer.valueOf(lVarJ.f4552g) : null;
                    if (numValueOf == null) {
                        a.U("semanticsNode " + i2 + " has null parent");
                        throw null;
                    }
                    int iIntValue = numValueOf.intValue();
                    if (iIntValue == c0234w3.getSemanticsOwner().a().f4552g) {
                        iIntValue = -1;
                    }
                    jVar3.f1629b = iIntValue;
                    accessibilityNodeInfoObtain.setParent(c0234w3, iIntValue);
                }
                jVar3.f1630c = i2;
                accessibilityNodeInfoObtain.setSource(c0234w3, i2);
                accessibilityNodeInfoObtain.setBoundsInScreen(j2.d(d1));
                jVar3.f("android.view.View");
                if (lVar2.f4550d.f4542d.containsKey(p041q0.o.f4591w)) {
                    jVar3.f("android.widget.EditText");
                }
                r rVar = p041q0.o.f4588t;
                h hVar2 = lVar2.f4550d;
                LinkedHashMap linkedHashMap = hVar2.f4542d;
                if (linkedHashMap.containsKey(rVar)) {
                    jVar3.f("android.widget.TextView");
                }
                Object obj2 = linkedHashMap.get(p041q0.o.f4586r);
                if (obj2 == null) {
                    obj2 = null;
                }
                e eVar = (e) obj2;
                if (eVar != null && (lVar2.f4551e || l.h(lVar2, true, 4).isEmpty())) {
                    int i7 = eVar.f4514a;
                    if (e.a(i7, 4)) {
                        accessibilityNodeInfoObtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", c0234w3.getContext().getResources().getString(R.string.tab));
                    } else if (e.a(i7, 2)) {
                        accessibilityNodeInfoObtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", c0234w3.getContext().getResources().getString(R.string.switch_role));
                    } else {
                        String strS = P.s(i7);
                        if (!e.a(i7, 5) || lVar2.m() || hVar2.f4543e) {
                            jVar3.f(strS);
                        }
                    }
                }
                accessibilityNodeInfoObtain.setPackageName(c0234w3.getContext().getPackageName());
                accessibilityNodeInfoObtain.setImportantForAccessibility(P.l(lVar2));
                List listH = l.h(lVar2, true, 4);
                int size = listH.size();
                int i8 = 0;
                while (i8 < size) {
                    l lVar3 = (l) listH.get(i8);
                    if (j2.m().b(lVar3.f4552g)) {
                        k kVar = c0234w3.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(lVar3.f4549c);
                        int i9 = lVar3.f4552g;
                        if (i9 != -1) {
                            if (kVar != null) {
                                accessibilityNodeInfoObtain.addChild(kVar);
                            } else {
                                accessibilityNodeInfoObtain.addChild(c0234w3, i9);
                            }
                        }
                    }
                    i8++;
                    z6 = true;
                }
                boolean z7 = z6;
                if (i2 == j2.f3354n) {
                    accessibilityNodeInfo3.setAccessibilityFocused(z7);
                    jVar3.a(S0.e.f1620d);
                } else {
                    accessibilityNodeInfo3.setAccessibilityFocused(false);
                    jVar3.a(S0.e.f1619c);
                }
                C0325e c0325eP = J.p(lVar2);
                if (c0325eP != null) {
                    c0234w3.getFontFamilyResolver();
                    b density = c0234w3.getDensity();
                    String str = c0325eP.f4747a;
                    SpannableString spannableString2 = new SpannableString(str);
                    List list = c0325eP.f4748b;
                    if (list != null) {
                        int size2 = list.size();
                        int i10 = 0;
                        while (i10 < size2) {
                            List list2 = list;
                            C0324d c0324d = (C0324d) list.get(i10);
                            int i11 = size2;
                            z zVar = (z) c0324d.f4743a;
                            C0234w c0234w4 = c0234w3;
                            j jVar4 = jVar3;
                            AccessibilityNodeInfo accessibilityNodeInfo4 = accessibilityNodeInfo3;
                            long jA = zVar.f4864a.a();
                            D0.k cVar = zVar.f4864a;
                            l lVar4 = lVar2;
                            h hVar3 = hVar2;
                            if (!q.c(jA, cVar.a())) {
                                cVar = jA != 16 ? new c(jA) : D0.j.f668a;
                            }
                            long jA2 = cVar.a();
                            int i12 = c0324d.f4744b;
                            int i13 = c0324d.f4745c;
                            a.N(spannableString2, jA2, i12, i13);
                            a.O(spannableString2, zVar.f4865b, density, i12, i13);
                            p055x0.l lVar5 = zVar.f4866c;
                            p055x0.j jVar5 = zVar.f4867d;
                            if (lVar5 == null && jVar5 == null) {
                                i6 = 33;
                            } else {
                                if (lVar5 == null) {
                                    lVar5 = p055x0.l.f;
                                }
                                int i14 = jVar5 != null ? jVar5.f5367a : 0;
                                boolean z8 = w1.i.f(lVar5.f5373d, p055x0.l.f5369e.f5373d) >= 0;
                                boolean zA2 = p055x0.j.a(i14, 1);
                                if (zA2 && z8) {
                                    i5 = 3;
                                } else if (z8) {
                                    i5 = 1;
                                } else {
                                    i5 = zA2 ? 2 : 0;
                                }
                                StyleSpan styleSpan = new StyleSpan(i5);
                                i6 = 33;
                                spannableString2.setSpan(styleSpan, i12, i13, 33);
                            }
                            D0.h hVar4 = zVar.f4875m;
                            if (hVar4 != null) {
                                int i15 = hVar4.f666a;
                                if ((i15 | 1) == i15) {
                                    spannableString2.setSpan(new UnderlineSpan(), i12, i13, i6);
                                }
                                if ((i15 | 2) == i15) {
                                    spannableString2.setSpan(new StrikethroughSpan(), i12, i13, i6);
                                }
                            }
                            D0.l lVar6 = zVar.f4872j;
                            if (lVar6 != null) {
                                spannableString2.setSpan(new ScaleXSpan(lVar6.f670a), i12, i13, i6);
                            }
                            p059z0.b bVar = zVar.f4873k;
                            if (bVar != null) {
                                spannableString2.setSpan(B0.a.f258a.a(bVar), i12, i13, i6);
                            }
                            long j3 = zVar.f4874l;
                            if (j3 != 16) {
                                spannableString2.setSpan(new BackgroundColorSpan(AbstractC0106m.z(j3)), i12, i13, i6);
                            }
                            i10++;
                            list = list2;
                            size2 = i11;
                            c0234w3 = c0234w4;
                            jVar3 = jVar4;
                            accessibilityNodeInfo3 = accessibilityNodeInfo4;
                            lVar2 = lVar4;
                            hVar2 = hVar3;
                        }
                    }
                    c0234w = c0234w3;
                    jVar = jVar3;
                    accessibilityNodeInfo = accessibilityNodeInfo3;
                    lVar = lVar2;
                    hVar = hVar2;
                    int length = str.length();
                    ?? arrayList3 = t.f3712d;
                    List list3 = c0325eP.f4750d;
                    if (list3 != null) {
                        arrayList = new ArrayList(list3.size());
                        int size3 = list3.size();
                        for (int i16 = 0; i16 < size3; i16++) {
                            Object obj3 = list3.get(i16);
                            C0324d c0324d2 = (C0324d) obj3;
                            if ((c0324d2.f4743a instanceof H) && AbstractC0326f.c(0, length, c0324d2.f4744b, c0324d2.f4745c)) {
                                arrayList.add(obj3);
                            }
                        }
                    } else {
                        arrayList = arrayList3;
                    }
                    int size4 = arrayList.size();
                    for (int i17 = 0; i17 < size4; i17++) {
                        C0324d c0324d3 = (C0324d) arrayList.get(i17);
                        H h2 = (H) c0324d3.f4743a;
                        if (!(h2 instanceof H)) {
                            throw new C0068o();
                        }
                        spannableString2.setSpan(new TtsSpan.VerbatimBuilder(h2.f4729a).build(), c0324d3.f4744b, c0324d3.f4745c, 33);
                    }
                    int length2 = str.length();
                    if (list3 != null) {
                        arrayList2 = new ArrayList(list3.size());
                        int size5 = list3.size();
                        for (int i18 = 0; i18 < size5; i18++) {
                            Object obj4 = list3.get(i18);
                            C0324d c0324d4 = (C0324d) obj4;
                            if ((c0324d4.f4743a instanceof G) && AbstractC0326f.c(0, length2, c0324d4.f4744b, c0324d4.f4745c)) {
                                arrayList2.add(obj4);
                            }
                        }
                    } else {
                        arrayList2 = arrayList3;
                    }
                    int size6 = arrayList2.size();
                    int i19 = 0;
                    while (true) {
                        oVar = j2.f3338G;
                        if (i19 >= size6) {
                            break;
                        }
                        C0324d c0324d5 = (C0324d) arrayList2.get(i19);
                        G g2 = (G) c0324d5.f4743a;
                        WeakHashMap weakHashMap = (WeakHashMap) oVar.f40a;
                        Object uRLSpan = weakHashMap.get(g2);
                        if (uRLSpan == null) {
                            uRLSpan = new URLSpan(g2.f4728a);
                            weakHashMap.put(g2, uRLSpan);
                        }
                        spannableString2.setSpan((URLSpan) uRLSpan, c0324d5.f4744b, c0324d5.f4745c, 33);
                        i19++;
                    }
                    int length3 = str.length();
                    if (list3 != null) {
                        arrayList3 = new ArrayList(list3.size());
                        int size7 = list3.size();
                        for (int i20 = 0; i20 < size7; i20++) {
                            Object obj5 = list3.get(i20);
                            C0324d c0324d6 = (C0324d) obj5;
                            if ((c0324d6.f4743a instanceof p045s0.j) && AbstractC0326f.c(0, length3, c0324d6.f4744b, c0324d6.f4745c)) {
                                arrayList3.add(obj5);
                            }
                        }
                    }
                    int size8 = arrayList3.size();
                    for (int i21 = 0; i21 < size8; i21++) {
                        C0324d c0324d7 = (C0324d) arrayList3.get(i21);
                        int i22 = c0324d7.f4744b;
                        int i23 = c0324d7.f4745c;
                        if (i22 != i23) {
                            Object obj6 = c0324d7.f4743a;
                            p045s0.j jVar6 = (p045s0.j) obj6;
                            if (jVar6 instanceof p045s0.i) {
                                jVar6.getClass();
                                w1.i.c(obj6, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
                                p045s0.i iVar = (p045s0.i) obj6;
                                C0324d c0324d8 = new C0324d(i22, i23, iVar);
                                WeakHashMap weakHashMap2 = (WeakHashMap) oVar.f41b;
                                Object uRLSpan2 = weakHashMap2.get(c0324d8);
                                if (uRLSpan2 == null) {
                                    uRLSpan2 = new URLSpan(iVar.f4761a);
                                    weakHashMap2.put(c0324d8, uRLSpan2);
                                }
                                spannableString2.setSpan((URLSpan) uRLSpan2, i22, i23, 33);
                            } else {
                                WeakHashMap weakHashMap3 = (WeakHashMap) oVar.f42c;
                                Object gVar = weakHashMap3.get(c0324d7);
                                if (gVar == null) {
                                    gVar = new g(jVar6);
                                    weakHashMap3.put(c0324d7, gVar);
                                }
                                spannableString2.setSpan((ClickableSpan) gVar, i22, i23, 33);
                            }
                        }
                    }
                    spannableString = (SpannableString) J.J(spannableString2);
                } else {
                    c0234w = c0234w3;
                    jVar = jVar3;
                    accessibilityNodeInfo = accessibilityNodeInfo3;
                    lVar = lVar2;
                    hVar = hVar2;
                    spannableString = null;
                }
                accessibilityNodeInfoObtain.setText(spannableString);
                r rVar2 = p041q0.o.f4567B;
                if (linkedHashMap.containsKey(rVar2)) {
                    accessibilityNodeInfoObtain.setContentInvalid(true);
                    Object obj7 = linkedHashMap.get(rVar2);
                    if (obj7 == null) {
                        obj7 = null;
                    }
                    accessibilityNodeInfoObtain.setError((CharSequence) obj7);
                }
                l lVar7 = lVar;
                String strO = j2.o(lVar7);
                if (Build.VERSION.SDK_INT >= 30) {
                    accessibilityNodeInfo2 = accessibilityNodeInfo;
                    f.c(accessibilityNodeInfo2, strO);
                } else {
                    accessibilityNodeInfo2 = accessibilityNodeInfo;
                    accessibilityNodeInfo2.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", strO);
                }
                accessibilityNodeInfoObtain.setCheckable(J.n(lVar7));
                Object obj8 = linkedHashMap.get(p041q0.o.f4594z);
                if (obj8 == null) {
                    obj8 = null;
                }
                p043r0.a aVar = (p043r0.a) obj8;
                if (aVar != null) {
                    if (aVar == p043r0.a.f4677d) {
                        accessibilityNodeInfo2.setChecked(true);
                    } else if (aVar == p043r0.a.f4678e) {
                        accessibilityNodeInfo2.setChecked(false);
                    }
                }
                Object obj9 = linkedHashMap.get(p041q0.o.f4593y);
                if (obj9 == null) {
                    obj9 = null;
                }
                Boolean bool = (Boolean) obj9;
                if (bool != null) {
                    boolean zBooleanValue2 = bool.booleanValue();
                    if (eVar == null ? false : e.a(eVar.f4514a, 4)) {
                        accessibilityNodeInfoObtain.setSelected(zBooleanValue2);
                    } else {
                        accessibilityNodeInfo2.setChecked(zBooleanValue2);
                    }
                }
                h hVar5 = hVar;
                if (!hVar5.f4543e || l.h(lVar7, true, 4).isEmpty()) {
                    Object obj10 = linkedHashMap.get(p041q0.o.f4570a);
                    if (obj10 == null) {
                        obj10 = null;
                    }
                    List list4 = (List) obj10;
                    accessibilityNodeInfoObtain.setContentDescription(list4 != null ? (String) p028k1.l.h0(list4) : null);
                }
                Object obj11 = linkedHashMap.get(p041q0.o.f4587s);
                if (obj11 == null) {
                    obj11 = null;
                }
                String str2 = (String) obj11;
                if (str2 != null) {
                    l lVarJ2 = lVar7;
                    while (true) {
                        if (lVarJ2 == null) {
                            zBooleanValue = false;
                            break;
                        }
                        r rVar3 = p.f4595a;
                        h hVar6 = lVarJ2.f4550d;
                        if (hVar6.f4542d.containsKey(rVar3)) {
                            zBooleanValue = ((Boolean) hVar6.b(rVar3)).booleanValue();
                            break;
                        }
                        lVarJ2 = lVarJ2.j();
                    }
                    if (zBooleanValue) {
                        accessibilityNodeInfoObtain.setViewIdResourceName(str2);
                    }
                }
                r rVar4 = p041q0.o.f4570a;
                Object obj12 = linkedHashMap.get(p041q0.o.f4576h);
                if (obj12 == null) {
                    obj12 = null;
                }
                if (((p025j1.l) obj12) != null) {
                    accessibilityNodeInfo2.setHeading(true);
                }
                accessibilityNodeInfoObtain.setPassword(linkedHashMap.containsKey(p041q0.o.f4566A));
                accessibilityNodeInfoObtain.setEditable(linkedHashMap.containsKey(p041q0.o.f4568C));
                Object obj13 = linkedHashMap.get(p041q0.o.f4569D);
                if (obj13 == null) {
                    obj13 = null;
                }
                Integer num = (Integer) obj13;
                accessibilityNodeInfoObtain.setMaxTextLength(num != null ? num.intValue() : -1);
                accessibilityNodeInfoObtain.setEnabled(P.e(lVar7));
                r rVar5 = p041q0.o.f4579k;
                accessibilityNodeInfoObtain.setFocusable(linkedHashMap.containsKey(rVar5));
                if (accessibilityNodeInfoObtain.isFocusable()) {
                    accessibilityNodeInfoObtain.setFocused(((Boolean) hVar5.b(rVar5)).booleanValue());
                    if (accessibilityNodeInfoObtain.isFocused()) {
                        accessibilityNodeInfo2.addAction(2);
                    } else {
                        accessibilityNodeInfo2.addAction(1);
                    }
                }
                accessibilityNodeInfo2.setVisibleToUser(P.o(lVar7));
                Object obj14 = linkedHashMap.get(p041q0.o.f4578j);
                if (obj14 == null) {
                    obj14 = null;
                }
                if (obj14 != null) {
                    throw new ClassCastException();
                }
                accessibilityNodeInfo2.setClickable(false);
                Object obj15 = linkedHashMap.get(p041q0.g.f4519b);
                if (obj15 == null) {
                    obj15 = null;
                }
                p041q0.a aVar2 = (p041q0.a) obj15;
                if (aVar2 == null) {
                    jVar2 = jVar;
                } else {
                    Object obj16 = linkedHashMap.get(p041q0.o.f4593y);
                    if (obj16 == null) {
                        obj16 = null;
                    }
                    boolean zA3 = w1.i.a(obj16, Boolean.TRUE);
                    if (eVar == null ? false : e.a(eVar.f4514a, 4)) {
                        z5 = true;
                    } else if (eVar == null ? false : e.a(eVar.f4514a, 3)) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    accessibilityNodeInfo2.setClickable(!z5 || (z5 && !zA3));
                    if (P.e(lVar7) && accessibilityNodeInfoObtain.isClickable()) {
                        S0.e eVar2 = new S0.e(null, 16, aVar2.f4507a, null);
                        jVar2 = jVar;
                        jVar2.a(eVar2);
                    } else {
                        jVar2 = jVar;
                    }
                }
                accessibilityNodeInfo2.setLongClickable(false);
                Object obj17 = linkedHashMap.get(p041q0.g.f4520c);
                if (obj17 == null) {
                    obj17 = null;
                }
                p041q0.a aVar3 = (p041q0.a) obj17;
                if (aVar3 != null) {
                    accessibilityNodeInfo2.setLongClickable(true);
                    if (P.e(lVar7)) {
                        jVar2.a(new S0.e(null, 32, aVar3.f4507a, null));
                    }
                }
                Object obj18 = linkedHashMap.get(p041q0.g.f4529m);
                if (obj18 == null) {
                    obj18 = null;
                }
                p041q0.a aVar4 = (p041q0.a) obj18;
                if (aVar4 != null) {
                    jVar2.a(new S0.e(null, 16384, aVar4.f4507a, null));
                }
                if (P.e(lVar7)) {
                    Object obj19 = linkedHashMap.get(p041q0.g.f4524h);
                    if (obj19 == null) {
                        obj19 = null;
                    }
                    p041q0.a aVar5 = (p041q0.a) obj19;
                    if (aVar5 != null) {
                        jVar2.a(new S0.e(null, 2097152, aVar5.f4507a, null));
                    }
                    Object obj20 = linkedHashMap.get(p041q0.g.f4528l);
                    if (obj20 == null) {
                        obj20 = null;
                    }
                    p041q0.a aVar6 = (p041q0.a) obj20;
                    if (aVar6 != null) {
                        jVar2.a(new S0.e(null, android.R.id.accessibilityActionImeEnter, aVar6.f4507a, null));
                    }
                    Object obj21 = linkedHashMap.get(p041q0.g.f4530n);
                    if (obj21 == null) {
                        obj21 = null;
                    }
                    p041q0.a aVar7 = (p041q0.a) obj21;
                    if (aVar7 != null) {
                        jVar2.a(new S0.e(null, 65536, aVar7.f4507a, null));
                    }
                    Object obj22 = linkedHashMap.get(p041q0.g.f4531o);
                    if (obj22 == null) {
                        obj22 = null;
                    }
                    p041q0.a aVar8 = (p041q0.a) obj22;
                    if (aVar8 != null && accessibilityNodeInfoObtain.isFocused()) {
                        ClipDescription primaryClipDescription = c0234w.getClipboardManager().f3522a.getPrimaryClipDescription();
                        if (primaryClipDescription != null ? primaryClipDescription.hasMimeType("text/*") : false) {
                            jVar2.a(new S0.e(null, 32768, aVar8.f4507a, null));
                        }
                    }
                }
                String strQ = J.q(lVar7);
                if (!(strQ == null || strQ.length() == 0)) {
                    accessibilityNodeInfo2.setTextSelection(j2.l(lVar7), j2.k(lVar7));
                    Object obj23 = hVar5.f4542d.get(p041q0.g.f4523g);
                    if (obj23 == null) {
                        obj23 = null;
                    }
                    p041q0.a aVar9 = (p041q0.a) obj23;
                    jVar2.a(new S0.e(null, 131072, aVar9 != null ? aVar9.f4507a : null, null));
                    accessibilityNodeInfo2.addAction(256);
                    accessibilityNodeInfo2.addAction(512);
                    accessibilityNodeInfo2.setMovementGranularities(11);
                    Object obj24 = hVar5.f4542d.get(p041q0.o.f4570a);
                    if (obj24 == null) {
                        obj24 = null;
                    }
                    List list5 = (List) obj24;
                    if (list5 == null || list5.isEmpty()) {
                        if (hVar5.f4542d.containsKey(p041q0.g.f4518a)) {
                            if (hVar5.f4542d.containsKey(p041q0.o.f4591w)) {
                                Object obj25 = hVar5.f4542d.get(rVar5);
                                if (obj25 == null) {
                                    obj25 = null;
                                }
                                if (w1.i.a(obj25, Boolean.TRUE)) {
                                    c0217n = C0217n.f3561i;
                                    c0190zQ = lVar7.f4549c.q();
                                    while (true) {
                                        if (c0190zQ != null) {
                                            c0190zQ = null;
                                            break;
                                        }
                                        if (((Boolean) c0217n.j(c0190zQ)).booleanValue()) {
                                            break;
                                            break;
                                        }
                                        c0190zQ = c0190zQ.q();
                                    }
                                    if (c0190zQ != null) {
                                        hVarN = c0190zQ.n();
                                        if (hVarN != null) {
                                            obj = hVarN.f4542d.get(p041q0.o.f4579k);
                                            if (obj == null) {
                                                obj = null;
                                            }
                                            zA = w1.i.a(obj, Boolean.TRUE);
                                        } else {
                                            zA = false;
                                        }
                                        if (zA) {
                                        }
                                    }
                                }
                            } else {
                                c0217n = C0217n.f3561i;
                                c0190zQ = lVar7.f4549c.q();
                                while (true) {
                                    if (c0190zQ != null) {
                                        c0190zQ = null;
                                        break;
                                    }
                                    if (((Boolean) c0217n.j(c0190zQ)).booleanValue()) {
                                        break;
                                    }
                                    c0190zQ = c0190zQ.q();
                                }
                                if (c0190zQ != null) {
                                    hVarN = c0190zQ.n();
                                    if (hVarN != null) {
                                        obj = hVarN.f4542d.get(p041q0.o.f4579k);
                                        if (obj == null) {
                                            obj = null;
                                        }
                                        zA = w1.i.a(obj, Boolean.TRUE);
                                    } else {
                                        zA = false;
                                    }
                                    z4 = zA ? false : true;
                                }
                            }
                            if (!z4) {
                                accessibilityNodeInfo2.setMovementGranularities(accessibilityNodeInfo2.getMovementGranularities() | 20);
                            }
                        }
                    }
                }
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add("androidx.compose.ui.semantics.id");
                CharSequence charSequenceE = jVar2.e();
                if (!(charSequenceE == null || charSequenceE.length() == 0) && hVar5.a(p041q0.g.f4518a)) {
                    arrayList4.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                }
                if (lVar7.k().a(p041q0.o.f4587s)) {
                    arrayList4.add("androidx.compose.ui.semantics.testTag");
                }
                accessibilityNodeInfo2.setAvailableExtraData(arrayList4);
                d dVar = (d) p032m1.b.i(lVar7.k(), p041q0.o.f4572c);
                if (dVar != null) {
                    h hVarK = lVar7.k();
                    r rVar6 = p041q0.g.f;
                    if (hVarK.a(rVar6)) {
                        jVar2.f("android.widget.SeekBar");
                    } else {
                        jVar2.f("android.widget.ProgressBar");
                    }
                    d dVar2 = d.f4511c;
                    if (dVar != d.f4511c) {
                        dVar.a().getClass();
                        float fFloatValue = Float.valueOf(0.0f).floatValue();
                        dVar.a().getClass();
                        accessibilityNodeInfo2.setRangeInfo((AccessibilityNodeInfo.RangeInfo) new i(10, AccessibilityNodeInfo.RangeInfo.obtain(1, fFloatValue, Float.valueOf(0.0f).floatValue(), 0.0f)).f33e);
                    }
                    if (lVar7.k().a(rVar6) && P.e(lVar7)) {
                        dVar.a().getClass();
                        float fFloatValue2 = Float.valueOf(0.0f).floatValue();
                        dVar.a().getClass();
                        float fFloatValue3 = Float.valueOf(0.0f).floatValue();
                        if (fFloatValue2 < fFloatValue3) {
                            fFloatValue2 = fFloatValue3;
                        }
                        if (0.0f < fFloatValue2) {
                            jVar2.a(S0.e.f1621e);
                        }
                        dVar.a().getClass();
                        float fFloatValue4 = Float.valueOf(0.0f).floatValue();
                        dVar.a().getClass();
                        if (0.0f > p004b0.c.p(fFloatValue4, Float.valueOf(0.0f).floatValue())) {
                            jVar2.a(S0.e.f);
                        }
                    }
                }
                A.a(jVar2, lVar7);
                Object obj26 = lVar7.i().f4542d.get(p041q0.o.f);
                if (obj26 == null) {
                    obj26 = null;
                }
                if (obj26 != null) {
                    throw new ClassCastException();
                }
                ArrayList arrayList5 = new ArrayList();
                Object obj27 = lVar7.i().f4542d.get(p041q0.o.f4574e);
                if (obj27 == null) {
                    obj27 = null;
                }
                if (obj27 != null) {
                    List listH2 = l.h(lVar7, true, 4);
                    int size9 = listH2.size();
                    for (int i24 = 0; i24 < size9; i24++) {
                        l lVar8 = (l) listH2.get(i24);
                        if (lVar8.i().f4542d.containsKey(p041q0.o.f4593y)) {
                            arrayList5.add(lVar8);
                        }
                    }
                }
                if (!arrayList5.isEmpty()) {
                    boolean zO = p004b0.c.o(arrayList5);
                    accessibilityNodeInfo2.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(zO ? 1 : arrayList5.size(), zO ? arrayList5.size() : 1, false, 0));
                }
                Object obj28 = lVar7.i().f4542d.get(p041q0.o.f4575g);
                if (obj28 == null) {
                    obj28 = null;
                }
                if (obj28 != null) {
                    throw new ClassCastException();
                }
                l lVarJ3 = lVar7.j();
                if (lVarJ3 != null) {
                    Object obj29 = lVarJ3.i().f4542d.get(p041q0.o.f4574e);
                    if (obj29 == null) {
                        obj29 = null;
                    }
                    if (obj29 != null) {
                        Object obj30 = lVarJ3.i().f4542d.get(p041q0.o.f);
                        if (obj30 == null) {
                            obj30 = null;
                        }
                        if (obj30 != null) {
                            throw new ClassCastException();
                        }
                        if (lVar7.i().f4542d.containsKey(p041q0.o.f4593y)) {
                            ArrayList arrayList6 = new ArrayList();
                            List listH3 = l.h(lVarJ3, true, 4);
                            int size10 = listH3.size();
                            int i25 = 0;
                            int i26 = 0;
                            while (i25 < size10) {
                                l lVar9 = (l) listH3.get(i25);
                                if (lVar9.i().f4542d.containsKey(p041q0.o.f4593y)) {
                                    arrayList6.add(lVar9);
                                    if (lVar9.f4549c.r() < lVar7.f4549c.r()) {
                                        i4 = 1;
                                        i26++;
                                    } else {
                                        i4 = 1;
                                    }
                                } else {
                                    i4 = 1;
                                }
                                i25 += i4;
                            }
                            if (!arrayList6.isEmpty()) {
                                boolean zO2 = p004b0.c.o(arrayList6);
                                int i27 = zO2 ? 0 : i26;
                                int i28 = zO2 ? i26 : 0;
                                Object obj31 = lVar7.i().f4542d.get(p041q0.o.f4593y);
                                if (obj31 == null) {
                                    obj31 = Boolean.FALSE;
                                }
                                accessibilityNodeInfo2.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(i27, 1, i28, 1, false, ((Boolean) obj31).booleanValue()));
                            }
                        }
                    }
                }
                p041q0.f fVar = (p041q0.f) p032m1.b.i(lVar7.k(), p041q0.o.f4583o);
                p041q0.a aVar10 = (p041q0.a) p032m1.b.i(lVar7.k(), p041q0.g.f4521d);
                if (fVar != null && aVar10 != null) {
                    Object obj32 = lVar7.i().f4542d.get(p041q0.o.f);
                    if (obj32 == null) {
                        obj32 = null;
                    }
                    if (obj32 == null) {
                        Object obj33 = lVar7.i().f4542d.get(p041q0.o.f4574e);
                        if (obj33 == null) {
                            obj33 = null;
                        }
                        if (obj33 != null) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                    } else {
                        z3 = true;
                    }
                    if (!z3) {
                        jVar2.f("android.widget.HorizontalScrollView");
                    }
                    if (((Number) fVar.f4516b.d()).floatValue() > 0.0f) {
                        accessibilityNodeInfo2.setScrollable(true);
                    }
                    if (P.e(lVar7)) {
                        if (J.w(fVar)) {
                            jVar2.a(S0.e.f1621e);
                            jVar2.a(!P.f(lVar7) ? S0.e.f1625j : S0.e.f1623h);
                        }
                        if (J.v(fVar)) {
                            jVar2.a(S0.e.f);
                            jVar2.a(!P.f(lVar7) ? S0.e.f1623h : S0.e.f1625j);
                        }
                    }
                }
                p041q0.f fVar2 = (p041q0.f) p032m1.b.i(lVar7.k(), p041q0.o.f4584p);
                if (fVar2 != null && aVar10 != null) {
                    Object obj34 = lVar7.i().f4542d.get(p041q0.o.f);
                    if (obj34 == null) {
                        obj34 = null;
                    }
                    if (obj34 == null) {
                        Object obj35 = lVar7.i().f4542d.get(p041q0.o.f4574e);
                        if (obj35 == null) {
                            obj35 = null;
                        }
                        if (obj35 != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = true;
                    }
                    if (!z2) {
                        jVar2.f("android.widget.ScrollView");
                    }
                    if (((Number) fVar2.f4516b.d()).floatValue() > 0.0f) {
                        accessibilityNodeInfo2.setScrollable(true);
                    }
                    if (P.e(lVar7)) {
                        if (J.w(fVar2)) {
                            jVar2.a(S0.e.f1621e);
                            jVar2.a(S0.e.f1624i);
                        }
                        if (J.v(fVar2)) {
                            jVar2.a(S0.e.f);
                            jVar2.a(S0.e.f1622g);
                        }
                    }
                }
                B.a(jVar2, lVar7);
                accessibilityNodeInfo2.setPaneTitle((CharSequence) p032m1.b.i(lVar7.k(), p041q0.o.f4573d));
                if (P.e(lVar7)) {
                    p041q0.a aVar11 = (p041q0.a) p032m1.b.i(lVar7.k(), p041q0.g.c());
                    if (aVar11 != null) {
                        jVar2.a(new S0.e(aVar11.f4507a, 262144));
                    }
                    p041q0.a aVar12 = (p041q0.a) p032m1.b.i(lVar7.k(), p041q0.g.a());
                    if (aVar12 != null) {
                        jVar2.a(new S0.e(aVar12.f4507a, 524288));
                    }
                    p041q0.a aVar13 = (p041q0.a) p032m1.b.i(lVar7.k(), p041q0.g.b());
                    if (aVar13 != null) {
                        jVar2.a(new S0.e(aVar13.f4507a, 1048576));
                    }
                    h hVarK2 = lVar7.k();
                    r rVar7 = p041q0.g.f4536t;
                    if (hVarK2.a(rVar7)) {
                        List list6 = (List) lVar7.k().b(rVar7);
                        int size11 = list6.size();
                        p023j.r rVar8 = J.f3331N;
                        if (size11 >= rVar8.f2984b) {
                            throw new IllegalStateException("Can't have more than " + rVar8.f2984b + " custom actions for one widget");
                        }
                        I i29 = new I();
                        y yVar = E.f2943a;
                        y yVar2 = new y();
                        I i30 = j2.f3360t;
                        i3 = i2;
                        if (i30.b(i3)) {
                            y yVar3 = (y) i30.c(i3);
                            p023j.r rVar9 = new p023j.r();
                            int[] iArr = rVar8.f2983a;
                            int i31 = rVar8.f2984b;
                            for (int i32 = 0; i32 < i31; i32++) {
                                rVar9.a(iArr[i32]);
                            }
                            ArrayList arrayList7 = new ArrayList();
                            if (list6.size() > 0) {
                                AbstractC0026n.m(list6.get(0));
                                w1.i.b(yVar3);
                                throw null;
                            }
                            if (arrayList7.size() > 0) {
                                AbstractC0026n.m(arrayList7.get(0));
                                rVar9.b(0);
                                throw null;
                            }
                        } else if (list6.size() > 0) {
                            AbstractC0026n.m(list6.get(0));
                            rVar8.b(0);
                            throw null;
                        }
                        j2.f3359s.d(i3, i29);
                        i30.d(i3, yVar2);
                    } else {
                        i3 = i2;
                    }
                } else {
                    i3 = i2;
                }
                accessibilityNodeInfo2.setScreenReaderFocusable(j2.s(lVar7));
                int iE = j2.f3334C.e(i3);
                if (iE != -1) {
                    k kVarQ2 = P.q(c0234w.getAndroidViewsHandler$ui_release(), iE);
                    if (kVarQ2 != null) {
                        accessibilityNodeInfo2.setTraversalBefore(kVarQ2);
                        c0234w2 = c0234w;
                    } else {
                        c0234w2 = c0234w;
                        accessibilityNodeInfo2.setTraversalBefore(c0234w2, iE);
                    }
                    j2.c(i3, jVar2, j2.f3336E, null);
                } else {
                    c0234w2 = c0234w;
                }
                int iE2 = j2.f3335D.e(i3);
                if (iE2 != -1 && (kVarQ = P.q(c0234w2.getAndroidViewsHandler$ui_release(), iE2)) != null) {
                    accessibilityNodeInfo2.setTraversalAfter(kVarQ);
                    j2.c(i3, jVar2, j2.f3337F, null);
                }
            }
        }
        if (j2.f3356p && i3 == j2.f3354n) {
            j2.f3355o = jVar2;
        }
        return jVar2;
    }

    @Override // A0.i
    public final j t() {
        return p(this.f.f3354n);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:132:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:230:0x0357  */
    /* JADX WARN: Code duplicated, block: B:232:0x035b  */
    /* JADX WARN: Code duplicated, block: B:233:0x035d  */
    /* JADX WARN: Code duplicated, block: B:236:0x0362  */
    /* JADX WARN: Code duplicated, block: B:237:0x0364  */
    /* JADX WARN: Code duplicated, block: B:240:0x036a  */
    /* JADX WARN: Code duplicated, block: B:241:0x036c  */
    /* JADX WARN: Code duplicated, block: B:244:0x0372  */
    /* JADX WARN: Code duplicated, block: B:245:0x0374  */
    /* JADX WARN: Code duplicated, block: B:248:0x037a  */
    /* JADX WARN: Code duplicated, block: B:249:0x037c  */
    /* JADX WARN: Code duplicated, block: B:252:0x0382  */
    /* JADX WARN: Code duplicated, block: B:253:0x0384  */
    /* JADX WARN: Code duplicated, block: B:260:0x0390  */
    /* JADX WARN: Code duplicated, block: B:267:0x039c  */
    /* JADX WARN: Code duplicated, block: B:270:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:272:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:275:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:278:0x03b9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:281:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:282:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:284:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:287:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:290:0x040f  */
    /* JADX WARN: Code duplicated, block: B:298:0x042d  */
    /* JADX WARN: Code duplicated, block: B:301:0x0436  */
    /* JADX WARN: Code duplicated, block: B:305:0x043d  */
    /* JADX WARN: Code duplicated, block: B:307:0x0445  */
    /* JADX WARN: Code duplicated, block: B:351:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:353:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:356:0x04d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:358:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:359:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:361:0x04e8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:362:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:365:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:368:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:370:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:376:0x051f  */
    /* JADX WARN: Code duplicated, block: B:378:0x0523  */
    /* JADX WARN: Code duplicated, block: B:381:0x052c  */
    /* JADX WARN: Code duplicated, block: B:383:0x0530  */
    /* JADX WARN: Code duplicated, block: B:386:0x0537  */
    /* JADX WARN: Code duplicated, block: B:389:0x053c  */
    /* JADX WARN: Code duplicated, block: B:487:0x068c  */
    /* JADX WARN: Code duplicated, block: B:494:0x06a0  */
    /* JADX WARN: Code duplicated, block: B:496:0x06a4  */
    /* JADX WARN: Code duplicated, block: B:498:0x06b9  */
    /* JADX WARN: Code duplicated, block: B:500:0x06bd  */
    /* JADX WARN: Code duplicated, block: B:610:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:630:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:561:0x0181, code lost:
    
        r1 = null;
     */
    @Override // A0.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean w(int r17, int r18, android.os.Bundle r19) {
        /*
            Method dump skipped, instruction units count: 2082
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p027k0.C.w(int, int, android.os.Bundle):boolean");
    }
}
