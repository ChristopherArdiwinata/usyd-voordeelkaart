package v40;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.Collection;
import v40.e0;

/* JADX INFO: compiled from: ReflectJavaArrayType.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class m extends e0 implements k50.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Type f80082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e0 f80083c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Collection<k50.a> f80084d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f80085e;

    public m(Type reflectType) {
        e0 e0VarA;
        kotlin.jvm.internal.s.i(reflectType, "reflectType");
        this.f80082b = reflectType;
        Type typeO = O();
        if (!(typeO instanceof GenericArrayType)) {
            if (typeO instanceof Class) {
                Class cls = (Class) typeO;
                if (cls.isArray()) {
                    e0.a aVar = e0.f80064a;
                    Class<?> componentType = cls.getComponentType();
                    kotlin.jvm.internal.s.h(componentType, "getComponentType(...)");
                    e0VarA = aVar.a(componentType);
                }
            }
            throw new IllegalArgumentException("Not an array type (" + O().getClass() + "): " + O());
        }
        e0.a aVar2 = e0.f80064a;
        Type genericComponentType = ((GenericArrayType) typeO).getGenericComponentType();
        kotlin.jvm.internal.s.h(genericComponentType, "getGenericComponentType(...)");
        e0VarA = aVar2.a(genericComponentType);
        this.f80083c = e0VarA;
        this.f80084d = kotlin.collections.u.n();
    }

    @Override // k50.d
    public boolean C() {
        return this.f80085e;
    }

    @Override // v40.e0
    protected Type O() {
        return this.f80082b;
    }

    @Override // k50.f
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public e0 h() {
        return this.f80083c;
    }

    @Override // k50.d
    public Collection<k50.a> getAnnotations() {
        return this.f80084d;
    }
}
