package p039p0;

import E0.h;
import F1.InterfaceC0075w;
import V.AbstractC0106m;
import android.graphics.Rect;
import android.view.ScrollCaptureSession;
import java.util.function.Consumer;
import o1.a;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class b extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4452h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ f f4453i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ ScrollCaptureSession f4454j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Rect f4455k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Consumer f4456l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(f fVar, ScrollCaptureSession scrollCaptureSession, Rect rect, Consumer consumer, d dVar) {
        super(2, dVar);
        this.f4453i = fVar;
        this.f4454j = scrollCaptureSession;
        this.f4455k = rect;
        this.f4456l = consumer;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new b(this.f4453i, this.f4454j, this.f4455k, this.f4456l, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((b) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f4452h;
        if (i2 == 0) {
            p000a.a.V(obj);
            ScrollCaptureSession scrollCaptureSession = this.f4454j;
            Rect rect = this.f4455k;
            h hVar = new h(rect.left, rect.top, rect.right, rect.bottom);
            this.f4452h = 1;
            obj = f.a(this.f4453i, scrollCaptureSession, hVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p000a.a.V(obj);
        }
        this.f4456l.accept(AbstractC0106m.x((h) obj));
        return l.f3281a;
    }
}
