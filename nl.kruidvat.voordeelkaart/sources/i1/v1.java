package i1;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Observable.java */
/* JADX INFO: loaded from: classes.dex */
public interface v1<T> {

    /* JADX INFO: compiled from: Observable.java */
    public interface a<T> {
        void a(T t11);

        void onError(Throwable th2);
    }

    void a(Executor executor, a<? super T> aVar);

    com.google.common.util.concurrent.f<T> b();

    void c(a<? super T> aVar);
}
