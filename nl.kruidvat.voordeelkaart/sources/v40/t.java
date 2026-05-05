package v40;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ReflectJavaConstructor.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class t extends y implements k50.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Constructor<?> f80098a;

    public t(Constructor<?> member) {
        kotlin.jvm.internal.s.i(member, "member");
        this.f80098a = member;
    }

    @Override // v40.y
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public Constructor<?> P() {
        return this.f80098a;
    }

    @Override // k50.z
    public List<f0> getTypeParameters() {
        TypeVariable<Constructor<?>>[] typeParameters = P().getTypeParameters();
        kotlin.jvm.internal.s.h(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable<Constructor<?>> typeVariable : typeParameters) {
            arrayList.add(new f0(typeVariable));
        }
        return arrayList;
    }

    @Override // k50.k
    public List<k50.b0> i() {
        Type[] genericParameterTypes = P().getGenericParameterTypes();
        kotlin.jvm.internal.s.f(genericParameterTypes);
        if (genericParameterTypes.length == 0) {
            return kotlin.collections.u.n();
        }
        Class<?> declaringClass = P().getDeclaringClass();
        if (declaringClass.getDeclaringClass() != null && !Modifier.isStatic(declaringClass.getModifiers())) {
            genericParameterTypes = (Type[]) kotlin.collections.n.v(genericParameterTypes, 1, genericParameterTypes.length);
        }
        Annotation[][] parameterAnnotations = P().getParameterAnnotations();
        if (parameterAnnotations.length < genericParameterTypes.length) {
            throw new IllegalStateException("Illegal generic signature: " + P());
        }
        if (parameterAnnotations.length > genericParameterTypes.length) {
            kotlin.jvm.internal.s.f(parameterAnnotations);
            parameterAnnotations = (Annotation[][]) kotlin.collections.n.v(parameterAnnotations, parameterAnnotations.length - genericParameterTypes.length, parameterAnnotations.length);
        }
        kotlin.jvm.internal.s.f(genericParameterTypes);
        kotlin.jvm.internal.s.f(parameterAnnotations);
        return Q(genericParameterTypes, parameterAnnotations, P().isVarArgs());
    }
}
