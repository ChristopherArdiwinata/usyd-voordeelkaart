package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class ac implements vc {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final hc f15217b = new yb();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final hc f15218a;

    public ac() {
        ya yaVarC = ya.c();
        int i11 = rc.f15629d;
        zb zbVar = new zb(yaVarC, f15217b);
        byte[] bArr = nb.f15561b;
        this.f15218a = zbVar;
    }

    @Override // com.google.android.gms.internal.measurement.vc
    public final uc a(Class cls) {
        int i11 = wc.f15746b;
        if (!db.class.isAssignableFrom(cls)) {
            int i12 = rc.f15629d;
        }
        gc gcVarB = this.f15218a.b(cls);
        if (gcVarB.zza()) {
            int i13 = rc.f15629d;
            return nc.i(wc.a(), ra.a(), gcVarB.zzb());
        }
        int i14 = rc.f15629d;
        return mc.A(cls, gcVarB, pc.a(), vb.a(), wc.a(), gcVarB.e() + (-1) != 1 ? ra.a() : null, fc.a());
    }
}
