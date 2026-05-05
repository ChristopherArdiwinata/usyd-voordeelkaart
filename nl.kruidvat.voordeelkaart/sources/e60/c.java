package e60;

import k60.t0;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ContextReceiver.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends a implements f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p40.a f24997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final t50.f f24998d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(p40.a declarationDescriptor, t0 receiverType, t50.f fVar, g gVar) {
        super(receiverType, gVar);
        s.i(declarationDescriptor, "declarationDescriptor");
        s.i(receiverType, "receiverType");
        this.f24997c = declarationDescriptor;
        this.f24998d = fVar;
    }

    @Override // e60.f
    public t50.f a() {
        return this.f24998d;
    }

    public p40.a d() {
        return this.f24997c;
    }

    public String toString() {
        return "Cxt { " + d() + " }";
    }
}
