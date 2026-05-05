package w60;

import com.adyen.threeds2.R;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: Sequences.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u001a#\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a-\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0005\"\u00028\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\t\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0019\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\f\u0010\r\u001a)\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001aE\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0010*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a#\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0015\u0010\u000f\u001a-\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0000*\u00020\u00162\u000e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0017¢\u0006\u0004\b\u0019\u0010\u001a\u001a?\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0000*\u00020\u00162\b\u0010\u001b\u001a\u0004\u0018\u00018\u00002\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0011H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001aC\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0000*\u00020\u00162\u000e\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00172\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0011¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"T", "", "Lw60/h;", "g", "(Ljava/util/Iterator;)Lw60/h;", "", "elements", "t", "([Ljava/lang/Object;)Lw60/h;", "element", "s", "(Ljava/lang/Object;)Lw60/h;", "i", "()Lw60/h;", "j", "(Lw60/h;)Lw60/h;", "R", "Lkotlin/Function1;", "iterator", "k", "(Lw60/h;Lz30/l;)Lw60/h;", "h", "", "Lkotlin/Function0;", "nextFunction", "o", "(Lz30/a;)Lw60/h;", "seed", "n", "(Ljava/lang/Object;Lz30/l;)Lw60/h;", "seedFunction", "p", "(Lz30/a;Lz30/l;)Lw60/h;", "kotlin-stdlib"}, k = 5, mv = {2, 3, 0}, xi = 49, xs = "kotlin/sequences/SequencesKt")
public class r extends m {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Sequences.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"w60/r$a", "Lw60/h;", "", "iterator", "()Ljava/util/Iterator;", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a<T> implements h<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterator f83235a;

        public a(Iterator it) {
            this.f83235a = it;
        }

        @Override // w60.h
        public Iterator<T> iterator() {
            return this.f83235a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Sequences.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"w60/r$b", "Lw60/h;", "", "iterator", "()Ljava/util/Iterator;", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b<T> implements h<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f83236a;

        public b(Object obj) {
            this.f83236a = obj;
        }

        @Override // w60.h
        public Iterator<T> iterator() {
            return new c(this.f83236a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Sequences.kt */
    @Metadata(d1 = {"\u0000\u0015\n\u0000\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0010\u0010\u0002\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\t\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"w60/r$c", "", "next", "()Ljava/lang/Object;", "", "hasNext", "()Z", "a", "Z", "_hasNext", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c<T> implements Iterator<T>, a40.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private boolean _hasNext = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ T f83238b;

        c(T t11) {
            this.f83238b = t11;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this._hasNext;
        }

        @Override // java.util.Iterator
        public T next() {
            if (!this._hasNext) {
                throw new NoSuchElementException();
            }
            this._hasNext = false;
            return this.f83238b;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public static <T> h<T> g(Iterator<? extends T> it) {
        kotlin.jvm.internal.s.i(it, "<this>");
        return h(new a(it));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> h<T> h(h<? extends T> hVar) {
        kotlin.jvm.internal.s.i(hVar, "<this>");
        return hVar instanceof w60.a ? hVar : new w60.a(hVar);
    }

    public static <T> h<T> i() {
        return d.f83208a;
    }

    public static final <T> h<T> j(h<? extends h<? extends T>> hVar) {
        kotlin.jvm.internal.s.i(hVar, "<this>");
        return k(hVar, new z30.l() { // from class: w60.p
            @Override // z30.l
            public final Object invoke(Object obj) {
                return r.l((h) obj);
            }
        });
    }

    private static final <T, R> h<R> k(h<? extends T> hVar, z30.l<? super T, ? extends Iterator<? extends R>> lVar) {
        return hVar instanceof z ? ((z) hVar).d(lVar) : new f(hVar, new z30.l() { // from class: w60.q
            @Override // z30.l
            public final Object invoke(Object obj) {
                return r.m(obj);
            }
        }, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterator l(h it) {
        kotlin.jvm.internal.s.i(it, "it");
        return it.iterator();
    }

    public static <T> h<T> n(final T t11, z30.l<? super T, ? extends T> nextFunction) {
        kotlin.jvm.internal.s.i(nextFunction, "nextFunction");
        return t11 == null ? d.f83208a : new g(new z30.a() { // from class: w60.n
            @Override // z30.a
            public final Object invoke() {
                return r.r(t11);
            }
        }, nextFunction);
    }

    public static <T> h<T> o(final z30.a<? extends T> nextFunction) {
        kotlin.jvm.internal.s.i(nextFunction, "nextFunction");
        return h(new g(nextFunction, new z30.l() { // from class: w60.o
            @Override // z30.l
            public final Object invoke(Object obj) {
                return r.q(nextFunction, obj);
            }
        }));
    }

    public static <T> h<T> p(z30.a<? extends T> seedFunction, z30.l<? super T, ? extends T> nextFunction) {
        kotlin.jvm.internal.s.i(seedFunction, "seedFunction");
        kotlin.jvm.internal.s.i(nextFunction, "nextFunction");
        return new g(seedFunction, nextFunction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object q(z30.a aVar, Object it) {
        kotlin.jvm.internal.s.i(it, "it");
        return aVar.invoke();
    }

    public static final <T> h<T> s(T t11) {
        return new b(t11);
    }

    public static <T> h<T> t(T... elements) {
        kotlin.jvm.internal.s.i(elements, "elements");
        return kotlin.collections.n.Y(elements);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object m(Object obj) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object r(Object obj) {
        return obj;
    }
}
