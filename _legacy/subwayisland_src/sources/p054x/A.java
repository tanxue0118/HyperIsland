package p054x;

import p025j1.c;
import v1.a;
import w1.e;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class A implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f5167a;

    public A(a aVar) {
        this.f5167a = aVar;
    }

    @Override // w1.e
    public final c a() {
        return this.f5167a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof A) || !(obj instanceof e)) {
            return false;
        }
        return i.a(this.f5167a, ((e) obj).a());
    }

    public final int hashCode() {
        return this.f5167a.hashCode();
    }
}
