package v40;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import v40.e0;

/* JADX INFO: compiled from: ReflectJavaWildcardType.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class h0 extends e0 implements k50.c0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WildcardType f80077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Collection<k50.a> f80078c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f80079d;

    public h0(WildcardType reflectType) {
        kotlin.jvm.internal.s.i(reflectType, "reflectType");
        this.f80077b = reflectType;
        this.f80078c = kotlin.collections.u.n();
    }

    @Override // k50.d
    public boolean C() {
        return this.f80079d;
    }

    @Override // k50.c0
    public boolean K() {
        kotlin.jvm.internal.s.h(O().getUpperBounds(), "getUpperBounds(...)");
        return !kotlin.jvm.internal.s.e(kotlin.collections.n.l0(r0), Object.class);
    }

    @Override // k50.c0
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public e0 x() {
        Type[] upperBounds = O().getUpperBounds();
        Type[] lowerBounds = O().getLowerBounds();
        if (upperBounds.length > 1 || lowerBounds.length > 1) {
            throw new UnsupportedOperationException("Wildcard types with many bounds are not yet supported: " + O());
        }
        if (lowerBounds.length == 1) {
            e0.a aVar = e0.f80064a;
            kotlin.jvm.internal.s.f(lowerBounds);
            Object objT0 = kotlin.collections.n.T0(lowerBounds);
            kotlin.jvm.internal.s.h(objT0, "single(...)");
            return aVar.a((Type) objT0);
        }
        if (upperBounds.length == 1) {
            kotlin.jvm.internal.s.f(upperBounds);
            Type type = (Type) kotlin.collections.n.T0(upperBounds);
            if (!kotlin.jvm.internal.s.e(type, Object.class)) {
                e0.a aVar2 = e0.f80064a;
                kotlin.jvm.internal.s.f(type);
                return aVar2.a(type);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // v40.e0
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public WildcardType O() {
        return this.f80077b;
    }

    @Override // k50.d
    public Collection<k50.a> getAnnotations() {
        return this.f80078c;
    }
}
