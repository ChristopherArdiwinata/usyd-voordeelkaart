package v40;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ReflectJavaType.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class e0 implements k50.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f80064a = new a(null);

    /* JADX INFO: compiled from: ReflectJavaType.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final e0 a(Type type) {
            kotlin.jvm.internal.s.i(type, "type");
            boolean z11 = type instanceof Class;
            if (z11) {
                Class cls = (Class) type;
                if (cls.isPrimitive()) {
                    return new c0(cls);
                }
            }
            return ((type instanceof GenericArrayType) || (z11 && ((Class) type).isArray())) ? new m(type) : type instanceof WildcardType ? new h0((WildcardType) type) : new s(type);
        }

        private a() {
        }
    }

    protected abstract Type O();

    public boolean equals(Object obj) {
        return (obj instanceof e0) && kotlin.jvm.internal.s.e(O(), ((e0) obj).O());
    }

    public int hashCode() {
        return O().hashCode();
    }

    @Override // k50.d
    public k50.a k(t50.c fqName) {
        Object obj;
        kotlin.jvm.internal.s.i(fqName, "fqName");
        Iterator<T> it = getAnnotations().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            t50.b bVarA = ((k50.a) next).a();
            if (kotlin.jvm.internal.s.e(bVarA != null ? bVarA.a() : null, fqName)) {
                obj = next;
                break;
            }
        }
        return (k50.a) obj;
    }

    public String toString() {
        return getClass().getName() + ": " + O();
    }
}
