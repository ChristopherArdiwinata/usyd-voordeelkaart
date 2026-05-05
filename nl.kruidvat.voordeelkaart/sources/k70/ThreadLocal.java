package k70;

import com.adyen.threeds2.R;
import f70.x2;
import kotlin.Metadata;
import p30.h;

/* JADX INFO: renamed from: k70.m0, reason: from toString */
/* JADX INFO: compiled from: ThreadContext.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0012\u001a\u00020\b2\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J*\u0010\u0016\u001a\u0004\u0018\u00018\u0001\"\b\b\u0001\u0010\u0015*\u00020\u00142\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001e\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lk70/m0;", "T", "Lf70/x2;", "value", "Ljava/lang/ThreadLocal;", "threadLocal", "<init>", "(Ljava/lang/Object;Ljava/lang/ThreadLocal;)V", "Lp30/h;", "context", "C0", "(Lp30/h;)Ljava/lang/Object;", "oldState", "Ll30/j0;", "r0", "(Lp30/h;Ljava/lang/Object;)V", "Lp30/h$c;", "key", "minusKey", "(Lp30/h$c;)Lp30/h;", "Lp30/h$b;", "E", "get", "(Lp30/h$c;)Lp30/h$b;", "", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/Object;", "b", "Ljava/lang/ThreadLocal;", "c", "Lp30/h$c;", "getKey", "()Lp30/h$c;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ThreadLocal<T> implements x2<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final T value;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final java.lang.ThreadLocal<T> threadLocal;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final h.c<?> key;

    public ThreadLocal(T t11, java.lang.ThreadLocal<T> threadLocal) {
        this.value = t11;
        this.threadLocal = threadLocal;
        this.key = new ThreadLocalKey(threadLocal);
    }

    @Override // f70.x2
    public T C0(p30.h context) {
        T t11 = this.threadLocal.get();
        this.threadLocal.set(this.value);
        return t11;
    }

    @Override // p30.h
    public <R> R fold(R r11, z30.p<? super R, ? super h.b, ? extends R> pVar) {
        return (R) x2.a.a(this, r11, pVar);
    }

    @Override // p30.h.b, p30.h
    public <E extends h.b> E get(h.c<E> key) {
        if (!kotlin.jvm.internal.s.e(getKey(), key)) {
            return null;
        }
        kotlin.jvm.internal.s.g(this, "null cannot be cast to non-null type E of kotlinx.coroutines.internal.ThreadLocalElement.get");
        return this;
    }

    @Override // p30.h.b
    public h.c<?> getKey() {
        return this.key;
    }

    @Override // p30.h
    public p30.h minusKey(h.c<?> key) {
        return kotlin.jvm.internal.s.e(getKey(), key) ? p30.i.f60821a : this;
    }

    @Override // p30.h
    public p30.h plus(p30.h hVar) {
        return x2.a.b(this, hVar);
    }

    @Override // f70.x2
    public void r0(p30.h context, T oldState) {
        this.threadLocal.set(oldState);
    }

    public String toString() {
        return "ThreadLocal(value=" + this.value + ", threadLocal = " + this.threadLocal + ')';
    }
}
