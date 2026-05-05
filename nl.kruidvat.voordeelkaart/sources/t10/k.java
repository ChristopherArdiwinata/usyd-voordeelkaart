package t10;

import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import t10.j;

/* JADX INFO: compiled from: CFFParser.java */
/* JADX INFO: loaded from: classes5.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String[] f70387a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f70388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f70389c;

    /* JADX INFO: compiled from: CFFParser.java */
    public interface b {
    }

    /* JADX INFO: compiled from: CFFParser.java */
    static abstract class c extends t10.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f70390c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private a[] f70391d;

        /* JADX INFO: compiled from: CFFParser.java */
        static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f70392a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f70393b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private String f70394c;

            a() {
            }

            public String toString() {
                return getClass().getName() + "[code=" + this.f70392a + ", sid=" + this.f70393b + "]";
            }
        }

        c() {
        }
    }

    /* JADX INFO: compiled from: CFFParser.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<String, a> f70395a;

        /* JADX INFO: compiled from: CFFParser.java */
        private static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private List<Number> f70396a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private t10.j f70397b;

            private a() {
                this.f70396a = new ArrayList();
                this.f70397b = null;
            }

            public List<Number> d() {
                return this.f70396a;
            }

            public Boolean e(int i11, Boolean bool) {
                Number number = this.f70396a.get(i11);
                if (number instanceof Integer) {
                    int iIntValue = number.intValue();
                    if (iIntValue == 0) {
                        return Boolean.FALSE;
                    }
                    if (iIntValue == 1) {
                        return Boolean.TRUE;
                    }
                }
                Log.w("PdfBox-Android", "Expected boolean, got " + number + ", returning default " + bool);
                return bool;
            }

            public List<Number> f() {
                ArrayList arrayList = new ArrayList(this.f70396a);
                for (int i11 = 1; i11 < arrayList.size(); i11++) {
                    arrayList.set(i11, Integer.valueOf(((Number) arrayList.get(i11 - 1)).intValue() + ((Number) arrayList.get(i11)).intValue()));
                }
                return arrayList;
            }

            public Number g(int i11) {
                return this.f70396a.get(i11);
            }

            public boolean h() {
                return !this.f70396a.isEmpty();
            }

            public int i() {
                return this.f70396a.size();
            }

            public String toString() {
                return getClass().getName() + "[operands=" + this.f70396a + ", operator=" + this.f70397b + "]";
            }
        }

        private d() {
            this.f70395a = new HashMap();
        }

        public void a(a aVar) {
            if (aVar.f70397b != null) {
                this.f70395a.put(aVar.f70397b.b(), aVar);
            }
        }

        public List<Number> b(String str, List<Number> list) {
            a aVarE = e(str);
            return (aVarE == null || aVarE.d().isEmpty()) ? list : aVarE.d();
        }

        public Boolean c(String str, boolean z11) {
            a aVarE = e(str);
            if (aVarE != null && !aVarE.d().isEmpty()) {
                z11 = aVarE.e(0, Boolean.valueOf(z11)).booleanValue();
            }
            return Boolean.valueOf(z11);
        }

        public List<Number> d(String str, List<Number> list) {
            a aVarE = e(str);
            return (aVarE == null || aVarE.d().isEmpty()) ? list : aVarE.f();
        }

        public a e(String str) {
            return this.f70395a.get(str);
        }

        public Number f(String str, Number number) {
            a aVarE = e(str);
            return (aVarE == null || aVarE.d().isEmpty()) ? number : aVarE.g(0);
        }

        public String toString() {
            return getClass().getName() + "[entries=" + this.f70395a + "]";
        }
    }

    /* JADX INFO: compiled from: CFFParser.java */
    static abstract class e extends t10.b {
        protected e(boolean z11) {
            super(z11);
        }
    }

    /* JADX INFO: compiled from: CFFParser.java */
    private static class f extends e {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        protected f(int i11) {
            super(true);
            a(0, 0);
            for (int i12 = 1; i12 <= i11; i12++) {
                a(i12, i12);
            }
        }

        public String toString() {
            return getClass().getName();
        }
    }

    /* JADX INFO: compiled from: CFFParser.java */
    private static class g extends e {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f70398g;

        protected g(boolean z11) {
            super(z11);
        }

        public String toString() {
            return getClass().getName() + "[format=" + this.f70398g + "]";
        }
    }

    /* JADX INFO: compiled from: CFFParser.java */
    private static class h extends c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f70399e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f70400f;

        private h() {
        }

        public String toString() {
            return getClass().getName() + "[format=" + this.f70399e + ", nCodes=" + this.f70400f + ", supplement=" + Arrays.toString(((c) this).f70391d) + "]";
        }
    }

    /* JADX INFO: compiled from: CFFParser.java */
    private static class i extends s {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f70401b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int[] f70402c;

        @Override // t10.s
        public int a(int i11) {
            int[] iArr = this.f70402c;
            if (i11 < iArr.length) {
                return iArr[i11];
            }
            return 0;
        }

        public String toString() {
            return getClass().getName() + "[fds=" + Arrays.toString(this.f70402c) + "]";
        }

        private i(t10.a aVar) {
            super(aVar);
        }
    }

    /* JADX INFO: compiled from: CFFParser.java */
    private static class j extends e {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f70403g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private List<p> f70404h;

        protected j(boolean z11) {
            super(z11);
        }

        @Override // t10.b
        public int c(int i11) {
            if (g()) {
                for (p pVar : this.f70404h) {
                    if (pVar.a(i11)) {
                        return pVar.b(i11);
                    }
                }
            }
            return super.c(i11);
        }

        public String toString() {
            return getClass().getName() + "[format=" + this.f70403g + "]";
        }
    }

    /* JADX INFO: renamed from: t10.k$k, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CFFParser.java */
    private static class C1077k extends c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f70405e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f70406f;

        private C1077k() {
        }

        public String toString() {
            return getClass().getName() + "[format=" + this.f70405e + ", nRanges=" + this.f70406f + ", supplement=" + Arrays.toString(((c) this).f70391d) + "]";
        }
    }

    /* JADX INFO: compiled from: CFFParser.java */
    private static class l extends e {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f70407g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private List<p> f70408h;

        protected l(boolean z11) {
            super(z11);
        }

        @Override // t10.b
        public int c(int i11) {
            for (p pVar : this.f70408h) {
                if (pVar.a(i11)) {
                    return pVar.b(i11);
                }
            }
            return super.c(i11);
        }

        public String toString() {
            return getClass().getName() + "[format=" + this.f70407g + "]";
        }
    }

    /* JADX INFO: compiled from: CFFParser.java */
    private static final class m extends s {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f70409b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f70410c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private o[] f70411d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f70412e;

        @Override // t10.s
        public int a(int i11) {
            for (int i12 = 0; i12 < this.f70410c; i12++) {
                if (this.f70411d[i12].f70417a <= i11) {
                    int i13 = i12 + 1;
                    if (i13 >= this.f70410c) {
                        if (this.f70412e > i11) {
                            return this.f70411d[i12].f70418b;
                        }
                        return -1;
                    }
                    if (this.f70411d[i13].f70417a > i11) {
                        return this.f70411d[i12].f70418b;
                    }
                }
            }
            return 0;
        }

        public String toString() {
            return m.class.getName() + "[format=" + this.f70409b + " nbRanges=" + this.f70410c + ", range3=" + Arrays.toString(this.f70411d) + " sentinel=" + this.f70412e + "]";
        }

        private m(t10.a aVar) {
            super(aVar);
        }
    }

    /* JADX INFO: compiled from: CFFParser.java */
    private static class n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f70413a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f70414b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f70415c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f70416d;

        private n() {
        }

        public String toString() {
            return getClass().getName() + "[major=" + this.f70413a + ", minor=" + this.f70414b + ", hdrSize=" + this.f70415c + ", offSize=" + this.f70416d + "]";
        }
    }

    /* JADX INFO: compiled from: CFFParser.java */
    private static final class o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f70417a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f70418b;

        private o() {
        }

        public String toString() {
            return o.class.getName() + "[first=" + this.f70417a + ", fd=" + this.f70418b + "]";
        }
    }

    /* JADX INFO: compiled from: CFFParser.java */
    private static final class p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f70419a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f70420b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f70421c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f70422d;

        boolean a(int i11) {
            return i11 >= this.f70421c && i11 <= this.f70422d;
        }

        int b(int i11) {
            if (a(i11)) {
                return this.f70419a + (i11 - this.f70421c);
            }
            return 0;
        }

        public String toString() {
            return p.class.getName() + "[start value=" + this.f70419a + ", end value=" + this.f70420b + ", start mapped-value=" + this.f70421c + ", end mapped-value=" + this.f70422d + "]";
        }

        private p(int i11, int i12, int i13) {
            this.f70419a = i11;
            this.f70420b = i11 + i13;
            this.f70421c = i12;
            this.f70422d = i12 + i13;
        }
    }

    private static t10.j A(t10.c cVar, int i11) throws IOException {
        return t10.j.c(B(cVar, i11));
    }

    private static j.a B(t10.c cVar, int i11) throws IOException {
        return i11 == 12 ? new j.a(i11, cVar.k()) : new j.a(i11);
    }

    private Map<String, Object> C(d dVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(17);
        linkedHashMap.put("BlueValues", dVar.d("BlueValues", null));
        linkedHashMap.put("OtherBlues", dVar.d("OtherBlues", null));
        linkedHashMap.put("FamilyBlues", dVar.d("FamilyBlues", null));
        linkedHashMap.put("FamilyOtherBlues", dVar.d("FamilyOtherBlues", null));
        linkedHashMap.put("BlueScale", dVar.f("BlueScale", Double.valueOf(0.039625d)));
        linkedHashMap.put("BlueShift", dVar.f("BlueShift", 7));
        linkedHashMap.put("BlueFuzz", dVar.f("BlueFuzz", 1));
        linkedHashMap.put("StdHW", dVar.f("StdHW", null));
        linkedHashMap.put("StdVW", dVar.f("StdVW", null));
        linkedHashMap.put("StemSnapH", dVar.d("StemSnapH", null));
        linkedHashMap.put("StemSnapV", dVar.d("StemSnapV", null));
        linkedHashMap.put("ForceBold", dVar.c("ForceBold", false));
        linkedHashMap.put("LanguageGroup", dVar.f("LanguageGroup", 0));
        linkedHashMap.put("ExpansionFactor", dVar.f("ExpansionFactor", Double.valueOf(0.06d)));
        linkedHashMap.put("initialRandomSeed", dVar.f("initialRandomSeed", 0));
        linkedHashMap.put("defaultWidthX", dVar.f("defaultWidthX", 0));
        linkedHashMap.put("nominalWidthX", dVar.f("nominalWidthX", 0));
        return linkedHashMap;
    }

    private static Double D(t10.c cVar) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        while (!z11) {
            int iK = cVar.k();
            int[] iArr = {iK / 16, iK % 16};
            for (int i11 = 0; i11 < 2; i11++) {
                int i12 = iArr[i11];
                switch (i12) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                        sb2.append(i12);
                        z12 = false;
                        break;
                    case 10:
                        sb2.append(".");
                        break;
                    case 11:
                        if (z13) {
                            Log.w("PdfBox-Android", "duplicate 'E' ignored after " + ((Object) sb2));
                        } else {
                            sb2.append("E");
                            z12 = true;
                            z13 = true;
                        }
                        break;
                    case 12:
                        if (z13) {
                            Log.w("PdfBox-Android", "duplicate 'E-' ignored after " + ((Object) sb2));
                        } else {
                            sb2.append("E-");
                            z12 = true;
                            z13 = true;
                        }
                        break;
                    case 13:
                        break;
                    case 14:
                        sb2.append("-");
                        break;
                    case 15:
                        z11 = true;
                        break;
                    default:
                        throw new IllegalArgumentException("illegal nibble " + i12);
                }
            }
        }
        if (z12) {
            sb2.append(com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2);
        }
        if (sb2.length() == 0) {
            return Double.valueOf(0.0d);
        }
        try {
            return Double.valueOf(sb2.toString());
        } catch (NumberFormatException e11) {
            throw new IOException(e11);
        }
    }

    private String E(int i11) throws IOException {
        int i12;
        if (i11 < 0) {
            throw new IOException("Invalid negative index when reading a string");
        }
        if (i11 <= 390) {
            return t10.m.a(i11);
        }
        String[] strArr = this.f70387a;
        if (strArr != null && i11 - 391 < strArr.length) {
            return strArr[i12];
        }
        return "SID" + i11;
    }

    private static String[] F(t10.c cVar) throws IOException {
        int[] iArrX = x(cVar);
        if (iArrX == null) {
            return null;
        }
        int length = iArrX.length - 1;
        String[] strArr = new String[length];
        int i11 = 0;
        while (i11 < length) {
            int i12 = i11 + 1;
            int i13 = iArrX[i12] - iArrX[i11];
            if (i13 < 0) {
                throw new IOException("Negative index data length + " + i13 + " at " + i11 + ": offsets[" + i12 + "]=" + iArrX[i12] + ", offsets[" + i11 + "]=" + iArrX[i11]);
            }
            strArr[i11] = new String(cVar.h(i13), z10.b.f91334a);
            i11 = i12;
        }
        return strArr;
    }

    private void G(t10.c cVar, c cVar2) throws IOException {
        cVar2.f70390c = cVar.o();
        cVar2.f70391d = new c.a[cVar2.f70390c];
        for (int i11 = 0; i11 < cVar2.f70391d.length; i11++) {
            c.a aVar = new c.a();
            aVar.f70392a = cVar.o();
            aVar.f70393b = cVar.r();
            aVar.f70394c = E(aVar.f70393b);
            cVar2.f70391d[i11] = aVar;
            cVar2.e(aVar.f70392a, aVar.f70393b, E(aVar.f70393b));
        }
    }

    private static String H(t10.c cVar) throws IOException {
        return new String(cVar.h(4), z10.b.f91334a);
    }

    private void a(List<Number> list, List<Number> list2) {
        double dDoubleValue = list.get(0).doubleValue();
        double dDoubleValue2 = list.get(1).doubleValue();
        double dDoubleValue3 = list.get(2).doubleValue();
        double dDoubleValue4 = list.get(3).doubleValue();
        double dDoubleValue5 = list.get(4).doubleValue();
        double dDoubleValue6 = list.get(5).doubleValue();
        double dDoubleValue7 = list2.get(0).doubleValue();
        double dDoubleValue8 = list2.get(1).doubleValue();
        double dDoubleValue9 = list2.get(2).doubleValue();
        double dDoubleValue10 = list2.get(3).doubleValue();
        double dDoubleValue11 = list2.get(4).doubleValue();
        double dDoubleValue12 = list2.get(5).doubleValue();
        list.set(0, Double.valueOf((dDoubleValue * dDoubleValue7) + (dDoubleValue2 * dDoubleValue9)));
        list.set(1, Double.valueOf((dDoubleValue * dDoubleValue8) + (dDoubleValue2 * dDoubleValue4)));
        list.set(2, Double.valueOf((dDoubleValue3 * dDoubleValue7) + (dDoubleValue4 * dDoubleValue9)));
        list.set(3, Double.valueOf((dDoubleValue3 * dDoubleValue8) + (dDoubleValue4 * dDoubleValue10)));
        list.set(4, Double.valueOf((dDoubleValue7 * dDoubleValue5) + (dDoubleValue9 * dDoubleValue6) + dDoubleValue11));
        list.set(5, Double.valueOf((dDoubleValue5 * dDoubleValue8) + (dDoubleValue6 * dDoubleValue10) + dDoubleValue12));
    }

    private t10.c b(t10.c cVar, byte[] bArr) throws IOException {
        short sJ = cVar.j();
        cVar.j();
        cVar.j();
        cVar.j();
        for (int i11 = 0; i11 < sJ; i11++) {
            String strH = H(cVar);
            z(cVar);
            long jZ = z(cVar);
            long jZ2 = z(cVar);
            if ("CFF ".equals(strH)) {
                return new t10.c(Arrays.copyOfRange(bArr, (int) jZ, (int) (jZ + jZ2)));
            }
        }
        throw new IOException("CFF tag not found in this OpenType font.");
    }

    private String c(d dVar, String str) throws IOException {
        d.a aVarE = dVar.e(str);
        if (aVarE == null || !aVarE.h()) {
            return null;
        }
        return E(aVarE.g(0).intValue());
    }

    private void f(t10.c cVar, d dVar, t10.a aVar, int i11) throws IOException {
        d.a aVarE = dVar.e("FDArray");
        if (aVarE == null || !aVarE.h()) {
            throw new IOException("FDArray is missing for a CIDKeyed Font.");
        }
        cVar.m(aVarE.g(0).intValue());
        byte[][] bArrW = w(cVar);
        if (bArrW == null) {
            throw new IOException("Font dict index is missing for a CIDKeyed Font");
        }
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        for (byte[] bArr : bArrW) {
            d dVarJ = j(new t10.c(bArr));
            d.a aVarE2 = dVarJ.e(com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21751l);
            if (aVarE2 == null || aVarE2.i() < 2) {
                throw new IOException("Font DICT invalid without \"Private\" entry");
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(4);
            linkedHashMap.put("FontName", c(dVarJ, "FontName"));
            linkedHashMap.put("FontType", dVarJ.f("FontType", 0));
            linkedHashMap.put("FontBBox", dVarJ.b("FontBBox", null));
            linkedHashMap.put("FontMatrix", dVarJ.b("FontMatrix", null));
            linkedList2.add(linkedHashMap);
            int iIntValue = aVarE2.g(1).intValue();
            cVar.m(iIntValue);
            d dVarK = k(cVar, aVarE2.g(0).intValue());
            Map<String, Object> mapC = C(dVarK);
            linkedList.add(mapC);
            Number numberF = dVarK.f("Subrs", 0);
            if (numberF instanceof Integer) {
                Integer num = (Integer) numberF;
                if (num.intValue() > 0) {
                    cVar.m(iIntValue + num.intValue());
                    mapC.put("Subrs", w(cVar));
                }
            }
        }
        d.a aVarE3 = dVar.e("FDSelect");
        if (aVarE3 == null || !aVarE3.h()) {
            throw new IOException("FDSelect is missing or empty");
        }
        cVar.m(aVarE3.g(0).intValue());
        s sVarN = n(cVar, i11, aVar);
        aVar.v(linkedList2);
        aVar.x(linkedList);
        aVar.u(sVarN);
    }

    private t10.h g(t10.c cVar, String str, byte[] bArr) throws IOException {
        t10.h nVar;
        t10.b fVar;
        Double dValueOf = Double.valueOf(0.001d);
        Double dValueOf2 = Double.valueOf(0.0d);
        d dVarJ = j(new t10.c(bArr));
        if (dVarJ.e("SyntheticBase") != null) {
            throw new IOException("Synthetic Fonts are not supported");
        }
        boolean z11 = dVarJ.e("ROS") != null;
        if (z11) {
            t10.a aVar = new t10.a();
            d.a aVarE = dVarJ.e("ROS");
            if (aVarE == null || aVarE.i() < 3) {
                throw new IOException("ROS entry must have 3 elements");
            }
            aVar.y(E(aVarE.g(0).intValue()));
            aVar.w(E(aVarE.g(1).intValue()));
            aVar.z(aVarE.g(2).intValue());
            nVar = aVar;
        } else {
            nVar = new t10.n();
        }
        this.f70389c = str;
        nVar.j(str);
        nVar.a("version", c(dVarJ, "version"));
        nVar.a("Notice", c(dVarJ, "Notice"));
        nVar.a("Copyright", c(dVarJ, "Copyright"));
        nVar.a("FullName", c(dVarJ, "FullName"));
        nVar.a("FamilyName", c(dVarJ, "FamilyName"));
        nVar.a("Weight", c(dVarJ, "Weight"));
        nVar.a("isFixedPitch", dVarJ.c("isFixedPitch", false));
        nVar.a("ItalicAngle", dVarJ.f("ItalicAngle", 0));
        nVar.a("UnderlinePosition", dVarJ.f("UnderlinePosition", -100));
        nVar.a("UnderlineThickness", dVarJ.f("UnderlineThickness", 50));
        nVar.a("PaintType", dVarJ.f("PaintType", 0));
        nVar.a("CharstringType", dVarJ.f("CharstringType", 2));
        nVar.a("FontMatrix", dVarJ.b("FontMatrix", Arrays.asList(dValueOf, dValueOf2, dValueOf2, dValueOf, dValueOf2, dValueOf2)));
        nVar.a("UniqueID", dVarJ.f("UniqueID", null));
        nVar.a("FontBBox", dVarJ.b("FontBBox", Arrays.asList(0, 0, 0, 0)));
        nVar.a("StrokeWidth", dVarJ.f("StrokeWidth", 0));
        nVar.a("XUID", dVarJ.b("XUID", null));
        d.a aVarE2 = dVarJ.e("CharStrings");
        if (aVarE2 == null || !aVarE2.h()) {
            throw new IOException("CharStrings is missing or empty");
        }
        cVar.m(aVarE2.g(0).intValue());
        byte[][] bArrW = w(cVar);
        if (bArrW == null) {
            throw new IOException("CharStringsIndex is missing");
        }
        d.a aVarE3 = dVarJ.e("charset");
        if (aVarE3 == null || !aVarE3.h()) {
            fVar = z11 ? new f(bArrW.length) : t10.i.h();
        } else {
            int iIntValue = aVarE3.g(0).intValue();
            if (!z11 && iIntValue == 0) {
                fVar = t10.i.h();
            } else if (!z11 && iIntValue == 1) {
                fVar = t10.e.h();
            } else if (z11 || iIntValue != 2) {
                cVar.m(iIntValue);
                fVar = i(cVar, bArrW.length, z11);
            } else {
                fVar = t10.g.h();
            }
        }
        nVar.d(fVar);
        nVar.f70377d = bArrW;
        if (!z11) {
            h(cVar, dVarJ, (t10.n) nVar, fVar);
            return nVar;
        }
        t10.a aVar2 = (t10.a) nVar;
        f(cVar, dVarJ, aVar2, bArrW.length);
        List<Map<String, Object>> listM = aVar2.m();
        List<Number> list = (listM.isEmpty() || !listM.get(0).containsKey("FontMatrix")) ? null : (List) listM.get(0).get("FontMatrix");
        List<Number> listB = dVarJ.b("FontMatrix", null);
        if (listB != null) {
            if (list != null) {
                a(listB, list);
            }
            return nVar;
        }
        if (list != null) {
            nVar.a("FontMatrix", list);
            return nVar;
        }
        nVar.a("FontMatrix", dVarJ.b("FontMatrix", Arrays.asList(dValueOf, dValueOf2, dValueOf2, dValueOf, dValueOf2, dValueOf2)));
        return nVar;
    }

    private void h(t10.c cVar, d dVar, t10.n nVar, t10.b bVar) throws IOException {
        t10.d dVarF;
        d.a aVarE = dVar.e("Encoding");
        int iIntValue = (aVarE == null || !aVarE.h()) ? 0 : aVarE.g(0).intValue();
        if (iIntValue == 0) {
            dVarF = t10.l.f();
        } else if (iIntValue != 1) {
            cVar.m(iIntValue);
            dVarF = l(cVar, bVar);
        } else {
            dVarF = t10.f.f();
        }
        nVar.v(dVarF);
        d.a aVarE2 = dVar.e(com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21751l);
        if (aVarE2 == null || aVarE2.i() < 2) {
            throw new IOException("Private dictionary entry missing for font " + nVar.f70374a);
        }
        int iIntValue2 = aVarE2.g(1).intValue();
        cVar.m(iIntValue2);
        d dVarK = k(cVar, aVarE2.g(0).intValue());
        for (Map.Entry<String, Object> entry : C(dVarK).entrySet()) {
            nVar.l(entry.getKey(), entry.getValue());
        }
        Number numberF = dVarK.f("Subrs", 0);
        if (numberF instanceof Integer) {
            Integer num = (Integer) numberF;
            if (num.intValue() > 0) {
                cVar.m(iIntValue2 + num.intValue());
                nVar.l("Subrs", w(cVar));
            }
        }
    }

    private t10.b i(t10.c cVar, int i11, boolean z11) throws IOException {
        int iO = cVar.o();
        if (iO == 0) {
            return o(cVar, iO, i11, z11);
        }
        if (iO == 1) {
            return r(cVar, iO, i11, z11);
        }
        if (iO == 2) {
            return t(cVar, iO, i11, z11);
        }
        throw new IOException("Incorrect charset format " + iO);
    }

    private static d j(t10.c cVar) throws IOException {
        d dVar = new d();
        while (cVar.b()) {
            dVar.a(m(cVar));
        }
        return dVar;
    }

    private static d k(t10.c cVar, int i11) throws IOException {
        d dVar = new d();
        int iA = cVar.a() + i11;
        while (cVar.a() < iA) {
            dVar.a(m(cVar));
        }
        return dVar;
    }

    private t10.d l(t10.c cVar, t10.b bVar) throws IOException {
        int iO = cVar.o();
        int i11 = iO & 127;
        if (i11 == 0) {
            return p(cVar, bVar, iO);
        }
        if (i11 == 1) {
            return s(cVar, bVar, iO);
        }
        throw new IOException("Invalid encoding base format " + i11);
    }

    private static d.a m(t10.c cVar) throws IOException {
        int iK;
        d.a aVar = new d.a();
        while (true) {
            iK = cVar.k();
            if (iK >= 0 && iK <= 21) {
                aVar.f70397b = A(cVar, iK);
                return aVar;
            }
            if (iK == 28 || iK == 29) {
                aVar.f70396a.add(y(cVar, iK));
            } else if (iK == 30) {
                aVar.f70396a.add(D(cVar));
            } else {
                if (iK < 32 || iK > 254) {
                    break;
                }
                aVar.f70396a.add(y(cVar, iK));
            }
        }
        throw new IOException("invalid DICT data b0 byte: " + iK);
    }

    private static s n(t10.c cVar, int i11, t10.a aVar) throws IOException {
        int iO = cVar.o();
        if (iO == 0) {
            return q(cVar, iO, i11, aVar);
        }
        if (iO == 3) {
            return u(cVar, iO, i11, aVar);
        }
        throw new IllegalArgumentException();
    }

    private g o(t10.c cVar, int i11, int i12, boolean z11) throws IOException {
        g gVar = new g(z11);
        gVar.f70398g = i11;
        if (z11) {
            gVar.a(0, 0);
        } else {
            gVar.b(0, 0, ".notdef");
        }
        for (int i13 = 1; i13 < i12; i13++) {
            int iR = cVar.r();
            if (z11) {
                gVar.a(i13, iR);
            } else {
                gVar.b(i13, iR, E(iR));
            }
        }
        return gVar;
    }

    private h p(t10.c cVar, t10.b bVar, int i11) throws IOException {
        h hVar = new h();
        hVar.f70399e = i11;
        hVar.f70400f = cVar.o();
        hVar.e(0, 0, ".notdef");
        for (int i12 = 1; i12 <= hVar.f70400f; i12++) {
            int iO = cVar.o();
            int iF = bVar.f(i12);
            hVar.e(iO, iF, E(iF));
        }
        if ((i11 & 128) != 0) {
            G(cVar, hVar);
        }
        return hVar;
    }

    private static i q(t10.c cVar, int i11, int i12, t10.a aVar) throws IOException {
        i iVar = new i(aVar);
        iVar.f70401b = i11;
        iVar.f70402c = new int[i12];
        for (int i13 = 0; i13 < iVar.f70402c.length; i13++) {
            iVar.f70402c[i13] = cVar.o();
        }
        return iVar;
    }

    private j r(t10.c cVar, int i11, int i12, boolean z11) throws IOException {
        j jVar = new j(z11);
        jVar.f70403g = i11;
        if (z11) {
            jVar.a(0, 0);
            jVar.f70404h = new ArrayList();
        } else {
            jVar.b(0, 0, ".notdef");
        }
        int i13 = 1;
        while (i13 < i12) {
            int iR = cVar.r();
            int iO = cVar.o();
            if (z11) {
                jVar.f70404h.add(new p(i13, iR, iO));
            } else {
                for (int i14 = 0; i14 < iO + 1; i14++) {
                    int i15 = iR + i14;
                    jVar.b(i13 + i14, i15, E(i15));
                }
            }
            i13 = i13 + iO + 1;
        }
        return jVar;
    }

    private C1077k s(t10.c cVar, t10.b bVar, int i11) throws IOException {
        C1077k c1077k = new C1077k();
        c1077k.f70405e = i11;
        c1077k.f70406f = cVar.o();
        c1077k.e(0, 0, ".notdef");
        int i12 = 1;
        for (int i13 = 0; i13 < c1077k.f70406f; i13++) {
            int iO = cVar.o();
            int iO2 = cVar.o();
            for (int i14 = 0; i14 <= iO2; i14++) {
                int iF = bVar.f(i12);
                c1077k.e(iO + i14, iF, E(iF));
                i12++;
            }
        }
        if ((i11 & 128) != 0) {
            G(cVar, c1077k);
        }
        return c1077k;
    }

    private l t(t10.c cVar, int i11, int i12, boolean z11) throws IOException {
        l lVar = new l(z11);
        lVar.f70407g = i11;
        if (z11) {
            lVar.a(0, 0);
            lVar.f70408h = new ArrayList();
        } else {
            lVar.b(0, 0, ".notdef");
        }
        int i13 = 1;
        while (i13 < i12) {
            int iR = cVar.r();
            int iN = cVar.n();
            if (z11) {
                lVar.f70408h.add(new p(i13, iR, iN));
            } else {
                for (int i14 = 0; i14 < iN + 1; i14++) {
                    int i15 = iR + i14;
                    lVar.b(i13 + i14, i15, E(i15));
                }
            }
            i13 = i13 + iN + 1;
        }
        return lVar;
    }

    private static m u(t10.c cVar, int i11, int i12, t10.a aVar) throws IOException {
        m mVar = new m(aVar);
        mVar.f70409b = i11;
        mVar.f70410c = cVar.n();
        mVar.f70411d = new o[mVar.f70410c];
        for (int i13 = 0; i13 < mVar.f70410c; i13++) {
            o oVar = new o();
            oVar.f70417a = cVar.n();
            oVar.f70418b = cVar.o();
            mVar.f70411d[i13] = oVar;
        }
        mVar.f70412e = cVar.n();
        return mVar;
    }

    private static n v(t10.c cVar) throws IOException {
        n nVar = new n();
        nVar.f70413a = cVar.o();
        nVar.f70414b = cVar.o();
        nVar.f70415c = cVar.o();
        nVar.f70416d = cVar.p();
        return nVar;
    }

    private static byte[][] w(t10.c cVar) throws IOException {
        int[] iArrX = x(cVar);
        if (iArrX == null) {
            return null;
        }
        int length = iArrX.length - 1;
        byte[][] bArr = new byte[length][];
        int i11 = 0;
        while (i11 < length) {
            int i12 = i11 + 1;
            bArr[i11] = cVar.h(iArrX[i12] - iArrX[i11]);
            i11 = i12;
        }
        return bArr;
    }

    private static int[] x(t10.c cVar) throws IOException {
        int iN = cVar.n();
        if (iN == 0) {
            return null;
        }
        int iP = cVar.p();
        int[] iArr = new int[iN + 1];
        for (int i11 = 0; i11 <= iN; i11++) {
            int iQ = cVar.q(iP);
            if (iQ > cVar.c()) {
                throw new IOException("illegal offset value " + iQ + " in CFF font");
            }
            iArr[i11] = iQ;
        }
        return iArr;
    }

    private static Integer y(t10.c cVar, int i11) throws IOException {
        if (i11 == 28) {
            return Integer.valueOf(cVar.j());
        }
        if (i11 == 29) {
            return Integer.valueOf(cVar.i());
        }
        if (i11 >= 32 && i11 <= 246) {
            return Integer.valueOf(i11 - 139);
        }
        if (i11 >= 247 && i11 <= 250) {
            return Integer.valueOf(((i11 - 247) * 256) + cVar.k() + 108);
        }
        if (i11 < 251 || i11 > 254) {
            throw new IllegalArgumentException();
        }
        return Integer.valueOf((((-(i11 - 251)) * 256) - cVar.k()) - 108);
    }

    private static long z(t10.c cVar) throws IOException {
        return cVar.n() | (cVar.n() << 16);
    }

    public List<t10.h> d(byte[] bArr) throws IOException {
        t10.c cVar = new t10.c(bArr);
        String strH = H(cVar);
        if ("OTTO".equals(strH)) {
            cVar = b(cVar, bArr);
        } else {
            if ("ttcf".equals(strH)) {
                throw new IOException("True Type Collection fonts are not supported.");
            }
            if ("\u0000\u0001\u0000\u0000".equals(strH)) {
                throw new IOException("OpenType fonts containing a true type font are not supported.");
            }
            cVar.m(0);
        }
        v(cVar);
        String[] strArrF = F(cVar);
        if (strArrF == null) {
            throw new IOException("Name index missing in CFF font");
        }
        byte[][] bArrW = w(cVar);
        this.f70387a = F(cVar);
        byte[][] bArrW2 = w(cVar);
        ArrayList arrayList = new ArrayList(strArrF.length);
        for (int i11 = 0; i11 < strArrF.length; i11++) {
            t10.h hVarG = g(cVar, strArrF[i11], bArrW[i11]);
            hVarG.i(bArrW2);
            hVarG.h(this.f70388b);
            arrayList.add(hVarG);
        }
        return arrayList;
    }

    public List<t10.h> e(byte[] bArr, b bVar) throws IOException {
        this.f70388b = bVar;
        return d(bArr);
    }

    public String toString() {
        return getClass().getSimpleName() + "[" + this.f70389c + "]";
    }
}
