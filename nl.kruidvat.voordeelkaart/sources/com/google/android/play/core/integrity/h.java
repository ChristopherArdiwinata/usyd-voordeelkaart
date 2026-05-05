package com.google.android.play.core.integrity;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Base64;
import at.g0;
import at.v;
import at.z;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.4.0 */
/* JADX INFO: loaded from: classes4.dex */
final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z f18638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f18639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f18640c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final o f18641d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final r f18642e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final at.f f18643f;

    h(Context context, z zVar, o oVar, r rVar) {
        this.f18639b = context.getPackageName();
        this.f18638a = zVar;
        this.f18641d = oVar;
        this.f18642e = rVar;
        this.f18640c = context;
        if (at.i.b(context)) {
            this.f18643f = new at.f(context, zVar, "IntegrityService", i.f18644a, new g0() { // from class: vs.f
                @Override // at.g0
                public final Object a(IBinder iBinder) {
                    return v.A(iBinder);
                }
            }, null);
        } else {
            zVar.a("Phonesky is not installed.", new Object[0]);
            this.f18643f = null;
        }
    }

    static /* bridge */ /* synthetic */ Bundle a(h hVar, byte[] bArr, Long l11, Parcelable parcelable) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", hVar.f18639b);
        bundle.putByteArray("nonce", bArr);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 4);
        bundle.putInt("playcore.integrity.version.patch", 0);
        if (l11 != null) {
            bundle.putLong("cloud.prj", l11.longValue());
        }
        if (parcelable != null) {
            bundle.putParcelable("network", parcelable);
        }
        ArrayList arrayList = new ArrayList();
        at.r.b(3, arrayList);
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(at.r.a(arrayList)));
        return bundle;
    }

    public final sr.j b(a aVar) {
        if (this.f18643f == null) {
            return sr.m.e(new IntegrityServiceException(-2, null));
        }
        if (at.i.a(this.f18640c) < 82380000) {
            return sr.m.e(new IntegrityServiceException(-14, null));
        }
        try {
            byte[] bArrDecode = Base64.decode(aVar.c(), 10);
            Long lB = aVar.b();
            if (aVar instanceof l) {
            }
            this.f18638a.c("requestIntegrityToken(%s)", aVar);
            sr.k kVar = new sr.k();
            this.f18643f.t(new e(this, kVar, bArrDecode, lB, null, kVar, aVar), kVar);
            return kVar.a();
        } catch (IllegalArgumentException e11) {
            return sr.m.e(new IntegrityServiceException(-13, e11));
        }
    }
}
