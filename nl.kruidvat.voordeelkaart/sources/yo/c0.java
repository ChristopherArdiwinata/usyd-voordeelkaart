package yo;

import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Objects;
import yo.j0;

/* JADX INFO: compiled from: MethodGenericTypeResolver.java */
/* JADX INFO: loaded from: classes4.dex */
final class c0 {
    static hp.o a(Method method, ro.k kVar, j0 j0Var) {
        ro.k kVarK;
        TypeVariable<?> typeVariableB;
        TypeVariable<Method>[] typeParameters = method.getTypeParameters();
        if (typeParameters.length == 0 || kVar.j().o()) {
            return null;
        }
        Type genericReturnType = method.getGenericReturnType();
        if (!(genericReturnType instanceof ParameterizedType)) {
            return null;
        }
        ParameterizedType parameterizedType = (ParameterizedType) genericReturnType;
        if (!Objects.equals(kVar.q(), parameterizedType.getRawType())) {
            return null;
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        ArrayList arrayList = new ArrayList(typeParameters.length);
        ArrayList arrayList2 = new ArrayList(typeParameters.length);
        for (int i11 = 0; i11 < actualTypeArguments.length; i11++) {
            TypeVariable<?> typeVariableD = d(actualTypeArguments[i11]);
            if (typeVariableD != null) {
                String name = typeVariableD.getName();
                if (name == null || (kVarK = kVar.j().k(i11)) == null || (typeVariableB = b(typeParameters, name)) == null) {
                    return null;
                }
                if (g(j0Var, kVarK, typeVariableB.getBounds())) {
                    int iIndexOf = arrayList.indexOf(name);
                    if (iIndexOf != -1) {
                        ro.k kVar2 = (ro.k) arrayList2.get(iIndexOf);
                        if (kVarK.equals(kVar2)) {
                            continue;
                        } else {
                            boolean zO = kVar2.O(kVarK.q());
                            boolean zO2 = kVarK.O(kVar2.q());
                            if (!zO && !zO2) {
                                return null;
                            }
                            if ((zO ^ zO2) && zO2) {
                                arrayList2.set(iIndexOf, kVarK);
                            }
                        }
                    } else {
                        arrayList.add(name);
                        arrayList2.add(kVarK);
                    }
                } else {
                    continue;
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return hp.o.f(arrayList, arrayList2);
    }

    private static TypeVariable<?> b(TypeVariable<?>[] typeVariableArr, String str) {
        if (typeVariableArr != null && str != null) {
            for (TypeVariable<?> typeVariable : typeVariableArr) {
                if (str.equals(typeVariable.getName())) {
                    return typeVariable;
                }
            }
        }
        return null;
    }

    private static ParameterizedType c(Type type) {
        if (type instanceof ParameterizedType) {
            return (ParameterizedType) type;
        }
        if (type instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) type;
            if (wildcardType.getLowerBounds().length != 0) {
                return null;
            }
            Type[] upperBounds = wildcardType.getUpperBounds();
            if (upperBounds.length == 1) {
                return c(upperBounds[0]);
            }
        }
        return null;
    }

    private static TypeVariable<?> d(Type type) {
        if (type instanceof TypeVariable) {
            return (TypeVariable) type;
        }
        if (type instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) type;
            if (wildcardType.getLowerBounds().length != 0) {
                return null;
            }
            Type[] upperBounds = wildcardType.getUpperBounds();
            if (upperBounds.length == 1) {
                return d(upperBounds[0]);
            }
        }
        return null;
    }

    public static j0 e(Method method, ro.k kVar, hp.p pVar, j0 j0Var) {
        hp.o oVarA = a(method, kVar, j0Var);
        return oVarA == null ? j0Var : new j0.a(pVar, oVarA);
    }

    private static boolean f(j0 j0Var, ro.k kVar, Type type) {
        if (!kVar.O(j0Var.a(type).q())) {
            return false;
        }
        ParameterizedType parameterizedTypeC = c(type);
        if (parameterizedTypeC == null || !Objects.equals(kVar.q(), parameterizedTypeC.getRawType())) {
            return true;
        }
        Type[] actualTypeArguments = parameterizedTypeC.getActualTypeArguments();
        hp.o oVarJ = kVar.j();
        if (oVarJ.p() != actualTypeArguments.length) {
            return false;
        }
        for (int i11 = 0; i11 < oVarJ.p(); i11++) {
            if (!f(j0Var, oVarJ.k(i11), actualTypeArguments[i11])) {
                return false;
            }
        }
        return true;
    }

    private static boolean g(j0 j0Var, ro.k kVar, Type[] typeArr) {
        for (Type type : typeArr) {
            if (!f(j0Var, kVar, type)) {
                return false;
            }
        }
        return true;
    }
}
