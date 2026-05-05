package com.google.android.play.core.integrity;

import android.os.Parcelable;
import android.os.RemoteException;
import at.a0;
import at.w;
import com.google.android.play.integrity.internal.af;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.4.0 */
/* JADX INFO: loaded from: classes4.dex */
final class e extends a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ byte[] f18628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ Long f18629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ Parcelable f18630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ sr.k f18631e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ a f18632f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ h f18633g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    e(h hVar, sr.k kVar, byte[] bArr, Long l11, Parcelable parcelable, sr.k kVar2, a aVar) {
        super(kVar);
        this.f18628b = bArr;
        this.f18629c = l11;
        this.f18630d = parcelable;
        this.f18631e = kVar2;
        this.f18632f = aVar;
        this.f18633g = hVar;
    }

    @Override // at.a0
    public final void a(Exception exc) {
        if (exc instanceof af) {
            super.a(new IntegrityServiceException(-9, exc));
        } else {
            super.a(exc);
        }
    }

    @Override // at.a0
    protected final void b() {
        try {
            ((w) this.f18633g.f18643f.e()).b3(h.a(this.f18633g, this.f18628b, this.f18629c, this.f18630d), new g(this.f18633g, this.f18631e));
        } catch (RemoteException e11) {
            this.f18633g.f18638a.b(e11, "requestIntegrityToken(%s)", this.f18632f);
            this.f18631e.d(new IntegrityServiceException(-100, e11));
        }
    }
}
