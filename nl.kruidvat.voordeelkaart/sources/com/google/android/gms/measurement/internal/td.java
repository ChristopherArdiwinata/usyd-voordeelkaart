package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.adyen.checkout.components.core.Address;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.measurement.cg;
import com.google.android.gms.internal.measurement.pf;
import com.google.android.gms.internal.measurement.zzmr;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class td extends ad {
    td(pd pdVar) {
        super(pdVar);
    }

    private static final String A(boolean z11, boolean z12, boolean z13) {
        StringBuilder sb2 = new StringBuilder();
        if (z11) {
            sb2.append("Dynamic ");
        }
        if (z12) {
            sb2.append("Sequence ");
        }
        if (z13) {
            sb2.append("Session-Scoped ");
        }
        return sb2.toString();
    }

    private static final Object B(com.google.android.gms.internal.measurement.r6 r6Var) {
        if (r6Var.G()) {
            return r6Var.H();
        }
        if (r6Var.I()) {
            return Long.valueOf(r6Var.J());
        }
        if (r6Var.M()) {
            return Double.valueOf(r6Var.N());
        }
        if (r6Var.P() > 0) {
            return Y(r6Var.O());
        }
        return null;
    }

    private static final void C(Uri.Builder builder, String[] strArr, Bundle bundle, Set set) {
        for (String str : strArr) {
            String[] strArrSplit = str.split(",");
            String str2 = strArrSplit[0];
            String str3 = strArrSplit[strArrSplit.length - 1];
            String string = bundle.getString(str2);
            if (string != null) {
                z(builder, str3, string, set);
            }
        }
    }

    private static final void D(StringBuilder sb2, int i11, String str, com.google.android.gms.internal.measurement.e7 e7Var) {
        if (e7Var == null) {
            return;
        }
        y(sb2, 3);
        sb2.append(str);
        sb2.append(" {\n");
        if (e7Var.H() != 0) {
            y(sb2, 4);
            sb2.append("results: ");
            int i12 = 0;
            for (Long l11 : e7Var.G()) {
                int i13 = i12 + 1;
                if (i12 != 0) {
                    sb2.append(", ");
                }
                sb2.append(l11);
                i12 = i13;
            }
            sb2.append('\n');
        }
        if (e7Var.F() != 0) {
            y(sb2, 4);
            sb2.append("status: ");
            int i14 = 0;
            for (Long l12 : e7Var.E()) {
                int i15 = i14 + 1;
                if (i14 != 0) {
                    sb2.append(", ");
                }
                sb2.append(l12);
                i14 = i15;
            }
            sb2.append('\n');
        }
        if (e7Var.J() != 0) {
            y(sb2, 4);
            sb2.append("dynamic_filter_timestamps: {");
            int i16 = 0;
            for (com.google.android.gms.internal.measurement.l6 l6Var : e7Var.I()) {
                int i17 = i16 + 1;
                if (i16 != 0) {
                    sb2.append(", ");
                }
                sb2.append(l6Var.E() ? Integer.valueOf(l6Var.F()) : null);
                sb2.append(":");
                sb2.append(l6Var.G() ? Long.valueOf(l6Var.H()) : null);
                i16 = i17;
            }
            sb2.append("}\n");
        }
        if (e7Var.L() != 0) {
            y(sb2, 4);
            sb2.append("sequence_filter_timestamps: {");
            int i18 = 0;
            for (com.google.android.gms.internal.measurement.g7 g7Var : e7Var.K()) {
                int i19 = i18 + 1;
                if (i18 != 0) {
                    sb2.append(", ");
                }
                sb2.append(g7Var.E() ? Integer.valueOf(g7Var.F()) : null);
                sb2.append(": [");
                Iterator it = g7Var.G().iterator();
                int i21 = 0;
                while (it.hasNext()) {
                    long jLongValue = ((Long) it.next()).longValue();
                    int i22 = i21 + 1;
                    if (i21 != 0) {
                        sb2.append(", ");
                    }
                    sb2.append(jLongValue);
                    i21 = i22;
                }
                sb2.append("]");
                i18 = i19;
            }
            sb2.append("}\n");
        }
        y(sb2, 3);
        sb2.append("}\n");
    }

    private static final void E(StringBuilder sb2, int i11, String str, Object obj) {
        if (obj == null) {
            return;
        }
        y(sb2, i11 + 1);
        sb2.append(str);
        sb2.append(": ");
        sb2.append(obj);
        sb2.append('\n');
    }

    private static final void F(StringBuilder sb2, int i11, String str, com.google.android.gms.internal.measurement.e4 e4Var) {
        if (e4Var == null) {
            return;
        }
        y(sb2, i11);
        sb2.append(str);
        sb2.append(" {\n");
        if (e4Var.E()) {
            int iP = e4Var.P();
            E(sb2, i11, "comparison_type", iP != 1 ? iP != 2 ? iP != 3 ? iP != 4 ? "BETWEEN" : "EQUAL" : "GREATER_THAN" : "LESS_THAN" : "UNKNOWN_COMPARISON_TYPE");
        }
        if (e4Var.F()) {
            E(sb2, i11, "match_as_float", Boolean.valueOf(e4Var.G()));
        }
        if (e4Var.H()) {
            E(sb2, i11, "comparison_value", e4Var.I());
        }
        if (e4Var.J()) {
            E(sb2, i11, "min_comparison_value", e4Var.K());
        }
        if (e4Var.L()) {
            E(sb2, i11, "max_comparison_value", e4Var.M());
        }
        y(sb2, i11);
        sb2.append("}\n");
    }

    static boolean O(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    static boolean P(List list, int i11) {
        if (i11 < list.size() * 64) {
            return ((1 << (i11 % 64)) & ((Long) list.get(i11 / 64)).longValue()) != 0;
        }
        return false;
    }

    static List Q(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i11 = 0; i11 < length; i11++) {
            long j11 = 0;
            for (int i12 = 0; i12 < 64; i12++) {
                int i13 = (i11 * 64) + i12;
                if (i13 >= bitSet.length()) {
                    break;
                }
                if (bitSet.get(i13)) {
                    j11 |= 1 << i12;
                }
            }
            arrayList.add(Long.valueOf(j11));
        }
        return arrayList;
    }

    static com.google.android.gms.internal.measurement.ic W(com.google.android.gms.internal.measurement.ic icVar, byte[] bArr) throws zzmr {
        com.google.android.gms.internal.measurement.oa oaVarA = com.google.android.gms.internal.measurement.oa.a();
        return oaVarA != null ? icVar.D0(bArr, oaVarA) : icVar.d0(bArr);
    }

    static int X(com.google.android.gms.internal.measurement.y6 y6Var, String str) {
        for (int i11 = 0; i11 < y6Var.k1(); i11++) {
            if (str.equals(y6Var.l1(i11).G())) {
                return i11;
            }
        }
        return -1;
    }

    static Bundle[] Y(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.google.android.gms.internal.measurement.r6 r6Var = (com.google.android.gms.internal.measurement.r6) it.next();
            if (r6Var != null) {
                Bundle bundle = new Bundle();
                for (com.google.android.gms.internal.measurement.r6 r6Var2 : r6Var.O()) {
                    if (r6Var2.G()) {
                        bundle.putString(r6Var2.F(), r6Var2.H());
                    } else if (r6Var2.I()) {
                        bundle.putLong(r6Var2.F(), r6Var2.J());
                    } else if (r6Var2.M()) {
                        bundle.putDouble(r6Var2.F(), r6Var2.N());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    static final void o(com.google.android.gms.internal.measurement.m6 m6Var, String str, Object obj) {
        List listV = m6Var.v();
        int i11 = 0;
        while (true) {
            if (i11 >= listV.size()) {
                i11 = -1;
                break;
            } else if (str.equals(((com.google.android.gms.internal.measurement.r6) listV.get(i11)).F())) {
                break;
            } else {
                i11++;
            }
        }
        com.google.android.gms.internal.measurement.q6 q6VarQ = com.google.android.gms.internal.measurement.r6.Q();
        q6VarQ.w(str);
        q6VarQ.B(((Long) obj).longValue());
        if (i11 >= 0) {
            m6Var.z(i11, q6VarQ);
        } else {
            m6Var.C(q6VarQ);
        }
    }

    static final boolean p(g0 g0Var, ae aeVar) {
        kq.q.l(g0Var);
        kq.q.l(aeVar);
        return !TextUtils.isEmpty(aeVar.f15894b);
    }

    static final Bundle q(List list) {
        Bundle bundle = new Bundle();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.google.android.gms.internal.measurement.r6 r6Var = (com.google.android.gms.internal.measurement.r6) it.next();
            String strF = r6Var.F();
            if (r6Var.M()) {
                bundle.putDouble(strF, r6Var.N());
            } else if (r6Var.K()) {
                bundle.putFloat(strF, r6Var.L());
            } else if (r6Var.G()) {
                bundle.putString(strF, r6Var.H());
            } else if (r6Var.I()) {
                bundle.putLong(strF, r6Var.J());
            }
        }
        return bundle;
    }

    static final com.google.android.gms.internal.measurement.r6 r(com.google.android.gms.internal.measurement.n6 n6Var, String str) {
        for (com.google.android.gms.internal.measurement.r6 r6Var : n6Var.E()) {
            if (r6Var.F().equals(str)) {
                return r6Var;
            }
        }
        return null;
    }

    static final Map s(com.google.android.gms.internal.measurement.n6 n6Var, String... strArr) {
        Object objB;
        HashMap map = new HashMap();
        for (com.google.android.gms.internal.measurement.r6 r6Var : n6Var.E()) {
            if (Arrays.asList(strArr).contains(r6Var.F()) && (objB = B(r6Var)) != null) {
                map.put(r6Var.F(), objB);
            }
        }
        return map;
    }

    static final Map t(com.google.android.gms.internal.measurement.n6 n6Var, String str) {
        Object objB;
        HashMap map = new HashMap();
        for (com.google.android.gms.internal.measurement.r6 r6Var : n6Var.E()) {
            if (r6Var.F().startsWith("gad_") && (objB = B(r6Var)) != null) {
                map.put(r6Var.F(), objB);
            }
        }
        return map;
    }

    static final Object u(com.google.android.gms.internal.measurement.n6 n6Var, String str) {
        com.google.android.gms.internal.measurement.r6 r6VarR = r(n6Var, str);
        if (r6VarR == null) {
            return null;
        }
        return B(r6VarR);
    }

    static final Object v(com.google.android.gms.internal.measurement.n6 n6Var, String str, Object obj) {
        Object objU = u(n6Var, str);
        return objU == null ? obj : objU;
    }

    private final void w(StringBuilder sb2, int i11, List list) {
        if (list == null) {
            return;
        }
        int i12 = i11 + 1;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.google.android.gms.internal.measurement.r6 r6Var = (com.google.android.gms.internal.measurement.r6) it.next();
            if (r6Var != null) {
                y(sb2, i12);
                sb2.append("param {\n");
                E(sb2, i12, "name", r6Var.E() ? this.f16952a.D().b(r6Var.F()) : null);
                E(sb2, i12, "string_value", r6Var.G() ? r6Var.H() : null);
                E(sb2, i12, "int_value", r6Var.I() ? Long.valueOf(r6Var.J()) : null);
                E(sb2, i12, "double_value", r6Var.M() ? Double.valueOf(r6Var.N()) : null);
                if (r6Var.P() > 0) {
                    w(sb2, i12, r6Var.O());
                }
                y(sb2, i12);
                sb2.append("}\n");
            }
        }
    }

    private final void x(StringBuilder sb2, int i11, com.google.android.gms.internal.measurement.a4 a4Var) {
        String str;
        if (a4Var == null) {
            return;
        }
        y(sb2, i11);
        sb2.append("filter {\n");
        if (a4Var.I()) {
            E(sb2, i11, "complement", Boolean.valueOf(a4Var.J()));
        }
        if (a4Var.K()) {
            E(sb2, i11, "param_name", this.f16952a.D().b(a4Var.L()));
        }
        if (a4Var.E()) {
            int i12 = i11 + 1;
            com.google.android.gms.internal.measurement.k4 k4VarF = a4Var.F();
            if (k4VarF != null) {
                y(sb2, i12);
                sb2.append("string_filter {\n");
                if (k4VarF.E()) {
                    switch (k4VarF.N()) {
                        case 1:
                            str = "UNKNOWN_MATCH_TYPE";
                            break;
                        case 2:
                            str = "REGEXP";
                            break;
                        case 3:
                            str = "BEGINS_WITH";
                            break;
                        case 4:
                            str = "ENDS_WITH";
                            break;
                        case 5:
                            str = "PARTIAL";
                            break;
                        case 6:
                            str = "EXACT";
                            break;
                        default:
                            str = "IN_LIST";
                            break;
                    }
                    E(sb2, i12, "match_type", str);
                }
                if (k4VarF.F()) {
                    E(sb2, i12, "expression", k4VarF.G());
                }
                if (k4VarF.H()) {
                    E(sb2, i12, "case_sensitive", Boolean.valueOf(k4VarF.I()));
                }
                if (k4VarF.K() > 0) {
                    y(sb2, i11 + 2);
                    sb2.append("expression_list {\n");
                    for (String str2 : k4VarF.J()) {
                        y(sb2, i11 + 3);
                        sb2.append(str2);
                        sb2.append("\n");
                    }
                    sb2.append("}\n");
                }
                y(sb2, i12);
                sb2.append("}\n");
            }
        }
        if (a4Var.G()) {
            F(sb2, i11 + 1, "number_filter", a4Var.H());
        }
        y(sb2, i11);
        sb2.append("}\n");
    }

    private static final void y(StringBuilder sb2, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            sb2.append("  ");
        }
    }

    private static final void z(Uri.Builder builder, String str, String str2, Set set) {
        if (set.contains(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        builder.appendQueryParameter(str, str2);
    }

    final void G(com.google.android.gms.internal.measurement.p7 p7Var, Object obj) {
        kq.q.l(obj);
        p7Var.y();
        p7Var.B();
        p7Var.D();
        if (obj instanceof String) {
            p7Var.x((String) obj);
            return;
        }
        if (obj instanceof Long) {
            p7Var.z(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            p7Var.C(((Double) obj).doubleValue());
        } else {
            this.f16952a.a().o().b("Ignoring invalid (type) user attribute value", obj);
        }
    }

    final void H(com.google.android.gms.internal.measurement.q6 q6Var, Object obj) {
        kq.q.l(obj);
        q6Var.z();
        q6Var.C();
        q6Var.E();
        q6Var.J();
        if (obj instanceof String) {
            q6Var.y((String) obj);
            return;
        }
        if (obj instanceof Long) {
            q6Var.B(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            q6Var.D(((Double) obj).doubleValue());
            return;
        }
        if (!(obj instanceof Bundle[])) {
            this.f16952a.a().o().b("Ignoring invalid (type) event param value", obj);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : (Bundle[]) obj) {
            if (bundle != null) {
                com.google.android.gms.internal.measurement.q6 q6VarQ = com.google.android.gms.internal.measurement.r6.Q();
                for (String str : bundle.keySet()) {
                    com.google.android.gms.internal.measurement.q6 q6VarQ2 = com.google.android.gms.internal.measurement.r6.Q();
                    q6VarQ2.w(str);
                    Object obj2 = bundle.get(str);
                    if (obj2 instanceof Long) {
                        q6VarQ2.B(((Long) obj2).longValue());
                    } else if (obj2 instanceof String) {
                        q6VarQ2.y((String) obj2);
                    } else if (obj2 instanceof Double) {
                        q6VarQ2.D(((Double) obj2).doubleValue());
                    }
                    q6VarQ.G(q6VarQ2);
                }
                if (q6VarQ.F() > 0) {
                    arrayList.add((com.google.android.gms.internal.measurement.r6) q6VarQ.s());
                }
            }
        }
        q6Var.H(arrayList);
    }

    final rc I(String str, com.google.android.gms.internal.measurement.y6 y6Var, com.google.android.gms.internal.measurement.m6 m6Var, String str2) {
        int iIndexOf;
        pf.a();
        w6 w6Var = this.f16952a;
        if (!w6Var.w().H(str, c5.Q0)) {
            return null;
        }
        long jA = w6Var.e().a();
        Set setA = mr.g0.a(w6Var.w().C(str, c5.f16030v0).split(","));
        pd pdVar = this.f16779b;
        cd cdVarC0 = pdVar.C0();
        String strX = cdVarC0.f16779b.D0().x(str);
        Uri.Builder builder = new Uri.Builder();
        w6 w6Var2 = cdVarC0.f16952a;
        builder.scheme(w6Var2.w().C(str, c5.f16016o0));
        if (TextUtils.isEmpty(strX)) {
            builder.authority(w6Var2.w().C(str, c5.f16018p0));
        } else {
            String strC = w6Var2.w().C(str, c5.f16018p0);
            StringBuilder sb2 = new StringBuilder(String.valueOf(strX).length() + 1 + String.valueOf(strC).length());
            sb2.append(strX);
            sb2.append(".");
            sb2.append(strC);
            builder.authority(sb2.toString());
        }
        builder.path(w6Var2.w().C(str, c5.f16020q0));
        z(builder, "gmp_app_id", y6Var.x0(), setA);
        w6Var.w().A();
        z(builder, "gmp_version", String.valueOf(133005L), setA);
        String strS = y6Var.S();
        m mVarW = w6Var.w();
        b5 b5Var = c5.T0;
        if (mVarW.H(str, b5Var) && pdVar.D0().N(str)) {
            strS = "";
        }
        z(builder, "app_instance_id", strS, setA);
        z(builder, "rdid", y6Var.M(), setA);
        z(builder, "bundle_id", y6Var.G(), setA);
        String strG = m6Var.G();
        String strA = mr.s.a(strG);
        if (true != TextUtils.isEmpty(strA)) {
            strG = strA;
        }
        z(builder, "app_event_name", strG, setA);
        z(builder, "app_version", String.valueOf(y6Var.F0()), setA);
        String strY = y6Var.y();
        if (w6Var.w().H(str, b5Var) && pdVar.D0().K(str) && !TextUtils.isEmpty(strY) && (iIndexOf = strY.indexOf(".")) != -1) {
            strY = strY.substring(0, iIndexOf);
        }
        z(builder, "os_version", strY, setA);
        z(builder, "timestamp", String.valueOf(m6Var.K()), setA);
        if (y6Var.P()) {
            z(builder, "lat", "1", setA);
        }
        z(builder, "privacy_sandbox_version", String.valueOf(y6Var.h0()), setA);
        z(builder, "trigger_uri_source", "1", setA);
        z(builder, "trigger_uri_timestamp", String.valueOf(jA), setA);
        z(builder, "request_uuid", str2, setA);
        List<com.google.android.gms.internal.measurement.r6> listV = m6Var.v();
        Bundle bundle = new Bundle();
        for (com.google.android.gms.internal.measurement.r6 r6Var : listV) {
            String strF = r6Var.F();
            if (r6Var.M()) {
                bundle.putString(strF, String.valueOf(r6Var.N()));
            } else if (r6Var.K()) {
                bundle.putString(strF, String.valueOf(r6Var.L()));
            } else if (r6Var.G()) {
                bundle.putString(strF, r6Var.H());
            } else if (r6Var.I()) {
                bundle.putString(strF, String.valueOf(r6Var.J()));
            }
        }
        C(builder, w6Var.w().C(str, c5.f16028u0).split("\\|"), bundle, setA);
        List<com.google.android.gms.internal.measurement.q7> listJ1 = y6Var.j1();
        Bundle bundle2 = new Bundle();
        for (com.google.android.gms.internal.measurement.q7 q7Var : listJ1) {
            String strG2 = q7Var.G();
            if (q7Var.N()) {
                bundle2.putString(strG2, String.valueOf(q7Var.O()));
            } else if (q7Var.L()) {
                bundle2.putString(strG2, String.valueOf(q7Var.M()));
            } else if (q7Var.H()) {
                bundle2.putString(strG2, q7Var.I());
            } else if (q7Var.J()) {
                bundle2.putString(strG2, String.valueOf(q7Var.K()));
            }
        }
        C(builder, w6Var.w().C(str, c5.f16026t0).split("\\|"), bundle2, setA);
        z(builder, "dma", true != y6Var.c0() ? com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2 : "1", setA);
        if (!y6Var.f0().isEmpty()) {
            z(builder, "dma_cps", y6Var.f0(), setA);
        }
        if (y6Var.l0()) {
            com.google.android.gms.internal.measurement.v5 v5VarM0 = y6Var.m0();
            if (!v5VarM0.P().isEmpty()) {
                z(builder, "dl_gclid", v5VarM0.P(), setA);
            }
            if (!v5VarM0.R().isEmpty()) {
                z(builder, "dl_gbraid", v5VarM0.R(), setA);
            }
            if (!v5VarM0.T().isEmpty()) {
                z(builder, "dl_gs", v5VarM0.T(), setA);
            }
            if (v5VarM0.V() > 0) {
                z(builder, "dl_ss_ts", String.valueOf(v5VarM0.V()), setA);
            }
            if (!v5VarM0.X().isEmpty()) {
                z(builder, "mr_gclid", v5VarM0.X(), setA);
            }
            if (!v5VarM0.Z().isEmpty()) {
                z(builder, "mr_gbraid", v5VarM0.Z(), setA);
            }
            if (!v5VarM0.b0().isEmpty()) {
                z(builder, "mr_gs", v5VarM0.b0(), setA);
            }
            if (v5VarM0.e0() > 0) {
                z(builder, "mr_click_ts", String.valueOf(v5VarM0.e0()), setA);
            }
        }
        return new rc(builder.build().toString(), jA, 1);
    }

    final com.google.android.gms.internal.measurement.n6 J(b0 b0Var) {
        com.google.android.gms.internal.measurement.m6 m6VarO = com.google.android.gms.internal.measurement.n6.O();
        m6VarO.N(b0Var.f15919e);
        e0 e0Var = b0Var.f15920f;
        d0 d0Var = new d0(e0Var);
        while (d0Var.hasNext()) {
            String next = d0Var.next();
            com.google.android.gms.internal.measurement.q6 q6VarQ = com.google.android.gms.internal.measurement.r6.Q();
            q6VarQ.w(next);
            Object objF = e0Var.f(next);
            kq.q.l(objF);
            H(q6VarQ, objF);
            m6VarO.C(q6VarQ);
        }
        String str = b0Var.f15917c;
        if (!TextUtils.isEmpty(str) && e0Var.f("_o") == null) {
            com.google.android.gms.internal.measurement.q6 q6VarQ2 = com.google.android.gms.internal.measurement.r6.Q();
            q6VarQ2.w("_o");
            q6VarQ2.y(str);
            m6VarO.B((com.google.android.gms.internal.measurement.r6) q6VarQ2.s());
        }
        return (com.google.android.gms.internal.measurement.n6) m6VarO.s();
    }

    final String K(com.google.android.gms.internal.measurement.x6 x6Var) {
        com.google.android.gms.internal.measurement.z5 z5VarB1;
        if (x6Var == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\nbatch {\n");
        if (x6Var.J()) {
            E(sb2, 0, "upload_subdomain", x6Var.K());
        }
        if (x6Var.H()) {
            E(sb2, 0, "sgtm_join_id", x6Var.I());
        }
        for (com.google.android.gms.internal.measurement.z6 z6Var : x6Var.E()) {
            if (z6Var != null) {
                y(sb2, 1);
                sb2.append("bundle {\n");
                if (z6Var.f0()) {
                    E(sb2, 1, "protocol_version", Integer.valueOf(z6Var.i1()));
                }
                cg.a();
                w6 w6Var = this.f16952a;
                if (w6Var.w().H(z6Var.E(), c5.N0) && z6Var.N0()) {
                    E(sb2, 1, "session_stitching_token", z6Var.O0());
                }
                E(sb2, 1, "platform", z6Var.C2());
                if (z6Var.G()) {
                    E(sb2, 1, "gmp_version", Long.valueOf(z6Var.H()));
                }
                if (z6Var.I()) {
                    E(sb2, 1, "uploading_gmp_version", Long.valueOf(z6Var.J()));
                }
                if (z6Var.J0()) {
                    E(sb2, 1, "dynamite_version", Long.valueOf(z6Var.K0()));
                }
                if (z6Var.a0()) {
                    E(sb2, 1, "config_version", Long.valueOf(z6Var.b0()));
                }
                E(sb2, 1, "gmp_app_id", z6Var.T());
                E(sb2, 1, "app_id", z6Var.E());
                E(sb2, 1, "app_version", z6Var.F());
                if (z6Var.Y()) {
                    E(sb2, 1, "app_version_major", Integer.valueOf(z6Var.Z()));
                }
                E(sb2, 1, "firebase_instance_id", z6Var.X());
                if (z6Var.O()) {
                    E(sb2, 1, "dev_cert_hash", Long.valueOf(z6Var.P()));
                }
                E(sb2, 1, "app_store", z6Var.I2());
                if (z6Var.s2()) {
                    E(sb2, 1, "upload_timestamp_millis", Long.valueOf(z6Var.t2()));
                }
                if (z6Var.u2()) {
                    E(sb2, 1, "start_timestamp_millis", Long.valueOf(z6Var.v2()));
                }
                if (z6Var.w2()) {
                    E(sb2, 1, "end_timestamp_millis", Long.valueOf(z6Var.x2()));
                }
                if (z6Var.y2()) {
                    E(sb2, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(z6Var.z2()));
                }
                if (z6Var.A2()) {
                    E(sb2, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(z6Var.B2()));
                }
                E(sb2, 1, "app_instance_id", z6Var.N());
                E(sb2, 1, "resettable_device_id", z6Var.K());
                E(sb2, 1, "ds_id", z6Var.e0());
                if (z6Var.L()) {
                    E(sb2, 1, "limited_ad_tracking", Boolean.valueOf(z6Var.M()));
                }
                E(sb2, 1, "os_version", z6Var.D2());
                E(sb2, 1, "device_model", z6Var.E2());
                E(sb2, 1, "user_default_language", z6Var.F2());
                if (z6Var.G2()) {
                    E(sb2, 1, "time_zone_offset_minutes", Integer.valueOf(z6Var.H2()));
                }
                if (z6Var.Q()) {
                    E(sb2, 1, "bundle_sequential_index", Integer.valueOf(z6Var.R()));
                }
                if (z6Var.c1()) {
                    E(sb2, 1, "delivery_index", Integer.valueOf(z6Var.d1()));
                }
                if (z6Var.U()) {
                    E(sb2, 1, "service_upload", Boolean.valueOf(z6Var.V()));
                }
                E(sb2, 1, "health_monitor", z6Var.S());
                if (z6Var.H0()) {
                    E(sb2, 1, "retry_counter", Integer.valueOf(z6Var.I0()));
                }
                if (z6Var.L0()) {
                    E(sb2, 1, "consent_signals", z6Var.M0());
                }
                if (z6Var.V0()) {
                    E(sb2, 1, "is_dma_region", Boolean.valueOf(z6Var.W0()));
                }
                if (z6Var.X0()) {
                    E(sb2, 1, "core_platform_services", z6Var.Y0());
                }
                if (z6Var.T0()) {
                    E(sb2, 1, "consent_diagnostics", z6Var.U0());
                }
                if (z6Var.Q0()) {
                    E(sb2, 1, "target_os_version", Long.valueOf(z6Var.R0()));
                }
                pf.a();
                if (w6Var.w().H(z6Var.E(), c5.Q0)) {
                    E(sb2, 1, "ad_services_version", Integer.valueOf(z6Var.Z0()));
                    if (z6Var.a1() && (z5VarB1 = z6Var.b1()) != null) {
                        y(sb2, 2);
                        sb2.append("attribution_eligibility_status {\n");
                        E(sb2, 2, "eligible", Boolean.valueOf(z5VarB1.E()));
                        E(sb2, 2, "no_access_adservices_attribution_permission", Boolean.valueOf(z5VarB1.F()));
                        E(sb2, 2, "pre_r", Boolean.valueOf(z5VarB1.G()));
                        E(sb2, 2, "r_extensions_too_old", Boolean.valueOf(z5VarB1.H()));
                        E(sb2, 2, "adservices_extension_too_old", Boolean.valueOf(z5VarB1.I()));
                        E(sb2, 2, "ad_storage_not_allowed", Boolean.valueOf(z5VarB1.J()));
                        E(sb2, 2, "measurement_manager_disabled", Boolean.valueOf(z5VarB1.K()));
                        y(sb2, 2);
                        sb2.append("}\n");
                    }
                }
                if (z6Var.e1()) {
                    com.google.android.gms.internal.measurement.v5 v5VarF1 = z6Var.f1();
                    y(sb2, 2);
                    sb2.append("ad_campaign_info {\n");
                    if (v5VarF1.O()) {
                        E(sb2, 2, "deep_link_gclid", v5VarF1.P());
                    }
                    if (v5VarF1.Q()) {
                        E(sb2, 2, "deep_link_gbraid", v5VarF1.R());
                    }
                    if (v5VarF1.S()) {
                        E(sb2, 2, "deep_link_gad_source", v5VarF1.T());
                    }
                    if (v5VarF1.U()) {
                        E(sb2, 2, "deep_link_session_millis", Long.valueOf(v5VarF1.V()));
                    }
                    if (v5VarF1.W()) {
                        E(sb2, 2, "market_referrer_gclid", v5VarF1.X());
                    }
                    if (v5VarF1.Y()) {
                        E(sb2, 2, "market_referrer_gbraid", v5VarF1.Z());
                    }
                    if (v5VarF1.a0()) {
                        E(sb2, 2, "market_referrer_gad_source", v5VarF1.b0());
                    }
                    if (v5VarF1.c0()) {
                        E(sb2, 2, "market_referrer_click_millis", Long.valueOf(v5VarF1.e0()));
                    }
                    y(sb2, 2);
                    sb2.append("}\n");
                }
                if (z6Var.g0()) {
                    E(sb2, 1, "batching_timestamp_millis", Long.valueOf(z6Var.h0()));
                }
                if (z6Var.g1()) {
                    com.google.android.gms.internal.measurement.o7 o7VarH1 = z6Var.h1();
                    y(sb2, 2);
                    sb2.append("sgtm_diagnostics {\n");
                    int iJ = o7VarH1.J();
                    E(sb2, 2, "upload_type", iJ != 1 ? iJ != 2 ? iJ != 3 ? iJ != 4 ? "SDK_SERVICE_UPLOAD" : "PACKAGE_SERVICE_UPLOAD" : "SDK_CLIENT_UPLOAD" : "GA_UPLOAD" : "UPLOAD_TYPE_UNKNOWN");
                    E(sb2, 2, "client_upload_eligibility", o7VarH1.E().name());
                    int iK = o7VarH1.K();
                    E(sb2, 2, "service_upload_eligibility", iK != 1 ? iK != 2 ? iK != 3 ? iK != 4 ? iK != 5 ? "NON_PLAY_MISSING_SGTM_SERVER_URL" : "MISSING_SGTM_PROXY_INFO" : "MISSING_SGTM_SETTINGS" : "NOT_IN_ROLLOUT" : "SERVICE_UPLOAD_ELIGIBLE" : "SERVICE_UPLOAD_ELIGIBILITY_UNKNOWN");
                    y(sb2, 2);
                    sb2.append("}\n");
                }
                if (z6Var.i0()) {
                    com.google.android.gms.internal.measurement.j6 j6VarJ0 = z6Var.j0();
                    y(sb2, 2);
                    sb2.append("consent_info_extra {\n");
                    for (com.google.android.gms.internal.measurement.g6 g6Var : j6VarJ0.E()) {
                        y(sb2, 3);
                        sb2.append("limited_data_modes {\n");
                        int iG = g6Var.G();
                        E(sb2, 3, "type", iG != 1 ? iG != 2 ? iG != 3 ? iG != 4 ? "AD_PERSONALIZATION" : "AD_USER_DATA" : "ANALYTICS_STORAGE" : "AD_STORAGE" : "CONSENT_TYPE_UNSPECIFIED");
                        int iH = g6Var.H();
                        E(sb2, 3, "mode", iH != 1 ? iH != 2 ? "NO_DATA_MODE" : "LIMITED_MODE" : "NOT_LIMITED");
                        y(sb2, 3);
                        sb2.append("}\n");
                    }
                    y(sb2, 2);
                    sb2.append("}\n");
                }
                List<com.google.android.gms.internal.measurement.q7> listP2 = z6Var.p2();
                if (listP2 != null) {
                    for (com.google.android.gms.internal.measurement.q7 q7Var : listP2) {
                        if (q7Var != null) {
                            y(sb2, 2);
                            sb2.append("user_property {\n");
                            E(sb2, 2, "set_timestamp_millis", q7Var.E() ? Long.valueOf(q7Var.F()) : null);
                            E(sb2, 2, "name", w6Var.D().c(q7Var.G()));
                            E(sb2, 2, "string_value", q7Var.I());
                            E(sb2, 2, "int_value", q7Var.J() ? Long.valueOf(q7Var.K()) : null);
                            E(sb2, 2, "double_value", q7Var.N() ? Double.valueOf(q7Var.O()) : null);
                            y(sb2, 2);
                            sb2.append("}\n");
                        }
                    }
                }
                List<com.google.android.gms.internal.measurement.b6> listW = z6Var.W();
                if (listW != null) {
                    for (com.google.android.gms.internal.measurement.b6 b6Var : listW) {
                        if (b6Var != null) {
                            y(sb2, 2);
                            sb2.append("audience_membership {\n");
                            if (b6Var.E()) {
                                E(sb2, 2, "audience_id", Integer.valueOf(b6Var.F()));
                            }
                            if (b6Var.J()) {
                                E(sb2, 2, "new_audience", Boolean.valueOf(b6Var.K()));
                            }
                            D(sb2, 2, "current_data", b6Var.G());
                            if (b6Var.H()) {
                                D(sb2, 2, "previous_data", b6Var.I());
                            }
                            y(sb2, 2);
                            sb2.append("}\n");
                        }
                    }
                }
                List<com.google.android.gms.internal.measurement.n6> listJ2 = z6Var.j2();
                if (listJ2 != null) {
                    for (com.google.android.gms.internal.measurement.n6 n6Var : listJ2) {
                        if (n6Var != null) {
                            y(sb2, 2);
                            sb2.append("event {\n");
                            E(sb2, 2, "name", w6Var.D().a(n6Var.H()));
                            if (n6Var.I()) {
                                E(sb2, 2, "timestamp_millis", Long.valueOf(n6Var.J()));
                            }
                            if (n6Var.K()) {
                                E(sb2, 2, "previous_timestamp_millis", Long.valueOf(n6Var.L()));
                            }
                            if (n6Var.M()) {
                                E(sb2, 2, "count", Integer.valueOf(n6Var.N()));
                            }
                            if (n6Var.F() != 0) {
                                w(sb2, 2, n6Var.E());
                            }
                            y(sb2, 2);
                            sb2.append("}\n");
                        }
                    }
                }
                y(sb2, 1);
                sb2.append("}\n");
            }
        }
        sb2.append("} // End-of-batch\n");
        return sb2.toString();
    }

    final String L(com.google.android.gms.internal.measurement.y3 y3Var) {
        if (y3Var == null) {
            return Address.ADDRESS_NULL_PLACEHOLDER;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\nevent_filter {\n");
        if (y3Var.E()) {
            E(sb2, 0, "filter_id", Integer.valueOf(y3Var.F()));
        }
        E(sb2, 0, "event_name", this.f16952a.D().a(y3Var.G()));
        String strA = A(y3Var.M(), y3Var.N(), y3Var.P());
        if (!strA.isEmpty()) {
            E(sb2, 0, "filter_type", strA);
        }
        if (y3Var.K()) {
            F(sb2, 1, "event_count_filter", y3Var.L());
        }
        if (y3Var.I() > 0) {
            sb2.append("  filters {\n");
            Iterator it = y3Var.H().iterator();
            while (it.hasNext()) {
                x(sb2, 2, (com.google.android.gms.internal.measurement.a4) it.next());
            }
        }
        y(sb2, 1);
        sb2.append("}\n}\n");
        return sb2.toString();
    }

    final String M(com.google.android.gms.internal.measurement.g4 g4Var) {
        if (g4Var == null) {
            return Address.ADDRESS_NULL_PLACEHOLDER;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\nproperty_filter {\n");
        if (g4Var.E()) {
            E(sb2, 0, "filter_id", Integer.valueOf(g4Var.F()));
        }
        E(sb2, 0, "property_name", this.f16952a.D().c(g4Var.G()));
        String strA = A(g4Var.I(), g4Var.J(), g4Var.L());
        if (!strA.isEmpty()) {
            E(sb2, 0, "filter_type", strA);
        }
        x(sb2, 1, g4Var.H());
        sb2.append("}\n");
        return sb2.toString();
    }

    final Parcelable N(byte[] bArr, Parcelable.Creator creator) {
        Parcelable parcelable = null;
        if (bArr == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                parcelObtain.unmarshall(bArr, 0, bArr.length);
                parcelObtain.setDataPosition(0);
                parcelable = (Parcelable) creator.createFromParcel(parcelObtain);
            } catch (SafeParcelReader.ParseException unused) {
                this.f16952a.a().o().a("Failed to load parcelable from buffer");
            }
            return parcelable;
        } finally {
            parcelObtain.recycle();
        }
    }

    final List R(List list, List list2) {
        int i11;
        ArrayList arrayList = new ArrayList(list);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (num.intValue() < 0) {
                this.f16952a.a().r().b("Ignoring negative bit index to be cleared", num);
            } else {
                int iIntValue = num.intValue() / 64;
                if (iIntValue >= arrayList.size()) {
                    this.f16952a.a().r().c("Ignoring bit index greater than bitSet size", num, Integer.valueOf(arrayList.size()));
                } else {
                    arrayList.set(iIntValue, Long.valueOf(((Long) arrayList.get(iIntValue)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i12 = size2;
            i11 = size;
            size = i12;
            if (size < 0 || ((Long) arrayList.get(size)).longValue() != 0) {
                break;
            }
            size2 = size - 1;
        }
        return arrayList.subList(0, i11);
    }

    final boolean S(long j11, long j12) {
        return j11 == 0 || j12 <= 0 || Math.abs(this.f16952a.e().a() - j11) > j12;
    }

    final long T(byte[] bArr) {
        kq.q.l(bArr);
        w6 w6Var = this.f16952a;
        w6Var.C().h();
        MessageDigest messageDigestC = yd.C();
        if (messageDigestC != null) {
            return yd.D(messageDigestC.digest(bArr));
        }
        w6Var.a().o().a("Failed to get MD5");
        return 0L;
    }

    final long U(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        return T(str.getBytes(Charset.forName(Constants.ENCODING)));
    }

    final byte[] V(byte[] bArr) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e11) {
            this.f16952a.a().o().b("Failed to gzip content", e11);
            throw e11;
        }
    }

    final Map Z(Bundle bundle, boolean z11) {
        HashMap map = new HashMap();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            boolean z12 = obj instanceof Parcelable[];
            if (z12 || (obj instanceof ArrayList) || (obj instanceof Bundle)) {
                if (z11) {
                    ArrayList arrayList = new ArrayList();
                    if (z12) {
                        for (Parcelable parcelable : (Parcelable[]) obj) {
                            if (parcelable instanceof Bundle) {
                                arrayList.add(Z((Bundle) parcelable, false));
                            }
                        }
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList2 = (ArrayList) obj;
                        int size = arrayList2.size();
                        for (int i11 = 0; i11 < size; i11++) {
                            Object obj2 = arrayList2.get(i11);
                            if (obj2 instanceof Bundle) {
                                arrayList.add(Z((Bundle) obj2, false));
                            }
                        }
                    } else if (obj instanceof Bundle) {
                        arrayList.add(Z((Bundle) obj, false));
                    }
                    map.put(str, arrayList);
                }
            } else if (obj != null) {
                map.put(str, obj);
            }
        }
        return map;
    }

    @Override // com.google.android.gms.measurement.internal.ad
    protected final boolean l() {
        return false;
    }

    final g0 m(com.google.android.gms.internal.measurement.b bVar) {
        Object obj;
        Bundle bundleN = n(bVar.f(), true);
        String string = (!bundleN.containsKey("_o") || (obj = bundleN.get("_o")) == null) ? "app" : obj.toString();
        String strB = mr.s.b(bVar.b());
        if (strB == null) {
            strB = bVar.b();
        }
        return new g0(strB, new e0(bundleN), string, bVar.a());
    }

    final Bundle n(Map map, boolean z11) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (!(obj instanceof ArrayList)) {
                bundle.putString(str, obj.toString());
            } else if (z11) {
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                for (int i11 = 0; i11 < size; i11++) {
                    arrayList2.add(n((Map) arrayList.get(i11), false));
                }
                bundle.putParcelableArray(str, (Parcelable[]) arrayList2.toArray(new Parcelable[0]));
            }
        }
        return bundle;
    }
}
