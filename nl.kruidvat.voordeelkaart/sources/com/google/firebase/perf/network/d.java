package com.google.firebase.perf.network;

import com.google.firebase.perf.util.l;
import java.io.IOException;
import lw.g;
import pw.k;
import ve0.b0;
import ve0.d0;
import ve0.e;
import ve0.f;
import ve0.v;

/* JADX INFO: compiled from: InstrumentOkHttpEnqueueCallback.java */
/* JADX INFO: loaded from: classes4.dex */
public class d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f19958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f19959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f19960c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f19961d;

    public d(f fVar, k kVar, l lVar, long j11) {
        this.f19958a = fVar;
        this.f19959b = g.f(kVar);
        this.f19961d = j11;
        this.f19960c = lVar;
    }

    @Override // ve0.f
    public void c(e eVar, IOException iOException) {
        b0 originalRequest = eVar.getOriginalRequest();
        if (originalRequest != null) {
            v url = originalRequest.getUrl();
            if (url != null) {
                this.f19959b.L(url.v().toString());
            }
            if (originalRequest.getMethod() != null) {
                this.f19959b.y(originalRequest.getMethod());
            }
        }
        this.f19959b.D(this.f19961d);
        this.f19959b.J(this.f19960c.f());
        nw.d.d(this.f19959b);
        this.f19958a.c(eVar, iOException);
    }

    @Override // ve0.f
    public void d(e eVar, d0 d0Var) throws IOException {
        FirebasePerfOkHttpClient.a(d0Var, this.f19959b, this.f19961d, this.f19960c.f());
        this.f19958a.d(eVar, d0Var);
    }
}
