package ir;

import ir.c;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class m extends jr.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ c.p f40029a;

    m(c cVar, c.p pVar) {
        this.f40029a = pVar;
        Objects.requireNonNull(cVar);
    }

    @Override // jr.a0
    public final boolean a(zq.e eVar) {
        return this.f40029a.h(new kr.h(eVar));
    }
}
