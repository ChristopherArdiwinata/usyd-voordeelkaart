package i1;

import androidx.core.util.Consumer;
import i1.v1;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: QuirkSettingsHolder.java */
/* JADX INFO: loaded from: classes.dex */
public final class b2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a2 f35846b = a2.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final b2 f35847c = new b2();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t1<a2> f35848a = t1.h(f35846b);

    /* JADX INFO: compiled from: QuirkSettingsHolder.java */
    private static class a<T> implements v1.a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Consumer<T> f35849a;

        a(Consumer<T> consumer) {
            this.f35849a = consumer;
        }

        @Override // i1.v1.a
        public void a(T t11) {
            this.f35849a.accept(t11);
        }

        @Override // i1.v1.a
        public void onError(Throwable th2) {
            b1.y0.d("ObserverToConsumerAdapter", "Unexpected error in Observable", th2);
        }
    }

    public static b2 b() {
        return f35847c;
    }

    public a2 a() {
        try {
            return this.f35848a.b().get();
        } catch (InterruptedException | ExecutionException e11) {
            throw new AssertionError("Unexpected error in QuirkSettings StateObservable", e11);
        }
    }

    public void c(Executor executor, Consumer<a2> consumer) {
        this.f35848a.a(executor, new a(consumer));
    }

    public void d(a2 a2Var) {
        this.f35848a.g(a2Var);
    }
}
