package v40;

import java.lang.annotation.Annotation;

/* JADX INFO: compiled from: ReflectJavaAnnotationArguments.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends h implements k50.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Annotation f80080c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(t50.f fVar, Annotation annotation) {
        super(fVar, null);
        kotlin.jvm.internal.s.i(annotation, "annotation");
        this.f80080c = annotation;
    }

    @Override // k50.c
    public k50.a a() {
        return new g(this.f80080c);
    }
}
