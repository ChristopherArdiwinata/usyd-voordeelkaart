package x10;

import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: GlyphSubstitutionTable.java */
/* JADX INFO: loaded from: classes5.dex */
public class h extends e0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private LinkedHashMap<String, o> f85126g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private e[] f85127h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private j[] f85128i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Map<Integer, Integer> f85129j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Map<Integer, Integer> f85130k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f85131l;

    /* JADX INFO: compiled from: GlyphSubstitutionTable.java */
    class a implements Comparator<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f85132a;

        a(List list) {
            this.f85132a = list;
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(e eVar, e eVar2) {
            int iIndexOf = this.f85132a.indexOf(eVar.f85137a);
            int iIndexOf2 = this.f85132a.indexOf(eVar2.f85137a);
            if (iIndexOf < iIndexOf2) {
                return -1;
            }
            return iIndexOf == iIndexOf2 ? 0 : 1;
        }
    }

    /* JADX INFO: compiled from: GlyphSubstitutionTable.java */
    static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f85134a;

        b() {
        }

        abstract int a(int i11);
    }

    /* JADX INFO: compiled from: GlyphSubstitutionTable.java */
    static class c extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int[] f85135b;

        c() {
        }

        @Override // x10.h.b
        int a(int i11) {
            return Arrays.binarySearch(this.f85135b, i11);
        }

        public String toString() {
            return String.format("CoverageTableFormat1[coverageFormat=%d,glyphArray=%s]", Integer.valueOf(this.f85134a), Arrays.toString(this.f85135b));
        }
    }

    /* JADX INFO: compiled from: GlyphSubstitutionTable.java */
    static class d extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        m[] f85136b;

        d() {
        }

        @Override // x10.h.b
        int a(int i11) {
            for (m mVar : this.f85136b) {
                int i12 = mVar.f85152a;
                if (i12 <= i11 && i11 <= mVar.f85153b) {
                    return (mVar.f85154c + i11) - i12;
                }
            }
            return -1;
        }

        public String toString() {
            return String.format("CoverageTableFormat2[coverageFormat=%d]", Integer.valueOf(this.f85134a));
        }
    }

    /* JADX INFO: compiled from: GlyphSubstitutionTable.java */
    static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f85137a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        f f85138b;

        e() {
        }

        public String toString() {
            return String.format("FeatureRecord[featureTag=%s]", this.f85137a);
        }
    }

    /* JADX INFO: compiled from: GlyphSubstitutionTable.java */
    static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int[] f85139a;

        f() {
        }

        public String toString() {
            return String.format("FeatureTable[lookupListIndiciesCount=%d]", Integer.valueOf(this.f85139a.length));
        }
    }

    /* JADX INFO: compiled from: GlyphSubstitutionTable.java */
    static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f85140a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        C1263h f85141b;

        g() {
        }

        public String toString() {
            return String.format("LangSysRecord[langSysTag=%s]", this.f85140a);
        }
    }

    /* JADX INFO: renamed from: x10.h$h, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GlyphSubstitutionTable.java */
    static class C1263h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f85142a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int[] f85143b;

        C1263h() {
        }

        public String toString() {
            return String.format("LangSysTable[requiredFeatureIndex=%d]", Integer.valueOf(this.f85142a));
        }
    }

    /* JADX INFO: compiled from: GlyphSubstitutionTable.java */
    static abstract class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f85144a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        b f85145b;

        i() {
        }

        abstract int a(int i11, int i12);
    }

    /* JADX INFO: compiled from: GlyphSubstitutionTable.java */
    static class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f85146a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f85147b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f85148c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        i[] f85149d;

        j() {
        }

        public String toString() {
            return String.format("LookupTable[lookupType=%d,lookupFlag=%d,markFilteringSet=%d]", Integer.valueOf(this.f85146a), Integer.valueOf(this.f85147b), Integer.valueOf(this.f85148c));
        }
    }

    /* JADX INFO: compiled from: GlyphSubstitutionTable.java */
    static class k extends i {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        short f85150c;

        k() {
        }

        @Override // x10.h.i
        int a(int i11, int i12) {
            return i12 < 0 ? i11 : i11 + this.f85150c;
        }

        public String toString() {
            return String.format("LookupTypeSingleSubstFormat1[substFormat=%d,deltaGlyphID=%d]", Integer.valueOf(this.f85144a), Short.valueOf(this.f85150c));
        }
    }

    /* JADX INFO: compiled from: GlyphSubstitutionTable.java */
    static class l extends i {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int[] f85151c;

        l() {
        }

        @Override // x10.h.i
        int a(int i11, int i12) {
            return i12 < 0 ? i11 : this.f85151c[i12];
        }

        public String toString() {
            return String.format("LookupTypeSingleSubstFormat2[substFormat=%d,substituteGlyphIDs=%s]", Integer.valueOf(this.f85144a), Arrays.toString(this.f85151c));
        }
    }

    /* JADX INFO: compiled from: GlyphSubstitutionTable.java */
    static class m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f85152a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f85153b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f85154c;

        m() {
        }

        public String toString() {
            return String.format("RangeRecord[startGlyphID=%d,endGlyphID=%d,startCoverageIndex=%d]", Integer.valueOf(this.f85152a), Integer.valueOf(this.f85153b), Integer.valueOf(this.f85154c));
        }
    }

    /* JADX INFO: compiled from: GlyphSubstitutionTable.java */
    static class n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f85155a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        o f85156b;

        n() {
        }

        public String toString() {
            return String.format("ScriptRecord[scriptTag=%s]", this.f85155a);
        }
    }

    /* JADX INFO: compiled from: GlyphSubstitutionTable.java */
    static class o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        C1263h f85157a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        LinkedHashMap<String, C1263h> f85158b;

        o() {
        }

        public String toString() {
            return String.format("ScriptTable[hasDefault=%s,langSysRecordsCount=%d]", Boolean.valueOf(this.f85157a != null), Integer.valueOf(this.f85158b.size()));
        }
    }

    h(g0 g0Var) {
        super(g0Var);
        this.f85129j = new HashMap();
        this.f85130k = new HashMap();
    }

    private void A(List<e> list, String str) {
        Iterator<e> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().f85137a.equals(str)) {
                it.remove();
            }
        }
    }

    private String B(String[] strArr) {
        if (strArr.length == 1) {
            String str = strArr[0];
            if ("Inherited".equals(str) || ("DFLT".equals(str) && !this.f85126g.containsKey(str))) {
                if (this.f85131l == null) {
                    this.f85131l = this.f85126g.keySet().iterator().next();
                }
                return this.f85131l;
            }
        }
        for (String str2 : strArr) {
            if (this.f85126g.containsKey(str2)) {
                this.f85131l = str2;
                return str2;
            }
        }
        return strArr[0];
    }

    private int j(e eVar, int i11) {
        for (int i12 : eVar.f85138b.f85139a) {
            j jVar = this.f85128i[i12];
            if (jVar.f85146a != 1) {
                Log.d("PdfBox-Android", "Skipping GSUB feature '" + eVar.f85137a + "' because it requires unsupported lookup table type " + jVar.f85146a);
            } else {
                i11 = l(jVar, i11);
            }
        }
        return i11;
    }

    private boolean k(List<e> list, String str) {
        Iterator<e> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().f85137a.equals(str)) {
                return true;
            }
        }
        return false;
    }

    private int l(j jVar, int i11) {
        for (i iVar : jVar.f85149d) {
            int iA = iVar.f85145b.a(i11);
            if (iA >= 0) {
                return iVar.a(i11, iA);
            }
        }
        return i11;
    }

    private List<e> m(Collection<C1263h> collection, List<String> list) {
        if (collection.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        for (C1263h c1263h : collection) {
            int i11 = c1263h.f85142a;
            if (i11 != 65535) {
                e[] eVarArr = this.f85127h;
                if (i11 < eVarArr.length) {
                    arrayList.add(eVarArr[i11]);
                }
            }
            for (int i12 : c1263h.f85143b) {
                e[] eVarArr2 = this.f85127h;
                if (i12 < eVarArr2.length && (list == null || list.contains(eVarArr2[i12].f85137a))) {
                    arrayList.add(this.f85127h[i12]);
                }
            }
        }
        if (k(arrayList, "vrt2")) {
            A(arrayList, "vert");
        }
        if (list != null && arrayList.size() > 1) {
            Collections.sort(arrayList, new a(list));
        }
        return arrayList;
    }

    private Collection<C1263h> n(String str) {
        List list = Collections.EMPTY_LIST;
        o oVar = this.f85126g.get(str);
        if (oVar == null) {
            return list;
        }
        if (oVar.f85157a == null) {
            return oVar.f85158b.values();
        }
        ArrayList arrayList = new ArrayList(oVar.f85158b.values());
        arrayList.add(oVar.f85157a);
        return arrayList;
    }

    @Override // x10.e0
    void e(g0 g0Var, c0 c0Var) throws IOException {
        long jE = c0Var.e();
        c0Var.d0();
        int iD0 = c0Var.d0();
        int iD02 = c0Var.d0();
        int iD03 = c0Var.d0();
        int iD04 = c0Var.d0();
        if (iD0 == 1) {
            c0Var.b0();
        }
        this.f85126g = y(c0Var, ((long) iD02) + jE);
        this.f85127h = r(c0Var, ((long) iD03) + jE);
        this.f85128i = u(c0Var, jE + ((long) iD04));
    }

    public int o(int i11, String[] strArr, List<String> list) {
        if (i11 == -1) {
            return -1;
        }
        Integer num = this.f85129j.get(Integer.valueOf(i11));
        if (num != null) {
            return num.intValue();
        }
        Iterator<e> it = m(n(B(strArr)), list).iterator();
        int iJ = i11;
        while (it.hasNext()) {
            iJ = j(it.next(), iJ);
        }
        this.f85129j.put(Integer.valueOf(i11), Integer.valueOf(iJ));
        this.f85130k.put(Integer.valueOf(iJ), Integer.valueOf(i11));
        return iJ;
    }

    public int p(int i11) {
        Integer num = this.f85130k.get(Integer.valueOf(i11));
        if (num != null) {
            return num.intValue();
        }
        Log.w("PdfBox-Android", "Trying to un-substitute a never-before-seen gid: " + i11);
        return i11;
    }

    b q(c0 c0Var, long j11) throws IOException {
        c0Var.seek(j11);
        int iD0 = c0Var.d0();
        int i11 = 0;
        if (iD0 == 1) {
            c cVar = new c();
            cVar.f85134a = iD0;
            int iD02 = c0Var.d0();
            cVar.f85135b = new int[iD02];
            while (i11 < iD02) {
                cVar.f85135b[i11] = c0Var.d0();
                i11++;
            }
            return cVar;
        }
        if (iD0 != 2) {
            throw new IOException("Unknown coverage format: " + iD0);
        }
        d dVar = new d();
        dVar.f85134a = iD0;
        int iD03 = c0Var.d0();
        dVar.f85136b = new m[iD03];
        while (i11 < iD03) {
            dVar.f85136b[i11] = x(c0Var);
            i11++;
        }
        return dVar;
    }

    e[] r(c0 c0Var, long j11) throws IOException {
        c0Var.seek(j11);
        int iD0 = c0Var.d0();
        e[] eVarArr = new e[iD0];
        int[] iArr = new int[iD0];
        String str = "";
        for (int i11 = 0; i11 < iD0; i11++) {
            e eVar = new e();
            String strE = c0Var.E(4);
            eVar.f85137a = strE;
            if (i11 > 0 && strE.compareTo(str) < 0) {
                if (!eVar.f85137a.matches("\\w{4}") || !str.matches("\\w{4}")) {
                    Log.w("PdfBox-Android", "FeatureRecord array not alphabetically sorted by FeatureTag: " + eVar.f85137a + " < " + str);
                    return new e[0];
                }
                Log.d("PdfBox-Android", "FeatureRecord array not alphabetically sorted by FeatureTag: " + eVar.f85137a + " < " + str);
            }
            iArr[i11] = c0Var.d0();
            eVarArr[i11] = eVar;
            str = eVar.f85137a;
        }
        for (int i12 = 0; i12 < iD0; i12++) {
            eVarArr[i12].f85138b = s(c0Var, ((long) iArr[i12]) + j11);
        }
        return eVarArr;
    }

    f s(c0 c0Var, long j11) throws IOException {
        c0Var.seek(j11);
        f fVar = new f();
        c0Var.d0();
        int iD0 = c0Var.d0();
        fVar.f85139a = new int[iD0];
        for (int i11 = 0; i11 < iD0; i11++) {
            fVar.f85139a[i11] = c0Var.d0();
        }
        return fVar;
    }

    C1263h t(c0 c0Var, long j11) throws IOException {
        c0Var.seek(j11);
        C1263h c1263h = new C1263h();
        c0Var.d0();
        c1263h.f85142a = c0Var.d0();
        int iD0 = c0Var.d0();
        c1263h.f85143b = new int[iD0];
        for (int i11 = 0; i11 < iD0; i11++) {
            c1263h.f85143b[i11] = c0Var.d0();
        }
        return c1263h;
    }

    j[] u(c0 c0Var, long j11) throws IOException {
        c0Var.seek(j11);
        int iD0 = c0Var.d0();
        int[] iArr = new int[iD0];
        for (int i11 = 0; i11 < iD0; i11++) {
            iArr[i11] = c0Var.d0();
        }
        j[] jVarArr = new j[iD0];
        for (int i12 = 0; i12 < iD0; i12++) {
            jVarArr[i12] = w(c0Var, ((long) iArr[i12]) + j11);
        }
        return jVarArr;
    }

    i v(c0 c0Var, long j11) throws IOException {
        c0Var.seek(j11);
        int iD0 = c0Var.d0();
        if (iD0 == 1) {
            k kVar = new k();
            kVar.f85144a = iD0;
            int iD02 = c0Var.d0();
            kVar.f85150c = c0Var.A();
            kVar.f85145b = q(c0Var, j11 + ((long) iD02));
            return kVar;
        }
        if (iD0 != 2) {
            throw new IOException("Unknown substFormat: " + iD0);
        }
        l lVar = new l();
        lVar.f85144a = iD0;
        int iD03 = c0Var.d0();
        int iD04 = c0Var.d0();
        lVar.f85151c = new int[iD04];
        for (int i11 = 0; i11 < iD04; i11++) {
            lVar.f85151c[i11] = c0Var.d0();
        }
        lVar.f85145b = q(c0Var, j11 + ((long) iD03));
        return lVar;
    }

    j w(c0 c0Var, long j11) throws IOException {
        c0Var.seek(j11);
        j jVar = new j();
        jVar.f85146a = c0Var.d0();
        jVar.f85147b = c0Var.d0();
        int iD0 = c0Var.d0();
        int[] iArr = new int[iD0];
        for (int i11 = 0; i11 < iD0; i11++) {
            iArr[i11] = c0Var.d0();
        }
        if ((jVar.f85147b & 16) != 0) {
            jVar.f85148c = c0Var.d0();
        }
        jVar.f85149d = new i[iD0];
        if (jVar.f85146a == 1) {
            for (int i12 = 0; i12 < iD0; i12++) {
                jVar.f85149d[i12] = v(c0Var, ((long) iArr[i12]) + j11);
            }
            return jVar;
        }
        Log.d("PdfBox-Android", "Type " + jVar.f85146a + " GSUB lookup table is not supported and will be ignored");
        return jVar;
    }

    m x(c0 c0Var) throws IOException {
        m mVar = new m();
        mVar.f85152a = c0Var.d0();
        mVar.f85153b = c0Var.d0();
        mVar.f85154c = c0Var.d0();
        return mVar;
    }

    LinkedHashMap<String, o> y(c0 c0Var, long j11) throws IOException {
        c0Var.seek(j11);
        int iD0 = c0Var.d0();
        n[] nVarArr = new n[iD0];
        int[] iArr = new int[iD0];
        for (int i11 = 0; i11 < iD0; i11++) {
            n nVar = new n();
            nVar.f85155a = c0Var.E(4);
            iArr[i11] = c0Var.d0();
            nVarArr[i11] = nVar;
        }
        for (int i12 = 0; i12 < iD0; i12++) {
            nVarArr[i12].f85156b = z(c0Var, ((long) iArr[i12]) + j11);
        }
        LinkedHashMap<String, o> linkedHashMap = new LinkedHashMap<>(iD0);
        for (int i13 = 0; i13 < iD0; i13++) {
            n nVar2 = nVarArr[i13];
            linkedHashMap.put(nVar2.f85155a, nVar2.f85156b);
        }
        return linkedHashMap;
    }

    o z(c0 c0Var, long j11) throws IOException {
        c0Var.seek(j11);
        o oVar = new o();
        int iD0 = c0Var.d0();
        int iD02 = c0Var.d0();
        g[] gVarArr = new g[iD02];
        int[] iArr = new int[iD02];
        String str = "";
        for (int i11 = 0; i11 < iD02; i11++) {
            g gVar = new g();
            String strE = c0Var.E(4);
            gVar.f85140a = strE;
            if (i11 > 0 && strE.compareTo(str) <= 0) {
                throw new IOException("LangSysRecords not alphabetically sorted by LangSys tag: " + gVar.f85140a + " <= " + str);
            }
            iArr[i11] = c0Var.d0();
            gVarArr[i11] = gVar;
            str = gVar.f85140a;
        }
        if (iD0 != 0) {
            oVar.f85157a = t(c0Var, ((long) iD0) + j11);
        }
        for (int i12 = 0; i12 < iD02; i12++) {
            gVarArr[i12].f85141b = t(c0Var, ((long) iArr[i12]) + j11);
        }
        oVar.f85158b = new LinkedHashMap<>(iD02);
        for (int i13 = 0; i13 < iD02; i13++) {
            g gVar2 = gVarArr[i13];
            oVar.f85158b.put(gVar2.f85140a, gVar2.f85141b);
        }
        return oVar;
    }
}
