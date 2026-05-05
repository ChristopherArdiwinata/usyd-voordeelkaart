package aj0;

import java.lang.ref.SoftReference;
import java.util.ArrayDeque;
import java.util.function.Supplier;

/* JADX INFO: compiled from: SoftPool.java */
/* JADX INFO: loaded from: classes6.dex */
public class n<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ThreadLocal<SoftReference<ArrayDeque<T>>> f2378a = new m(new Supplier() { // from class: aj0.l
        @Override // java.util.function.Supplier
        public final Object get() {
            return n.a();
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Supplier<T> f2379b;

    public n(Supplier<T> supplier) {
        this.f2379b = supplier;
    }

    public static /* synthetic */ SoftReference a() {
        return new SoftReference(new ArrayDeque());
    }

    public T b() {
        ArrayDeque<T> arrayDequeC = c();
        return !arrayDequeC.isEmpty() ? arrayDequeC.pop() : this.f2379b.get();
    }

    ArrayDeque<T> c() {
        ArrayDeque<T> arrayDeque = this.f2378a.get().get();
        if (arrayDeque != null) {
            return arrayDeque;
        }
        ArrayDeque<T> arrayDeque2 = new ArrayDeque<>();
        this.f2378a.set(new SoftReference<>(arrayDeque2));
        return arrayDeque2;
    }

    public void d(T t11) {
        ArrayDeque<T> arrayDequeC = c();
        if (arrayDequeC.size() < 12) {
            arrayDequeC.push(t11);
        }
    }
}
