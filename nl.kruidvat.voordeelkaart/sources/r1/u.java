package r1;

import androidx.core.util.Consumer;

/* JADX INFO: compiled from: Edge.java */
/* JADX INFO: loaded from: classes.dex */
public class u<T> implements Consumer<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Consumer<T> f64389a;

    public void a(Consumer<T> consumer) {
        this.f64389a = consumer;
    }

    @Override // androidx.core.util.Consumer
    public void accept(T t11) {
        kotlin.jvm.internal.s.g(this.f64389a, "Listener is not set.");
        this.f64389a.accept(t11);
    }
}
