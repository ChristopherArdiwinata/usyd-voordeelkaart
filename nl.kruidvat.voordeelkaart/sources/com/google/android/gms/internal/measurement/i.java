package com.google.android.gms.internal.measurement;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Double f15417a;

    public i(Double d11) {
        if (d11 == null) {
            this.f15417a = Double.valueOf(Double.NaN);
        } else {
            this.f15417a = d11;
        }
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final String e() {
        Double d11 = this.f15417a;
        if (Double.isNaN(d11.doubleValue())) {
            return "NaN";
        }
        if (Double.isInfinite(d11.doubleValue())) {
            return d11.doubleValue() > 0.0d ? "Infinity" : "-Infinity";
        }
        BigDecimal bigDecimalA = wo.f.a(BigDecimal.valueOf(d11.doubleValue()));
        DecimalFormat decimalFormat = new DecimalFormat("0E0");
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        decimalFormat.setMinimumFractionDigits((bigDecimalA.scale() > 0 ? bigDecimalA.precision() : bigDecimalA.scale()) - 1);
        String str = decimalFormat.format(bigDecimalA);
        int iIndexOf = str.indexOf("E");
        if (iIndexOf <= 0) {
            return str;
        }
        int i11 = Integer.parseInt(str.substring(iIndexOf + 1));
        return ((i11 >= 0 || i11 <= -7) && (i11 < 0 || i11 >= 21)) ? str.replace("E-", "e-").replace("E", "e+") : bigDecimalA.toPlainString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            return this.f15417a.equals(((i) obj).f15417a);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final Boolean f() {
        Double d11 = this.f15417a;
        boolean z11 = false;
        if (!Double.isNaN(d11.doubleValue()) && d11.doubleValue() != 0.0d) {
            z11 = true;
        }
        return Boolean.valueOf(z11);
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final Double g() {
        return this.f15417a;
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final Iterator h() {
        return null;
    }

    public final int hashCode() {
        return this.f15417a.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final p l() {
        return new i(this.f15417a);
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final p m(String str, t4 t4Var, List list) {
        if ("toString".equals(str)) {
            return new t(e());
        }
        throw new IllegalArgumentException(String.format("%s.%s is not a function.", e(), str));
    }

    public final String toString() {
        return e();
    }
}
