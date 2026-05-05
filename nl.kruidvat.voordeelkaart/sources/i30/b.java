package i30;

import ct.o;
import i30.b;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: AbstractStub.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b<S extends b<S>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c30.b f36543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.grpc.b f36544b;

    /* JADX INFO: compiled from: AbstractStub.java */
    public interface a<T extends b<T>> {
        T a(c30.b bVar, io.grpc.b bVar2);
    }

    protected b(c30.b bVar, io.grpc.b bVar2) {
        this.f36543a = (c30.b) o.o(bVar, "channel");
        this.f36544b = (io.grpc.b) o.o(bVar2, "callOptions");
    }

    protected abstract S a(c30.b bVar, io.grpc.b bVar2);

    public final io.grpc.b b() {
        return this.f36544b;
    }

    public final S c(c30.a aVar) {
        return (S) a(this.f36543a, this.f36544b.l(aVar));
    }

    public final S d(Executor executor) {
        return (S) a(this.f36543a, this.f36544b.n(executor));
    }
}
