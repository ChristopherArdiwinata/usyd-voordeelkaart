package u40;

import java.lang.annotation.Annotation;
import kotlin.jvm.internal.s;
import p40.g1;
import p40.h1;

/* JADX INFO: compiled from: ReflectAnnotationSource.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements g1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Annotation f75084b;

    public b(Annotation annotation) {
        s.i(annotation, "annotation");
        this.f75084b = annotation;
    }

    @Override // p40.g1
    public h1 b() {
        h1 NO_SOURCE_FILE = h1.f60916a;
        s.h(NO_SOURCE_FILE, "NO_SOURCE_FILE");
        return NO_SOURCE_FILE;
    }

    public final Annotation d() {
        return this.f75084b;
    }
}
