package com.google.android.gms.internal.measurement;

import com.adyen.checkout.components.core.Address;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class n implements p {
    @Override // com.google.android.gms.internal.measurement.p
    public final String e() {
        return Address.ADDRESS_NULL_PLACEHOLDER;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj instanceof n;
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final Boolean f() {
        return Boolean.FALSE;
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final Double g() {
        return Double.valueOf(0.0d);
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final Iterator h() {
        return null;
    }

    public final int hashCode() {
        return 1;
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final p l() {
        return p.f15591z;
    }

    @Override // com.google.android.gms.internal.measurement.p
    public final p m(String str, t4 t4Var, List list) {
        throw new IllegalStateException(String.format("null has no function %s", str));
    }
}
