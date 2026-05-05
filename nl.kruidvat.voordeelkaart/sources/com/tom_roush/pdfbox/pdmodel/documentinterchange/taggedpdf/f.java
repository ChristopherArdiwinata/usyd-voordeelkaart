package com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf;

/* JADX INFO: compiled from: PDPrintFieldAttributeObject.java */
/* JADX INFO: loaded from: classes5.dex */
public class f extends g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f21719d = "PrintField";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f21720e = "Role";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f21721f = "checked";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f21722g = "Desc";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f21723h = "rb";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f21724i = "cb";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f21725j = "pb";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f21726k = "tv";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f21727l = "on";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f21728m = "off";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f21729n = "neutral";

    public f() {
        k(f21719d);
    }

    public String J() {
        return x(f21722g);
    }

    public String K() {
        return r(f21721f, f21728m);
    }

    public String L() {
        return q(f21720e);
    }

    public void M(String str) {
        I(f21722g, str);
    }

    public void N(String str) {
        F(f21721f, str);
    }

    public void O(String str) {
        F(f21720e, str);
    }

    @Override // com.tom_roush.pdfbox.pdmodel.documentinterchange.logicalstructure.a
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        if (y(f21720e)) {
            sb2.append(", Role=");
            sb2.append(L());
        }
        if (y(f21721f)) {
            sb2.append(", Checked=");
            sb2.append(K());
        }
        if (y(f21722g)) {
            sb2.append(", Desc=");
            sb2.append(J());
        }
        return sb2.toString();
    }

    public f(g20.d dVar) {
        super(dVar);
    }
}
