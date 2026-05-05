package mu;

import androidx.annotation.NonNull;
import java.lang.annotation.Annotation;

/* JADX INFO: compiled from: Qualified.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<? extends Annotation> f50025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<T> f50026b;

    /* JADX INFO: compiled from: Qualified.java */
    private @interface a {
    }

    public a0(Class<? extends Annotation> cls, Class<T> cls2) {
        this.f50025a = cls;
        this.f50026b = cls2;
    }

    @NonNull
    public static <T> a0<T> a(Class<? extends Annotation> cls, Class<T> cls2) {
        return new a0<>(cls, cls2);
    }

    @NonNull
    public static <T> a0<T> b(Class<T> cls) {
        return new a0<>(a.class, cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a0.class != obj.getClass()) {
            return false;
        }
        a0 a0Var = (a0) obj;
        if (this.f50026b.equals(a0Var.f50026b)) {
            return this.f50025a.equals(a0Var.f50025a);
        }
        return false;
    }

    public int hashCode() {
        return (this.f50026b.hashCode() * 31) + this.f50025a.hashCode();
    }

    public String toString() {
        if (this.f50025a == a.class) {
            return this.f50026b.getName();
        }
        return "@" + this.f50025a.getName() + " " + this.f50026b.getName();
    }
}
