package p033n;

import D1.k;
import E.d;
import E0.c;
import E0.j;
import O.n;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import p000a.a;
import p024j0.AbstractC0174i;
import p024j0.C0190z;
import p024j0.InterfaceC0173h;
import p024j0.X;
import p024j0.k0;
import p027k0.P;
import p028k1.w;
import p032m1.b;
import p035n1.g;
import p039p0.m;
import p041q0.f;
import p041q0.h;
import p041q0.l;
import p041q0.o;
import p041q0.r;
import p045s0.E;
import p045s0.F;
import v1.e;
import w1.i;

/* JADX INFO: renamed from: n.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0274s {
    /* JADX WARN: Code duplicated, block: B:35:0x0063 A[LOOP:0: B:4:0x000d->B:35:0x0063, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x0066 A[EDGE_INSN: B:40:0x0066->B:36:0x0066 BREAK  A[LOOP:0: B:4:0x000d->B:35:0x0063], SYNTHETIC] */
    public static final l a(C0190z c0190z, boolean z2) {
        n nVar = (n) c0190z.f3271z.f;
        InterfaceC0173h interfaceC0173h = null;
        if ((nVar.f1548g & 8) != 0) {
            loop0: while (nVar != null) {
                if ((nVar.f & 8) == 0) {
                    if ((nVar.f1548g & 8) != 0) {
                        break;
                        break;
                    }
                    nVar = nVar.f1550i;
                } else {
                    n nVarE = nVar;
                    d dVar = null;
                    while (nVarE != null) {
                        if (nVarE instanceof k0) {
                            interfaceC0173h = nVarE;
                            break loop0;
                        }
                        if ((nVarE.f & 8) != 0 && (nVarE instanceof AbstractC0174i)) {
                            int i2 = 0;
                            for (n nVar2 = ((AbstractC0174i) nVarE).f3207r; nVar2 != null; nVar2 = nVar2.f1550i) {
                                if ((nVar2.f & 8) != 0) {
                                    i2++;
                                    if (i2 == 1) {
                                        nVarE = nVar2;
                                    } else {
                                        if (dVar == null) {
                                            dVar = new d(new n[16]);
                                        }
                                        if (nVarE != null) {
                                            dVar.b(nVarE);
                                            nVarE = null;
                                        }
                                        dVar.b(nVar2);
                                    }
                                }
                            }
                            if (i2 == 1) {
                            }
                        }
                        nVarE = a.e(dVar);
                    }
                    if ((nVar.f1548g & 8) != 0) {
                        break;
                    }
                    nVar = nVar.f1550i;
                }
            }
        }
        i.b(interfaceC0173h);
        n nVar3 = ((n) ((k0) interfaceC0173h)).f1546d;
        h hVarN = c0190z.n();
        i.b(hVarN);
        return new l(nVar3, z2, c0190z, hVarN);
    }

    public static final long b(int i2, int i3) {
        if (i2 < 0) {
            throw new IllegalArgumentException(("start cannot be negative. [start: " + i2 + ", end: " + i3 + ']').toString());
        }
        if (i3 >= 0) {
            long j2 = (((long) i3) & 4294967295L) | (((long) i2) << 32);
            int i4 = E.f4722c;
            return j2;
        }
        throw new IllegalArgumentException(("end cannot be negative. [start: " + i2 + ", end: " + i3 + ']').toString());
    }

    /* JADX WARN: Code duplicated, block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0012, code lost:
    
        if (r5 == false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int c(int r2, int r3, int r4, boolean r5) {
        /*
            r0 = 0
            if (r3 < r4) goto L9
            if (r5 == 0) goto L6
            goto L26
        L6:
            int r0 = r4 - r3
            goto L26
        L9:
            if (r5 != 0) goto Le
            if (r3 > r2) goto L18
            goto L12
        Le:
            int r1 = r4 - r3
            if (r1 <= r2) goto L18
        L12:
            if (r5 == 0) goto L15
            goto L16
        L15:
            int r2 = r2 - r3
        L16:
            r0 = r2
            goto L26
        L18:
            if (r5 == 0) goto L1d
            if (r3 > r2) goto L24
            goto L21
        L1d:
            int r1 = r4 - r3
            if (r1 <= r2) goto L24
        L21:
            if (r5 != 0) goto L15
            goto L16
        L24:
            if (r5 != 0) goto L6
        L26:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p033n.AbstractC0274s.c(int, int, int, boolean):int");
    }

    public static void d(File file, String str) throws IOException {
        Charset charset = E1.a.f740a;
        i.e(file, "<this>");
        i.e(str, "text");
        i.e(charset, "charset");
        FileOutputStream fileOutputStream = new FileOutputStream(file, true);
        try {
            q(fileOutputStream, str, charset);
            fileOutputStream.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.e(fileOutputStream, th);
                throw th2;
            }
        }
    }

    public static p052w.b e(p052w.b bVar, j jVar, F f, E0.b bVar2, p055x0.d dVar) {
        if (bVar != null && jVar == bVar.f5041a && i.a(f, bVar.f5042b) && bVar2.c() == bVar.f5043c.f719d && dVar == bVar.f5044d) {
            return bVar;
        }
        p052w.b bVar3 = p052w.b.f5040h;
        if (bVar3 != null && jVar == bVar3.f5041a && i.a(f, bVar3.f5042b) && bVar2.c() == bVar3.f5043c.f719d && dVar == bVar3.f5044d) {
            return bVar3;
        }
        p052w.b bVar4 = new p052w.b(jVar, AbstractC0278w.m(f, jVar), new c(bVar2.c(), bVar2.C()), dVar);
        p052w.b.f5040h = bVar4;
        return bVar4;
    }

    public static g f(g gVar, p035n1.h hVar) {
        i.e(hVar, "key");
        if (i.a(gVar.getKey(), hVar)) {
            return gVar;
        }
        return null;
    }

    public static final Class g(w1.d dVar) {
        Class clsA = dVar.a();
        i.c(clsA, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return clsA;
    }

    public static final Class h(C1.b bVar) {
        i.e(bVar, "<this>");
        Class clsA = ((w1.c) bVar).a();
        if (!clsA.isPrimitive()) {
            return clsA;
        }
        String name = clsA.getName();
        switch (name.hashCode()) {
            case -1325958191:
                return !name.equals("double") ? clsA : Double.class;
            case 104431:
                return !name.equals("int") ? clsA : Integer.class;
            case 3039496:
                return !name.equals("byte") ? clsA : Byte.class;
            case 3052374:
                return !name.equals("char") ? clsA : Character.class;
            case 3327612:
                return !name.equals("long") ? clsA : Long.class;
            case 3625364:
                return !name.equals("void") ? clsA : Void.class;
            case 64711720:
                return !name.equals("boolean") ? clsA : Boolean.class;
            case 97526364:
                return !name.equals("float") ? clsA : Float.class;
            case 109413500:
                return !name.equals("short") ? clsA : Short.class;
            default:
                return clsA;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x006c A[LOOP:0: B:4:0x000d->B:37:0x006c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x006f A[EDGE_INSN: B:42:0x006f->B:38:0x006f BREAK  A[LOOP:0: B:4:0x000d->B:37:0x006c], SYNTHETIC] */
    public static final k0 i(C0190z c0190z) {
        n nVar = (n) c0190z.f3271z.f;
        Object obj = null;
        if ((nVar.f1548g & 8) != 0) {
            loop0: while (nVar != null) {
                if ((nVar.f & 8) == 0) {
                    if ((nVar.f1548g & 8) != 0) {
                        break;
                        break;
                    }
                    nVar = nVar.f1550i;
                } else {
                    n nVarE = nVar;
                    d dVar = null;
                    while (nVarE != null) {
                        if (nVarE instanceof k0) {
                            if (((k0) nVarE).w()) {
                                obj = nVarE;
                                break loop0;
                            }
                        } else if ((nVarE.f & 8) != 0 && (nVarE instanceof AbstractC0174i)) {
                            int i2 = 0;
                            for (n nVar2 = ((AbstractC0174i) nVarE).f3207r; nVar2 != null; nVar2 = nVar2.f1550i) {
                                if ((nVar2.f & 8) != 0) {
                                    i2++;
                                    if (i2 == 1) {
                                        nVarE = nVar2;
                                    } else {
                                        if (dVar == null) {
                                            dVar = new d(new n[16]);
                                        }
                                        if (nVarE != null) {
                                            dVar.b(nVarE);
                                            nVarE = null;
                                        }
                                        dVar.b(nVar2);
                                    }
                                }
                            }
                            if (i2 == 1) {
                            }
                        }
                        nVarE = a.e(dVar);
                    }
                    if ((nVar.f1548g & 8) != 0) {
                        break;
                    }
                    nVar = nVar.f1550i;
                }
            }
        }
        return (k0) obj;
    }

    public static p035n1.i j(g gVar, p035n1.h hVar) {
        i.e(hVar, "key");
        return i.a(gVar.getKey(), hVar) ? p035n1.j.f4096d : gVar;
    }

    public static p035n1.i k(g gVar, p035n1.i iVar) {
        i.e(iVar, "context");
        return iVar == p035n1.j.f4096d ? gVar : (p035n1.i) iVar.s(gVar, p035n1.b.f4091g);
    }

    public static ArrayList l(File file) throws IOException {
        Charset charset = E1.a.f740a;
        i.e(file, "<this>");
        i.e(charset, "charset");
        ArrayList arrayList = new ArrayList();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), charset));
        try {
            for (String str : (D1.a) D1.i.W(new k(1, bufferedReader))) {
                i.e(str, "it");
                arrayList.add(str);
            }
            bufferedReader.close();
            return arrayList;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.e(bufferedReader, th);
                throw th2;
            }
        }
    }

    public static String m(File file) throws IOException {
        Charset charset = E1.a.f740a;
        i.e(charset, "charset");
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        try {
            String strL = AbstractC0278w.l(inputStreamReader);
            inputStreamReader.close();
            return strL;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.e(inputStreamReader, th);
                throw th2;
            }
        }
    }

    public static final long n(float f, long j2) {
        return p004b0.c.c(Math.max(0.0f, U.a.b(j2) - f), Math.max(0.0f, U.a.c(j2) - f));
    }

    public static final void o(l lVar, int i2, p039p0.k kVar) {
        d dVar = new d(new l[16]);
        List listG = lVar.g(false, false, false);
        while (true) {
            dVar.d(dVar.f, listG);
            while (dVar.k()) {
                l lVar2 = (l) dVar.m(dVar.f - 1);
                if (P.o(lVar2)) {
                    r rVar = o.f4577i;
                    h hVar = lVar2.f4550d;
                    LinkedHashMap linkedHashMap = hVar.f4542d;
                    if (linkedHashMap.containsKey(rVar)) {
                        continue;
                    } else {
                        X xC = lVar2.c();
                        if (xC == null) {
                            a.U("Expected semantics node to have a coordinator.");
                            throw null;
                        }
                        U.d dVarL = w.l(xC);
                        int iRound = Math.round(dVarL.f1683a);
                        int iRound2 = Math.round(dVarL.f1684b);
                        int iRound3 = Math.round(dVarL.f1685c);
                        int iRound4 = Math.round(dVarL.f1686d);
                        E0.h hVar2 = new E0.h(iRound, iRound2, iRound3, iRound4);
                        if (iRound < iRound3 && iRound2 < iRound4) {
                            Object obj = hVar.f4542d.get(p041q0.g.f4522e);
                            if (obj == null) {
                                obj = null;
                            }
                            e eVar = (e) obj;
                            Object obj2 = linkedHashMap.get(o.f4584p);
                            f fVar = (f) (obj2 != null ? obj2 : null);
                            if (eVar == null || fVar == null || ((Number) fVar.f4516b.d()).floatValue() <= 0.0f) {
                                listG = lVar2.g(false, false, false);
                            } else {
                                int i3 = i2 + 1;
                                kVar.j(new m(lVar2, i3, hVar2, xC));
                                o(lVar2, i3, kVar);
                            }
                        }
                    }
                }
            }
            return;
        }
    }

    public static void p(File file, String str) throws IOException {
        Charset charset = E1.a.f740a;
        i.e(file, "<this>");
        i.e(str, "text");
        i.e(charset, "charset");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            q(fileOutputStream, str, charset);
            fileOutputStream.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.e(fileOutputStream, th);
                throw th2;
            }
        }
    }

    public static final void q(FileOutputStream fileOutputStream, String str, Charset charset) throws IOException {
        i.e(str, "text");
        if (str.length() < 16384) {
            byte[] bytes = str.getBytes(charset);
            i.d(bytes, "getBytes(...)");
            fileOutputStream.write(bytes);
            return;
        }
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        CharsetEncoder charsetEncoderOnUnmappableCharacter = charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        CharBuffer charBufferAllocate = CharBuffer.allocate(8192);
        i.b(charsetEncoderOnUnmappableCharacter);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8192 * ((int) Math.ceil(charsetEncoderOnUnmappableCharacter.maxBytesPerChar())));
        i.d(byteBufferAllocate, "allocate(...)");
        int i2 = 0;
        int i3 = 0;
        while (i2 < str.length()) {
            int iMin = Math.min(8192 - i3, str.length() - i2);
            int i4 = i2 + iMin;
            char[] cArrArray = charBufferAllocate.array();
            i.d(cArrArray, "array(...)");
            str.getChars(i2, i4, cArrArray, i3);
            charBufferAllocate.limit(iMin + i3);
            i3 = 1;
            if (!charsetEncoderOnUnmappableCharacter.encode(charBufferAllocate, byteBufferAllocate, i4 == str.length()).isUnderflow()) {
                throw new IllegalStateException("Check failed.");
            }
            fileOutputStream.write(byteBufferAllocate.array(), 0, byteBufferAllocate.position());
            if (charBufferAllocate.position() != charBufferAllocate.limit()) {
                charBufferAllocate.put(0, charBufferAllocate.get());
            } else {
                i3 = 0;
            }
            charBufferAllocate.clear();
            byteBufferAllocate.clear();
            i2 = i4;
        }
    }
}
