package com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf;

/* JADX INFO: compiled from: PDTableAttributeObject.java */
/* JADX INFO: loaded from: classes5.dex */
public class h extends g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f21731d = "Table";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected static final String f21732e = "RowSpan";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected static final String f21733f = "ColSpan";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected static final String f21734g = "Headers";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected static final String f21735h = "Scope";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected static final String f21736i = "Summary";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f21737j = "Both";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f21738k = "Column";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f21739l = "Row";

    public h() {
        k("Table");
    }

    public int J() {
        return p(f21733f, 1);
    }

    public String[] K() {
        return m(f21734g);
    }

    public int L() {
        return p(f21732e, 1);
    }

    public String M() {
        return q(f21735h);
    }

    public String N() {
        return x(f21736i);
    }

    public void O(int i11) {
        E(f21733f, i11);
    }

    public void P(String[] strArr) {
        B(f21734g, strArr);
    }

    public void Q(int i11) {
        E(f21732e, i11);
    }

    public void R(String str) {
        F(f21735h, str);
    }

    public void S(String str) {
        I(f21736i, str);
    }

    @Override // com.tom_roush.pdfbox.pdmodel.documentinterchange.logicalstructure.a
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        if (y(f21732e)) {
            sb2.append(", RowSpan=");
            sb2.append(L());
        }
        if (y(f21733f)) {
            sb2.append(", ColSpan=");
            sb2.append(J());
        }
        if (y(f21734g)) {
            sb2.append(", Headers=");
            sb2.append(com.tom_roush.pdfbox.pdmodel.documentinterchange.logicalstructure.a.c(K()));
        }
        if (y(f21735h)) {
            sb2.append(", Scope=");
            sb2.append(M());
        }
        if (y(f21736i)) {
            sb2.append(", Summary=");
            sb2.append(N());
        }
        return sb2.toString();
    }

    public h(g20.d dVar) {
        super(dVar);
    }
}
