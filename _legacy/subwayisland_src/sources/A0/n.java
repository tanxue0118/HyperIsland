package A0;

import V.A;
import V.C;
import V.I;
import V.y;
import V0.p;
import android.content.Intent;
import android.graphics.Typeface;
import android.graphics.fonts.FontStyle;
import android.util.Log;
import com.subwayisland.XposedInit;
import java.io.Serializable;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class n implements p007c0.a, I, p002a1.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static n f38e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f39d;

    public /* synthetic */ n(int i2, boolean z2) {
        this.f39d = i2;
    }

    public static final float a(float f, float[] fArr, float[] fArr2) {
        float f2;
        float f3;
        float f4;
        float f5;
        float fMax;
        float fAbs = Math.abs(f);
        float fSignum = Math.signum(f);
        int iBinarySearch = Arrays.binarySearch(fArr, fAbs);
        if (iBinarySearch >= 0) {
            fMax = fSignum * fArr2[iBinarySearch];
        } else {
            int i2 = -(iBinarySearch + 1);
            int i3 = i2 - 1;
            if (i3 >= fArr.length - 1) {
                float f6 = fArr[fArr.length - 1];
                float f7 = fArr2[fArr.length - 1];
                if (f6 == 0.0f) {
                    return 0.0f;
                }
                return (f7 / f6) * f;
            }
            if (i3 == -1) {
                float f8 = fArr[0];
                f4 = fArr2[0];
                f5 = f8;
                f3 = 0.0f;
                f2 = 0.0f;
            } else {
                float f9 = fArr[i3];
                float f10 = fArr[i2];
                f2 = fArr2[i3];
                f3 = f9;
                f4 = fArr2[i2];
                f5 = f10;
            }
            fMax = fSignum * (((f4 - f2) * Math.max(0.0f, Math.min(1.0f, f3 == f5 ? 0.0f : (fAbs - f3) / (f5 - f3)))) + f2);
        }
        return fMax;
    }

    public static Typeface c(String str, p055x0.l lVar, int i2) {
        if (p055x0.j.a(i2, 0) && w1.i.a(lVar, p055x0.l.f) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        return Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), lVar.f5373d, p055x0.j.a(i2, 1));
    }

    public static int e(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    private final void g() {
    }

    private final void i(int i2, Serializable serializable) {
    }

    public static y k(List list) {
        return new y(list, p000a.a.b(0.0f, 0.0f), p000a.a.b(0.0f, Float.POSITIVE_INFINITY), 0);
    }

    @Override // V.I
    public C b(long j2, E0.j jVar, E0.b bVar) {
        return new A(p004b0.c.e(0L, j2));
    }

    @Override // p002a1.e
    public void d(int i2, Serializable serializable) {
        String str;
        switch (this.f39d) {
            case 13:
                break;
            default:
                switch (i2) {
                    case 1:
                        str = "RESULT_INSTALL_SUCCESS";
                        break;
                    case 2:
                        str = "RESULT_ALREADY_INSTALLED";
                        break;
                    case 3:
                        str = "RESULT_UNSUPPORTED_ART_VERSION";
                        break;
                    case 4:
                        str = "RESULT_NOT_WRITABLE";
                        break;
                    case 5:
                        str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                        break;
                    case 6:
                        str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                        break;
                    case 7:
                        str = "RESULT_IO_EXCEPTION";
                        break;
                    case XposedInit.$stable /* 8 */:
                        str = "RESULT_PARSE_EXCEPTION";
                        break;
                    case 9:
                    default:
                        str = "";
                        break;
                    case 10:
                        str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                        break;
                    case 11:
                        str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                        break;
                }
                if (i2 == 6 || i2 == 7 || i2 == 8) {
                    Log.e("ProfileInstaller", str, (Throwable) serializable);
                } else {
                    Log.d("ProfileInstaller", str);
                }
                break;
        }
    }

    @Override // p002a1.e
    public void h() {
        switch (this.f39d) {
            case 13:
                break;
            default:
                Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
                break;
        }
    }

    public Boolean j(Intent intent, int i2) {
        if (intent == null || i2 != -1) {
            return Boolean.FALSE;
        }
        int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
        boolean z2 = false;
        if (intArrayExtra != null) {
            for (int i3 : intArrayExtra) {
                if (i3 == 0) {
                    z2 = true;
                    break;
                }
            }
        }
        return Boolean.valueOf(z2);
    }

    public String toString() {
        switch (this.f39d) {
            case 9:
                return "RectangleShape";
            default:
                return super.toString();
        }
    }

    public n(int i2) {
        this.f39d = i2;
        switch (i2) {
            case 19:
                new LinkedHashMap(0, 0.75f, true);
                break;
            case 22:
                new p();
                p053w0.b bVar = new p053w0.b();
                bVar.f5143a = p053w0.a.f5141a;
                bVar.f5144b = p053w0.a.f5142b;
                bVar.f5145c = 0;
                break;
            default:
                new ConcurrentHashMap();
                break;
        }
    }
}
