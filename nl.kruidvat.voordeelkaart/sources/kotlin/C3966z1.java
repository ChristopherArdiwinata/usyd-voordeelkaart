package kotlin;

import kotlin.Metadata;
import z30.l;

/* JADX INFO: renamed from: z3.z1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MonotonicFrameClock.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
public final class C3966z1 implements l<Long, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ l<Long, Object> f91845a;

    /* JADX WARN: Multi-variable type inference failed */
    public C3966z1(l<? super Long, Object> lVar) {
        this.f91845a = lVar;
    }

    public final Object a(long j11) {
        return this.f91845a.invoke(Long.valueOf(j11 / 1000000));
    }

    @Override // z30.l
    public /* bridge */ /* synthetic */ Object invoke(Long l11) {
        return a(l11.longValue());
    }
}
