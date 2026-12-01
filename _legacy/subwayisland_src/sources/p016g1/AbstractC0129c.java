package p016g1;

import C.AbstractC0026n;
import E1.p;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.RemoteViews;
import com.subwayisland.R;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import p000a.a;
import p004b0.c;
import p025j1.h;
import p028k1.l;
import p028k1.t;
import w1.i;

/* JADX INFO: renamed from: g1.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0129c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SimpleDateFormat f2612a = new SimpleDateFormat("HH:mm", Locale.getDefault());

    /* JADX WARN: Code duplicated, block: B:101:0x019a  */
    /* JADX WARN: Code duplicated, block: B:102:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:111:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:115:0x01dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x01de  */
    /* JADX WARN: Code duplicated, block: B:119:0x01f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:121:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:124:0x020f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0218  */
    /* JADX WARN: Code duplicated, block: B:129:0x0221  */
    /* JADX WARN: Code duplicated, block: B:131:0x022c  */
    /* JADX WARN: Code duplicated, block: B:133:0x0230  */
    /* JADX WARN: Code duplicated, block: B:134:0x0237  */
    /* JADX WARN: Code duplicated, block: B:136:0x0259  */
    /* JADX WARN: Code duplicated, block: B:138:0x0263  */
    /* JADX WARN: Code duplicated, block: B:141:0x026a  */
    /* JADX WARN: Code duplicated, block: B:143:0x026d  */
    /* JADX WARN: Code duplicated, block: B:145:0x0272  */
    /* JADX WARN: Code duplicated, block: B:148:0x0279  */
    /* JADX WARN: Code duplicated, block: B:150:0x027c  */
    /* JADX WARN: Code duplicated, block: B:156:0x028d  */
    /* JADX WARN: Code duplicated, block: B:157:0x028f  */
    /* JADX WARN: Code duplicated, block: B:159:0x0292  */
    /* JADX WARN: Code duplicated, block: B:162:0x029d  */
    /* JADX WARN: Code duplicated, block: B:163:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:165:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:169:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:171:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:173:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:174:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:176:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:178:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:182:0x02de  */
    /* JADX WARN: Code duplicated, block: B:185:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:187:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:189:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:191:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:192:0x030c  */
    /* JADX WARN: Code duplicated, block: B:194:0x0310 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:195:0x0312  */
    /* JADX WARN: Code duplicated, block: B:196:0x0315  */
    /* JADX WARN: Code duplicated, block: B:197:0x0317  */
    /* JADX WARN: Code duplicated, block: B:200:0x032f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:201:0x0331  */
    /* JADX WARN: Code duplicated, block: B:202:0x0333 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:203:0x0335  */
    /* JADX WARN: Code duplicated, block: B:204:0x0345  */
    /* JADX WARN: Code duplicated, block: B:206:0x034a  */
    /* JADX WARN: Code duplicated, block: B:207:0x0350  */
    /* JADX WARN: Code duplicated, block: B:208:0x0352  */
    /* JADX WARN: Code duplicated, block: B:209:0x0358 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:212:0x0360  */
    /* JADX WARN: Code duplicated, block: B:213:0x0362  */
    /* JADX WARN: Code duplicated, block: B:215:0x0365  */
    /* JADX WARN: Code duplicated, block: B:227:0x038e  */
    /* JADX WARN: Code duplicated, block: B:231:0x0395  */
    /* JADX WARN: Code duplicated, block: B:232:0x0398  */
    /* JADX WARN: Code duplicated, block: B:233:0x039a  */
    /* JADX WARN: Code duplicated, block: B:234:0x039d  */
    /* JADX WARN: Code duplicated, block: B:236:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:237:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:239:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:242:0x03c1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:246:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:248:0x0403  */
    /* JADX WARN: Code duplicated, block: B:249:0x0407  */
    /* JADX WARN: Code duplicated, block: B:251:0x0413  */
    /* JADX WARN: Code duplicated, block: B:254:0x041d  */
    /* JADX WARN: Code duplicated, block: B:255:0x042a  */
    /* JADX WARN: Code duplicated, block: B:256:0x042c  */
    /* JADX WARN: Code duplicated, block: B:259:0x0435  */
    /* JADX WARN: Code duplicated, block: B:262:0x043f  */
    /* JADX WARN: Code duplicated, block: B:265:0x0447  */
    /* JADX WARN: Code duplicated, block: B:268:0x044e  */
    /* JADX WARN: Code duplicated, block: B:270:0x0455  */
    /* JADX WARN: Code duplicated, block: B:272:0x0459  */
    /* JADX WARN: Code duplicated, block: B:273:0x045e  */
    /* JADX WARN: Code duplicated, block: B:275:0x0462  */
    /* JADX WARN: Code duplicated, block: B:276:0x0469  */
    /* JADX WARN: Code duplicated, block: B:279:0x0475  */
    /* JADX WARN: Code duplicated, block: B:281:0x0479  */
    /* JADX WARN: Code duplicated, block: B:283:0x0480  */
    /* JADX WARN: Code duplicated, block: B:284:0x0482  */
    /* JADX WARN: Code duplicated, block: B:286:0x0488 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:288:0x048c  */
    /* JADX WARN: Code duplicated, block: B:291:0x0491 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:293:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:295:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:299:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:301:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:305:0x0559  */
    /* JADX WARN: Code duplicated, block: B:308:0x0567  */
    /* JADX WARN: Code duplicated, block: B:315:0x0585  */
    /* JADX WARN: Code duplicated, block: B:318:0x058a  */
    /* JADX WARN: Code duplicated, block: B:319:0x058c  */
    /* JADX WARN: Code duplicated, block: B:321:0x0593  */
    /* JADX WARN: Code duplicated, block: B:325:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:327:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:329:0x05c1  */
    /* JADX WARN: Code duplicated, block: B:354:0x062d  */
    /* JADX WARN: Code duplicated, block: B:355:0x0631  */
    /* JADX WARN: Code duplicated, block: B:358:0x063f  */
    /* JADX WARN: Code duplicated, block: B:359:0x0643  */
    /* JADX WARN: Code duplicated, block: B:361:0x0648  */
    /* JADX WARN: Code duplicated, block: B:369:0x0613 A[EDGE_INSN: B:369:0x0613->B:352:0x0613 BREAK  A[LOOP:0: B:323:0x05a5->B:351:0x060b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:374:0x04f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:71:0x011f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0138  */
    /* JADX WARN: Code duplicated, block: B:73:0x0141  */
    /* JADX WARN: Code duplicated, block: B:78:0x014d  */
    /* JADX WARN: Code duplicated, block: B:80:0x0150  */
    /* JADX WARN: Code duplicated, block: B:81:0x0157  */
    /* JADX WARN: Code duplicated, block: B:83:0x015c  */
    /* JADX WARN: Code duplicated, block: B:85:0x0160  */
    /* JADX WARN: Code duplicated, block: B:87:0x0164  */
    /* JADX WARN: Code duplicated, block: B:88:0x0178  */
    /* JADX WARN: Code duplicated, block: B:90:0x017b  */
    /* JADX WARN: Code duplicated, block: B:91:0x017e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0182  */
    /* JADX WARN: Code duplicated, block: B:96:0x0189  */
    /* JADX WARN: Code duplicated, block: B:98:0x018c  */
    /* JADX WARN: Code duplicated, block: B:99:0x0197  */
    /* JADX WARN: Instruction removed from duplicated block: B:203:0x0335, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:236:0x03a3, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:71:0x011f, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:87:0x0164, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v116 */
    /* JADX WARN: Type inference failed for: r0v117, types: [k1.t] */
    /* JADX WARN: Type inference failed for: r0v131 */
    /* JADX WARN: Type inference failed for: r0v132 */
    /* JADX WARN: Type inference failed for: r0v35, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v36 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r28v10 */
    /* JADX WARN: Type inference failed for: r28v11 */
    /* JADX WARN: Type inference failed for: r28v12 */
    /* JADX WARN: Type inference failed for: r28v13 */
    /* JADX WARN: Type inference failed for: r28v14 */
    /* JADX WARN: Type inference failed for: r28v15 */
    /* JADX WARN: Type inference failed for: r28v16 */
    /* JADX WARN: Type inference failed for: r28v17 */
    /* JADX WARN: Type inference failed for: r28v3 */
    /* JADX WARN: Type inference failed for: r28v4 */
    /* JADX WARN: Type inference failed for: r28v5 */
    /* JADX WARN: Type inference failed for: r28v6 */
    /* JADX WARN: Type inference failed for: r28v7 */
    /* JADX WARN: Type inference failed for: r28v8 */
    /* JADX WARN: Type inference failed for: r28v9 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.List] */
    public static RemoteViews a(Context context, p pVar, PendingIntent pendingIntent, boolean z2) {
        String strConcat;
        Integer num;
        RemoteViews remoteViews;
        String strConcat2;
        String str;
        Integer num2;
        String str2;
        Integer num3;
        String strF;
        String strI;
        String str3;
        List list;
        String str4;
        G g2;
        LinkedHashSet linkedHashSet;
        String str5;
        ?? arrayList;
        int[] iArr;
        int i2;
        int i3;
        int i4;
        String str6;
        ?? U1;
        ?? r10;
        String string;
        String str7;
        Integer num4;
        String strF2;
        String str8;
        Integer num5;
        ?? r28;
        Integer num6;
        Object objK;
        ?? r29;
        String str9;
        ?? r210;
        String str10;
        ?? r211;
        String str11;
        String str12;
        RemoteViews remoteViews2;
        Bitmap bitmapF;
        String str13;
        int i5;
        int i6;
        G gR;
        Integer num7;
        Integer num8;
        int size;
        Integer numValueOf;
        int i7;
        int iIntValue;
        int i8;
        int iS;
        int size2;
        boolean z3;
        float fR;
        int[] iArr2;
        StringBuilder sb;
        String str14;
        String str15;
        int i9;
        int i10;
        int i11;
        String str16;
        String string2;
        int i12;
        int i13;
        int i14;
        Object objK2;
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3;
        int i15;
        int[] iArr3;
        int i16;
        int i17;
        ?? r212;
        int i18;
        int i19;
        String strConcat3;
        G g3;
        Bitmap bitmapH;
        Integer num9;
        Integer num10;
        String str17;
        String string3;
        String str18;
        String str19;
        String string4;
        String strH;
        RemoteViews remoteViews3 = new RemoteViews("com.subwayisland", R.layout.island_expand);
        float f = context.getResources().getDisplayMetrics().density;
        long jCurrentTimeMillis = System.currentTimeMillis();
        i.e(pVar, "state");
        G gR2 = AbstractC0127a.r(pVar);
        String str20 = pVar.f2685o;
        boolean z4 = pVar.f2688r;
        boolean z5 = !z4 && (str20 != null || (pVar.e() && pVar.d()));
        H h2 = pVar.f2680j;
        String str21 = pVar.f2673b;
        String str22 = pVar.f2675d;
        String str23 = pVar.f2674c;
        Integer num11 = pVar.f2692v;
        if (z5) {
            if (str20 == null) {
                strH = pVar.h();
                if (strH == null) {
                    strH = "步行换乘";
                }
            } else {
                strH = str20;
            }
            num = num11;
            strConcat = strH;
        } else {
            String strB = pVar.b();
            if (strB != null) {
                strConcat = strB;
            } else if (str23 != null) {
                strConcat = str23;
            } else if (str22 != null) {
                strConcat = str22;
            } else if (str21 == null) {
                strB = h2.a();
                strConcat = strB;
            } else {
                strConcat = str21;
            }
            int iIntValue2 = num11 != null ? num11.intValue() : -1;
            if (z4) {
                num = num11;
                if (str22 != null) {
                    strConcat = str22;
                }
                strConcat = "已到达 ".concat(strConcat);
            } else {
                num = num11;
                if (!pVar.d()) {
                    if (iIntValue2 == 0) {
                        strConcat = "上车站 ".concat(strConcat);
                    } else {
                        if (iIntValue2 > 0) {
                            f = f;
                            int i20 = iIntValue2 + 1;
                            remoteViews = remoteViews3;
                            strConcat2 = "第" + i20 + "站 " + strConcat;
                        } else {
                            f = f;
                            remoteViews = remoteViews3;
                            if (str23 != null) {
                                strConcat2 = "下一站 ".concat(str23);
                            } else if (str22 != null) {
                                strConcat2 = "开往 ".concat(str22);
                            }
                        }
                        strConcat = strConcat2;
                    }
                    str = pVar.f2681k;
                    num2 = pVar.f2676e;
                    String str24 = strConcat;
                    if (z5) {
                        if (str != null || E1.i.o0(str)) {
                            str18 = null;
                        } else {
                            str18 = str;
                        }
                        if (str18 != null) {
                            string4 = pVar.f2682l;
                            if (string4 == null && (str20 == null || (string4 = E1.i.A0(E1.i.s0(str20, "步行至")).toString()) == null || E1.i.o0(string4))) {
                                string4 = null;
                            }
                            if (string4 != null) {
                                str2 = str;
                                strI = "前往 " + string4 + " 换乘 " + str18;
                            } else {
                                str2 = str;
                                strI = "换乘 ".concat(str18);
                            }
                        } else {
                            str2 = str;
                            if (str22 != null || E1.i.o0(str22)) {
                                str19 = null;
                            } else {
                                str19 = str22;
                            }
                            if (str19 != null) {
                                strI = "出站后前往 ".concat(str19);
                            } else {
                                strI = "按导航指引步行";
                            }
                        }
                    } else {
                        str2 = str;
                        if (z4) {
                            str3 = pVar.f2686p;
                            if (str3 != null) {
                                strI = "从" + str3 + "出站";
                            } else {
                                strI = null;
                            }
                            if (strI == null) {
                                strI = "请拿好您的随身物品有序下车";
                            }
                        } else {
                            num3 = pVar.f2687q;
                            if (num3 == null) {
                                strF = null;
                            } else {
                                if (num3.intValue() <= 0) {
                                    num3 = null;
                                }
                                if (num3 != null) {
                                    strF = AbstractC0026n.f("等待 ", num3.intValue(), " 分钟");
                                } else {
                                    strF = null;
                                }
                            }
                            if (strF != null) {
                                strI = strF.concat("上车");
                            } else if ((pVar.d() && (num2 == null || num2.intValue() > 2)) || (strI = pVar.i()) == null) {
                                if (num2 == null && num2.intValue() > 0 && str22 != null) {
                                    strI = "剩余 " + num2 + " 站 " + str22 + " 下车";
                                } else if (num2 == null && num2.intValue() > 0) {
                                    strI = "剩余 " + num2 + " 站";
                                } else if (str22 != null) {
                                    strI = "开往 ".concat(str22);
                                } else {
                                    strI = h2.a().concat("导航中");
                                }
                            }
                        }
                    }
                    String str25 = strI;
                    list = pVar.f2691u;
                    if (z5) {
                        str4 = "";
                        if (list.size() >= 2) {
                            iArr = gR2.f2585a;
                            arrayList = new ArrayList(3);
                            i3 = 0;
                            for (i2 = 3; i3 < i2; i2 = 3) {
                                i4 = iArr[i3];
                                if (i4 < 0) {
                                    str6 = str4;
                                } else {
                                    str6 = (String) list.get(c.s(i4, 0, list.size() - 1));
                                }
                                arrayList.add(str6);
                                i3++;
                                gR2 = gR2;
                                iArr = iArr;
                            }
                        } else {
                            g2 = gR2;
                            linkedHashSet = new LinkedHashSet(3);
                            if (str23 != null) {
                                if (E1.i.o0(str23)) {
                                    str23 = null;
                                }
                                if (str23 != null) {
                                    linkedHashSet.add(str23);
                                }
                            }
                            if (str22 != null) {
                                if (E1.i.o0(str22)) {
                                    str22 = null;
                                }
                                if (str22 != null) {
                                    linkedHashSet.add(str22);
                                }
                            }
                            if (linkedHashSet.isEmpty() && str21 != null) {
                                if (E1.i.o0(str21)) {
                                    str5 = null;
                                } else {
                                    str5 = str21;
                                }
                                if (str5 != null) {
                                    linkedHashSet.add(str5);
                                }
                            }
                            U1 = l.u0(linkedHashSet);
                        }
                        r10 = U1;
                        if (str21 != null) {
                            string = E1.i.A0(str21).toString();
                        } else {
                            string = null;
                        }
                        if (string == null) {
                            string = str4;
                        }
                        if (string.length() != 0) {
                            E1.i.s0(E1.i.s0(string, "地铁"), "公交");
                        }
                        if (str2 != null) {
                            if (E1.i.o0(str2)) {
                                str17 = null;
                            } else {
                                str17 = str2;
                            }
                            if (str17 != null) {
                                string3 = E1.i.A0(str17).toString();
                                if (string3 == null) {
                                    string3 = str4;
                                }
                                if (string3.length() != 0) {
                                    E1.i.s0(E1.i.s0(string3, "地铁"), "公交");
                                }
                            }
                        }
                        str7 = pVar.f2677g;
                        num4 = pVar.f;
                        if (z5) {
                            num9 = pVar.f2684n;
                            if (num9 != null || (strF2 = AbstractC0026n.f("约 ", num9.intValue(), " 分钟")) == null) {
                                num10 = pVar.f2683m;
                                if (num10 != null) {
                                    strF2 = AbstractC0026n.f("步行 ", num10.intValue(), " 米");
                                } else {
                                    strF2 = "步行中";
                                }
                            }
                        } else if (z4) {
                            strF2 = "已到达";
                        } else if (num4 == null && num4.intValue() > 0) {
                            strF2 = num4 + "分钟";
                        } else if (str7 != null) {
                            strF2 = str7;
                        } else if (num2 != null) {
                            strF2 = "剩余 " + num2 + " 站";
                        } else {
                            strF2 = "行程进行中";
                        }
                        str8 = strF2;
                        if (z5) {
                            r211 = r10;
                            num6 = num2;
                            str10 = str4;
                        } else {
                            if (z4 && num4 != null) {
                                if (num4.intValue() > 0) {
                                    num5 = num4;
                                } else {
                                    num5 = null;
                                }
                                if (num5 != null) {
                                    try {
                                        r28 = r10;
                                        num6 = num2;
                                        try {
                                            objK = f2612a.format(new Date((((long) num5.intValue()) * 60000) + jCurrentTimeMillis));
                                            r29 = r28;
                                        } catch (Throwable th) {
                                            th = th;
                                            objK = a.k(th);
                                            r29 = r28;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        r28 = r10;
                                        num6 = num2;
                                    }
                                    if (objK instanceof h) {
                                        objK = str4;
                                    }
                                    str9 = (String) objK;
                                    r210 = r29;
                                } else {
                                    r210 = r10;
                                    num6 = num2;
                                    str9 = str4;
                                }
                            } else {
                                r210 = r10;
                                num6 = num2;
                                str9 = str4;
                            }
                            str10 = str9;
                            r211 = r210;
                        }
                        if (z5) {
                            str12 = str4;
                        } else {
                            if (!z4) {
                                str11 = str4;
                            } else if (pVar.e()) {
                                str11 = "到达 · " + pVar.h();
                            } else {
                                str11 = "到达";
                                if ((num4 != null || num4.intValue() <= 0) && str7 == null) {
                                    str11 = str4;
                                }
                            }
                            str12 = str11;
                        }
                        i.e(str24, "title");
                        i.e(str25, "sub");
                        i.e(str8, "eta");
                        i.e(str10, "clock");
                        i.e(str12, "etaTail");
                        i.e(h2, "mode");
                        remoteViews2 = remoteViews;
                        remoteViews2.setTextViewText(R.id.islandTitle, str24);
                        remoteViews2.setTextViewText(R.id.islandSub, str25);
                        if (z5) {
                            bitmapH = q.h((int) (15 * f));
                            if (bitmapH != null) {
                                remoteViews2.setImageViewBitmap(R.id.islandSubIcon, bitmapH);
                            }
                        } else {
                            bitmapF = q.f(context, h2, (int) (15 * f));
                            if (bitmapF != null) {
                                remoteViews2.setImageViewBitmap(R.id.islandSubIcon, bitmapF);
                            }
                        }
                        if (z5) {
                            remoteViews2.setViewVisibility(R.id.islandTrack, 8);
                            i14 = R.id.islandSub;
                            str16 = str8;
                            str14 = str10;
                            str15 = str12;
                            i12 = 8;
                        } else {
                            if (str2 != null || E1.i.o0(str2)) {
                                str13 = null;
                            } else {
                                str13 = str2;
                            }
                            i5 = (int) (328 * f);
                            if (i5 < 1) {
                                i5 = 1;
                            }
                            i6 = (int) (f * 68.0f);
                            if (i6 < 1) {
                                i6 = 1;
                            }
                            gR = AbstractC0127a.r(pVar);
                            if (z4) {
                                fR = 1.0f;
                            } else {
                                num7 = pVar.f2679i;
                                if (num7 != null) {
                                    iS = num7.intValue();
                                } else {
                                    num8 = pVar.f2678h;
                                    if (num8 != null) {
                                        iIntValue = num8.intValue();
                                        i8 = 1;
                                        i7 = 2;
                                    } else {
                                        size = list.size();
                                        numValueOf = Integer.valueOf(size);
                                        i7 = 2;
                                        if (size < 2) {
                                            numValueOf = null;
                                        }
                                        if (numValueOf != null) {
                                            iIntValue = numValueOf.intValue();
                                            i8 = 1;
                                        } else {
                                            iS = 0;
                                        }
                                    }
                                    if (iIntValue > i8) {
                                        size2 = list.size();
                                        if (i7 <= size2 || size2 >= iIntValue) {
                                            z3 = false;
                                        } else {
                                            z3 = true;
                                        }
                                        if (num == null && !z3) {
                                            iS = c.s((num.intValue() * 100) / (iIntValue - 1), 0, 99);
                                        } else if (num6 != null) {
                                            iS = c.s(((iIntValue - num6.intValue()) * 100) / iIntValue, 0, 99);
                                        } else {
                                            iS = 0;
                                        }
                                    } else {
                                        iS = 0;
                                    }
                                }
                                fR = c.r(iS / 100.0f, 0.0f, 0.99f);
                            }
                            int i21 = (int) (100 * fR);
                            boolean zE = pVar.e();
                            iArr2 = gR.f2585a;
                            sb = new StringBuilder();
                            String str26 = str4;
                            sb.append((CharSequence) str26);
                            str14 = str10;
                            str15 = str12;
                            i10 = 0;
                            i11 = 0;
                            for (i9 = 3; i10 < i9; i9 = 3) {
                                int i22 = iArr2[i10];
                                String str27 = str8;
                                int[] iArr4 = iArr2;
                                i15 = i11 + 1;
                                if (i15 > 1) {
                                    sb.append((CharSequence) ",");
                                }
                                sb.append((CharSequence) String.valueOf(i22));
                                i10++;
                                i11 = i15;
                                str8 = str27;
                                iArr2 = iArr4;
                            }
                            str16 = str8;
                            sb.append((CharSequence) str26);
                            String string5 = sb.toString();
                            i.d(string5, "toString(...)");
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(str21);
                            sb2.append("|");
                            sb2.append(h2);
                            sb2.append("|");
                            sb2.append(string5);
                            sb2.append("|");
                            AbstractC0026n.o(sb2, gR.f2586b, "|", str13, "|");
                            sb2.append(i5);
                            sb2.append("|");
                            sb2.append(i21);
                            sb2.append("|");
                            sb2.append(zE);
                            sb2.append("|");
                            sb2.append(gR.f2588d);
                            sb2.append("|");
                            sb2.append(gR.f2589e);
                            string2 = sb2.toString();
                            if (i.a(string2, AbstractC0127a.f2600e) || (bitmap3 = AbstractC0127a.f) == null) {
                                i12 = 8;
                                int i23 = i5;
                                i13 = R.id.islandTrack;
                                i14 = R.id.islandSub;
                                try {
                                    objK2 = AbstractC0127a.h(pVar, i23, i6, f, gR, str13, fR);
                                } catch (Throwable th3) {
                                    objK2 = a.k(th3);
                                }
                                if (objK2 instanceof h) {
                                    objK2 = null;
                                }
                                bitmap = (Bitmap) objK2;
                                if (bitmap == null) {
                                    bitmap2 = null;
                                } else {
                                    AbstractC0127a.f2600e = string2;
                                    AbstractC0127a.f = bitmap;
                                    bitmap2 = bitmap;
                                }
                            } else {
                                bitmap2 = bitmap3;
                                i12 = 8;
                                i13 = R.id.islandTrack;
                                i14 = R.id.islandSub;
                            }
                            if (bitmap2 != null) {
                                remoteViews2.setImageViewBitmap(i13, bitmap2);
                            }
                        }
                        iArr3 = new int[]{R.id.islandName0, R.id.islandName1, R.id.islandName2};
                        i16 = 0;
                        i17 = 0;
                        r212 = r211;
                        while (true) {
                            int i24 = -1979711488;
                            if (i17 < 3) {
                                break;
                            }
                            i19 = iArr3[i17];
                            int i25 = i16 + 1;
                            ?? r7 = r212;
                            strConcat3 = (String) l.i0(i16, r7);
                            if (strConcat3 != null || E1.i.o0(strConcat3)) {
                                g3 = g2;
                                remoteViews2.setViewVisibility(i19, 4);
                            } else {
                                remoteViews2.setViewVisibility(i19, 0);
                                if (strConcat3.length() > 9) {
                                    strConcat3 = E1.i.z0(strConcat3, i12).concat("…");
                                }
                                remoteViews2.setTextViewText(i19, strConcat3);
                                g3 = g2;
                                boolean z6 = i16 == g3.f2586b;
                                remoteViews2.setTextViewTextSize(i19, 2, z6 ? 15.5f : 13.5f);
                                if (z6) {
                                    i24 = z2 ? -15066598 : -1;
                                } else if (!z2) {
                                    i24 = -1275068417;
                                }
                                remoteViews2.setTextColor(i19, i24);
                            }
                            i17++;
                            i16 = i25;
                            r212 = r7;
                            g2 = g3;
                        }
                        remoteViews2.setTextViewText(R.id.islandEta, str16);
                        remoteViews2.setTextViewText(R.id.islandClock, str14);
                        remoteViews2.setTextViewText(R.id.islandEtaTail, str15);
                        if (z2) {
                            i18 = R.drawable.bg_end_btn_light;
                        } else {
                            i18 = R.drawable.bg_end_btn_dark;
                        }
                        remoteViews2.setInt(R.id.islandEndBtn, "setBackgroundResource", i18);
                        if (pendingIntent != null) {
                            remoteViews2.setOnClickPendingIntent(R.id.islandEndBtn, pendingIntent);
                        } else {
                            remoteViews2.setViewVisibility(R.id.islandEndBtn, i12);
                        }
                        if (z2) {
                            remoteViews2.setTextColor(R.id.islandTitle, -15066598);
                            remoteViews2.setTextColor(i14, -1979711488);
                            remoteViews2.setTextColor(R.id.islandEta, -15066598);
                            remoteViews2.setTextColor(R.id.islandClock, -4038386);
                            remoteViews2.setTextColor(R.id.islandEtaTail, -1979711488);
                            remoteViews2.setTextColor(R.id.islandEndBtn, -4038386);
                        }
                        return remoteViews2;
                    }
                    arrayList = t.f3712d;
                    str4 = "";
                    g2 = gR2;
                    U1 = arrayList;
                    r10 = U1;
                    if (str21 != null) {
                        string = E1.i.A0(str21).toString();
                    } else {
                        string = null;
                    }
                    if (string == null) {
                        string = str4;
                    }
                    if (string.length() != 0) {
                        E1.i.s0(E1.i.s0(string, "地铁"), "公交");
                    }
                    if (str2 != null) {
                        if (E1.i.o0(str2)) {
                            str17 = str2;
                        } else {
                            str17 = null;
                        }
                        if (str17 != null) {
                            string3 = E1.i.A0(str17).toString();
                            if (string3 == null) {
                                string3 = str4;
                            }
                            if (string3.length() != 0) {
                                E1.i.s0(E1.i.s0(string3, "地铁"), "公交");
                            }
                        }
                    }
                    str7 = pVar.f2677g;
                    num4 = pVar.f;
                    if (z5) {
                        num9 = pVar.f2684n;
                        if (num9 != null) {
                            num10 = pVar.f2683m;
                            if (num10 != null) {
                                strF2 = AbstractC0026n.f("步行 ", num10.intValue(), " 米");
                            } else {
                                strF2 = "步行中";
                            }
                        } else {
                            num10 = pVar.f2683m;
                            if (num10 != null) {
                                strF2 = AbstractC0026n.f("步行 ", num10.intValue(), " 米");
                            } else {
                                strF2 = "步行中";
                            }
                        }
                    } else if (z4) {
                        strF2 = "已到达";
                    } else if (num4 == null) {
                        if (str7 != null) {
                            strF2 = str7;
                        } else if (num2 != null) {
                            strF2 = "剩余 " + num2 + " 站";
                        } else {
                            strF2 = "行程进行中";
                        }
                    } else if (str7 != null) {
                        strF2 = str7;
                    } else if (num2 != null) {
                        strF2 = "剩余 " + num2 + " 站";
                    } else {
                        strF2 = "行程进行中";
                    }
                    str8 = strF2;
                    if (z5) {
                        r211 = r10;
                        num6 = num2;
                        str10 = str4;
                    } else {
                        if (z4) {
                            r210 = r10;
                            num6 = num2;
                            str9 = str4;
                        } else {
                            if (num4.intValue() > 0) {
                                num5 = num4;
                            } else {
                                num5 = null;
                            }
                            if (num5 != null) {
                                r28 = r10;
                                num6 = num2;
                                objK = f2612a.format(new Date((((long) num5.intValue()) * 60000) + jCurrentTimeMillis));
                                r29 = r28;
                                if (objK instanceof h) {
                                    objK = str4;
                                }
                                str9 = (String) objK;
                                r210 = r29;
                            } else {
                                r210 = r10;
                                num6 = num2;
                                str9 = str4;
                            }
                        }
                        str10 = str9;
                        r211 = r210;
                    }
                    if (z5) {
                        str12 = str4;
                    } else {
                        if (!z4) {
                            str11 = str4;
                        } else if (pVar.e()) {
                            str11 = "到达 · " + pVar.h();
                        } else {
                            str11 = "到达";
                            if (num4 != null) {
                                str11 = str4;
                            } else {
                                str11 = str4;
                            }
                        }
                        str12 = str11;
                    }
                    i.e(str24, "title");
                    i.e(str25, "sub");
                    i.e(str8, "eta");
                    i.e(str10, "clock");
                    i.e(str12, "etaTail");
                    i.e(h2, "mode");
                    remoteViews2 = remoteViews;
                    remoteViews2.setTextViewText(R.id.islandTitle, str24);
                    remoteViews2.setTextViewText(R.id.islandSub, str25);
                    if (z5) {
                        bitmapH = q.h((int) (15 * f));
                        if (bitmapH != null) {
                            remoteViews2.setImageViewBitmap(R.id.islandSubIcon, bitmapH);
                        }
                    } else {
                        bitmapF = q.f(context, h2, (int) (15 * f));
                        if (bitmapF != null) {
                            remoteViews2.setImageViewBitmap(R.id.islandSubIcon, bitmapF);
                        }
                    }
                    if (z5) {
                        remoteViews2.setViewVisibility(R.id.islandTrack, 8);
                        i14 = R.id.islandSub;
                        str16 = str8;
                        str14 = str10;
                        str15 = str12;
                        i12 = 8;
                    } else {
                        if (str2 != null) {
                            str13 = null;
                        } else {
                            str13 = null;
                        }
                        i5 = (int) (328 * f);
                        if (i5 < 1) {
                            i5 = 1;
                        }
                        i6 = (int) (f * 68.0f);
                        if (i6 < 1) {
                            i6 = 1;
                        }
                        gR = AbstractC0127a.r(pVar);
                        if (z4) {
                            fR = 1.0f;
                        } else {
                            num7 = pVar.f2679i;
                            if (num7 != null) {
                                iS = num7.intValue();
                            } else {
                                num8 = pVar.f2678h;
                                if (num8 != null) {
                                    iIntValue = num8.intValue();
                                    i8 = 1;
                                    i7 = 2;
                                } else {
                                    size = list.size();
                                    numValueOf = Integer.valueOf(size);
                                    i7 = 2;
                                    if (size < 2) {
                                        numValueOf = null;
                                    }
                                    if (numValueOf != null) {
                                        iIntValue = numValueOf.intValue();
                                        i8 = 1;
                                    } else {
                                        iS = 0;
                                    }
                                }
                                if (iIntValue > i8) {
                                    size2 = list.size();
                                    if (i7 <= size2) {
                                        z3 = false;
                                    } else {
                                        z3 = false;
                                    }
                                    if (num == null) {
                                        if (num6 != null) {
                                            iS = c.s(((iIntValue - num6.intValue()) * 100) / iIntValue, 0, 99);
                                        } else {
                                            iS = 0;
                                        }
                                    } else if (num6 != null) {
                                        iS = c.s(((iIntValue - num6.intValue()) * 100) / iIntValue, 0, 99);
                                    } else {
                                        iS = 0;
                                    }
                                } else {
                                    iS = 0;
                                }
                            }
                            fR = c.r(iS / 100.0f, 0.0f, 0.99f);
                        }
                        int i26 = (int) (100 * fR);
                        boolean zE2 = pVar.e();
                        iArr2 = gR.f2585a;
                        sb = new StringBuilder();
                        String str28 = str4;
                        sb.append((CharSequence) str28);
                        str14 = str10;
                        str15 = str12;
                        i10 = 0;
                        i11 = 0;
                        while (i10 < i9) {
                            int i27 = iArr2[i10];
                            String str29 = str8;
                            int[] iArr5 = iArr2;
                            i15 = i11 + 1;
                            if (i15 > 1) {
                                sb.append((CharSequence) ",");
                            }
                            sb.append((CharSequence) String.valueOf(i27));
                            i10++;
                            i11 = i15;
                            str8 = str29;
                            iArr2 = iArr5;
                        }
                        str16 = str8;
                        sb.append((CharSequence) str28);
                        String string6 = sb.toString();
                        i.d(string6, "toString(...)");
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(str21);
                        sb3.append("|");
                        sb3.append(h2);
                        sb3.append("|");
                        sb3.append(string6);
                        sb3.append("|");
                        AbstractC0026n.o(sb3, gR.f2586b, "|", str13, "|");
                        sb3.append(i5);
                        sb3.append("|");
                        sb3.append(i26);
                        sb3.append("|");
                        sb3.append(zE2);
                        sb3.append("|");
                        sb3.append(gR.f2588d);
                        sb3.append("|");
                        sb3.append(gR.f2589e);
                        string2 = sb3.toString();
                        if (i.a(string2, AbstractC0127a.f2600e)) {
                            i12 = 8;
                            int i28 = i5;
                            i13 = R.id.islandTrack;
                            i14 = R.id.islandSub;
                            objK2 = AbstractC0127a.h(pVar, i28, i6, f, gR, str13, fR);
                            if (objK2 instanceof h) {
                                objK2 = null;
                            }
                            bitmap = (Bitmap) objK2;
                            if (bitmap == null) {
                                bitmap2 = null;
                            } else {
                                AbstractC0127a.f2600e = string2;
                                AbstractC0127a.f = bitmap;
                                bitmap2 = bitmap;
                            }
                        } else {
                            i12 = 8;
                            int i29 = i5;
                            i13 = R.id.islandTrack;
                            i14 = R.id.islandSub;
                            objK2 = AbstractC0127a.h(pVar, i29, i6, f, gR, str13, fR);
                            if (objK2 instanceof h) {
                                objK2 = null;
                            }
                            bitmap = (Bitmap) objK2;
                            if (bitmap == null) {
                                bitmap2 = null;
                            } else {
                                AbstractC0127a.f2600e = string2;
                                AbstractC0127a.f = bitmap;
                                bitmap2 = bitmap;
                            }
                        }
                        if (bitmap2 != null) {
                            remoteViews2.setImageViewBitmap(i13, bitmap2);
                        }
                    }
                    iArr3 = new int[]{R.id.islandName0, R.id.islandName1, R.id.islandName2};
                    i16 = 0;
                    i17 = 0;
                    r212 = r211;
                    while (true) {
                        int i210 = -1979711488;
                        if (i17 < 3) {
                            break;
                            break;
                        }
                        i19 = iArr3[i17];
                        int i211 = i16 + 1;
                        ?? r8 = r212;
                        strConcat3 = (String) l.i0(i16, r8);
                        if (strConcat3 != null) {
                            g3 = g2;
                            remoteViews2.setViewVisibility(i19, 4);
                        } else {
                            g3 = g2;
                            remoteViews2.setViewVisibility(i19, 4);
                        }
                        i17++;
                        i16 = i211;
                        r212 = r8;
                        g2 = g3;
                    }
                    remoteViews2.setTextViewText(R.id.islandEta, str16);
                    remoteViews2.setTextViewText(R.id.islandClock, str14);
                    remoteViews2.setTextViewText(R.id.islandEtaTail, str15);
                    if (z2) {
                        i18 = R.drawable.bg_end_btn_light;
                    } else {
                        i18 = R.drawable.bg_end_btn_dark;
                    }
                    remoteViews2.setInt(R.id.islandEndBtn, "setBackgroundResource", i18);
                    if (pendingIntent != null) {
                        remoteViews2.setOnClickPendingIntent(R.id.islandEndBtn, pendingIntent);
                    } else {
                        remoteViews2.setViewVisibility(R.id.islandEndBtn, i12);
                    }
                    if (z2) {
                        remoteViews2.setTextColor(R.id.islandTitle, -15066598);
                        remoteViews2.setTextColor(i14, -1979711488);
                        remoteViews2.setTextColor(R.id.islandEta, -15066598);
                        remoteViews2.setTextColor(R.id.islandClock, -4038386);
                        remoteViews2.setTextColor(R.id.islandEtaTail, -1979711488);
                        remoteViews2.setTextColor(R.id.islandEndBtn, -4038386);
                    }
                    return remoteViews2;
                }
                strConcat = "换乘站 ".concat(strConcat);
            }
        }
        remoteViews = remoteViews3;
        str = pVar.f2681k;
        num2 = pVar.f2676e;
        String str210 = strConcat;
        if (z5) {
            if (str != null) {
                str18 = null;
            } else {
                str18 = null;
            }
            if (str18 != null) {
                string4 = pVar.f2682l;
                if (string4 == null) {
                    string4 = null;
                }
                if (string4 != null) {
                    str2 = str;
                    strI = "前往 " + string4 + " 换乘 " + str18;
                } else {
                    str2 = str;
                    strI = "换乘 ".concat(str18);
                }
            } else {
                str2 = str;
                if (str22 != null) {
                    str19 = null;
                } else {
                    str19 = null;
                }
                if (str19 != null) {
                    strI = "出站后前往 ".concat(str19);
                } else {
                    strI = "按导航指引步行";
                }
            }
        } else {
            str2 = str;
            if (z4) {
                str3 = pVar.f2686p;
                if (str3 != null) {
                    strI = "从" + str3 + "出站";
                } else {
                    strI = null;
                }
                if (strI == null) {
                    strI = "请拿好您的随身物品有序下车";
                }
            } else {
                num3 = pVar.f2687q;
                if (num3 == null) {
                    strF = null;
                } else {
                    if (num3.intValue() <= 0) {
                        num3 = null;
                    }
                    if (num3 != null) {
                        strF = AbstractC0026n.f("等待 ", num3.intValue(), " 分钟");
                    } else {
                        strF = null;
                    }
                }
                if (strF != null) {
                    strI = strF.concat("上车");
                } else if (pVar.d()) {
                    if (num2 == null) {
                        if (num2 == null) {
                            if (str22 != null) {
                                strI = "开往 ".concat(str22);
                            } else {
                                strI = h2.a().concat("导航中");
                            }
                        } else if (str22 != null) {
                            strI = "开往 ".concat(str22);
                        } else {
                            strI = h2.a().concat("导航中");
                        }
                    } else if (num2 == null) {
                        if (str22 != null) {
                            strI = "开往 ".concat(str22);
                        } else {
                            strI = h2.a().concat("导航中");
                        }
                    } else if (str22 != null) {
                        strI = "开往 ".concat(str22);
                    } else {
                        strI = h2.a().concat("导航中");
                    }
                } else if (num2 == null) {
                    if (num2 == null) {
                        if (str22 != null) {
                            strI = "开往 ".concat(str22);
                        } else {
                            strI = h2.a().concat("导航中");
                        }
                    } else if (str22 != null) {
                        strI = "开往 ".concat(str22);
                    } else {
                        strI = h2.a().concat("导航中");
                    }
                } else if (num2 == null) {
                    if (str22 != null) {
                        strI = "开往 ".concat(str22);
                    } else {
                        strI = h2.a().concat("导航中");
                    }
                } else if (str22 != null) {
                    strI = "开往 ".concat(str22);
                } else {
                    strI = h2.a().concat("导航中");
                }
            }
        }
        String str211 = strI;
        list = pVar.f2691u;
        if (z5) {
            str4 = "";
            if (list.size() >= 2) {
                iArr = gR2.f2585a;
                arrayList = new ArrayList(3);
                i3 = 0;
                while (i3 < i2) {
                    i4 = iArr[i3];
                    if (i4 < 0) {
                        str6 = str4;
                    } else {
                        str6 = (String) list.get(c.s(i4, 0, list.size() - 1));
                    }
                    arrayList.add(str6);
                    i3++;
                    gR2 = gR2;
                    iArr = iArr;
                }
            } else {
                g2 = gR2;
                linkedHashSet = new LinkedHashSet(3);
                if (str23 != null) {
                    if (E1.i.o0(str23)) {
                        str23 = null;
                    }
                    if (str23 != null) {
                        linkedHashSet.add(str23);
                    }
                }
                if (str22 != null) {
                    if (E1.i.o0(str22)) {
                        str22 = null;
                    }
                    if (str22 != null) {
                        linkedHashSet.add(str22);
                    }
                }
                if (linkedHashSet.isEmpty()) {
                    if (E1.i.o0(str21)) {
                        str5 = str21;
                    } else {
                        str5 = null;
                    }
                    if (str5 != null) {
                        linkedHashSet.add(str5);
                    }
                }
                U1 = l.u0(linkedHashSet);
            }
            r10 = U1;
            if (str21 != null) {
                string = E1.i.A0(str21).toString();
            } else {
                string = null;
            }
            if (string == null) {
                string = str4;
            }
            if (string.length() != 0) {
                E1.i.s0(E1.i.s0(string, "地铁"), "公交");
            }
            if (str2 != null) {
                if (E1.i.o0(str2)) {
                    str17 = str2;
                } else {
                    str17 = null;
                }
                if (str17 != null) {
                    string3 = E1.i.A0(str17).toString();
                    if (string3 == null) {
                        string3 = str4;
                    }
                    if (string3.length() != 0) {
                        E1.i.s0(E1.i.s0(string3, "地铁"), "公交");
                    }
                }
            }
            str7 = pVar.f2677g;
            num4 = pVar.f;
            if (z5) {
                num9 = pVar.f2684n;
                if (num9 != null) {
                    num10 = pVar.f2683m;
                    if (num10 != null) {
                        strF2 = AbstractC0026n.f("步行 ", num10.intValue(), " 米");
                    } else {
                        strF2 = "步行中";
                    }
                } else {
                    num10 = pVar.f2683m;
                    if (num10 != null) {
                        strF2 = AbstractC0026n.f("步行 ", num10.intValue(), " 米");
                    } else {
                        strF2 = "步行中";
                    }
                }
            } else if (z4) {
                strF2 = "已到达";
            } else if (num4 == null) {
                if (str7 != null) {
                    strF2 = str7;
                } else if (num2 != null) {
                    strF2 = "剩余 " + num2 + " 站";
                } else {
                    strF2 = "行程进行中";
                }
            } else if (str7 != null) {
                strF2 = str7;
            } else if (num2 != null) {
                strF2 = "剩余 " + num2 + " 站";
            } else {
                strF2 = "行程进行中";
            }
            str8 = strF2;
            if (z5) {
                r211 = r10;
                num6 = num2;
                str10 = str4;
            } else {
                if (z4) {
                    r210 = r10;
                    num6 = num2;
                    str9 = str4;
                } else {
                    if (num4.intValue() > 0) {
                        num5 = num4;
                    } else {
                        num5 = null;
                    }
                    if (num5 != null) {
                        r28 = r10;
                        num6 = num2;
                        objK = f2612a.format(new Date((((long) num5.intValue()) * 60000) + jCurrentTimeMillis));
                        r29 = r28;
                        if (objK instanceof h) {
                            objK = str4;
                        }
                        str9 = (String) objK;
                        r210 = r29;
                    } else {
                        r210 = r10;
                        num6 = num2;
                        str9 = str4;
                    }
                }
                str10 = str9;
                r211 = r210;
            }
            if (z5) {
                str12 = str4;
            } else {
                if (!z4) {
                    str11 = str4;
                } else if (pVar.e()) {
                    str11 = "到达 · " + pVar.h();
                } else {
                    str11 = "到达";
                    if (num4 != null) {
                        str11 = str4;
                    } else {
                        str11 = str4;
                    }
                }
                str12 = str11;
            }
            i.e(str210, "title");
            i.e(str211, "sub");
            i.e(str8, "eta");
            i.e(str10, "clock");
            i.e(str12, "etaTail");
            i.e(h2, "mode");
            remoteViews2 = remoteViews;
            remoteViews2.setTextViewText(R.id.islandTitle, str210);
            remoteViews2.setTextViewText(R.id.islandSub, str211);
            if (z5) {
                bitmapH = q.h((int) (15 * f));
                if (bitmapH != null) {
                    remoteViews2.setImageViewBitmap(R.id.islandSubIcon, bitmapH);
                }
            } else {
                bitmapF = q.f(context, h2, (int) (15 * f));
                if (bitmapF != null) {
                    remoteViews2.setImageViewBitmap(R.id.islandSubIcon, bitmapF);
                }
            }
            if (z5) {
                remoteViews2.setViewVisibility(R.id.islandTrack, 8);
                i14 = R.id.islandSub;
                str16 = str8;
                str14 = str10;
                str15 = str12;
                i12 = 8;
            } else {
                if (str2 != null) {
                    str13 = null;
                } else {
                    str13 = null;
                }
                i5 = (int) (328 * f);
                if (i5 < 1) {
                    i5 = 1;
                }
                i6 = (int) (f * 68.0f);
                if (i6 < 1) {
                    i6 = 1;
                }
                gR = AbstractC0127a.r(pVar);
                if (z4) {
                    fR = 1.0f;
                } else {
                    num7 = pVar.f2679i;
                    if (num7 != null) {
                        iS = num7.intValue();
                    } else {
                        num8 = pVar.f2678h;
                        if (num8 != null) {
                            iIntValue = num8.intValue();
                            i8 = 1;
                            i7 = 2;
                        } else {
                            size = list.size();
                            numValueOf = Integer.valueOf(size);
                            i7 = 2;
                            if (size < 2) {
                                numValueOf = null;
                            }
                            if (numValueOf != null) {
                                iIntValue = numValueOf.intValue();
                                i8 = 1;
                            } else {
                                iS = 0;
                            }
                        }
                        if (iIntValue > i8) {
                            size2 = list.size();
                            if (i7 <= size2) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            if (num == null) {
                                if (num6 != null) {
                                    iS = c.s(((iIntValue - num6.intValue()) * 100) / iIntValue, 0, 99);
                                } else {
                                    iS = 0;
                                }
                            } else if (num6 != null) {
                                iS = c.s(((iIntValue - num6.intValue()) * 100) / iIntValue, 0, 99);
                            } else {
                                iS = 0;
                            }
                        } else {
                            iS = 0;
                        }
                    }
                    fR = c.r(iS / 100.0f, 0.0f, 0.99f);
                }
                int i212 = (int) (100 * fR);
                boolean zE3 = pVar.e();
                iArr2 = gR.f2585a;
                sb = new StringBuilder();
                String str212 = str4;
                sb.append((CharSequence) str212);
                str14 = str10;
                str15 = str12;
                i10 = 0;
                i11 = 0;
                while (i10 < i9) {
                    int i213 = iArr2[i10];
                    String str213 = str8;
                    int[] iArr6 = iArr2;
                    i15 = i11 + 1;
                    if (i15 > 1) {
                        sb.append((CharSequence) ",");
                    }
                    sb.append((CharSequence) String.valueOf(i213));
                    i10++;
                    i11 = i15;
                    str8 = str213;
                    iArr2 = iArr6;
                }
                str16 = str8;
                sb.append((CharSequence) str212);
                String string7 = sb.toString();
                i.d(string7, "toString(...)");
                StringBuilder sb4 = new StringBuilder();
                sb4.append(str21);
                sb4.append("|");
                sb4.append(h2);
                sb4.append("|");
                sb4.append(string7);
                sb4.append("|");
                AbstractC0026n.o(sb4, gR.f2586b, "|", str13, "|");
                sb4.append(i5);
                sb4.append("|");
                sb4.append(i212);
                sb4.append("|");
                sb4.append(zE3);
                sb4.append("|");
                sb4.append(gR.f2588d);
                sb4.append("|");
                sb4.append(gR.f2589e);
                string2 = sb4.toString();
                if (i.a(string2, AbstractC0127a.f2600e)) {
                    i12 = 8;
                    int i214 = i5;
                    i13 = R.id.islandTrack;
                    i14 = R.id.islandSub;
                    objK2 = AbstractC0127a.h(pVar, i214, i6, f, gR, str13, fR);
                    if (objK2 instanceof h) {
                        objK2 = null;
                    }
                    bitmap = (Bitmap) objK2;
                    if (bitmap == null) {
                        bitmap2 = null;
                    } else {
                        AbstractC0127a.f2600e = string2;
                        AbstractC0127a.f = bitmap;
                        bitmap2 = bitmap;
                    }
                } else {
                    i12 = 8;
                    int i215 = i5;
                    i13 = R.id.islandTrack;
                    i14 = R.id.islandSub;
                    objK2 = AbstractC0127a.h(pVar, i215, i6, f, gR, str13, fR);
                    if (objK2 instanceof h) {
                        objK2 = null;
                    }
                    bitmap = (Bitmap) objK2;
                    if (bitmap == null) {
                        bitmap2 = null;
                    } else {
                        AbstractC0127a.f2600e = string2;
                        AbstractC0127a.f = bitmap;
                        bitmap2 = bitmap;
                    }
                }
                if (bitmap2 != null) {
                    remoteViews2.setImageViewBitmap(i13, bitmap2);
                }
            }
            iArr3 = new int[]{R.id.islandName0, R.id.islandName1, R.id.islandName2};
            i16 = 0;
            i17 = 0;
            r212 = r211;
            while (true) {
                int i216 = -1979711488;
                if (i17 < 3) {
                    break;
                    break;
                }
                i19 = iArr3[i17];
                int i217 = i16 + 1;
                ?? r9 = r212;
                strConcat3 = (String) l.i0(i16, r9);
                if (strConcat3 != null) {
                    g3 = g2;
                    remoteViews2.setViewVisibility(i19, 4);
                } else {
                    g3 = g2;
                    remoteViews2.setViewVisibility(i19, 4);
                }
                i17++;
                i16 = i217;
                r212 = r9;
                g2 = g3;
            }
            remoteViews2.setTextViewText(R.id.islandEta, str16);
            remoteViews2.setTextViewText(R.id.islandClock, str14);
            remoteViews2.setTextViewText(R.id.islandEtaTail, str15);
            if (z2) {
                i18 = R.drawable.bg_end_btn_light;
            } else {
                i18 = R.drawable.bg_end_btn_dark;
            }
            remoteViews2.setInt(R.id.islandEndBtn, "setBackgroundResource", i18);
            if (pendingIntent != null) {
                remoteViews2.setOnClickPendingIntent(R.id.islandEndBtn, pendingIntent);
            } else {
                remoteViews2.setViewVisibility(R.id.islandEndBtn, i12);
            }
            if (z2) {
                remoteViews2.setTextColor(R.id.islandTitle, -15066598);
                remoteViews2.setTextColor(i14, -1979711488);
                remoteViews2.setTextColor(R.id.islandEta, -15066598);
                remoteViews2.setTextColor(R.id.islandClock, -4038386);
                remoteViews2.setTextColor(R.id.islandEtaTail, -1979711488);
                remoteViews2.setTextColor(R.id.islandEndBtn, -4038386);
            }
            return remoteViews2;
        }
        arrayList = t.f3712d;
        str4 = "";
        g2 = gR2;
        U1 = arrayList;
        r10 = U1;
        if (str21 != null) {
            string = E1.i.A0(str21).toString();
        } else {
            string = null;
        }
        if (string == null) {
            string = str4;
        }
        if (string.length() != 0) {
            E1.i.s0(E1.i.s0(string, "地铁"), "公交");
        }
        if (str2 != null) {
            if (E1.i.o0(str2)) {
                str17 = str2;
            } else {
                str17 = null;
            }
            if (str17 != null) {
                string3 = E1.i.A0(str17).toString();
                if (string3 == null) {
                    string3 = str4;
                }
                if (string3.length() != 0) {
                    E1.i.s0(E1.i.s0(string3, "地铁"), "公交");
                }
            }
        }
        str7 = pVar.f2677g;
        num4 = pVar.f;
        if (z5) {
            num9 = pVar.f2684n;
            if (num9 != null) {
                num10 = pVar.f2683m;
                if (num10 != null) {
                    strF2 = AbstractC0026n.f("步行 ", num10.intValue(), " 米");
                } else {
                    strF2 = "步行中";
                }
            } else {
                num10 = pVar.f2683m;
                if (num10 != null) {
                    strF2 = AbstractC0026n.f("步行 ", num10.intValue(), " 米");
                } else {
                    strF2 = "步行中";
                }
            }
        } else if (z4) {
            strF2 = "已到达";
        } else if (num4 == null) {
            if (str7 != null) {
                strF2 = str7;
            } else if (num2 != null) {
                strF2 = "剩余 " + num2 + " 站";
            } else {
                strF2 = "行程进行中";
            }
        } else if (str7 != null) {
            strF2 = str7;
        } else if (num2 != null) {
            strF2 = "剩余 " + num2 + " 站";
        } else {
            strF2 = "行程进行中";
        }
        str8 = strF2;
        if (z5) {
            r211 = r10;
            num6 = num2;
            str10 = str4;
        } else {
            if (z4) {
                r210 = r10;
                num6 = num2;
                str9 = str4;
            } else {
                if (num4.intValue() > 0) {
                    num5 = num4;
                } else {
                    num5 = null;
                }
                if (num5 != null) {
                    r28 = r10;
                    num6 = num2;
                    objK = f2612a.format(new Date((((long) num5.intValue()) * 60000) + jCurrentTimeMillis));
                    r29 = r28;
                    if (objK instanceof h) {
                        objK = str4;
                    }
                    str9 = (String) objK;
                    r210 = r29;
                } else {
                    r210 = r10;
                    num6 = num2;
                    str9 = str4;
                }
            }
            str10 = str9;
            r211 = r210;
        }
        if (z5) {
            str12 = str4;
        } else {
            if (!z4) {
                str11 = str4;
            } else if (pVar.e()) {
                str11 = "到达 · " + pVar.h();
            } else {
                str11 = "到达";
                if (num4 != null) {
                    str11 = str4;
                } else {
                    str11 = str4;
                }
            }
            str12 = str11;
        }
        i.e(str210, "title");
        i.e(str211, "sub");
        i.e(str8, "eta");
        i.e(str10, "clock");
        i.e(str12, "etaTail");
        i.e(h2, "mode");
        remoteViews2 = remoteViews;
        remoteViews2.setTextViewText(R.id.islandTitle, str210);
        remoteViews2.setTextViewText(R.id.islandSub, str211);
        if (z5) {
            bitmapH = q.h((int) (15 * f));
            if (bitmapH != null) {
                remoteViews2.setImageViewBitmap(R.id.islandSubIcon, bitmapH);
            }
        } else {
            bitmapF = q.f(context, h2, (int) (15 * f));
            if (bitmapF != null) {
                remoteViews2.setImageViewBitmap(R.id.islandSubIcon, bitmapF);
            }
        }
        if (z5) {
            remoteViews2.setViewVisibility(R.id.islandTrack, 8);
            i14 = R.id.islandSub;
            str16 = str8;
            str14 = str10;
            str15 = str12;
            i12 = 8;
        } else {
            if (str2 != null) {
                str13 = null;
            } else {
                str13 = null;
            }
            i5 = (int) (328 * f);
            if (i5 < 1) {
                i5 = 1;
            }
            i6 = (int) (f * 68.0f);
            if (i6 < 1) {
                i6 = 1;
            }
            gR = AbstractC0127a.r(pVar);
            if (z4) {
                fR = 1.0f;
            } else {
                num7 = pVar.f2679i;
                if (num7 != null) {
                    iS = num7.intValue();
                } else {
                    num8 = pVar.f2678h;
                    if (num8 != null) {
                        iIntValue = num8.intValue();
                        i8 = 1;
                        i7 = 2;
                    } else {
                        size = list.size();
                        numValueOf = Integer.valueOf(size);
                        i7 = 2;
                        if (size < 2) {
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            iIntValue = numValueOf.intValue();
                            i8 = 1;
                        } else {
                            iS = 0;
                        }
                    }
                    if (iIntValue > i8) {
                        size2 = list.size();
                        if (i7 <= size2) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        if (num == null) {
                            if (num6 != null) {
                                iS = c.s(((iIntValue - num6.intValue()) * 100) / iIntValue, 0, 99);
                            } else {
                                iS = 0;
                            }
                        } else if (num6 != null) {
                            iS = c.s(((iIntValue - num6.intValue()) * 100) / iIntValue, 0, 99);
                        } else {
                            iS = 0;
                        }
                    } else {
                        iS = 0;
                    }
                }
                fR = c.r(iS / 100.0f, 0.0f, 0.99f);
            }
            int i218 = (int) (100 * fR);
            boolean zE4 = pVar.e();
            iArr2 = gR.f2585a;
            sb = new StringBuilder();
            String str214 = str4;
            sb.append((CharSequence) str214);
            str14 = str10;
            str15 = str12;
            i10 = 0;
            i11 = 0;
            while (i10 < i9) {
                int i219 = iArr2[i10];
                String str215 = str8;
                int[] iArr7 = iArr2;
                i15 = i11 + 1;
                if (i15 > 1) {
                    sb.append((CharSequence) ",");
                }
                sb.append((CharSequence) String.valueOf(i219));
                i10++;
                i11 = i15;
                str8 = str215;
                iArr2 = iArr7;
            }
            str16 = str8;
            sb.append((CharSequence) str214);
            String string8 = sb.toString();
            i.d(string8, "toString(...)");
            StringBuilder sb5 = new StringBuilder();
            sb5.append(str21);
            sb5.append("|");
            sb5.append(h2);
            sb5.append("|");
            sb5.append(string8);
            sb5.append("|");
            AbstractC0026n.o(sb5, gR.f2586b, "|", str13, "|");
            sb5.append(i5);
            sb5.append("|");
            sb5.append(i218);
            sb5.append("|");
            sb5.append(zE4);
            sb5.append("|");
            sb5.append(gR.f2588d);
            sb5.append("|");
            sb5.append(gR.f2589e);
            string2 = sb5.toString();
            if (i.a(string2, AbstractC0127a.f2600e)) {
                i12 = 8;
                int i2110 = i5;
                i13 = R.id.islandTrack;
                i14 = R.id.islandSub;
                objK2 = AbstractC0127a.h(pVar, i2110, i6, f, gR, str13, fR);
                if (objK2 instanceof h) {
                    objK2 = null;
                }
                bitmap = (Bitmap) objK2;
                if (bitmap == null) {
                    bitmap2 = null;
                } else {
                    AbstractC0127a.f2600e = string2;
                    AbstractC0127a.f = bitmap;
                    bitmap2 = bitmap;
                }
            } else {
                i12 = 8;
                int i2111 = i5;
                i13 = R.id.islandTrack;
                i14 = R.id.islandSub;
                objK2 = AbstractC0127a.h(pVar, i2111, i6, f, gR, str13, fR);
                if (objK2 instanceof h) {
                    objK2 = null;
                }
                bitmap = (Bitmap) objK2;
                if (bitmap == null) {
                    bitmap2 = null;
                } else {
                    AbstractC0127a.f2600e = string2;
                    AbstractC0127a.f = bitmap;
                    bitmap2 = bitmap;
                }
            }
            if (bitmap2 != null) {
                remoteViews2.setImageViewBitmap(i13, bitmap2);
            }
        }
        iArr3 = new int[]{R.id.islandName0, R.id.islandName1, R.id.islandName2};
        i16 = 0;
        i17 = 0;
        r212 = r211;
        while (true) {
            int i2112 = -1979711488;
            if (i17 < 3) {
                break;
                break;
            }
            i19 = iArr3[i17];
            int i2113 = i16 + 1;
            ?? r11 = r212;
            strConcat3 = (String) l.i0(i16, r11);
            if (strConcat3 != null) {
                g3 = g2;
                remoteViews2.setViewVisibility(i19, 4);
            } else {
                g3 = g2;
                remoteViews2.setViewVisibility(i19, 4);
            }
            i17++;
            i16 = i2113;
            r212 = r11;
            g2 = g3;
        }
        remoteViews2.setTextViewText(R.id.islandEta, str16);
        remoteViews2.setTextViewText(R.id.islandClock, str14);
        remoteViews2.setTextViewText(R.id.islandEtaTail, str15);
        if (z2) {
            i18 = R.drawable.bg_end_btn_light;
        } else {
            i18 = R.drawable.bg_end_btn_dark;
        }
        remoteViews2.setInt(R.id.islandEndBtn, "setBackgroundResource", i18);
        if (pendingIntent != null) {
            remoteViews2.setOnClickPendingIntent(R.id.islandEndBtn, pendingIntent);
        } else {
            remoteViews2.setViewVisibility(R.id.islandEndBtn, i12);
        }
        if (z2) {
            remoteViews2.setTextColor(R.id.islandTitle, -15066598);
            remoteViews2.setTextColor(i14, -1979711488);
            remoteViews2.setTextColor(R.id.islandEta, -15066598);
            remoteViews2.setTextColor(R.id.islandClock, -4038386);
            remoteViews2.setTextColor(R.id.islandEtaTail, -1979711488);
            remoteViews2.setTextColor(R.id.islandEndBtn, -4038386);
        }
        return remoteViews2;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0072  */
    /* JADX WARN: Code duplicated, block: B:24:0x007f  */
    public static RemoteViews b(Context context, p pVar) {
        Integer num;
        String strF;
        i.e(context, "ctx");
        i.e(pVar, "state");
        RemoteViews remoteViews = new RemoteViews("com.subwayisland", R.layout.island_collapsed);
        float f = context.getResources().getDisplayMetrics().density;
        if (!pVar.f2688r && (pVar.f2685o != null || (pVar.e() && pVar.d()))) {
            Bitmap bitmapH = q.h((int) (22 * f));
            if (bitmapH != null) {
                remoteViews.setImageViewBitmap(R.id.islandIcon, bitmapH);
            }
            remoteViews.setTextViewText(R.id.islandLine, "步行");
            Integer num2 = pVar.f2683m;
            if (num2 != null) {
                strF = num2.intValue() + " 米";
                if (strF == null) {
                    num = pVar.f2684n;
                    if (num != null) {
                        strF = AbstractC0026n.f("约 ", num.intValue(), " 分钟");
                    } else {
                        strF = "换乘中";
                    }
                }
            } else {
                num = pVar.f2684n;
                if (num != null) {
                    strF = AbstractC0026n.f("约 ", num.intValue(), " 分钟");
                } else {
                    strF = "换乘中";
                }
            }
            remoteViews.setTextViewText(R.id.islandCur, strF);
            return remoteViews;
        }
        HashMap map = q.f2693a;
        H h2 = pVar.f2680j;
        Bitmap bitmapF = q.f(context, h2, (int) (22 * f));
        if (bitmapF != null) {
            remoteViews.setImageViewBitmap(R.id.islandIcon, bitmapF);
        }
        String strA = pVar.f2673b;
        String string = strA != null ? E1.i.A0(strA).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            string = h2.a();
        } else if (h2 == H.f2591e) {
            if (!p.d0(string, "公交")) {
                string = "公交".concat(string);
            }
        } else if (!p.d0(string, "地铁")) {
            string = "地铁".concat(string);
        }
        remoteViews.setTextViewText(R.id.islandLine, string);
        String strB = pVar.b();
        if (strB == null && (strB = pVar.f2674c) == null) {
            String str = pVar.f2675d;
            if (str != null) {
                strA = str;
            } else if (strA == null) {
                strA = h2.a();
            }
        } else {
            strA = strB;
        }
        remoteViews.setTextViewText(R.id.islandCur, strA);
        return remoteViews;
    }
}
