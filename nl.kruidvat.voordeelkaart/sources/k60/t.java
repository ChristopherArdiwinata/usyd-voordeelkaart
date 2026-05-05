package k60;

/* JADX INFO: compiled from: AnnotationsTypeAttribute.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class t extends r1<t> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q40.h f43258a;

    public t(q40.h annotations) {
        kotlin.jvm.internal.s.i(annotations, "annotations");
        this.f43258a = annotations;
    }

    @Override // k60.r1
    public g40.d<? extends t> b() {
        return kotlin.jvm.internal.o0.c(t.class);
    }

    @Override // k60.r1
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public t a(t tVar) {
        return tVar == null ? this : new t(q40.j.a(this.f43258a, tVar.f43258a));
    }

    public final q40.h e() {
        return this.f43258a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof t) {
            return kotlin.jvm.internal.s.e(((t) obj).f43258a, this.f43258a);
        }
        return false;
    }

    @Override // k60.r1
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public t c(t tVar) {
        if (kotlin.jvm.internal.s.e(tVar, this)) {
            return this;
        }
        return null;
    }

    public int hashCode() {
        return this.f43258a.hashCode();
    }
}
