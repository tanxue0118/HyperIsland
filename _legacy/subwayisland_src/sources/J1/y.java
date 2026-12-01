package J1;

import I1.E;

/* JADX INFO: loaded from: classes.dex */
public final class y extends I1.v implements E {
    @Override // I1.E
    public final Object getValue() {
        Integer numValueOf;
        synchronized (this) {
            Object[] objArr = this.f1193k;
            w1.i.b(objArr);
            numValueOf = Integer.valueOf(((Number) objArr[((int) ((this.f1194l + ((long) ((int) ((o() + ((long) this.f1196n)) - this.f1194l)))) - 1)) & (objArr.length - 1)]).intValue());
        }
        return numValueOf;
    }

    public final void w(int i2) {
        synchronized (this) {
            Object[] objArr = this.f1193k;
            w1.i.b(objArr);
            q(Integer.valueOf(((Number) objArr[((int) ((this.f1194l + ((long) ((int) ((o() + ((long) this.f1196n)) - this.f1194l)))) - 1)) & (objArr.length - 1)]).intValue() + i2));
        }
    }
}
