package i60;

import java.util.Iterator;
import java.util.List;
import q40.h;

/* JADX INFO: compiled from: DeserializedAnnotations.kt */
/* JADX INFO: loaded from: classes5.dex */
public class a implements q40.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final /* synthetic */ g40.l<Object>[] f36711b = {kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(a.class, "annotations", "getAnnotations()Ljava/util/List;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j60.i f36712a;

    public a(j60.n storageManager, z30.a<? extends List<? extends q40.c>> compute) {
        kotlin.jvm.internal.s.i(storageManager, "storageManager");
        kotlin.jvm.internal.s.i(compute, "compute");
        this.f36712a = storageManager.f(compute);
    }

    private final List<q40.c> b() {
        return (List) j60.m.a(this.f36712a, this, f36711b[0]);
    }

    @Override // q40.h
    public boolean isEmpty() {
        return b().isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator<q40.c> iterator() {
        return b().iterator();
    }

    @Override // q40.h
    public /* bridge */ q40.c k(t50.c cVar) {
        return h.b.a(this, cVar);
    }

    @Override // q40.h
    public /* bridge */ boolean v0(t50.c cVar) {
        return h.b.b(this, cVar);
    }
}
