package yo;

import yo.b;

/* JADX INFO: compiled from: AnnotatedAndMetadata.java */
/* JADX INFO: loaded from: classes4.dex */
public class c<A extends b, M> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f90912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final M f90913b;

    public c(A a11, M m11) {
        this.f90912a = a11;
        this.f90913b = m11;
    }

    public static <A extends b, M> c<A, M> a(A a11, M m11) {
        return new c<>(a11, m11);
    }
}
