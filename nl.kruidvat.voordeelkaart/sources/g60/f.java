package g60;

import o50.b;

/* JADX INFO: compiled from: AnnotationAndConstantLoaderImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends a<q40.c> implements e<q40.c, y50.g<?>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f31329b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(p40.h0 module, p40.m0 notFoundClasses, f60.a protocol) {
        super(protocol);
        kotlin.jvm.internal.s.i(module, "module");
        kotlin.jvm.internal.s.i(notFoundClasses, "notFoundClasses");
        kotlin.jvm.internal.s.i(protocol, "protocol");
        this.f31329b = new g(module, notFoundClasses);
    }

    @Override // g60.h
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public q40.c h(o50.b proto, q50.d nameResolver) {
        kotlin.jvm.internal.s.i(proto, "proto");
        kotlin.jvm.internal.s.i(nameResolver, "nameResolver");
        return this.f31329b.a(proto, nameResolver);
    }

    @Override // g60.e
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public y50.g<?> m(o0 container, o50.o proto, k60.t0 expectedType) {
        kotlin.jvm.internal.s.i(container, "container");
        kotlin.jvm.internal.s.i(proto, "proto");
        kotlin.jvm.internal.s.i(expectedType, "expectedType");
        return null;
    }

    @Override // g60.e
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public y50.g<?> c(o0 container, o50.o proto, k60.t0 expectedType) {
        kotlin.jvm.internal.s.i(container, "container");
        kotlin.jvm.internal.s.i(proto, "proto");
        kotlin.jvm.internal.s.i(expectedType, "expectedType");
        b.C0873b.c cVar = (b.C0873b.c) q50.f.a(proto, n().b());
        if (cVar == null) {
            return null;
        }
        return this.f31329b.f(expectedType, cVar, container.b());
    }
}
