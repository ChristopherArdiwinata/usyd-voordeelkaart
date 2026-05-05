package yo;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;

/* JADX INFO: compiled from: Annotated.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b {
    protected b() {
    }

    public abstract AnnotatedElement b();

    public abstract <A extends Annotation> A c(Class<A> cls);

    public abstract String d();

    public abstract Class<?> e();

    public abstract boolean equals(Object obj);

    public abstract ro.k f();

    public abstract boolean g(Class<?> cls);

    public abstract boolean h(Class<? extends Annotation>[] clsArr);

    public abstract int hashCode();

    public abstract String toString();
}
