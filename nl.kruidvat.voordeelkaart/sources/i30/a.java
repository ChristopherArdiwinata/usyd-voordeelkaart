package i30;

import i30.a;
import i30.b;
import i30.c;

/* JADX INFO: compiled from: AbstractAsyncStub.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a<S extends a<S>> extends b<S> {
    protected a(c30.b bVar, io.grpc.b bVar2) {
        super(bVar, bVar2);
    }

    public static <T extends b<T>> T e(b.a<T> aVar, c30.b bVar) {
        return (T) f(aVar, bVar, io.grpc.b.f38631k);
    }

    public static <T extends b<T>> T f(b.a<T> aVar, c30.b bVar, io.grpc.b bVar2) {
        return (T) aVar.a(bVar, bVar2.q(c.f36547c, c.a.ASYNC));
    }
}
