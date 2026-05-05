package q40;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.s;
import q40.h;

/* JADX INFO: compiled from: AnnotationsImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class i implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<c> f62449a;

    /* JADX WARN: Multi-variable type inference failed */
    public i(List<? extends c> annotations) {
        s.i(annotations, "annotations");
        this.f62449a = annotations;
    }

    @Override // q40.h
    public boolean isEmpty() {
        return this.f62449a.isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator<c> iterator() {
        return this.f62449a.iterator();
    }

    @Override // q40.h
    public /* bridge */ c k(t50.c cVar) {
        return h.b.a(this, cVar);
    }

    public String toString() {
        return this.f62449a.toString();
    }

    @Override // q40.h
    public /* bridge */ boolean v0(t50.c cVar) {
        return h.b.b(this, cVar);
    }
}
