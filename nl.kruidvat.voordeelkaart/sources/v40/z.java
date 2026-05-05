package v40;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.List;
import v40.e0;

/* JADX INFO: compiled from: ReflectJavaMethod.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class z extends y implements k50.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Method f80102a;

    public z(Method member) {
        kotlin.jvm.internal.s.i(member, "member");
        this.f80102a = member;
    }

    @Override // k50.r
    public boolean L() {
        return j() != null;
    }

    @Override // v40.y
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public Method P() {
        return this.f80102a;
    }

    @Override // k50.r
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public e0 getReturnType() {
        e0.a aVar = e0.f80064a;
        Type genericReturnType = P().getGenericReturnType();
        kotlin.jvm.internal.s.h(genericReturnType, "getGenericReturnType(...)");
        return aVar.a(genericReturnType);
    }

    @Override // k50.z
    public List<f0> getTypeParameters() {
        TypeVariable<Method>[] typeParameters = P().getTypeParameters();
        kotlin.jvm.internal.s.h(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable<Method> typeVariable : typeParameters) {
            arrayList.add(new f0(typeVariable));
        }
        return arrayList;
    }

    @Override // k50.r
    public List<k50.b0> i() {
        Type[] genericParameterTypes = P().getGenericParameterTypes();
        kotlin.jvm.internal.s.h(genericParameterTypes, "getGenericParameterTypes(...)");
        Annotation[][] parameterAnnotations = P().getParameterAnnotations();
        kotlin.jvm.internal.s.h(parameterAnnotations, "getParameterAnnotations(...)");
        return Q(genericParameterTypes, parameterAnnotations, P().isVarArgs());
    }

    @Override // k50.r
    public k50.b j() {
        Object defaultValue = P().getDefaultValue();
        if (defaultValue != null) {
            return h.f80075b.a(defaultValue, null);
        }
        return null;
    }
}
