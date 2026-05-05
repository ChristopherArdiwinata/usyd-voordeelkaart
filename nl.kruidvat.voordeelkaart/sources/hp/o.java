package hp;

import java.io.Serializable;
import java.lang.reflect.TypeVariable;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: TypeBindings.java */
/* JADX INFO: loaded from: classes4.dex */
public class o implements Serializable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String[] f35590e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ro.k[] f35591f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final o f35592g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String[] f35593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ro.k[] f35594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String[] f35595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f35596d;

    /* JADX INFO: compiled from: TypeBindings.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<?> f35597a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ro.k[] f35598b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f35599c;

        public a(Class<?> cls, ro.k[] kVarArr, int i11) {
            this.f35597a = cls;
            this.f35598b = kVarArr;
            this.f35599c = (cls.hashCode() * 31) + i11;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || obj.getClass() != a.class) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f35599c == aVar.f35599c && this.f35597a == aVar.f35597a) {
                ro.k[] kVarArr = aVar.f35598b;
                int length = this.f35598b.length;
                if (length == kVarArr.length) {
                    for (int i11 = 0; i11 < length; i11++) {
                        if (!this.f35598b[i11].equals(kVarArr[i11])) {
                            return false;
                        }
                    }
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return this.f35599c;
        }

        public String toString() {
            return this.f35597a.getName() + "<>";
        }
    }

    /* JADX INFO: compiled from: TypeBindings.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final TypeVariable<?>[] f35600a = AbstractList.class.getTypeParameters();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final TypeVariable<?>[] f35601b = Collection.class.getTypeParameters();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final TypeVariable<?>[] f35602c = Iterable.class.getTypeParameters();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final TypeVariable<?>[] f35603d = List.class.getTypeParameters();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final TypeVariable<?>[] f35604e = ArrayList.class.getTypeParameters();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final TypeVariable<?>[] f35605f = Map.class.getTypeParameters();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final TypeVariable<?>[] f35606g = HashMap.class.getTypeParameters();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final TypeVariable<?>[] f35607h = LinkedHashMap.class.getTypeParameters();

        public static TypeVariable<?>[] a(Class<?> cls) {
            return cls == Collection.class ? f35601b : cls == List.class ? f35603d : cls == ArrayList.class ? f35604e : cls == AbstractList.class ? f35600a : cls == Iterable.class ? f35602c : cls.getTypeParameters();
        }

        public static TypeVariable<?>[] b(Class<?> cls) {
            return cls == Map.class ? f35605f : cls == HashMap.class ? f35606g : cls == LinkedHashMap.class ? f35607h : cls.getTypeParameters();
        }
    }

    static {
        String[] strArr = new String[0];
        f35590e = strArr;
        ro.k[] kVarArr = new ro.k[0];
        f35591f = kVarArr;
        f35592g = new o(strArr, kVarArr, null);
    }

    private o(String[] strArr, ro.k[] kVarArr, String[] strArr2) {
        strArr = strArr == null ? f35590e : strArr;
        this.f35593a = strArr;
        kVarArr = kVarArr == null ? f35591f : kVarArr;
        this.f35594b = kVarArr;
        if (strArr.length == kVarArr.length) {
            this.f35595c = strArr2;
            this.f35596d = Arrays.hashCode(kVarArr);
            return;
        }
        throw new IllegalArgumentException("Mismatching names (" + strArr.length + "), types (" + kVarArr.length + ")");
    }

    public static o b(Class<?> cls, List<ro.k> list) {
        return e(cls, (list == null || list.isEmpty()) ? f35591f : (ro.k[]) list.toArray(f35591f));
    }

    public static o c(Class<?> cls, ro.k kVar) {
        TypeVariable<?>[] typeVariableArrA = b.a(cls);
        int length = typeVariableArrA == null ? 0 : typeVariableArrA.length;
        if (length == 1) {
            return new o(new String[]{typeVariableArrA[0].getName()}, new ro.k[]{kVar}, null);
        }
        throw new IllegalArgumentException("Cannot create TypeBindings for class " + cls.getName() + " with 1 type parameter: class expects " + length);
    }

    public static o d(Class<?> cls, ro.k kVar, ro.k kVar2) {
        TypeVariable<?>[] typeVariableArrB = b.b(cls);
        int length = typeVariableArrB == null ? 0 : typeVariableArrB.length;
        if (length == 2) {
            return new o(new String[]{typeVariableArrB[0].getName(), typeVariableArrB[1].getName()}, new ro.k[]{kVar, kVar2}, null);
        }
        throw new IllegalArgumentException("Cannot create TypeBindings for class " + cls.getName() + " with 2 type parameters: class expects " + length);
    }

    public static o e(Class<?> cls, ro.k[] kVarArr) {
        String[] strArr;
        if (kVarArr == null) {
            kVarArr = f35591f;
        } else {
            int length = kVarArr.length;
            if (length == 1) {
                return c(cls, kVarArr[0]);
            }
            if (length == 2) {
                return d(cls, kVarArr[0], kVarArr[1]);
            }
        }
        TypeVariable<Class<?>>[] typeParameters = cls.getTypeParameters();
        if (typeParameters == null || typeParameters.length == 0) {
            strArr = f35590e;
        } else {
            int length2 = typeParameters.length;
            strArr = new String[length2];
            for (int i11 = 0; i11 < length2; i11++) {
                strArr[i11] = typeParameters[i11].getName();
            }
        }
        if (strArr.length == kVarArr.length) {
            return new o(strArr, kVarArr, null);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Cannot create TypeBindings for class ");
        sb2.append(cls.getName());
        sb2.append(" with ");
        sb2.append(kVarArr.length);
        sb2.append(" type parameter");
        sb2.append(kVarArr.length == 1 ? "" : "s");
        sb2.append(": class expects ");
        sb2.append(strArr.length);
        throw new IllegalArgumentException(sb2.toString());
    }

    public static o f(List<String> list, List<ro.k> list2) {
        return (list == null || list.isEmpty() || list2 == null || list2.isEmpty()) ? f35592g : new o((String[]) list.toArray(f35590e), (ro.k[]) list2.toArray(f35591f), null);
    }

    public static o g(Class<?> cls, ro.k kVar) {
        TypeVariable<Class<?>>[] typeParameters = cls.getTypeParameters();
        int length = typeParameters == null ? 0 : typeParameters.length;
        if (length == 0) {
            return f35592g;
        }
        if (length == 1) {
            return new o(new String[]{typeParameters[0].getName()}, new ro.k[]{kVar}, null);
        }
        throw new IllegalArgumentException("Cannot create TypeBindings for class " + cls.getName() + " with 1 type parameter: class expects " + length);
    }

    public static o h(Class<?> cls, ro.k[] kVarArr) {
        TypeVariable<Class<?>>[] typeParameters = cls.getTypeParameters();
        if (typeParameters == null || typeParameters.length == 0) {
            return f35592g;
        }
        if (kVarArr == null) {
            kVarArr = f35591f;
        }
        int length = typeParameters.length;
        String[] strArr = new String[length];
        for (int i11 = 0; i11 < length; i11++) {
            strArr[i11] = typeParameters[i11].getName();
        }
        if (length == kVarArr.length) {
            return new o(strArr, kVarArr, null);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Cannot create TypeBindings for class ");
        sb2.append(cls.getName());
        sb2.append(" with ");
        sb2.append(kVarArr.length);
        sb2.append(" type parameter");
        sb2.append(kVarArr.length == 1 ? "" : "s");
        sb2.append(": class expects ");
        sb2.append(length);
        throw new IllegalArgumentException(sb2.toString());
    }

    public static o i() {
        return f35592g;
    }

    private boolean n() {
        for (ro.k kVar : this.f35594b) {
            if (kVar instanceof f) {
                return true;
            }
        }
        return false;
    }

    public Object a(Class<?> cls) {
        if (n()) {
            return null;
        }
        return new a(cls, this.f35594b, this.f35596d);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!ip.h.H(obj, getClass())) {
            return false;
        }
        o oVar = (o) obj;
        return this.f35596d == oVar.f35596d && Arrays.equals(this.f35594b, oVar.f35594b);
    }

    public int hashCode() {
        return this.f35596d;
    }

    public ro.k j(String str) {
        ro.k kVarC0;
        int length = this.f35593a.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (str.equals(this.f35593a[i11])) {
                ro.k kVar = this.f35594b[i11];
                return (!(kVar instanceof l) || (kVarC0 = ((l) kVar).c0()) == null) ? kVar : kVarC0;
            }
        }
        return null;
    }

    public ro.k k(int i11) {
        if (i11 < 0) {
            return null;
        }
        ro.k[] kVarArr = this.f35594b;
        if (i11 >= kVarArr.length) {
            return null;
        }
        return kVarArr[i11];
    }

    public List<ro.k> l() {
        ro.k[] kVarArr = this.f35594b;
        return kVarArr.length == 0 ? Collections.EMPTY_LIST : Arrays.asList(kVarArr);
    }

    public boolean m(String str) {
        String[] strArr = this.f35595c;
        if (strArr == null) {
            return false;
        }
        int length = strArr.length;
        do {
            length--;
            if (length < 0) {
                return false;
            }
        } while (!str.equals(this.f35595c[length]));
        return true;
    }

    public boolean o() {
        return this.f35594b.length == 0;
    }

    public int p() {
        return this.f35594b.length;
    }

    protected ro.k[] q() {
        return this.f35594b;
    }

    public o r(String str) {
        String[] strArr = this.f35595c;
        int length = strArr == null ? 0 : strArr.length;
        String[] strArr2 = length == 0 ? new String[1] : (String[]) Arrays.copyOf(strArr, length + 1);
        strArr2[length] = str;
        return new o(this.f35593a, this.f35594b, strArr2);
    }

    public String toString() {
        if (this.f35594b.length == 0) {
            return "<>";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('<');
        int length = this.f35594b.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (i11 > 0) {
                sb2.append(',');
            }
            sb2.append(this.f35594b[i11].m());
        }
        sb2.append('>');
        return sb2.toString();
    }
}
