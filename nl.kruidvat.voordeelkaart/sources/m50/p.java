package m50;

import k60.e1;
import k60.t0;
import k60.w0;

/* JADX INFO: compiled from: JavaFlexibleTypeDeserializer.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class p implements g60.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f49422a = new p();

    private p() {
    }

    @Override // g60.x
    public t0 a(o50.r proto, String flexibleId, e1 lowerBound, e1 upperBound) {
        kotlin.jvm.internal.s.i(proto, "proto");
        kotlin.jvm.internal.s.i(flexibleId, "flexibleId");
        kotlin.jvm.internal.s.i(lowerBound, "lowerBound");
        kotlin.jvm.internal.s.i(upperBound, "upperBound");
        return !kotlin.jvm.internal.s.e(flexibleId, "kotlin.jvm.PlatformType") ? m60.l.d(m60.k.ERROR_FLEXIBLE_TYPE, flexibleId, lowerBound.toString(), upperBound.toString()) : proto.r(r50.a.f64508g) ? new i50.k(lowerBound, upperBound) : w0.e(lowerBound, upperBound);
    }
}
