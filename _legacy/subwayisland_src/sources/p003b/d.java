package p003b;

import L.e;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p004b0.c;
import p028k1.m;
import v1.a;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements p005b1.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2283b;

    public /* synthetic */ d(int i2, Object obj) {
        this.f2282a = i2;
        this.f2283b = obj;
    }

    @Override // p005b1.d
    public final Bundle a() {
        switch (this.f2282a) {
            case 0:
                l lVar = (l) this.f2283b;
                i.e(lVar, "this$0");
                Bundle bundle = new Bundle();
                k kVar = lVar.f2309l;
                kVar.getClass();
                LinkedHashMap linkedHashMap = kVar.f2295b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(linkedHashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(linkedHashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(kVar.f2297d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(kVar.f2299g));
                return bundle;
            default:
                e eVar = (e) this.f2283b;
                LinkedHashMap linkedHashMap2 = eVar.f1357a;
                i.e(linkedHashMap2, "<this>");
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(linkedHashMap2);
                for (Map.Entry entry : eVar.f1358b.entrySet()) {
                    String str = (String) entry.getKey();
                    List list = (List) entry.getValue();
                    if (list.size() == 1) {
                        Object objD = ((a) list.get(0)).d();
                        if (objD == null) {
                            continue;
                        } else {
                            if (!eVar.c(objD)) {
                                throw new IllegalStateException(c.B(objD).toString());
                            }
                            linkedHashMap3.put(str, m.W(objD));
                        }
                    } else {
                        int size = list.size();
                        ArrayList arrayList = new ArrayList(size);
                        for (int i2 = 0; i2 < size; i2++) {
                            Object objD2 = ((a) list.get(i2)).d();
                            if (objD2 != null && !eVar.c(objD2)) {
                                throw new IllegalStateException(c.B(objD2).toString());
                            }
                            arrayList.add(objD2);
                        }
                        linkedHashMap3.put(str, arrayList);
                    }
                }
                Bundle bundle2 = new Bundle();
                for (Map.Entry entry2 : linkedHashMap3.entrySet()) {
                    String str2 = (String) entry2.getKey();
                    List list2 = (List) entry2.getValue();
                    bundle2.putParcelableArrayList(str2, list2 instanceof ArrayList ? (ArrayList) list2 : new ArrayList<>(list2));
                }
                return bundle2;
        }
    }
}
