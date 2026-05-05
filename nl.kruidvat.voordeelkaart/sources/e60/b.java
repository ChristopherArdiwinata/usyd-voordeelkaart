package e60;

import k60.t0;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ContextClassReceiver.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends a implements f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p40.e f24995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final t50.f f24996d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(p40.e classDescriptor, t0 receiverType, t50.f fVar, g gVar) {
        super(receiverType, gVar);
        s.i(classDescriptor, "classDescriptor");
        s.i(receiverType, "receiverType");
        this.f24995c = classDescriptor;
        this.f24996d = fVar;
    }

    @Override // e60.f
    public t50.f a() {
        return this.f24996d;
    }

    public String toString() {
        return getType() + ": Ctx { " + this.f24995c + " }";
    }
}
