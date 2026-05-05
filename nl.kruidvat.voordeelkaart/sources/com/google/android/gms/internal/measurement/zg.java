package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zg extends j {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zg(ah ahVar, String str) {
        super("getVersion");
        Objects.requireNonNull(ahVar);
    }

    @Override // com.google.android.gms.internal.measurement.j
    public final p j(t4 t4Var, List list) {
        return new i(Double.valueOf(0.0d));
    }
}
