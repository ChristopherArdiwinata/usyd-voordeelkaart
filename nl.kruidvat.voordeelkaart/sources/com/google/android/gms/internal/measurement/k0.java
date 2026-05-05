package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class k0 extends w {
    @Override // com.google.android.gms.internal.measurement.w
    public final p a(String str, t4 t4Var, List list) {
        if (str == null || str.isEmpty() || !t4Var.d(str)) {
            throw new IllegalArgumentException(String.format("Command not found: %s", str));
        }
        p pVarH = t4Var.h(str);
        if (pVarH instanceof j) {
            return ((j) pVarH).j(t4Var, list);
        }
        throw new IllegalArgumentException(String.format("Function %s is not defined", str));
    }
}
