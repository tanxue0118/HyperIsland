package p045s0;

import java.util.ArrayList;
import java.util.List;
import p004b0.c;

/* JADX INFO: renamed from: s0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0323c implements Appendable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StringBuilder f4739a = new StringBuilder(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f4740b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f4741c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f4742d = new ArrayList();

    public C0323c() {
        new ArrayList();
    }

    public final void a(C0325e c0325e) {
        StringBuilder sb = this.f4739a;
        int length = sb.length();
        sb.append(c0325e.f4747a);
        List list = c0325e.f4748b;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                C0324d c0324d = (C0324d) list.get(i2);
                this.f4740b.add(new C0322b(c0324d.f4744b + length, c0324d.f4745c + length, (z) c0324d.f4743a));
            }
        }
        List list2 = c0325e.f4749c;
        if (list2 != null) {
            int size2 = list2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                C0324d c0324d2 = (C0324d) list2.get(i3);
                this.f4741c.add(new C0322b(c0324d2.f4744b + length, c0324d2.f4745c + length, (r) c0324d2.f4743a));
            }
        }
        List list3 = c0325e.f4750d;
        if (list3 != null) {
            int size3 = list3.size();
            for (int i4 = 0; i4 < size3; i4++) {
                C0324d c0324d3 = (C0324d) list3.get(i4);
                this.f4742d.add(new C0322b(c0324d3.f4743a, c0324d3.f4744b + length, c0324d3.f4745c + length, c0324d3.f4746d));
            }
        }
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence instanceof C0325e) {
            a((C0325e) charSequence);
        } else {
            this.f4739a.append(charSequence);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i2, int i3) {
        ?? arrayList;
        ?? arrayList2;
        boolean z2 = charSequence instanceof C0325e;
        StringBuilder sb = this.f4739a;
        if (z2) {
            C0325e c0325e = (C0325e) charSequence;
            int length = sb.length();
            sb.append((CharSequence) c0325e.f4747a, i2, i3);
            List listB = AbstractC0326f.b(c0325e, i2, i3);
            if (listB != null) {
                int size = listB.size();
                for (int i4 = 0; i4 < size; i4++) {
                    C0324d c0324d = (C0324d) listB.get(i4);
                    this.f4740b.add(new C0322b(c0324d.f4744b + length, c0324d.f4745c + length, (z) c0324d.f4743a));
                }
            }
            ?? r2 = 0;
            r2 = 0;
            String str = c0325e.f4747a;
            if (i2 == i3 || (arrayList = c0325e.f4749c) == 0) {
                arrayList = 0;
            } else if (i2 != 0 || i3 < str.length()) {
                ArrayList arrayList3 = new ArrayList(arrayList.size());
                int size2 = arrayList.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    Object obj = arrayList.get(i5);
                    C0324d c0324d2 = (C0324d) obj;
                    if (AbstractC0326f.c(i2, i3, c0324d2.f4744b, c0324d2.f4745c)) {
                        arrayList3.add(obj);
                    }
                }
                arrayList = new ArrayList(arrayList3.size());
                int size3 = arrayList3.size();
                for (int i6 = 0; i6 < size3; i6++) {
                    C0324d c0324d3 = (C0324d) arrayList3.get(i6);
                    arrayList.add(new C0324d(c.s(c0324d3.f4744b, i2, i3) - i2, c.s(c0324d3.f4745c, i2, i3) - i2, c0324d3.f4743a));
                }
            }
            if (arrayList != 0) {
                int size4 = arrayList.size();
                for (int i7 = 0; i7 < size4; i7++) {
                    C0324d c0324d4 = (C0324d) arrayList.get(i7);
                    this.f4741c.add(new C0322b(c0324d4.f4744b + length, c0324d4.f4745c + length, (r) c0324d4.f4743a));
                }
            }
            if (i2 != i3 && (arrayList2 = c0325e.f4750d) != 0) {
                if (i2 != 0 || i3 < str.length()) {
                    ArrayList arrayList4 = new ArrayList(arrayList2.size());
                    int size5 = arrayList2.size();
                    for (int i8 = 0; i8 < size5; i8++) {
                        Object obj2 = arrayList2.get(i8);
                        C0324d c0324d5 = (C0324d) obj2;
                        if (AbstractC0326f.c(i2, i3, c0324d5.f4744b, c0324d5.f4745c)) {
                            arrayList4.add(obj2);
                        }
                    }
                    arrayList2 = new ArrayList(arrayList4.size());
                    int size6 = arrayList4.size();
                    for (int i9 = 0; i9 < size6; i9++) {
                        C0324d c0324d6 = (C0324d) arrayList4.get(i9);
                        arrayList2.add(new C0324d(c0324d6.f4743a, c.s(c0324d6.f4744b, i2, i3) - i2, c.s(c0324d6.f4745c, i2, i3) - i2, c0324d6.f4746d));
                    }
                }
                r2 = arrayList2;
            }
            if (r2 != 0) {
                int size7 = r2.size();
                for (int i10 = 0; i10 < size7; i10++) {
                    C0324d c0324d7 = (C0324d) r2.get(i10);
                    this.f4742d.add(new C0322b(c0324d7.f4743a, c0324d7.f4744b + length, c0324d7.f4745c + length, c0324d7.f4746d));
                }
            }
        } else {
            sb.append(charSequence, i2, i3);
        }
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c2) {
        this.f4739a.append(c2);
        return this;
    }
}
