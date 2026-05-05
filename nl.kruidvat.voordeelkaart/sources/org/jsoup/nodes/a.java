package org.jsoup.nodes;

import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;
import org.jsoup.nodes.f;
import org.jsoup.nodes.y;

/* JADX INFO: compiled from: Attribute.java */
/* JADX INFO: loaded from: classes6.dex */
public class a implements Map.Entry<String, String>, Cloneable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String[] f58730d = {"allowfullscreen", "async", "autofocus", "checked", "compact", "declare", "default", "defer", "disabled", "formnovalidate", "hidden", "inert", "ismap", "itemscope", "multiple", "muted", "nohref", "noresize", "noshade", "novalidate", "nowrap", "open", "readonly", "required", "reversed", "seamless", "selected", "sortable", "truespeed", "typemustmatch"};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Pattern f58731e = Pattern.compile("[^-a-zA-Z0-9_:.]+");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Pattern f58732f = Pattern.compile("[\\x00-\\x1f\\x7f-\\x9f \"'/=]+");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f58733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f58734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    b f58735c;

    public a(String str, String str2, b bVar) {
        zi0.b.i(str);
        String strTrim = str.trim();
        zi0.b.g(strTrim);
        this.f58733a = strTrim;
        this.f58734b = str2;
        this.f58735c = bVar;
    }

    public static String c(String str, f.a.EnumC0907a enumC0907a) {
        if (enumC0907a == f.a.EnumC0907a.xml && !n(str)) {
            String strReplaceAll = f58731e.matcher(str).replaceAll("_");
            if (n(strReplaceAll)) {
                return strReplaceAll;
            }
            return null;
        }
        if (enumC0907a != f.a.EnumC0907a.html || m(str)) {
            return str;
        }
        String strReplaceAll2 = f58732f.matcher(str).replaceAll("_");
        if (m(strReplaceAll2)) {
            return strReplaceAll2;
        }
        return null;
    }

    static void j(String str, String str2, aj0.g gVar, f.a aVar) {
        String strC = c(str, aVar.m());
        if (strC == null) {
            return;
        }
        k(strC, str2, gVar, aVar);
    }

    static void k(String str, String str2, aj0.g gVar, f.a aVar) {
        gVar.b(str);
        if (p(str, str2, aVar)) {
            return;
        }
        gVar.b("=\"");
        o.l(gVar, b.l(str2), aVar, 2);
        gVar.a('\"');
    }

    public static boolean l(String str) {
        return Arrays.binarySearch(f58730d, aj0.f.a(str)) >= 0;
    }

    private static boolean m(String str) {
        int length = str.length();
        if (length == 0) {
            return false;
        }
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt <= 31 || ((cCharAt >= 127 && cCharAt <= 159) || cCharAt == ' ' || cCharAt == '\"' || cCharAt == '\'' || cCharAt == '/' || cCharAt == '=')) {
                return false;
            }
        }
        return true;
    }

    private static boolean n(String str) {
        int length = str.length();
        if (length == 0) {
            return false;
        }
        char cCharAt = str.charAt(0);
        if ((cCharAt < 'a' || cCharAt > 'z') && !((cCharAt >= 'A' && cCharAt <= 'Z') || cCharAt == '_' || cCharAt == ':')) {
            return false;
        }
        for (int i11 = 1; i11 < length; i11++) {
            char cCharAt2 = str.charAt(i11);
            if ((cCharAt2 < 'a' || cCharAt2 > 'z') && ((cCharAt2 < 'A' || cCharAt2 > 'Z') && !((cCharAt2 >= '0' && cCharAt2 <= '9') || cCharAt2 == '-' || cCharAt2 == '_' || cCharAt2 == ':' || cCharAt2 == '.'))) {
                return false;
            }
        }
        return true;
    }

    protected static boolean p(String str, String str2, f.a aVar) {
        if (aVar.m() != f.a.EnumC0907a.html) {
            return false;
        }
        if (str2 != null) {
            return (str2.isEmpty() || str2.equalsIgnoreCase(str)) && l(str);
        }
        return true;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a clone() {
        try {
            return (a) super.clone();
        } catch (CloneNotSupportedException e11) {
            throw new RuntimeException(e11);
        }
    }

    @Override // java.util.Map.Entry
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String getKey() {
        return this.f58733a;
    }

    @Override // java.util.Map.Entry
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public String getValue() {
        return b.l(this.f58734b);
    }

    public String e() {
        StringBuilder sbE = aj0.t.e();
        i(aj0.g.d(sbE), new f.a());
        return aj0.t.v(sbE);
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            a aVar = (a) obj;
            if (Objects.equals(this.f58733a, aVar.f58733a) && Objects.equals(this.f58734b, aVar.f58734b)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        return Objects.hash(this.f58733a, this.f58734b);
    }

    void i(aj0.g gVar, f.a aVar) {
        j(this.f58733a, this.f58734b, gVar, aVar);
    }

    @Override // java.util.Map.Entry
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public String setValue(String str) {
        int iY;
        String strO = this.f58734b;
        b bVar = this.f58735c;
        if (bVar != null && (iY = bVar.y(this.f58733a)) != -1) {
            strO = this.f58735c.o(this.f58733a);
            this.f58735c.f58738c[iY] = str;
        }
        this.f58734b = str;
        return b.l(strO);
    }

    public y.a q() {
        b bVar = this.f58735c;
        return bVar == null ? y.a.f58795c : bVar.N(this.f58733a);
    }

    public String toString() {
        return e();
    }
}
