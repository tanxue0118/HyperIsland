package p027k0;

import H0.k;
import R0.b;
import S0.j;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import p024j0.C0190z;

/* JADX INFO: renamed from: k0.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0215m extends b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0234w f3555d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0190z f3556e;
    public final /* synthetic */ C0234w f;

    public C0215m(C0234w c0234w, C0190z c0190z, C0234w c0234w2) {
        this.f3555d = c0234w;
        this.f3556e = c0190z;
        this.f = c0234w2;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004a  */
    @Override // R0.b
    public final void b(View view, j jVar) {
        View.AccessibilityDelegate accessibilityDelegate = this.f1604a;
        AccessibilityNodeInfo accessibilityNodeInfo = jVar.f1628a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        C0234w c0234w = this.f3555d;
        J j2 = c0234w.f3661p;
        if (j2.r()) {
            accessibilityNodeInfo.setVisibleToUser(false);
        }
        C0190z c0190z = this.f3556e;
        C0190z c0190zQ = c0190z.q();
        while (true) {
            if (c0190zQ == null) {
                c0190zQ = null;
                break;
            } else if (c0190zQ.f3271z.f(8)) {
                break;
            } else {
                c0190zQ = c0190zQ.q();
            }
        }
        Integer numValueOf = c0190zQ != null ? Integer.valueOf(c0190zQ.f3251e) : null;
        if (numValueOf != null) {
            if (numValueOf.intValue() == c0234w.getSemanticsOwner().a().f4552g) {
                numValueOf = -1;
            }
        } else {
            numValueOf = -1;
        }
        int iIntValue = numValueOf.intValue();
        C0234w c0234w2 = this.f;
        jVar.f1629b = iIntValue;
        accessibilityNodeInfo.setParent(c0234w2, iIntValue);
        int i2 = c0190z.f3251e;
        int iE = j2.f3334C.e(i2);
        if (iE != -1) {
            k kVarQ = P.q(c0234w.getAndroidViewsHandler$ui_release(), iE);
            if (kVarQ != null) {
                accessibilityNodeInfo.setTraversalBefore(kVarQ);
            } else {
                accessibilityNodeInfo.setTraversalBefore(c0234w2, iE);
            }
            C0234w.e(c0234w, i2, accessibilityNodeInfo, j2.f3336E);
        }
        int iE2 = j2.f3335D.e(i2);
        if (iE2 != -1) {
            k kVarQ2 = P.q(c0234w.getAndroidViewsHandler$ui_release(), iE2);
            if (kVarQ2 != null) {
                accessibilityNodeInfo.setTraversalAfter(kVarQ2);
            } else {
                accessibilityNodeInfo.setTraversalAfter(c0234w2, iE2);
            }
            C0234w.e(c0234w, i2, accessibilityNodeInfo, j2.f3337F);
        }
    }
}
