package z20;

import android.util.Log;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.io.StringWriter;
import java.io.Writer;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.regex.Pattern;
import k20.e;
import l20.g;

/* JADX INFO: compiled from: PDFTextStripper.java */
/* JADX INFO: loaded from: classes5.dex */
public class b extends z20.a {
    private static float R = 2.0f;
    private static float S = 2.5f;
    private static final String[] T;
    private static Map<Character, Character> U;
    private int A;
    private int B;
    private boolean C;
    private boolean D;
    private boolean E;
    private boolean F;
    private float G;
    private float H;
    private float I;
    private float J;
    private List<g> K;
    protected ArrayList<List<z20.c>> L;
    private Map<String, TreeMap<Float, TreeSet<Float>>> M;
    protected k20.b N;
    protected Writer O;
    private boolean P;
    private List<Pattern> Q;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected final String f91378o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f91379p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f91380q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f91381r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f91382s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f91383t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String f91384u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f91385v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f91386w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f91387x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f91388y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f91389z;

    /* JADX INFO: renamed from: z20.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PDFTextStripper.java */
    private static final class C1337b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f91392a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f91393b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f91394c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f91395d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f91396e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private z20.c f91397f;

        C1337b(z20.c cVar) {
            this.f91397f = cVar;
        }

        public z20.c a() {
            return this.f91397f;
        }

        public boolean b() {
            return this.f91396e;
        }

        public boolean c() {
            return this.f91395d;
        }

        public boolean d() {
            return this.f91392a;
        }

        public boolean e() {
            return this.f91393b;
        }

        public void f() {
            this.f91396e = true;
        }

        public void g() {
            this.f91395d = true;
        }

        public void h() {
            this.f91392a = true;
        }

        public void i() {
            this.f91393b = true;
        }
    }

    /* JADX INFO: compiled from: PDFTextStripper.java */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f91398a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        List<z20.c> f91399b;

        c(String str, List<z20.c> list) {
            this.f91398a = str;
            this.f91399b = list;
        }

        public String a() {
            return this.f91398a;
        }

        public List<z20.c> b() {
            return this.f91399b;
        }
    }

    static {
        String property;
        String property2;
        String lowerCase;
        BufferedInputStream bufferedInputStream = null;
        try {
            lowerCase = b.class.getSimpleName().toLowerCase();
            property = System.getProperty(lowerCase + ".indent");
        } catch (SecurityException unused) {
            property = null;
        }
        try {
            property2 = System.getProperty(lowerCase + ".drop");
        } catch (SecurityException unused2) {
            property2 = null;
        }
        if (property != null && property.length() > 0) {
            try {
                R = Float.parseFloat(property);
            } catch (NumberFormatException unused3) {
            }
        }
        if (property2 != null && property2.length() > 0) {
            try {
                S = Float.parseFloat(property2);
            } catch (NumberFormatException unused4) {
            }
        }
        T = new String[]{"\\.", "\\d+\\.", "\\[\\d+\\]", "\\d+\\)", "[A-Z]\\.", "[a-z]\\.", "[A-Z]\\)", "[a-z]\\)", "[IVXL]+\\.", "[ivxl]+\\."};
        U = new HashMap();
        try {
            try {
                if (c20.b.c()) {
                    bufferedInputStream = new BufferedInputStream(c20.b.a("com/tom_roush/pdfbox/resources/text/BidiMirroring.txt"));
                } else {
                    bufferedInputStream = new BufferedInputStream(b.class.getResourceAsStream("/com/tom_roush/pdfbox/resources/text/BidiMirroring.txt"));
                }
                s0(bufferedInputStream);
            } catch (IOException e11) {
                Log.w("PdfBox-Android", "Could not parse BidiMirroring.txt, mirroring char map will be empty: " + e11.getMessage());
            }
            try {
                bufferedInputStream.close();
            } catch (IOException e12) {
                Log.e("PdfBox-Android", "Could not close BidiMirroring.txt ", e12);
            }
        } finally {
        }
    }

    public b() throws IOException {
        String property = System.getProperty("line.separator");
        this.f91378o = property;
        this.f91379p = property;
        this.f91380q = " ";
        this.f91381r = "";
        this.f91382s = "";
        this.f91383t = "";
        this.f91384u = property;
        this.f91385v = "";
        this.f91386w = "";
        this.f91387x = 0;
        this.f91388y = 1;
        this.f91389z = Integer.MAX_VALUE;
        this.A = -1;
        this.B = -1;
        this.C = true;
        this.D = true;
        this.E = false;
        this.F = false;
        this.G = R;
        this.H = S;
        this.I = 0.5f;
        this.J = 0.3f;
        this.K = null;
        this.L = new ArrayList<>();
        this.M = new HashMap();
        this.Q = null;
    }

    private boolean B0(float f11, float f12, float f13) {
        return f12 < f11 + f13 && f12 > f11 - f13;
    }

    private void C0(List<c> list) throws IOException {
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            c cVar = list.get(i11);
            L0(cVar.a(), cVar.b());
            if (i11 < size - 1) {
                N0();
            }
        }
    }

    private c N(String str, List<z20.c> list) {
        return new c(q0(str), list);
    }

    private void R(k20.d dVar) {
        this.K = new ArrayList();
        for (y20.a aVar : dVar.j()) {
            if (aVar == null || aVar.b() == null) {
                this.K.add(null);
            } else {
                g gVarB = aVar.b();
                g gVarH = dVar.h();
                float fG = gVarH.g() - gVarB.e();
                gVarB.j(gVarH.g() - gVarB.g());
                gVarB.l(fG);
                g gVarG = dVar.g();
                if (gVarG.d() != 0.0f || gVarG.e() != 0.0f) {
                    gVarB.i(gVarB.d() - gVarG.d());
                    gVarB.j(gVarB.e() - gVarG.e());
                    gVarB.k(gVarB.f() - gVarG.d());
                    gVarB.l(gVarB.g() - gVarG.e());
                }
                this.K.add(gVarB);
            }
        }
    }

    private String i0(String str) {
        Bidi bidi = new Bidi(str, -2);
        if (!bidi.isMixed() && bidi.getBaseLevel() == 0) {
            return str;
        }
        int runCount = bidi.getRunCount();
        byte[] bArr = new byte[runCount];
        Integer[] numArr = new Integer[runCount];
        for (int i11 = 0; i11 < runCount; i11++) {
            bArr[i11] = (byte) bidi.getRunLevel(i11);
            numArr[i11] = Integer.valueOf(i11);
        }
        Bidi.reorderVisually(bArr, 0, numArr, 0, runCount);
        StringBuilder sb2 = new StringBuilder();
        for (int i12 = 0; i12 < runCount; i12++) {
            int iIntValue = numArr[i12].intValue();
            int runStart = bidi.getRunStart(iIntValue);
            int runLimit = bidi.getRunLimit(iIntValue);
            if ((bArr[iIntValue] & 1) != 0) {
                while (true) {
                    runLimit--;
                    if (runLimit >= runStart) {
                        char cCharAt = str.charAt(runLimit);
                        if (!Character.isMirrored(str.codePointAt(runLimit))) {
                            sb2.append(cCharAt);
                        } else if (U.containsKey(Character.valueOf(cCharAt))) {
                            sb2.append(U.get(Character.valueOf(cCharAt)));
                        } else {
                            sb2.append(cCharAt);
                        }
                    }
                }
            } else {
                sb2.append((CharSequence) str, runStart, runLimit);
            }
        }
        return sb2.toString();
    }

    private C1337b j0(C1337b c1337b, C1337b c1337b2, C1337b c1337b3, float f11) throws IOException {
        c1337b.h();
        k0(c1337b, c1337b2, c1337b3, f11);
        if (!c1337b.e()) {
            D0();
            return c1337b;
        }
        if (!c1337b2.b()) {
            D0();
            I0();
            return c1337b;
        }
        if (c1337b2.d()) {
            D0();
        }
        J0();
        return c1337b;
    }

    private void k0(C1337b c1337b, C1337b c1337b2, C1337b c1337b3, float f11) {
        Pattern patternL0;
        if (c1337b3 != null) {
            float fAbs = Math.abs(c1337b.a().s() - c1337b2.a().s());
            float fN0 = n0(W(), f11);
            float fP = c1337b.a().p() - c1337b3.a().p();
            float fN02 = n0(X(), c1337b.a().m());
            float fN03 = n0(0.25f, c1337b.a().k());
            if (fAbs <= fN0) {
                if (fP > fN02) {
                    if (c1337b3.e()) {
                        c1337b.g();
                        return;
                    }
                } else if (fP < (-c1337b.a().m())) {
                    if (c1337b3.e()) {
                        return;
                    }
                } else {
                    if (Math.abs(fP) >= fN03) {
                        return;
                    }
                    if (c1337b3.c()) {
                        c1337b.g();
                        return;
                    } else if (!c1337b3.e() || (patternL0 = l0(c1337b3)) == null || patternL0 != l0(c1337b)) {
                        return;
                    }
                }
            }
        }
        c1337b.i();
    }

    private Pattern l0(C1337b c1337b) {
        return m0(c1337b.a().j(), Z());
    }

    protected static Pattern m0(String str, List<Pattern> list) {
        for (Pattern pattern : list) {
            if (pattern.matcher(str).matches()) {
                return pattern;
            }
        }
        return null;
    }

    private float n0(float f11, float f12) {
        return Math.round((f11 * f12) * 1000.0f) / 1000.0f;
    }

    private List<c> o0(List<a> list) {
        LinkedList linkedList = new LinkedList();
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        Iterator<a> it = list.iterator();
        while (it.hasNext()) {
            sb2 = p0(linkedList, sb2, arrayList, it.next());
        }
        if (sb2.length() > 0) {
            linkedList.add(N(sb2.toString(), arrayList));
        }
        return linkedList;
    }

    private StringBuilder p0(List<c> list, StringBuilder sb2, List<z20.c> list2, a aVar) {
        if (aVar.c()) {
            list.add(N(sb2.toString(), new ArrayList(list2)));
            StringBuilder sb3 = new StringBuilder();
            list2.clear();
            return sb3;
        }
        z20.c cVarA = aVar.a();
        sb2.append(cVarA.j());
        list2.add(cVarA);
        return sb2;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String q0(java.lang.String r7) {
        /*
            r6 = this;
            int r0 = r7.length()
            r1 = 0
            r2 = 0
            r3 = r2
        L7:
            if (r2 >= r0) goto L65
            char r4 = r7.charAt(r2)
            r5 = 64256(0xfb00, float:9.0042E-41)
            if (r5 > r4) goto L17
            r5 = 65023(0xfdff, float:9.1117E-41)
            if (r4 <= r5) goto L21
        L17:
            r5 = 65136(0xfe70, float:9.1275E-41)
            if (r5 > r4) goto L62
            r5 = 65279(0xfeff, float:9.1475E-41)
            if (r4 > r5) goto L62
        L21:
            if (r1 != 0) goto L2a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r5 = r0 * 2
            r1.<init>(r5)
        L2a:
            r1.append(r7, r3, r2)
            r3 = 65010(0xfdf2, float:9.1098E-41)
            if (r4 != r3) goto L4d
            if (r2 <= 0) goto L4d
            int r3 = r2 + (-1)
            char r4 = r7.charAt(r3)
            r5 = 1575(0x627, float:2.207E-42)
            if (r4 == r5) goto L47
            char r3 = r7.charAt(r3)
            r4 = 65165(0xfe8d, float:9.1316E-41)
            if (r3 != r4) goto L4d
        L47:
            java.lang.String r3 = "لله"
            r1.append(r3)
            goto L60
        L4d:
            int r3 = r2 + 1
            java.lang.String r3 = r7.substring(r2, r3)
            java.text.Normalizer$Form r4 = java.text.Normalizer.Form.NFKC
            java.lang.String r3 = java.text.Normalizer.normalize(r3, r4)
            java.lang.String r3 = r3.trim()
            r1.append(r3)
        L60:
            int r3 = r2 + 1
        L62:
            int r2 = r2 + 1
            goto L7
        L65:
            if (r1 != 0) goto L6c
            java.lang.String r7 = r6.i0(r7)
            return r7
        L6c:
            r1.append(r7, r3, r2)
            java.lang.String r7 = r1.toString()
            java.lang.String r7 = r6.i0(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: z20.b.q0(java.lang.String):java.lang.String");
    }

    private boolean r0(float f11, float f12, float f13, float f14) {
        if (B0(f11, f13, 0.1f)) {
            return true;
        }
        if (f13 > f11 || f13 < f11 - f12) {
            return f11 <= f13 && f11 >= f13 - f14;
        }
        return true;
    }

    private static void s0(InputStream inputStream) throws IOException {
        LineNumberReader lineNumberReader = new LineNumberReader(new InputStreamReader(inputStream));
        while (true) {
            String line = lineNumberReader.readLine();
            if (line == null) {
                return;
            }
            int iIndexOf = line.indexOf(35);
            if (iIndexOf != -1) {
                line = line.substring(0, iIndexOf);
            }
            if (line.length() >= 2) {
                StringTokenizer stringTokenizer = new StringTokenizer(line, ";");
                int iCountTokens = stringTokenizer.countTokens();
                Character[] chArr = new Character[iCountTokens];
                for (int i11 = 0; i11 < iCountTokens; i11++) {
                    chArr[i11] = Character.valueOf((char) Integer.parseInt(stringTokenizer.nextToken().trim(), 16));
                }
                if (iCountTokens == 2) {
                    U.put(chArr[0], chArr[1]);
                }
            }
        }
    }

    private void u0() {
        this.f91387x = 0;
        this.N = null;
        ArrayList<List<z20.c>> arrayList = this.L;
        if (arrayList != null) {
            arrayList.clear();
        }
        this.M.clear();
    }

    protected void D0() throws IOException {
        this.O.write(Y());
    }

    protected void E0() throws IOException {
        float fO;
        float fR;
        float fK;
        float fG;
        if (this.L.size() > 0) {
            G0();
        }
        Iterator<List<z20.c>> it = this.L.iterator();
        C1337b c1337b = null;
        C1337b c1337bJ0 = null;
        float f11 = -3.4028235E38f;
        float f12 = -1.0f;
        float f13 = -1.0f;
        float fMax = -1.0f;
        float fMin = Float.MAX_VALUE;
        boolean z11 = true;
        while (it.hasNext()) {
            List<z20.c> next = it.next();
            if (e0()) {
                d dVar = new d();
                try {
                    Collections.sort(next, dVar);
                } catch (IllegalArgumentException unused) {
                    a30.b.c(next, dVar);
                }
            }
            x0();
            ArrayList arrayList = new ArrayList();
            float f14 = -1.0f;
            boolean z12 = true;
            for (z20.c cVar : next) {
                C1337b c1337b2 = new C1337b(cVar);
                String strJ = cVar.j();
                if (c1337b != null && (cVar.e() != c1337b.a().e() || cVar.f() != c1337b.a().f())) {
                    f14 = -1.0f;
                }
                if (e0()) {
                    fO = cVar.p();
                    fR = cVar.s();
                    fK = cVar.l();
                    fG = cVar.h();
                } else {
                    fO = cVar.o();
                    fR = cVar.r();
                    fK = cVar.k();
                    fG = cVar.g();
                }
                float f15 = fG;
                Iterator<List<z20.c>> it2 = it;
                float f16 = fO;
                int length = cVar.i().length;
                float fM = cVar.m();
                float fF0 = (fM == 0.0f || Float.isNaN(fM)) ? Float.MAX_VALUE : f13 < 0.0f ? f0() * fM : ((fM + f13) / 2.0f) * f0();
                f14 = f14 < 0.0f ? fK / length : (f14 + (fK / length)) / 2.0f;
                float fMin2 = f12 != -1.0f ? f12 + Math.min(fF0, V() * f14) : -3.4028235E38f;
                if (c1337b != null) {
                    if (z12) {
                        c1337b.f();
                        z12 = false;
                    }
                    if (!r0(fR, f15, f11, fMax)) {
                        C0(o0(arrayList));
                        arrayList.clear();
                        c1337bJ0 = j0(c1337b2, c1337b, c1337bJ0, fMax);
                        f11 = -3.4028235E38f;
                        fMin2 = -3.4028235E38f;
                        fMax = -1.0f;
                        fMin = Float.MAX_VALUE;
                    }
                    if (fMin2 != -3.4028235E38f && fMin2 < f16 && (this.f91380q.isEmpty() || (c1337b.a().j() != null && !c1337b.a().j().endsWith(this.f91380q)))) {
                        arrayList.add(a.b());
                    }
                    if (Math.abs(cVar.o() - c1337b.a().o()) > fM + fF0) {
                        f11 = -3.4028235E38f;
                        fMax = -1.0f;
                        fMin = Float.MAX_VALUE;
                    }
                }
                if (fR >= f11) {
                    f11 = fR;
                }
                f12 = f16 + fK;
                if (strJ != null) {
                    if (z11 && c1337b == null) {
                        J0();
                    }
                    arrayList.add(new a(cVar));
                }
                fMax = Math.max(fMax, f15);
                fMin = Math.min(fMin, fR - f15);
                if (z11) {
                    c1337b2.i();
                    c1337b2.h();
                    c1337bJ0 = c1337b2;
                    z11 = false;
                }
                c1337b = c1337b2;
                it = it2;
                f13 = fM;
            }
            Iterator<List<z20.c>> it3 = it;
            if (arrayList.size() > 0) {
                C0(o0(arrayList));
                H0();
            }
            O();
            it = it3;
        }
        F0();
    }

    protected void F0() throws IOException {
        this.O.write(a0());
    }

    protected void G0() throws IOException {
        this.O.write(b0());
    }

    protected void H0() throws IOException {
        if (!this.P) {
            J0();
        }
        this.O.write(c0());
        this.P = false;
    }

    protected void I0() throws IOException {
        H0();
        J0();
    }

    protected void J0() throws IOException {
        if (this.P) {
            H0();
            this.P = false;
        }
        this.O.write(d0());
        this.P = true;
    }

    protected void K0(String str) throws IOException {
        this.O.write(str);
    }

    protected void L0(String str, List<z20.c> list) throws IOException {
        K0(str);
    }

    @Override // z20.a
    protected void M(z20.c cVar) {
        int i11;
        int i12;
        int i13;
        if (this.C) {
            String strJ = cVar.j();
            float fO = cVar.o();
            float fR = cVar.r();
            TreeMap<Float, TreeSet<Float>> treeMap = this.M.get(strJ);
            if (treeMap == null) {
                treeMap = new TreeMap<>();
                this.M.put(strJ, treeMap);
            }
            float fK = (cVar.k() / strJ.length()) / 3.0f;
            Iterator<TreeSet<Float>> it = treeMap.subMap(Float.valueOf(fO - fK), Float.valueOf(fO + fK)).values().iterator();
            while (it.hasNext()) {
                if (!it.next().subSet(Float.valueOf(fR - fK), Float.valueOf(fR + fK)).isEmpty()) {
                    return;
                }
            }
            TreeSet<Float> treeSet = treeMap.get(Float.valueOf(fO));
            if (treeSet == null) {
                treeSet = new TreeSet<>();
                treeMap.put(Float.valueOf(fO), treeSet);
            }
            treeSet.add(Float.valueOf(fR));
        }
        float fO2 = cVar.o();
        float fR2 = cVar.r();
        int size = 0;
        if (this.D) {
            int i14 = -1;
            i11 = -1;
            i12 = -1;
            i13 = -1;
            for (int i15 = 0; i15 < this.K.size() && i14 == -1; i15++) {
                g gVar = this.K.get(i15);
                if (gVar == null) {
                    i14 = 0;
                } else if (gVar.a(fO2, fR2)) {
                    i14 = (i15 * 2) + 1;
                } else if ((fO2 < gVar.d() || fR2 < gVar.g()) && i11 == -1) {
                    i11 = i15 * 2;
                } else if (fO2 < gVar.d() && i12 == -1) {
                    i12 = i15 * 2;
                } else if (fR2 < gVar.g() && i13 == -1) {
                    i13 = i15 * 2;
                }
            }
            size = i14;
        } else {
            i11 = -1;
            i12 = -1;
            i13 = -1;
        }
        if (size == -1) {
            size = i11 != -1 ? i11 : i12 != -1 ? i12 : i13 != -1 ? i13 : this.L.size() - 1;
        }
        List<z20.c> list = this.L.get(size);
        if (list.isEmpty()) {
            list.add(cVar);
            return;
        }
        z20.c cVar2 = list.get(list.size() - 1);
        if (cVar.v() && cVar2.b(cVar)) {
            cVar2.w(cVar);
            return;
        }
        if (!cVar2.v() || !cVar.b(cVar2)) {
            list.add(cVar);
            return;
        }
        cVar.w(cVar2);
        list.remove(list.size() - 1);
        list.add(cVar);
    }

    public void M0(k20.b bVar, Writer writer) throws IOException {
        u0();
        this.N = bVar;
        this.O = writer;
        if (S()) {
            String str = this.f91379p;
            this.f91382s = str;
            this.f91383t = str;
            this.f91385v = str;
            this.f91386w = str;
        }
        z0(this.N);
        t0(this.N.g());
        P(this.N);
    }

    protected void N0() throws IOException {
        this.O.write(h0());
    }

    protected void O() throws IOException {
        this.O.write(T());
    }

    public boolean S() {
        return this.F;
    }

    public String T() {
        return this.f91386w;
    }

    public String U() {
        return this.f91385v;
    }

    public float V() {
        return this.J;
    }

    public float W() {
        return this.H;
    }

    public float X() {
        return this.G;
    }

    public String Y() {
        return this.f91379p;
    }

    protected List<Pattern> Z() {
        if (this.Q == null) {
            this.Q = new ArrayList();
            for (String str : T) {
                this.Q.add(Pattern.compile(str));
            }
        }
        return this.Q;
    }

    public String a0() {
        return this.f91384u;
    }

    public String b0() {
        return this.f91383t;
    }

    public String c0() {
        return this.f91382s;
    }

    public String d0() {
        return this.f91381r;
    }

    public boolean e0() {
        return this.E;
    }

    public float f0() {
        return this.I;
    }

    public String g0(k20.b bVar) throws IOException {
        StringWriter stringWriter = new StringWriter();
        M0(bVar, stringWriter);
        return stringWriter.toString();
    }

    public String h0() {
        return this.f91380q;
    }

    @Override // z20.a, d20.b
    public void s(k20.d dVar) throws IOException {
        int i11 = this.f91387x;
        if (i11 < this.f91388y || i11 > this.f91389z) {
            return;
        }
        int i12 = this.A;
        if (i12 == -1 || i11 >= i12) {
            int i13 = this.B;
            if (i13 == -1 || i11 <= i13) {
                A0(dVar);
                int size = 1;
                if (this.D) {
                    R(dVar);
                    size = 1 + (this.K.size() * 2);
                }
                int size2 = this.L.size();
                this.L.ensureCapacity(size);
                int iMax = Math.max(size, size2);
                for (int i14 = 0; i14 < iMax; i14++) {
                    if (i14 < size2) {
                        this.L.get(i14).clear();
                    } else if (size < size2) {
                        this.L.remove(i14);
                    } else {
                        this.L.add(new ArrayList());
                    }
                }
                this.M.clear();
                super.s(dVar);
                E0();
                Q(dVar);
            }
        }
    }

    protected void t0(e eVar) throws IOException {
        this.A = -1;
        this.B = -1;
        for (k20.d dVar : eVar) {
            this.f91387x++;
            if (dVar.k()) {
                s(dVar);
            }
        }
    }

    public void v0(int i11) {
        this.f91389z = i11;
    }

    public void w0(int i11) {
        this.f91388y = i11;
    }

    protected void x0() throws IOException {
        y0(true);
    }

    protected void y0(boolean z11) throws IOException {
        this.O.write(U());
    }

    /* JADX INFO: compiled from: PDFTextStripper.java */
    private static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static a f91390b = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final z20.c f91391a;

        private a() {
            this.f91391a = null;
        }

        public static a b() {
            return f91390b;
        }

        public z20.c a() {
            return this.f91391a;
        }

        public boolean c() {
            return this.f91391a == null;
        }

        a(z20.c cVar) {
            this.f91391a = cVar;
        }
    }

    protected void A0(k20.d dVar) throws IOException {
    }

    protected void P(k20.b bVar) throws IOException {
    }

    protected void Q(k20.d dVar) throws IOException {
    }

    protected void z0(k20.b bVar) throws IOException {
    }
}
