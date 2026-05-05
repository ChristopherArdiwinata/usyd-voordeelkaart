package com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf;

/* JADX INFO: compiled from: PDListAttributeObject.java */
/* JADX INFO: loaded from: classes5.dex */
public class e extends g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f21708d = "List";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected static final String f21709e = "ListNumbering";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f21710f = "Circle";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f21711g = "Decimal";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f21712h = "Disc";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f21713i = "LowerAlpha";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f21714j = "LowerRoman";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f21715k = "None";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f21716l = "Square";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f21717m = "UpperAlpha";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f21718n = "UpperRoman";

    public e() {
        k(f21708d);
    }

    public String J() {
        return r(f21709e, "None");
    }

    public void K(String str) {
        F(f21709e, str);
    }

    @Override // com.tom_roush.pdfbox.pdmodel.documentinterchange.logicalstructure.a
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        if (y(f21709e)) {
            sb2.append(", ListNumbering=");
            sb2.append(J());
        }
        return sb2.toString();
    }

    public e(g20.d dVar) {
        super(dVar);
    }
}
