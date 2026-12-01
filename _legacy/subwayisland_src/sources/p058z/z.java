package p058z;

import p048u.d;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f5695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f5696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f5697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f5698d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f5699e;

    public z() {
        d dVar = y.f5690a;
        d dVar2 = y.f5691b;
        d dVar3 = y.f5692c;
        d dVar4 = y.f5693d;
        d dVar5 = y.f5694e;
        this.f5695a = dVar;
        this.f5696b = dVar2;
        this.f5697c = dVar3;
        this.f5698d = dVar4;
        this.f5699e = dVar5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return i.a(this.f5695a, zVar.f5695a) && i.a(this.f5696b, zVar.f5696b) && i.a(this.f5697c, zVar.f5697c) && i.a(this.f5698d, zVar.f5698d) && i.a(this.f5699e, zVar.f5699e);
    }

    public final int hashCode() {
        return this.f5699e.hashCode() + ((this.f5698d.hashCode() + ((this.f5697c.hashCode() + ((this.f5696b.hashCode() + (this.f5695a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Shapes(extraSmall=" + this.f5695a + ", small=" + this.f5696b + ", medium=" + this.f5697c + ", large=" + this.f5698d + ", extraLarge=" + this.f5699e + ')';
    }
}
