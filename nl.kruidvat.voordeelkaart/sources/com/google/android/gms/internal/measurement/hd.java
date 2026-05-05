package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class hd extends fd {
    hd() {
    }

    @Override // com.google.android.gms.internal.measurement.fd
    final /* bridge */ /* synthetic */ Object a(Object obj) {
        db dbVar = (db) obj;
        gd gdVar = dbVar.zzc;
        if (gdVar != gd.a()) {
            return gdVar;
        }
        gd gdVarB = gd.b();
        dbVar.zzc = gdVarB;
        return gdVarB;
    }

    @Override // com.google.android.gms.internal.measurement.fd
    final void b(Object obj) {
        ((db) obj).zzc.d();
    }
}
