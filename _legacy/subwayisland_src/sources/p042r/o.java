package p042r;

import java.util.List;
import p018h0.m;
import p018h0.p;
import p018h0.u;
import p018h0.v;
import p025j1.l;
import v1.c;
import w1.i;
import w1.j;
import w1.r;

/* JADX INFO: loaded from: classes.dex */
public final class o extends j implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v[] f4647e;
    public final /* synthetic */ List f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p f4648g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ r f4649h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ r f4650i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p f4651j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(v[] vVarArr, List list, p pVar, r rVar, r rVar2, p pVar2) {
        super(1);
        this.f4647e = vVarArr;
        this.f = list;
        this.f4648g = pVar;
        this.f4649h = rVar;
        this.f4650i = rVar2;
        this.f4651j = pVar2;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        u uVar = (u) obj;
        v[] vVarArr = this.f4647e;
        int length = vVarArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i3 < length) {
            v vVar = vVarArr[i3];
            i.c(vVar, "null cannot be cast to non-null type androidx.compose.ui.layout.Placeable");
            m.b(uVar, vVar, (m) this.f.get(i2), this.f4648g.getLayoutDirection(), this.f4649h.f5163d, this.f4650i.f5163d, this.f4651j.f4652a);
            i3++;
            i2++;
        }
        return l.f3281a;
    }
}
