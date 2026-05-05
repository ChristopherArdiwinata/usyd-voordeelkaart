package com.google.android.gms.measurement.internal;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f15954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f15955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Boolean f15956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Boolean f15957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Long f15958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Long f15959f;

    c(String str, int i11) {
        this.f15954a = str;
        this.f15955b = i11;
    }

    private static Boolean d(String str, int i11, boolean z11, String str2, List list, String str3, p5 p5Var) {
        if (i11 == 7) {
            if (list == null || list.isEmpty()) {
                return null;
            }
        } else if (str2 == null) {
            return null;
        }
        if (!z11 && i11 != 2) {
            str = str.toUpperCase(Locale.ENGLISH);
        }
        switch (i11 - 1) {
            case 1:
                if (str3 != null) {
                    try {
                    } catch (PatternSyntaxException unused) {
                        if (p5Var != null) {
                            p5Var.r().b("Invalid regular expression in REGEXP audience filter. expression", str3);
                        }
                        return null;
                    }
                    break;
                }
                break;
            case 6:
                if (list != null) {
                    break;
                }
                break;
        }
        return null;
    }

    static Boolean e(Boolean bool, boolean z11) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z11);
    }

    static Boolean f(String str, com.google.android.gms.internal.measurement.k4 k4Var, p5 p5Var) {
        List list;
        kq.q.l(k4Var);
        if (str == null || !k4Var.E() || k4Var.N() == 1 || (k4Var.N() != 7 ? !k4Var.F() : k4Var.K() == 0)) {
            return null;
        }
        int iN = k4Var.N();
        boolean zI = k4Var.I();
        String strG = (zI || iN == 2 || iN == 7) ? k4Var.G() : k4Var.G().toUpperCase(Locale.ENGLISH);
        if (k4Var.K() == 0) {
            list = null;
        } else {
            List listJ = k4Var.J();
            if (!zI) {
                ArrayList arrayList = new ArrayList(listJ.size());
                Iterator it = listJ.iterator();
                while (it.hasNext()) {
                    arrayList.add(((String) it.next()).toUpperCase(Locale.ENGLISH));
                }
                listJ = Collections.unmodifiableList(arrayList);
            }
            list = listJ;
        }
        return d(str, iN, zI, strG, list, iN == 2 ? strG : null, p5Var);
    }

    static Boolean g(long j11, com.google.android.gms.internal.measurement.e4 e4Var) {
        try {
            return j(new BigDecimal(j11), e4Var, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    static Boolean h(double d11, com.google.android.gms.internal.measurement.e4 e4Var) {
        try {
            return j(new BigDecimal(d11), e4Var, Math.ulp(d11));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    static Boolean i(String str, com.google.android.gms.internal.measurement.e4 e4Var) {
        if (!td.O(str)) {
            return null;
        }
        try {
            return j(new BigDecimal(str), e4Var, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    static Boolean j(BigDecimal bigDecimal, com.google.android.gms.internal.measurement.e4 e4Var, double d11) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        kq.q.l(e4Var);
        if (e4Var.E()) {
            if (e4Var.P() != 1) {
                if (e4Var.P() == 5) {
                    if (!e4Var.J() || !e4Var.L()) {
                        return null;
                    }
                } else if (!e4Var.H()) {
                    return null;
                }
                int iP = e4Var.P();
                if (e4Var.P() == 5) {
                    if (td.O(e4Var.K()) && td.O(e4Var.M())) {
                        try {
                            BigDecimal bigDecimal5 = new BigDecimal(e4Var.K());
                            bigDecimal4 = new BigDecimal(e4Var.M());
                            bigDecimal3 = bigDecimal5;
                            bigDecimal2 = null;
                        } catch (NumberFormatException unused) {
                        }
                    }
                    return null;
                }
                if (!td.O(e4Var.I())) {
                    return null;
                }
                try {
                    bigDecimal2 = new BigDecimal(e4Var.I());
                    bigDecimal3 = null;
                    bigDecimal4 = null;
                } catch (NumberFormatException unused2) {
                }
                if (iP == 5) {
                    if (bigDecimal3 == null) {
                        return null;
                    }
                } else if (bigDecimal2 == null) {
                    return null;
                }
                int i11 = iP - 1;
                if (i11 == 1) {
                    if (bigDecimal2 == null) {
                        return null;
                    }
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                }
                if (i11 == 2) {
                    if (bigDecimal2 == null) {
                        return null;
                    }
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                }
                if (i11 != 3) {
                    if (i11 == 4 && bigDecimal3 != null) {
                        return Boolean.valueOf(bigDecimal.compareTo(bigDecimal3) >= 0 && bigDecimal.compareTo(bigDecimal4) <= 0);
                    }
                    return null;
                }
                if (bigDecimal2 == null) {
                    return null;
                }
                if (d11 != 0.0d) {
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d11).multiply(new BigDecimal(2)))) > 0 && bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d11).multiply(new BigDecimal(2)))) < 0);
                }
                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
            }
        }
        return null;
    }

    abstract int a();

    abstract boolean b();

    abstract boolean c();
}
