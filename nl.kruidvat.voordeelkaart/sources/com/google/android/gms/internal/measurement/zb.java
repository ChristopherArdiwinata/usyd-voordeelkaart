package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zb implements hc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final hc[] f15784a;

    zb(hc... hcVarArr) {
        this.f15784a = hcVarArr;
    }

    @Override // com.google.android.gms.internal.measurement.hc
    public final boolean a(Class cls) {
        for (int i11 = 0; i11 < 2; i11++) {
            if (this.f15784a[i11].a(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.hc
    public final gc b(Class cls) {
        for (int i11 = 0; i11 < 2; i11++) {
            hc hcVar = this.f15784a[i11];
            if (hcVar.a(cls)) {
                return hcVar.b(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }
}
