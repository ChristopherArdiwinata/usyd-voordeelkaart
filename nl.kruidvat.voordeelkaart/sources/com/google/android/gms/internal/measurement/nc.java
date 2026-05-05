package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class nc implements uc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final jc f15562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final fd f15563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f15564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final pa f15565d;

    private nc(fd fdVar, pa paVar, jc jcVar) {
        this.f15563b = fdVar;
        this.f15564c = jcVar instanceof ab;
        this.f15565d = paVar;
        this.f15562a = jcVar;
    }

    static nc i(fd fdVar, pa paVar, jc jcVar) {
        return new nc(fdVar, paVar, jcVar);
    }

    @Override // com.google.android.gms.internal.measurement.uc
    public final int a(Object obj) {
        int iH = ((db) obj).zzc.h();
        return this.f15564c ? iH + ((ab) obj).zzb.g() : iH;
    }

    @Override // com.google.android.gms.internal.measurement.uc
    public final int b(Object obj) {
        int iHashCode = ((db) obj).zzc.hashCode();
        return this.f15564c ? (iHashCode * 53) + ((ab) obj).zzb.f15682a.hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.measurement.uc
    public final void c(Object obj, Object obj2) {
        wc.d(this.f15563b, obj, obj2);
        if (this.f15564c) {
            wc.c(this.f15565d, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.uc
    public final boolean d(Object obj) {
        return ((ab) obj).zzb.e();
    }

    @Override // com.google.android.gms.internal.measurement.uc
    public final void e(Object obj) {
        this.f15563b.b(obj);
        this.f15565d.a(obj);
    }

    @Override // com.google.android.gms.internal.measurement.uc
    public final void f(Object obj, byte[] bArr, int i11, int i12, t9 t9Var) throws IOException {
        db dbVar = (db) obj;
        if (dbVar.zzc == gd.a()) {
            dbVar.zzc = gd.b();
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.uc
    public final void g(Object obj, sd sdVar) throws IOException {
        Iterator itC = ((ab) obj).zzb.c();
        while (itC.hasNext()) {
            Map.Entry entry = (Map.Entry) itC.next();
            sa saVar = (sa) entry.getKey();
            if (saVar.e() != rd.MESSAGE || saVar.g() || saVar.f()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof pb) {
                sdVar.I(saVar.zza(), ((pb) entry).a().c());
            } else {
                sdVar.I(saVar.zza(), entry.getValue());
            }
        }
        ((db) obj).zzc.f(sdVar);
    }

    @Override // com.google.android.gms.internal.measurement.uc
    public final boolean h(Object obj, Object obj2) {
        if (!((db) obj).zzc.equals(((db) obj2).zzc)) {
            return false;
        }
        if (this.f15564c) {
            return ((ab) obj).zzb.equals(((ab) obj2).zzb);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.uc
    public final Object zza() {
        jc jcVar = this.f15562a;
        return jcVar instanceof db ? ((db) jcVar).m() : jcVar.d().P0();
    }
}
