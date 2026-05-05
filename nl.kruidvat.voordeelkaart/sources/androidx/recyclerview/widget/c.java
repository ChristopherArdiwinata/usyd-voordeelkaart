package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.h;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: AsyncDifferConfig.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f8228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final Executor f8229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final h.f<T> f8230c;

    /* JADX INFO: compiled from: AsyncDifferConfig.java */
    public static final class a<T> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Object f8231d = new Object();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static Executor f8232e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Executor f8233a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Executor f8234b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final h.f<T> f8235c;

        public a(@NonNull h.f<T> fVar) {
            this.f8235c = fVar;
        }

        @NonNull
        public c<T> a() {
            if (this.f8234b == null) {
                synchronized (f8231d) {
                    try {
                        if (f8232e == null) {
                            f8232e = Executors.newFixedThreadPool(2);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                this.f8234b = f8232e;
            }
            return new c<>(this.f8233a, this.f8234b, this.f8235c);
        }
    }

    c(Executor executor, @NonNull Executor executor2, @NonNull h.f<T> fVar) {
        this.f8228a = executor;
        this.f8229b = executor2;
        this.f8230c = fVar;
    }

    @NonNull
    public Executor a() {
        return this.f8229b;
    }

    @NonNull
    public h.f<T> b() {
        return this.f8230c;
    }

    public Executor c() {
        return this.f8228a;
    }
}
