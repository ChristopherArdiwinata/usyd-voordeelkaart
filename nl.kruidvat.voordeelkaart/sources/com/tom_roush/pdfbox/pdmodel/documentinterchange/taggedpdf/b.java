package com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf;

/* JADX INFO: compiled from: PDExportFormatAttributeObject.java */
/* JADX INFO: loaded from: classes5.dex */
public class b extends d {
    public static final String W2 = "XML-1.00";
    public static final String X2 = "HTML-3.2";
    public static final String Y2 = "HTML-4.01";
    public static final String Z2 = "OEB-1.00";

    /* JADX INFO: renamed from: a3, reason: collision with root package name */
    public static final String f21657a3 = "RTF-1.05";

    /* JADX INFO: renamed from: b3, reason: collision with root package name */
    public static final String f21658b3 = "CSS-1.00";

    /* JADX INFO: renamed from: c3, reason: collision with root package name */
    public static final String f21659c3 = "CSS-2.00";

    public b(String str) {
        k(str);
    }

    public int A1() {
        return p("RowSpan", 1);
    }

    public String B1() {
        return q("Scope");
    }

    public String C1() {
        return x("Summary");
    }

    public void D1(int i11) {
        E("ColSpan", i11);
    }

    public void E1(String[] strArr) {
        B("Headers", strArr);
    }

    public void F1(String str) {
        F("ListNumbering", str);
    }

    public void G1(int i11) {
        E("RowSpan", i11);
    }

    public void H1(String str) {
        F("Scope", str);
    }

    public void I1(String str) {
        I("Summary", str);
    }

    @Override // com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d, com.tom_roush.pdfbox.pdmodel.documentinterchange.logicalstructure.a
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        if (y("ListNumbering")) {
            sb2.append(", ListNumbering=");
            sb2.append(z1());
        }
        if (y("RowSpan")) {
            sb2.append(", RowSpan=");
            sb2.append(A1());
        }
        if (y("ColSpan")) {
            sb2.append(", ColSpan=");
            sb2.append(x1());
        }
        if (y("Headers")) {
            sb2.append(", Headers=");
            sb2.append(com.tom_roush.pdfbox.pdmodel.documentinterchange.logicalstructure.a.c(y1()));
        }
        if (y("Scope")) {
            sb2.append(", Scope=");
            sb2.append(B1());
        }
        if (y("Summary")) {
            sb2.append(", Summary=");
            sb2.append(C1());
        }
        return sb2.toString();
    }

    public int x1() {
        return p("ColSpan", 1);
    }

    public String[] y1() {
        return m("Headers");
    }

    public String z1() {
        return r("ListNumbering", "None");
    }

    public b(g20.d dVar) {
        super(dVar);
    }
}
