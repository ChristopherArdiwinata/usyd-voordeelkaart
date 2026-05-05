package v40;

import java.lang.annotation.Annotation;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ReflectJavaAnnotationArguments.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class h implements k50.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f80075b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t50.f f80076a;

    /* JADX INFO: compiled from: ReflectJavaAnnotationArguments.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final h a(Object value, t50.f fVar) {
            kotlin.jvm.internal.s.i(value, "value");
            return f.l(value.getClass()) ? new v(fVar, (Enum) value) : value instanceof Annotation ? new i(fVar, (Annotation) value) : value instanceof Object[] ? new l(fVar, (Object[]) value) : value instanceof Class ? new r(fVar, (Class) value) : new x(fVar, value);
        }

        private a() {
        }
    }

    public /* synthetic */ h(t50.f fVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar);
    }

    @Override // k50.b
    public t50.f getName() {
        return this.f80076a;
    }

    private h(t50.f fVar) {
        this.f80076a = fVar;
    }
}
