package mu;

import androidx.annotation.NonNull;
import yv.a;

/* JADX INFO: compiled from: OptionalProvider.java */
/* JADX INFO: loaded from: classes4.dex */
class y<T> implements yv.b<T>, yv.a<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final a.InterfaceC1333a<Object> f50096c = new a.InterfaceC1333a() { // from class: mu.v
        @Override // yv.a.InterfaceC1333a
        public final void a(yv.b bVar) {
            y.d(bVar);
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final yv.b<Object> f50097d = new yv.b() { // from class: mu.w
        @Override // yv.b
        public final Object get() {
            return y.b();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a.InterfaceC1333a<T> f50098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile yv.b<T> f50099b;

    private y(a.InterfaceC1333a<T> interfaceC1333a, yv.b<T> bVar) {
        this.f50098a = interfaceC1333a;
        this.f50099b = bVar;
    }

    public static /* synthetic */ Object b() {
        return null;
    }

    public static /* synthetic */ void c(a.InterfaceC1333a interfaceC1333a, a.InterfaceC1333a interfaceC1333a2, yv.b bVar) {
        interfaceC1333a.a(bVar);
        interfaceC1333a2.a(bVar);
    }

    static <T> y<T> e() {
        return new y<>(f50096c, f50097d);
    }

    static <T> y<T> f(yv.b<T> bVar) {
        return new y<>(null, bVar);
    }

    @Override // yv.a
    public void a(@NonNull final a.InterfaceC1333a<T> interfaceC1333a) {
        yv.b<T> bVar;
        yv.b<T> bVar2;
        yv.b<T> bVar3 = this.f50099b;
        yv.b<Object> bVar4 = f50097d;
        if (bVar3 != bVar4) {
            interfaceC1333a.a(bVar3);
            return;
        }
        synchronized (this) {
            bVar = this.f50099b;
            if (bVar != bVar4) {
                bVar2 = bVar;
            } else {
                final a.InterfaceC1333a<T> interfaceC1333a2 = this.f50098a;
                this.f50098a = new a.InterfaceC1333a() { // from class: mu.x
                    @Override // yv.a.InterfaceC1333a
                    public final void a(yv.b bVar5) {
                        y.c(interfaceC1333a2, interfaceC1333a, bVar5);
                    }
                };
                bVar2 = null;
            }
        }
        if (bVar2 != null) {
            interfaceC1333a.a(bVar);
        }
    }

    void g(yv.b<T> bVar) {
        a.InterfaceC1333a<T> interfaceC1333a;
        if (this.f50099b != f50097d) {
            throw new IllegalStateException("provide() can be called only once.");
        }
        synchronized (this) {
            interfaceC1333a = this.f50098a;
            this.f50098a = null;
            this.f50099b = bVar;
        }
        interfaceC1333a.a(bVar);
    }

    @Override // yv.b
    public T get() {
        return this.f50099b.get();
    }

    public static /* synthetic */ void d(yv.b bVar) {
    }
}
