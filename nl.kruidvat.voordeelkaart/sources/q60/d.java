package q60;

import k60.t0;
import kotlin.jvm.internal.s;
import l60.e;
import p40.l1;

/* JADX INFO: compiled from: CapturedTypeApproximation.kt */
/* JADX INFO: loaded from: classes5.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l1 f62535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t0 f62536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t0 f62537c;

    public d(l1 typeParameter, t0 inProjection, t0 outProjection) {
        s.i(typeParameter, "typeParameter");
        s.i(inProjection, "inProjection");
        s.i(outProjection, "outProjection");
        this.f62535a = typeParameter;
        this.f62536b = inProjection;
        this.f62537c = outProjection;
    }

    public final t0 a() {
        return this.f62536b;
    }

    public final t0 b() {
        return this.f62537c;
    }

    public final l1 c() {
        return this.f62535a;
    }

    public final boolean d() {
        return e.f46344a.c(this.f62536b, this.f62537c);
    }
}
