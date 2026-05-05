package m50;

import java.util.List;
import java.util.Map;
import m50.e;

/* JADX INFO: compiled from: AbstractBinaryClassAnnotationLoader.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class g<A, C> extends e.a<A> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<a0, List<A>> f49354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<a0, C> f49355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<a0, C> f49356c;

    /* JADX WARN: Multi-variable type inference failed */
    public g(Map<a0, ? extends List<? extends A>> memberAnnotations, Map<a0, ? extends C> propertyConstants, Map<a0, ? extends C> annotationParametersDefaultValues) {
        kotlin.jvm.internal.s.i(memberAnnotations, "memberAnnotations");
        kotlin.jvm.internal.s.i(propertyConstants, "propertyConstants");
        kotlin.jvm.internal.s.i(annotationParametersDefaultValues, "annotationParametersDefaultValues");
        this.f49354a = memberAnnotations;
        this.f49355b = propertyConstants;
        this.f49356c = annotationParametersDefaultValues;
    }

    @Override // m50.e.a
    public Map<a0, List<A>> a() {
        return this.f49354a;
    }

    public final Map<a0, C> b() {
        return this.f49356c;
    }

    public final Map<a0, C> c() {
        return this.f49355b;
    }
}
