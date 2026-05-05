package yo;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: MemberKey.java */
/* JADX INFO: loaded from: classes4.dex */
public final class b0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Class<?>[] f90909c = new Class[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f90910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Class<?>[] f90911b;

    public b0(Method method) {
        this(method.getName(), method.getParameterTypes());
    }

    public int a() {
        return this.f90911b.length;
    }

    public String b() {
        return this.f90910a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != b0.class) {
            return false;
        }
        b0 b0Var = (b0) obj;
        if (!this.f90910a.equals(b0Var.f90910a)) {
            return false;
        }
        Class<?>[] clsArr = b0Var.f90911b;
        int length = this.f90911b.length;
        if (clsArr.length != length) {
            return false;
        }
        for (int i11 = 0; i11 < length; i11++) {
            if (clsArr[i11] != this.f90911b[i11]) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return this.f90910a.hashCode() + this.f90911b.length;
    }

    public String toString() {
        return this.f90910a + "(" + this.f90911b.length + "-args)";
    }

    public b0(Constructor<?> constructor) {
        this("", constructor.getParameterTypes());
    }

    public b0(String str, Class<?>[] clsArr) {
        this.f90910a = str;
        this.f90911b = clsArr == null ? f90909c : clsArr;
    }
}
