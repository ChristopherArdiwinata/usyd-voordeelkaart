package g50;

import java.util.Iterator;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import m40.p;
import q40.h;

/* JADX INFO: compiled from: LazyJavaAnnotations.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class g implements q40.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f31288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k50.d f31289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f31290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final j60.h<k50.a, q40.c> f31291d;

    public g(k c11, k50.d annotationOwner, boolean z11) {
        s.i(c11, "c");
        s.i(annotationOwner, "annotationOwner");
        this.f31288a = c11;
        this.f31289b = annotationOwner;
        this.f31290c = z11;
        this.f31291d = c11.a().u().i(new f(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q40.c c(g gVar, k50.a annotation) {
        s.i(annotation, "annotation");
        return e50.d.f24955a.e(annotation, gVar.f31288a, gVar.f31290c);
    }

    @Override // q40.h
    public boolean isEmpty() {
        return this.f31289b.getAnnotations().isEmpty() && !this.f31289b.C();
    }

    @Override // java.lang.Iterable
    public Iterator<q40.c> iterator() {
        return w60.k.I(w60.k.V(w60.k.R(u.e0(this.f31289b.getAnnotations()), this.f31291d), e50.d.f24955a.a(p.a.f49307y, this.f31289b, this.f31288a))).iterator();
    }

    @Override // q40.h
    public q40.c k(t50.c fqName) {
        q40.c cVarInvoke;
        s.i(fqName, "fqName");
        k50.a aVarK = this.f31289b.k(fqName);
        return (aVarK == null || (cVarInvoke = this.f31291d.invoke(aVarK)) == null) ? e50.d.f24955a.a(fqName, this.f31289b, this.f31288a) : cVarInvoke;
    }

    @Override // q40.h
    public /* bridge */ boolean v0(t50.c cVar) {
        return h.b.b(this, cVar);
    }

    public /* synthetic */ g(k kVar, k50.d dVar, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(kVar, dVar, (i11 & 4) != 0 ? false : z11);
    }
}
