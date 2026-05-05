package ir;

import ir.c;
import java.util.Objects;
import jr.x0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class x extends x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ c.b f40049a;

    x(c cVar, c.b bVar) {
        this.f40049a = bVar;
        Objects.requireNonNull(cVar);
    }

    @Override // jr.y0
    public final sq.b a(zq.e eVar) {
        return sq.d.t3(this.f40049a.f(new kr.h(eVar)));
    }

    @Override // jr.y0
    public final sq.b b(zq.e eVar) {
        return sq.d.t3(this.f40049a.c(new kr.h(eVar)));
    }
}
