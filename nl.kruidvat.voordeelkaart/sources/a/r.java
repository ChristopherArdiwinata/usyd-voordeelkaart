package a;

import Eiv.EEG.NFc;
import GWu.SMg;
import android.util.Pair;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f320a = 5536;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f321b = 5091;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static String f322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static String f323d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static String f324e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static String f325f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static String f326g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static String f327h;

    /* JADX INFO: Incorrect field signature: Lshort; */
    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static String f328i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static String f329j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static SMg f330k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static String f331l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static NFc f332m;

    static {
        a(false);
    }

    public static /* synthetic */ void a(boolean z11) {
        if (z11) {
            a(false);
        }
        f322c = s.a("\b18bTz\t");
        f323d = s.a("\u001b=");
        f324e = s.a("e~lJ[aNGCGO");
        f325f = s.a("\u0013&=!\u0007d\u001a\u0006\u0004\u001bN\u001c\u000bI\u0017\u000ep");
        f326g = s.a("\b18lGa\t");
        f327h = s.a("hs{`GpD@^\t[B@^CY#TO|a");
        f328i = s.a("\b18b\\l\t");
        f329j = s.a("g|qcPf\u0001JD\tldz\r\\YlSK{sY\\T\u0000\u0019");
        f330k = s.a("\u0010&=!\u0007d\u001a\u0006\u0004\u001bN\u001c\u000b\u0003\u001eM8\u0015J3%C");
        f331l = s.a("\u0011&");
        f332m = s.a("ex{`QgE\u0019\njGBH\u0005");
    }

    private static d1<String, Integer, Long> b(float[] fArr) {
        Pair<Float, Float> pairG = g(fArr);
        float fFloatValue = ((Float) pairG.first).floatValue();
        float fFloatValue2 = ((Float) pairG.second).floatValue();
        String strB = s.b(e.d(fArr, fFloatValue, fFloatValue2, 60, 65));
        int length = strB.length();
        long jA = f0.a(strB);
        float fC = c(fFloatValue);
        float fC2 = c(fFloatValue2);
        return new d1<>(String.format(Locale.US, f325f, Float.valueOf(fC), Float.valueOf(fC2), Long.valueOf(jA), strB), Integer.valueOf(length), Long.valueOf(((long) Math.round((fC * 100.0f) + (fC2 * 100.0f))) + jA));
    }

    private static float c(float f11) {
        return Math.round(f11 * 100.0f) / 100.0f;
    }

    public static Pair<String, Long> d(float[] fArr) {
        return e(fArr, 0.6f);
    }

    public static Pair<String, Long> e(float[] fArr, float f11) {
        String str;
        long jLongValue;
        String str2 = "";
        String str3 = f327h;
        long j11 = 0;
        try {
            float[] fArr2 = new float[fArr.length];
            System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
            d1<String, Integer, Long> d1VarB = b(fArr);
            int iIntValue = d1VarB.f130b.intValue();
            d1<String, Integer, Long> d1VarF = f(fArr2, f11);
            if (iIntValue - d1VarF.f130b.intValue() < 20) {
                str = d1VarB.f129a;
                try {
                    jLongValue = d1VarB.f131c.longValue();
                } catch (Exception e11) {
                    e = e11;
                    str2 = str;
                    String message = e.getMessage();
                    x.c(f324e, f329j + message, new Throwable[0]);
                    str3 = str3 + f323d + message;
                    str = str2;
                    jLongValue = 0;
                }
            } else {
                String str4 = d1VarF.f129a;
                try {
                    jLongValue = d1VarF.f131c.longValue();
                    str = str4;
                } catch (Exception e12) {
                    str2 = str4;
                    e = e12;
                    String message2 = e.getMessage();
                    x.c(f324e, f329j + message2, new Throwable[0]);
                    str3 = str3 + f323d + message2;
                    str = str2;
                    jLongValue = 0;
                }
            }
        } catch (Exception e13) {
            e = e13;
        }
        if (str.isEmpty()) {
            x.c(f324e, str3, new Throwable[0]);
            str = f331l + str3;
        } else {
            j11 = jLongValue;
        }
        return new Pair<>(str, Long.valueOf(j11));
    }

    private static d1<String, Integer, Long> f(float[] fArr, float f11) {
        z0.b(fArr);
        e.e(fArr, f11);
        float f12 = fArr[0];
        float[] fArr2 = new float[fArr.length - 1];
        System.arraycopy(fArr, 1, fArr2, 0, fArr.length - 1);
        Pair<Float, Float> pairG = g(fArr2);
        float fFloatValue = ((Float) pairG.first).floatValue();
        float fFloatValue2 = ((Float) pairG.second).floatValue();
        String strB = s.b(e.d(fArr2, fFloatValue, fFloatValue2, 60, 65));
        int length = strB.length();
        long jA = f0.a(strB);
        float fC = c(fFloatValue);
        float fC2 = c(fFloatValue2);
        float fC3 = c(f12);
        return new d1<>(String.format(Locale.US, f330k, Float.valueOf(fC), Float.valueOf(fC2), Float.valueOf(fC3), Long.valueOf(jA), strB), Integer.valueOf(length), Long.valueOf(((long) Math.round((fC * 100.0f) + (fC2 * 100.0f) + (fC3 * 100.0f))) + jA));
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003b, code lost:
    
        r7 = ((a.r.f320a ^ 1771) % 46) >> 40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0043, code lost:
    
        a.r.f320a = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0045, code lost:
    
        a.r.f320a = (a.r.f320a + r1) ^ 4256;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.util.Pair<java.lang.Float, java.lang.Float> g(float[] r7) {
        /*
            r0 = 0
            r1 = r7[r0]
            int r2 = r7.length
            r3 = r1
        L5:
            if (r0 >= r2) goto L68
            r4 = r7[r0]
            int r5 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r5 >= 0) goto L60
            int r1 = a.r.f321b
            r5 = 5090(0x13e2, float:7.133E-42)
            if (r1 > r5) goto L5e
            int r1 = a.r.f320a
            r5 = 5535(0x159f, float:7.756E-42)
            if (r1 > r5) goto L4d
        L19:
            int r1 = a.r.f320a
            int r5 = r1 + 52
            r6 = 82
            if (r5 == r6) goto L3b
            r6 = 194(0xc2, float:2.72E-43)
            if (r5 == r6) goto L35
            r6 = 237(0xed, float:3.32E-43)
            if (r5 == r6) goto L2e
            r6 = 297(0x129, float:4.16E-43)
            if (r5 == r6) goto L45
            goto L19
        L2e:
            int r1 = r1 * 114
            int r1 = r1 % 95
            a.r.f320a = r1
            goto L4d
        L35:
            int r7 = r1 >> 119
            int r7 = r7 + r1
            r7 = r7 ^ 2755(0xac3, float:3.86E-42)
            goto L43
        L3b:
            int r7 = a.r.f320a
            r7 = r7 ^ 1771(0x6eb, float:2.482E-42)
            int r7 = r7 % 46
            int r7 = r7 >> 40
        L43:
            a.r.f320a = r7
        L45:
            int r7 = a.r.f320a
            int r7 = r7 + r1
            r7 = r7 ^ 4256(0x10a0, float:5.964E-42)
            a.r.f320a = r7
            goto L3b
        L4d:
            int r1 = a.r.f321b
            int r5 = r1 + 39
            r6 = 18
            if (r5 == r6) goto L56
            goto L4d
        L56:
            r1 = r1 ^ 5280(0x14a0, float:7.399E-42)
            int r1 = r1 % 84
            int r1 = r1 >> 11
            a.r.f321b = r1
        L5e:
            r1 = r4
            goto L65
        L60:
            int r5 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r5 <= 0) goto L65
            r3 = r4
        L65:
            int r0 = r0 + 1
            goto L5
        L68:
            android.util.Pair r7 = new android.util.Pair
            java.lang.Float r0 = java.lang.Float.valueOf(r1)
            java.lang.Float r1 = java.lang.Float.valueOf(r3)
            r7.<init>(r0, r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: a.r.g(float[]):android.util.Pair");
    }
}
