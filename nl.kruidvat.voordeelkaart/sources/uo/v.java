package uo;

/* JADX INFO: compiled from: UnresolvedId.java */
/* JADX INFO: loaded from: classes4.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f76460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.fasterxml.jackson.core.f f76461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Class<?> f76462c;

    public v(Object obj, Class<?> cls, com.fasterxml.jackson.core.f fVar) {
        this.f76460a = obj;
        this.f76462c = cls;
        this.f76461b = fVar;
    }

    public String toString() {
        return String.format("Object id [%s] (for %s) at %s", this.f76460a, ip.h.Y(this.f76462c), this.f76461b);
    }
}
