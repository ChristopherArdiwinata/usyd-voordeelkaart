package v40;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import v40.e0;

/* JADX INFO: compiled from: ReflectJavaClassifierType.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class s extends e0 implements k50.j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Type f80096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k50.i f80097c;

    public s(Type reflectType) {
        k50.i qVar;
        kotlin.jvm.internal.s.i(reflectType, "reflectType");
        this.f80096b = reflectType;
        Type typeO = O();
        if (typeO instanceof Class) {
            qVar = new q((Class) typeO);
        } else if (typeO instanceof TypeVariable) {
            qVar = new f0((TypeVariable) typeO);
        } else {
            if (!(typeO instanceof ParameterizedType)) {
                throw new IllegalStateException("Not a classifier type (" + typeO.getClass() + "): " + typeO);
            }
            Type rawType = ((ParameterizedType) typeO).getRawType();
            kotlin.jvm.internal.s.g(rawType, "null cannot be cast to non-null type java.lang.Class<*>");
            qVar = new q((Class) rawType);
        }
        this.f80097c = qVar;
    }

    @Override // k50.d
    public boolean C() {
        return false;
    }

    @Override // k50.j
    public String D() {
        return O().toString();
    }

    @Override // k50.j
    public String F() {
        throw new UnsupportedOperationException("Type not found: " + O());
    }

    @Override // v40.e0
    public Type O() {
        return this.f80096b;
    }

    @Override // k50.j
    public k50.i d() {
        return this.f80097c;
    }

    @Override // k50.d
    public Collection<k50.a> getAnnotations() {
        return kotlin.collections.u.n();
    }

    @Override // v40.e0, k50.d
    public k50.a k(t50.c fqName) {
        kotlin.jvm.internal.s.i(fqName, "fqName");
        return null;
    }

    @Override // k50.j
    public boolean t() {
        Type typeO = O();
        if (typeO instanceof Class) {
            TypeVariable[] typeParameters = ((Class) typeO).getTypeParameters();
            kotlin.jvm.internal.s.h(typeParameters, "getTypeParameters(...)");
            if (!(typeParameters.length == 0)) {
                return true;
            }
        }
        return false;
    }

    @Override // k50.j
    public List<k50.x> z() {
        List<Type> listH = f.h(O());
        e0.a aVar = e0.f80064a;
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listH, 10));
        Iterator<T> it = listH.iterator();
        while (it.hasNext()) {
            arrayList.add(aVar.a((Type) it.next()));
        }
        return arrayList;
    }
}
