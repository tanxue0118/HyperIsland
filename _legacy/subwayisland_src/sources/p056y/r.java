package p056y;

import I1.i;
import android.content.Context;
import android.view.ViewGroup;
import com.subwayisland.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import p028k1.m;

/* JADX INFO: loaded from: classes.dex */
public final class r extends ViewGroup {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5458d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f5459e;
    public final ArrayList f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i f5460g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5461h;

    public r(Context context) {
        super(context);
        this.f5458d = 5;
        ArrayList arrayList = new ArrayList();
        this.f5459e = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f = arrayList2;
        this.f5460g = new i(15);
        setClipChildren(false);
        t tVar = new t(context);
        addView(tVar);
        arrayList.add(tVar);
        arrayList2.add(tVar);
        this.f5461h = 1;
        setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
    }

    public final t a(s sVar) {
        i iVar = this.f5460g;
        t tVar = (t) ((LinkedHashMap) iVar.f1145e).get(sVar);
        if (tVar != null) {
            return tVar;
        }
        ArrayList arrayList = this.f;
        w1.i.e(arrayList, "<this>");
        t tVar2 = (t) (arrayList.isEmpty() ? null : arrayList.remove(0));
        LinkedHashMap linkedHashMap = (LinkedHashMap) iVar.f1145e;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) iVar.f;
        if (tVar2 == null) {
            int i2 = this.f5461h;
            ArrayList arrayList2 = this.f5459e;
            if (i2 > m.X(arrayList2)) {
                tVar2 = new t(getContext());
                addView(tVar2);
                arrayList2.add(tVar2);
            } else {
                tVar2 = (t) arrayList2.get(this.f5461h);
                s sVar2 = (s) linkedHashMap2.get(tVar2);
                if (sVar2 != null) {
                    sVar2.u();
                    t tVar3 = (t) linkedHashMap.get(sVar2);
                    if (tVar3 != null) {
                    }
                    linkedHashMap.remove(sVar2);
                    tVar2.c();
                }
            }
            int i3 = this.f5461h;
            if (i3 < this.f5458d - 1) {
                this.f5461h = i3 + 1;
            } else {
                this.f5461h = 0;
            }
        }
        linkedHashMap.put(sVar, tVar2);
        linkedHashMap2.put(tVar2, sVar);
        return tVar2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
    }
}
