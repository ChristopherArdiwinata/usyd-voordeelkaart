package ir;

import ir.c;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class t extends jr.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ c.q f40045a;

    t(c cVar, c.q qVar) {
        this.f40045a = qVar;
        Objects.requireNonNull(cVar);
    }

    @Override // jr.c0
    public final void a(zq.e eVar) {
        this.f40045a.a(new kr.h(eVar));
    }

    @Override // jr.c0
    public final void a0(zq.e eVar) {
        this.f40045a.b(new kr.h(eVar));
    }

    @Override // jr.c0
    public final void b(zq.e eVar) {
        this.f40045a.g(new kr.h(eVar));
    }
}
