package v40;

import java.util.Collection;

/* JADX INFO: compiled from: ReflectJavaPrimitiveType.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class c0 extends e0 implements k50.v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<?> f80058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Collection<k50.a> f80059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f80060d;

    public c0(Class<?> reflectType) {
        kotlin.jvm.internal.s.i(reflectType, "reflectType");
        this.f80058b = reflectType;
        this.f80059c = kotlin.collections.u.n();
    }

    @Override // k50.d
    public boolean C() {
        return this.f80060d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // v40.e0
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public Class<?> O() {
        return this.f80058b;
    }

    @Override // k50.d
    public Collection<k50.a> getAnnotations() {
        return this.f80059c;
    }

    @Override // k50.v
    public m40.m getType() {
        if (kotlin.jvm.internal.s.e(O(), Void.TYPE)) {
            return null;
        }
        return b60.e.b(O().getName()).i();
    }
}
