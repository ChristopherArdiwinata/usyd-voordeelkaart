package m50;

import java.util.Collection;
import k60.t0;

/* JADX INFO: compiled from: methodSignatureMapping.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class h0 implements g0<s> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h0 f49381a = new h0();

    private h0() {
    }

    @Override // m50.g0
    public String a(p40.e classDescriptor) {
        kotlin.jvm.internal.s.i(classDescriptor, "classDescriptor");
        return null;
    }

    @Override // m50.g0
    public void b(t0 kotlinType, p40.e descriptor) {
        kotlin.jvm.internal.s.i(kotlinType, "kotlinType");
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
    }

    @Override // m50.g0
    public String d(p40.e classDescriptor) {
        kotlin.jvm.internal.s.i(classDescriptor, "classDescriptor");
        return null;
    }

    @Override // m50.g0
    public t0 e(Collection<? extends t0> types) {
        kotlin.jvm.internal.s.i(types, "types");
        throw new AssertionError("There should be no intersection type in existing descriptors, but found: " + kotlin.collections.u.C0(types, null, null, null, 0, null, null, 63, null));
    }

    @Override // m50.g0
    public m40.j f() {
        return null;
    }

    @Override // m50.g0
    public t0 g(t0 kotlinType) {
        kotlin.jvm.internal.s.i(kotlinType, "kotlinType");
        return null;
    }

    @Override // m50.g0
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public s c(p40.e classDescriptor) {
        kotlin.jvm.internal.s.i(classDescriptor, "classDescriptor");
        return null;
    }
}
