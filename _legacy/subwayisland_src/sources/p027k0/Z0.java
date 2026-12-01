package p027k0;

import H1.a;
import H1.b;
import I1.InterfaceC0085f;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class Z0 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a f3466h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3467i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f3468j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ ContentResolver f3469k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Uri f3470l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ a1 f3471m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ b f3472n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Context f3473o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z0(ContentResolver contentResolver, Uri uri, a1 a1Var, b bVar, Context context, d dVar) {
        super(2, dVar);
        this.f3469k = contentResolver;
        this.f3470l = uri;
        this.f3471m = a1Var;
        this.f3472n = bVar;
        this.f3473o = context;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        b bVar = this.f3472n;
        Z0 z2 = new Z0(this.f3469k, this.f3470l, this.f3471m, bVar, this.f3473o, dVar);
        z2.f3468j = obj;
        return z2;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((Z0) b((InterfaceC0085f) obj, (d) obj2)).k(l.f3281a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0050 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x0051  */
    /* JADX WARN: Code duplicated, block: B:24:0x005d A[Catch: all -> 0x001c, TRY_LEAVE, TryCatch #0 {all -> 0x001c, blocks: (B:7:0x0016, B:18:0x0044, B:22:0x0055, B:24:0x005d, B:14:0x002c, B:17:0x003d), top: B:31:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:26:0x007f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0080  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007d -> B:8:0x0019). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p1.a
    public final java.lang.Object k(java.lang.Object r11) {
        /*
            r10 = this;
            o1.a r0 = o1.a.f4158d
            int r1 = r10.f3467i
            k0.a1 r2 = r10.f3471m
            r3 = 2
            r4 = 1
            android.content.ContentResolver r5 = r10.f3469k
            if (r1 == 0) goto L30
            if (r1 == r4) goto L26
            if (r1 != r3) goto L1e
            H1.a r1 = r10.f3466h
            java.lang.Object r6 = r10.f3468j
            I1.f r6 = (I1.InterfaceC0085f) r6
            p000a.a.V(r11)     // Catch: java.lang.Throwable -> L1c
        L19:
            r11 = r6
            r6 = r1
            goto L44
        L1c:
            r10 = move-exception
            goto L86
        L1e:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L26:
            H1.a r1 = r10.f3466h
            java.lang.Object r6 = r10.f3468j
            I1.f r6 = (I1.InterfaceC0085f) r6
            p000a.a.V(r11)     // Catch: java.lang.Throwable -> L1c
            goto L55
        L30:
            p000a.a.V(r11)
            java.lang.Object r11 = r10.f3468j
            I1.f r11 = (I1.InterfaceC0085f) r11
            android.net.Uri r1 = r10.f3470l
            r6 = 0
            r5.registerContentObserver(r1, r6, r2)
            H1.b r1 = r10.f3472n     // Catch: java.lang.Throwable -> L1c
            H1.a r6 = new H1.a     // Catch: java.lang.Throwable -> L1c
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L1c
        L44:
            r10.f3468j = r11     // Catch: java.lang.Throwable -> L1c
            r10.f3466h = r6     // Catch: java.lang.Throwable -> L1c
            r10.f3467i = r4     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r1 = r6.b(r10)     // Catch: java.lang.Throwable -> L1c
            if (r1 != r0) goto L51
            return r0
        L51:
            r9 = r6
            r6 = r11
            r11 = r1
            r1 = r9
        L55:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Throwable -> L1c
            boolean r11 = r11.booleanValue()     // Catch: java.lang.Throwable -> L1c
            if (r11 == 0) goto L80
            r1.c()     // Catch: java.lang.Throwable -> L1c
            android.content.Context r11 = r10.f3473o     // Catch: java.lang.Throwable -> L1c
            android.content.ContentResolver r11 = r11.getContentResolver()     // Catch: java.lang.Throwable -> L1c
            java.lang.String r7 = "animator_duration_scale"
            r8 = 1065353216(0x3f800000, float:1.0)
            float r11 = android.provider.Settings.Global.getFloat(r11, r7, r8)     // Catch: java.lang.Throwable -> L1c
            java.lang.Float r7 = new java.lang.Float     // Catch: java.lang.Throwable -> L1c
            r7.<init>(r11)     // Catch: java.lang.Throwable -> L1c
            r10.f3468j = r6     // Catch: java.lang.Throwable -> L1c
            r10.f3466h = r1     // Catch: java.lang.Throwable -> L1c
            r10.f3467i = r3     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r11 = r6.a(r7, r10)     // Catch: java.lang.Throwable -> L1c
            if (r11 != r0) goto L19
            return r0
        L80:
            r5.unregisterContentObserver(r2)
            j1.l r10 = p025j1.l.f3281a
            return r10
        L86:
            r5.unregisterContentObserver(r2)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p027k0.Z0.k(java.lang.Object):java.lang.Object");
    }
}
