package d4;

import c4.e;
import com.adyen.threeds2.R;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: SmallPersistentVector.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010*\n\u0002\b\u000b\b\u0001\u0018\u0000 +*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001-B\u0017\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00160\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u001bJ\u001d\u0010\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u001a\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0001\u0010\u001cJ\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\t2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\t2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\"\u0010!J\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000#2\u0006\u0010\u001a\u001a\u00020\tH\u0016¢\u0006\u0004\b$\u0010%J\u0018\u0010&\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00020\tH\u0096\u0002¢\u0006\u0004\b&\u0010'J%\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b(\u0010\u001bR\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\n\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006."}, d2 = {"Ld4/l;", "E", "Lc4/c;", "Ld4/c;", "", "", "buffer", "<init>", "([Ljava/lang/Object;)V", "", "size", "j", "(I)[Ljava/lang/Object;", "element", "Lc4/e;", "add", "(Ljava/lang/Object;)Lc4/e;", "", "elements", "addAll", "(Ljava/util/Collection;)Lc4/e;", "Lkotlin/Function1;", "", "predicate", "C0", "(Lz30/l;)Lc4/e;", "index", "(ILjava/lang/Object;)Lc4/e;", "(I)Lc4/e;", "Lc4/e$a;", "builder", "()Lc4/e$a;", "indexOf", "(Ljava/lang/Object;)I", "lastIndexOf", "", "listIterator", "(I)Ljava/util/ListIterator;", "get", "(I)Ljava/lang/Object;", "set", "b", "[Ljava/lang/Object;", "c", "()I", "a", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l<E> extends c<E> implements c4.c<E> {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f23069d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final l f23070e = new l(new Object[0]);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Object[] buffer;

    /* JADX INFO: renamed from: d4.l$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SmallPersistentVector.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Ld4/l$a;", "", "<init>", "()V", "Ld4/l;", "", "EMPTY", "Ld4/l;", "a", "()Ld4/l;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final l a() {
            return l.f23070e;
        }

        private Companion() {
        }
    }

    public l(Object[] objArr) {
        this.buffer = objArr;
        g4.a.a(objArr.length <= 32);
    }

    private final Object[] j(int size) {
        return new Object[size];
    }

    @Override // c4.e
    public c4.e<E> C0(z30.l<? super E, Boolean> predicate) {
        Object[] objArrCopyOf = this.buffer;
        int size = size();
        int size2 = size();
        boolean z11 = false;
        for (int i11 = 0; i11 < size2; i11++) {
            Object obj = this.buffer[i11];
            if (predicate.invoke(obj).booleanValue()) {
                if (!z11) {
                    Object[] objArr = this.buffer;
                    objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                    s.h(objArrCopyOf, "copyOf(...)");
                    z11 = true;
                    size = i11;
                }
            } else if (z11) {
                objArrCopyOf[size] = obj;
                size++;
            }
        }
        return size == size() ? this : size == 0 ? f23070e : new l(kotlin.collections.n.v(objArrCopyOf, 0, size));
    }

    @Override // c4.e
    public c4.e<E> E(int index) {
        g4.d.a(index, size());
        if (size() == 1) {
            return f23070e;
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.buffer, size() - 1);
        s.h(objArrCopyOf, "copyOf(...)");
        kotlin.collections.n.n(this.buffer, objArrCopyOf, index, index + 1, size());
        return new l(objArrCopyOf);
    }

    @Override // java.util.Collection, java.util.List, c4.e
    public c4.e<E> add(E element) {
        if (size() >= 32) {
            return new f(this.buffer, n.c(element), size() + 1, 0);
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.buffer, size() + 1);
        s.h(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[size()] = element;
        return new l(objArrCopyOf);
    }

    @Override // d4.c, java.util.Collection, java.util.List, c4.e
    public c4.e<E> addAll(Collection<? extends E> elements) {
        if (size() + elements.size() > 32) {
            e.a<E> aVarBuilder = builder();
            aVarBuilder.addAll(elements);
            return aVarBuilder.build();
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.buffer, size() + elements.size());
        s.h(objArrCopyOf, "copyOf(...)");
        int size = size();
        Iterator<? extends E> it = elements.iterator();
        while (it.hasNext()) {
            objArrCopyOf[size] = it.next();
            size++;
        }
        return new l(objArrCopyOf);
    }

    @Override // c4.e
    public e.a<E> builder() {
        return new h(this, null, this.buffer, 0);
    }

    @Override // kotlin.collections.b
    /* JADX INFO: renamed from: c */
    public int getSize() {
        return this.buffer.length;
    }

    @Override // kotlin.collections.d, java.util.List
    public E get(int index) {
        g4.d.a(index, size());
        return (E) this.buffer[index];
    }

    @Override // kotlin.collections.d, java.util.List
    public int indexOf(Object element) {
        return kotlin.collections.n.y0(this.buffer, element);
    }

    @Override // kotlin.collections.d, java.util.List
    public int lastIndexOf(Object element) {
        return kotlin.collections.n.M0(this.buffer, element);
    }

    @Override // kotlin.collections.d, java.util.List
    public ListIterator<E> listIterator(int index) {
        g4.d.b(index, size());
        return new d(this.buffer, index, size());
    }

    @Override // kotlin.collections.d, java.util.List, c4.e
    public c4.e<E> set(int index, E element) {
        g4.d.a(index, size());
        Object[] objArr = this.buffer;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        s.h(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[index] = element;
        return new l(objArrCopyOf);
    }

    @Override // java.util.List, c4.e
    public c4.e<E> add(int index, E element) {
        g4.d.b(index, size());
        if (index == size()) {
            return add((Object) element);
        }
        if (size() < 32) {
            Object[] objArrJ = j(size() + 1);
            kotlin.collections.n.s(this.buffer, objArrJ, 0, 0, index, 6, null);
            kotlin.collections.n.n(this.buffer, objArrJ, index + 1, index, size());
            objArrJ[index] = element;
            return new l(objArrJ);
        }
        Object[] objArr = this.buffer;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        s.h(objArrCopyOf, "copyOf(...)");
        kotlin.collections.n.n(this.buffer, objArrCopyOf, index + 1, index, size() - 1);
        objArrCopyOf[index] = element;
        return new f(objArrCopyOf, n.c(this.buffer[31]), size() + 1, 0);
    }
}
