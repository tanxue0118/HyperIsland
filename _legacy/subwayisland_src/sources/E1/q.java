package E1;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class q extends w1.j implements v1.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f759e;
    public final /* synthetic */ boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f760g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(int i2, Object obj, boolean z2) {
        super(2);
        this.f759e = i2;
        this.f760g = obj;
        this.f = z2;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x008d A[LOOP:0: B:19:0x005a->B:30:0x008d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:47:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:56:0x0081 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00cd A[SYNTHETIC] */
    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        int i2;
        Object next;
        p025j1.f fVar;
        Object next2;
        String str;
        String str2;
        switch (this.f759e) {
            case 0:
                CharSequence charSequence = (CharSequence) obj;
                int iIntValue = ((Number) obj2).intValue();
                w1.i.e(charSequence, "$this$$receiver");
                int iN0 = i.n0(charSequence, (char[]) this.f760g, iIntValue, this.f);
                if (iN0 < 0) {
                    return null;
                }
                return new p025j1.f(Integer.valueOf(iN0), 1);
            default:
                CharSequence charSequence2 = (CharSequence) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                w1.i.e(charSequence2, "$this$$receiver");
                List list = (List) this.f760g;
                boolean z2 = this.f;
                if (z2 || list.size() != 1) {
                    if (iIntValue2 < 0) {
                        iIntValue2 = 0;
                    }
                    boolean z3 = charSequence2 instanceof String;
                    int i3 = new B1.d(iIntValue2, charSequence2.length(), 1).f262e;
                    if (z3) {
                        if (iIntValue2 > i3) {
                            fVar = null;
                        } else {
                            while (true) {
                                Iterator it = list.iterator();
                                do {
                                    if (it.hasNext()) {
                                        next2 = it.next();
                                        str2 = (String) next2;
                                    } else {
                                        next2 = null;
                                    }
                                    str = (String) next2;
                                    if (str != null) {
                                        fVar = new p025j1.f(Integer.valueOf(iIntValue2), str);
                                    } else if (iIntValue2 != i3) {
                                        iIntValue2++;
                                    } else {
                                        fVar = null;
                                    }
                                } while (!p.a0(str2, 0, (String) charSequence2, iIntValue2, str2.length(), z2));
                                str = (String) next2;
                                if (str != null) {
                                    fVar = new p025j1.f(Integer.valueOf(iIntValue2), str);
                                } else if (iIntValue2 != i3) {
                                    iIntValue2++;
                                } else {
                                    fVar = null;
                                }
                            }
                        }
                    } else if (iIntValue2 > i3) {
                        fVar = null;
                    } else {
                        int i4 = iIntValue2;
                        while (true) {
                            Iterator it2 = list.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    String str3 = (String) next;
                                    i2 = i3;
                                    if (!i.r0(str3, 0, charSequence2, i4, str3.length(), z2)) {
                                        i3 = i2;
                                    }
                                } else {
                                    i2 = i3;
                                    next = null;
                                }
                            }
                            String str4 = (String) next;
                            if (str4 != null) {
                                fVar = new p025j1.f(Integer.valueOf(i4), str4);
                            } else if (i4 != i2) {
                                i4++;
                                i3 = i2;
                            } else {
                                fVar = null;
                            }
                        }
                    }
                } else {
                    String str5 = (String) p028k1.l.p0(list);
                    int iM0 = i.m0(charSequence2, str5, iIntValue2, false, 4);
                    if (iM0 < 0) {
                        fVar = null;
                    } else {
                        fVar = new p025j1.f(Integer.valueOf(iM0), str5);
                    }
                }
                if (fVar == null) {
                    return null;
                }
                return new p025j1.f(fVar.f3275d, Integer.valueOf(((String) fVar.f3276e).length()));
        }
    }
}
