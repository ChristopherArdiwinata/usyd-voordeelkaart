package en;

import com.adyen.threeds2.R;
import en.c;
import java.util.AbstractQueue;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ListenableQueue.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010)\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u0015B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u0004\u0018\u00018\u0000H\u0017¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0014\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u0014\u0010\u0013R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u0006R \u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Len/c;", "E", "Ljava/util/AbstractQueue;", "Ljava/util/Queue;", "delegate", "<init>", "(Ljava/util/Queue;)V", "Len/c$a;", "listener", "g", "(Len/c$a;)Len/c;", "", "iterator", "()Ljava/util/Iterator;", "e", "", "offer", "(Ljava/lang/Object;)Z", "poll", "()Ljava/lang/Object;", "peek", "a", "Ljava/util/Queue;", "getDelegate", "()Ljava/util/Queue;", "setDelegate", "", "b", "Ljava/util/List;", "listeners", "", "c", "()I", "size", "discovery-android-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c<E> extends AbstractQueue<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Queue<E> delegate;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<a<E>> listeners;

    /* JADX INFO: compiled from: ListenableQueue.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00028\u0001H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00018\u0001H&¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Len/c$a;", "E", "", "element", "Ll30/j0;", "b", "(Ljava/lang/Object;)V", "a", "discovery-android-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public interface a<E> {
        void a(E element);

        void b(E element);
    }

    public c(Queue<E> delegate) {
        s.i(delegate, "delegate");
        this.delegate = delegate;
        this.listeners = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(Object obj, a listener) {
        s.i(listener, "listener");
        listener.b(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(Object obj, a listener) {
        s.i(listener, "listener");
        listener.a(obj);
    }

    public int c() {
        return this.delegate.size();
    }

    public final c<E> g(a<E> listener) {
        s.i(listener, "listener");
        this.listeners.add(listener);
        return this;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return this.delegate.iterator();
    }

    @Override // java.util.Queue
    public boolean offer(final E e11) {
        if (this.delegate.size() != 0) {
            return this.delegate.offer(e11);
        }
        if (!this.delegate.offer(e11)) {
            return false;
        }
        this.listeners.forEach(new Consumer() { // from class: en.b
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                c.d(e11, (c.a) obj);
            }
        });
        return true;
    }

    @Override // java.util.Queue
    public E peek() {
        return this.delegate.peek();
    }

    @Override // java.util.Queue
    public E poll() {
        final E ePoll = this.delegate.poll();
        if (this.delegate.size() > 0) {
            this.listeners.forEach(new Consumer() { // from class: en.a
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    c.f(ePoll, (c.a) obj);
                }
            });
        }
        return ePoll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final /* bridge */ int size() {
        return c();
    }
}
