package o20;

import android.util.Log;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: FontMapperImpl.java */
/* JADX INFO: loaded from: classes5.dex */
final class i implements h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final e f55583e = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private l f55584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, g> f55585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x10.g0 f55586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<String, List<String>> f55587d = new HashMap();

    /* JADX INFO: compiled from: FontMapperImpl.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final l f55588a = new d(i.f55583e);
    }

    /* JADX INFO: compiled from: FontMapperImpl.java */
    private static class b implements Comparable<b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        double f55589a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final g f55590b;

        b(g gVar) {
            this.f55590b = gVar;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            return Double.compare(bVar.f55589a, this.f55589a);
        }
    }

    i() {
        e("Courier", new ArrayList(Arrays.asList("CourierNew", "CourierNewPSMT", "LiberationMono", "NimbusMonL-Regu", "DroidSansMono")));
        e("Courier-Bold", new ArrayList(Arrays.asList("CourierNewPS-BoldMT", "CourierNew-Bold", "LiberationMono-Bold", "NimbusMonL-Bold", "DroidSansMono")));
        e("Courier-Oblique", new ArrayList(Arrays.asList("CourierNewPS-ItalicMT", "CourierNew-Italic", "LiberationMono-Italic", "NimbusMonL-ReguObli", "DroidSansMono")));
        e("Courier-BoldOblique", new ArrayList(Arrays.asList("CourierNewPS-BoldItalicMT", "CourierNew-BoldItalic", "LiberationMono-BoldItalic", "NimbusMonL-BoldObli", "DroidSansMono")));
        e("Helvetica", new ArrayList(Arrays.asList("ArialMT", "Arial", "LiberationSans", "NimbusSanL-Regu", "Roboto-Regular")));
        e("Helvetica-Bold", new ArrayList(Arrays.asList("Arial-BoldMT", "Arial-Bold", "LiberationSans-Bold", "NimbusSanL-Bold", "Roboto-Bold")));
        e("Helvetica-Oblique", new ArrayList(Arrays.asList("Arial-ItalicMT", "Arial-Italic", "Helvetica-Italic", "LiberationSans-Italic", "NimbusSanL-ReguItal", "Roboto-Italic")));
        e("Helvetica-BoldOblique", new ArrayList(Arrays.asList("Arial-BoldItalicMT", "Helvetica-BoldItalic", "LiberationSans-BoldItalic", "NimbusSanL-BoldItal", "Roboto-BoldItalic")));
        e("Times-Roman", new ArrayList(Arrays.asList("TimesNewRomanPSMT", "TimesNewRoman", "TimesNewRomanPS", "LiberationSerif", "NimbusRomNo9L-Regu", "Roboto-Regular")));
        e("Times-Bold", new ArrayList(Arrays.asList("TimesNewRomanPS-BoldMT", "TimesNewRomanPS-Bold", "TimesNewRoman-Bold", "LiberationSerif-Bold", "NimbusRomNo9L-Medi", "DroidSerif-Bold", "Roboto-Bold")));
        e("Times-Italic", new ArrayList(Arrays.asList("TimesNewRomanPS-ItalicMT", "TimesNewRomanPS-Italic", "TimesNewRoman-Italic", "LiberationSerif-Italic", "NimbusRomNo9L-ReguItal", "DroidSerif-Italic", "Roboto-Italic")));
        e("Times-BoldItalic", new ArrayList(Arrays.asList("TimesNewRomanPS-BoldItalicMT", "TimesNewRomanPS-BoldItalic", "TimesNewRoman-BoldItalic", "LiberationSerif-BoldItalic", "NimbusRomNo9L-MediItal", "DroidSerif-BoldItalic", "Roboto-BoldItalic")));
        e("Symbol", new ArrayList(Arrays.asList("Symbol", "SymbolMT", "StandardSymL")));
        e("ZapfDingbats", new ArrayList(Arrays.asList("ZapfDingbatsITCbyBT-Regular", "ZapfDingbatsITC", "Dingbats", "MS-Gothic")));
        for (String str : f0.d()) {
            if (o(str).isEmpty()) {
                e(str, f(f0.c(str).toLowerCase(Locale.ENGLISH)));
            }
        }
        try {
            InputStream inputStreamA = c20.b.c() ? c20.b.a("com/tom_roush/pdfbox/resources/ttf/LiberationSans-Regular.ttf") : h.class.getResourceAsStream("/com/tom_roush/pdfbox/resources/ttf/LiberationSans-Regular.ttf");
            if (inputStreamA == null) {
                throw new IOException("resource 'com/tom_roush/pdfbox/resources/ttf/LiberationSans-Regular.ttf' not found");
            }
            this.f55586c = new x10.d0().d(new BufferedInputStream(inputStreamA));
        } catch (IOException e11) {
            throw new RuntimeException(e11);
        }
    }

    private void e(String str, List<String> list) {
        this.f55587d.put(str.toLowerCase(Locale.ENGLISH), list);
    }

    private List<String> f(String str) {
        return new ArrayList(this.f55587d.get(str));
    }

    private Map<String, g> g(List<? extends g> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (g gVar : list) {
            Iterator<String> it = m(gVar.j()).iterator();
            while (it.hasNext()) {
                linkedHashMap.put(it.next().toLowerCase(Locale.ENGLISH), gVar);
            }
        }
        return linkedHashMap;
    }

    private r10.b h(f fVar, String str) {
        if (str == null) {
            return null;
        }
        if (this.f55584a == null) {
            n();
        }
        g gVarK = k(fVar, str);
        if (gVarK != null) {
            return gVarK.f();
        }
        g gVarK2 = k(fVar, str.replace("-", ""));
        if (gVarK2 != null) {
            return gVarK2.f();
        }
        Iterator<String> it = o(str).iterator();
        while (it.hasNext()) {
            g gVarK3 = k(fVar, it.next());
            if (gVarK3 != null) {
                return gVarK3.f();
            }
        }
        g gVarK4 = k(fVar, str.replace(",", "-"));
        if (gVarK4 != null) {
            return gVarK4.f();
        }
        g gVarK5 = k(fVar, str + "-Regular");
        if (gVarK5 != null) {
            return gVarK5.f();
        }
        return null;
    }

    private r10.b i(String str) {
        y10.c cVar = (y10.c) h(f.PFB, str);
        if (cVar != null) {
            return cVar;
        }
        x10.g0 g0Var = (x10.g0) h(f.TTF, str);
        if (g0Var != null) {
            return g0Var;
        }
        x10.w wVar = (x10.w) h(f.OTF, str);
        if (wVar != null) {
            return wVar;
        }
        return null;
    }

    private String j(r rVar) {
        if (rVar == null) {
            return "Times-Roman";
        }
        boolean z11 = false;
        if (rVar.k() != null) {
            String lowerCase = rVar.k().toLowerCase();
            if (lowerCase.contains("bold") || lowerCase.contains("black") || lowerCase.contains("heavy")) {
                z11 = true;
            }
        }
        if (rVar.o()) {
            if (z11 && rVar.q()) {
                return "Courier-BoldOblique";
            }
            if (z11) {
                return "Courier-Bold";
            }
            if (!rVar.q()) {
                return "Courier";
            }
            return "Courier-Oblique";
        }
        if (!rVar.r()) {
            if (z11 && rVar.q()) {
                return "Helvetica-BoldOblique";
            }
            if (z11) {
                return "Helvetica-Bold";
            }
            if (!rVar.q()) {
                return "Helvetica";
            }
            return "Helvetica-Oblique";
        }
        if (z11 && rVar.q()) {
            return "Times-BoldItalic";
        }
        if (z11) {
            return "Times-Bold";
        }
        if (rVar.q()) {
            return "Times-Italic";
        }
        return "Times-Roman";
    }

    private g k(f fVar, String str) {
        if (str.contains("+")) {
            str = str.substring(str.indexOf(43) + 1);
        }
        g gVar = this.f55585b.get(str.toLowerCase(Locale.ENGLISH));
        if (gVar == null || gVar.g() != fVar) {
            return null;
        }
        if (c20.a.b()) {
            Log.d("PdfBox-Android", String.format("getFont('%s','%s') returns %s", fVar, str, gVar));
        }
        return gVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.PriorityQueue<o20.i.b> l(o20.r r19, o20.p r20) {
        /*
            Method dump skipped, instruction units count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o20.i.l(o20.r, o20.p):java.util.PriorityQueue");
    }

    private Set<String> m(String str) {
        HashSet hashSet = new HashSet(2);
        hashSet.add(str);
        hashSet.add(str.replace("-", ""));
        return hashSet;
    }

    private List<String> o(String str) {
        List<String> list = this.f55587d.get(str.replace(" ", "").toLowerCase(Locale.ENGLISH));
        return list != null ? list : Collections.EMPTY_LIST;
    }

    private boolean p(p pVar, g gVar) {
        if (gVar.a() != null) {
            return gVar.a().b().equals(pVar.b()) && gVar.a().a().equals(pVar.a());
        }
        long jB = gVar.b();
        if ("MalgunGothic-Semilight".equals(gVar.j())) {
            jB &= -1441793;
        }
        if (pVar.a().equals("GB1") && (jB & 262144) == 262144) {
            return true;
        }
        if (pVar.a().equals("CNS1") && (jB & 1048576) == 1048576) {
            return true;
        }
        if (pVar.a().equals("Japan1") && (jB & 131072) == 131072) {
            return true;
        }
        return pVar.a().equals("Korea1") && ((jB & 524288) == 524288 || (jB & 2097152) == 2097152);
    }

    private boolean q(r rVar) {
        String strG = rVar.g();
        if (strG == null) {
            strG = "";
        }
        String strK = rVar.k();
        String str = strK != null ? strK : "";
        return strG.startsWith(com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.K) || strG.toLowerCase().contains("barcode") || str.startsWith(com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.K) || str.toLowerCase().contains("barcode");
    }

    @Override // o20.h
    public o20.a a(String str, r rVar, p pVar) {
        b bVarPoll;
        x10.w wVar = (x10.w) h(f.OTF, str);
        if (wVar != null) {
            return new o20.a(wVar, null, false);
        }
        x10.g0 g0Var = (x10.g0) h(f.TTF, str);
        if (g0Var != null) {
            return new o20.a(null, g0Var, false);
        }
        if (pVar != null) {
            String str2 = pVar.b() + "-" + pVar.a();
            if ((str2.equals("Adobe-GB1") || str2.equals("Adobe-CNS1") || str2.equals("Adobe-Japan1") || str2.equals("Adobe-Korea1")) && (bVarPoll = l(rVar, pVar).poll()) != null) {
                if (c20.a.b()) {
                    Log.d("PdfBox-Android", "Best match for '" + str + "': " + bVarPoll.f55590b);
                }
                r10.b bVarF = bVarPoll.f55590b.f();
                if (bVarF instanceof x10.w) {
                    return new o20.a((x10.w) bVarF, null, true);
                }
                if (bVarF != null) {
                    return new o20.a(null, bVarF, true);
                }
            }
        }
        return new o20.a(null, this.f55586c, true);
    }

    @Override // o20.h
    public k<r10.b> b(String str, r rVar) {
        r10.b bVarI = i(str);
        if (bVarI != null) {
            return new k<>(bVarI, false);
        }
        r10.b bVarI2 = i(j(rVar));
        if (bVarI2 == null) {
            bVarI2 = this.f55586c;
        }
        return new k<>(bVarI2, true);
    }

    @Override // o20.h
    public k<x10.g0> c(String str, r rVar) {
        f fVar = f.TTF;
        x10.g0 g0Var = (x10.g0) h(fVar, str);
        if (g0Var != null) {
            return new k<>(g0Var, false);
        }
        x10.g0 g0Var2 = (x10.g0) h(fVar, j(rVar));
        if (g0Var2 == null) {
            g0Var2 = this.f55586c;
        }
        return new k<>(g0Var2, true);
    }

    public synchronized l n() {
        try {
            if (this.f55584a == null) {
                r(a.f55588a);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f55584a;
    }

    public synchronized void r(l lVar) {
        this.f55585b = g(lVar.a());
        this.f55584a = lVar;
    }
}
