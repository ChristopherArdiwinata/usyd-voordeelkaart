package f2;

import com.adyen.threeds2.R;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ArraySet.jvm.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001f\n\u0002\u0010#\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0012\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u00015B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u0007J\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001a\u0010\u0010J\u0017\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001b\u0010\u0010J\u0015\u0010\u001c\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u0017J\u0015\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00010\u001d\"\u0004\b\u0001\u0010 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00010\u001d¢\u0006\u0004\b\u001e\u0010\"J\u001a\u0010$\u001a\u00020\u000e2\b\u0010#\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b$\u0010\u0010J\u000f\u0010%\u001a\u00020\u0004H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u0016\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000*H\u0096\u0002¢\u0006\u0004\b+\u0010,J\u001d\u0010/\u001a\u00020\u000e2\f\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000-H\u0016¢\u0006\u0004\b/\u00100J\u001d\u00101\u001a\u00020\u000e2\f\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000-H\u0016¢\u0006\u0004\b1\u00100J\u001d\u00102\u001a\u00020\u000e2\f\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000-H\u0016¢\u0006\u0004\b2\u00100J\u001d\u00103\u001a\u00020\u000e2\f\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000-H\u0016¢\u0006\u0004\b3\u00100R\"\u0010;\u001a\u0002048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R*\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u001d8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\f\u0010<\u001a\u0004\b=\u0010\u001f\"\u0004\b>\u0010?R\"\u0010C\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b=\u0010@\u001a\u0004\bA\u0010&\"\u0004\bB\u0010\u0007R\u0014\u0010E\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bD\u0010&¨\u0006F"}, d2 = {"Lf2/b;", "E", "", "", "", "capacity", "<init>", "(I)V", "Ll30/j0;", "clear", "()V", "minimumCapacity", "b", "element", "", "contains", "(Ljava/lang/Object;)Z", "", "key", "indexOf", "(Ljava/lang/Object;)I", "index", "n", "(I)Ljava/lang/Object;", "isEmpty", "()Z", "add", "remove", "h", "", "toArray", "()[Ljava/lang/Object;", "T", "array", "([Ljava/lang/Object;)[Ljava/lang/Object;", "other", "equals", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "", "iterator", "()Ljava/util/Iterator;", "", "elements", "containsAll", "(Ljava/util/Collection;)Z", "addAll", "removeAll", "retainAll", "", "a", "[I", "d", "()[I", "l", "([I)V", "hashes", "[Ljava/lang/Object;", "c", "j", "([Ljava/lang/Object;)V", "I", "g", "m", "_size", "f", "size", "collection"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b<E> implements Collection<E>, Set<E>, a40.b, a40.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int[] hashes;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Object[] array;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int _size;

    /* JADX INFO: compiled from: ArraySet.jvm.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lf2/b$a;", "Lf2/k;", "<init>", "(Lf2/b;)V", "", "index", "b", "(I)Ljava/lang/Object;", "Ll30/j0;", "c", "(I)V", "collection"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private final class a extends k<E> {
        public a() {
            super(b.this.g());
        }

        @Override // f2.k
        protected E b(int index) {
            return b.this.n(index);
        }

        @Override // f2.k
        protected void c(int index) {
            b.this.h(index);
        }
    }

    public b() {
        this(0, 1, null);
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(E element) {
        int i11;
        int iC;
        int iG = g();
        if (element == null) {
            iC = d.d(this);
            i11 = 0;
        } else {
            int iHashCode = element.hashCode();
            i11 = iHashCode;
            iC = d.c(this, element, iHashCode);
        }
        if (iC >= 0) {
            return false;
        }
        int i12 = ~iC;
        if (iG >= getHashes().length) {
            int i13 = 8;
            if (iG >= 8) {
                i13 = (iG >> 1) + iG;
            } else if (iG < 4) {
                i13 = 4;
            }
            int[] hashes = getHashes();
            Object[] array = getArray();
            d.a(this, i13);
            if (iG != g()) {
                throw new ConcurrentModificationException();
            }
            if (!(getHashes().length == 0)) {
                kotlin.collections.n.q(hashes, getHashes(), 0, 0, hashes.length, 6, null);
                kotlin.collections.n.s(array, getArray(), 0, 0, array.length, 6, null);
            }
        }
        if (i12 < iG) {
            int i14 = i12 + 1;
            kotlin.collections.n.l(getHashes(), getHashes(), i14, i12, iG);
            kotlin.collections.n.n(getArray(), getArray(), i14, i12, iG);
        }
        if (iG != g() || i12 >= getHashes().length) {
            throw new ConcurrentModificationException();
        }
        getHashes()[i12] = i11;
        getArray()[i12] = element;
        m(g() + 1);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends E> elements) {
        kotlin.jvm.internal.s.i(elements, "elements");
        b(g() + elements.size());
        Iterator<? extends E> it = elements.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    public final void b(int minimumCapacity) {
        int iG = g();
        if (getHashes().length < minimumCapacity) {
            int[] hashes = getHashes();
            Object[] array = getArray();
            d.a(this, minimumCapacity);
            if (g() > 0) {
                kotlin.collections.n.q(hashes, getHashes(), 0, 0, g(), 6, null);
                kotlin.collections.n.s(array, getArray(), 0, 0, g(), 6, null);
            }
        }
        if (g() != iG) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Object[] getArray() {
        return this.array;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        if (g() != 0) {
            l(g2.a.f30846a);
            j(g2.a.f30848c);
            m(0);
        }
        if (g() != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object element) {
        return indexOf(element) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection<? extends Object> elements) {
        kotlin.jvm.internal.s.i(elements, "elements");
        Iterator<? extends Object> it = elements.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int[] getHashes() {
        return this.hashes;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Set) || size() != ((Set) other).size()) {
            return false;
        }
        try {
            int iG = g();
            for (int i11 = 0; i11 < iG; i11++) {
                if (!((Set) other).contains(n(i11))) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public int get_size() {
        return this._size;
    }

    public final int g() {
        return this._size;
    }

    public final E h(int index) {
        int i11;
        Object[] objArr;
        int iG = g();
        E e11 = (E) getArray()[index];
        if (iG <= 1) {
            clear();
            return e11;
        }
        int i12 = iG - 1;
        if (getHashes().length <= 8 || g() >= getHashes().length / 3) {
            if (index < i12) {
                int i13 = index + 1;
                kotlin.collections.n.l(getHashes(), getHashes(), index, i13, iG);
                kotlin.collections.n.n(getArray(), getArray(), index, i13, iG);
            }
            getArray()[i12] = null;
        } else {
            int iG2 = g() > 8 ? g() + (g() >> 1) : 8;
            int[] hashes = getHashes();
            Object[] array = getArray();
            d.a(this, iG2);
            if (index > 0) {
                kotlin.collections.n.q(hashes, getHashes(), 0, 0, index, 6, null);
                objArr = array;
                kotlin.collections.n.s(objArr, getArray(), 0, 0, index, 6, null);
                i11 = index;
            } else {
                i11 = index;
                objArr = array;
            }
            if (i11 < i12) {
                int i14 = i11 + 1;
                kotlin.collections.n.l(hashes, getHashes(), i11, i14, iG);
                kotlin.collections.n.n(objArr, getArray(), i11, i14, iG);
            }
        }
        if (iG != g()) {
            throw new ConcurrentModificationException();
        }
        m(i12);
        return e11;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] hashes = getHashes();
        int iG = g();
        int i11 = 0;
        for (int i12 = 0; i12 < iG; i12++) {
            i11 += hashes[i12];
        }
        return i11;
    }

    public final int indexOf(Object key) {
        return key == null ? d.d(this) : d.c(this, key, key.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return g() <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return new a();
    }

    public final void j(Object[] objArr) {
        kotlin.jvm.internal.s.i(objArr, "<set-?>");
        this.array = objArr;
    }

    public final void l(int[] iArr) {
        kotlin.jvm.internal.s.i(iArr, "<set-?>");
        this.hashes = iArr;
    }

    public final void m(int i11) {
        this._size = i11;
    }

    public final E n(int index) {
        return (E) getArray()[index];
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object element) {
        int iIndexOf = indexOf(element);
        if (iIndexOf < 0) {
            return false;
        }
        h(iIndexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection<? extends Object> elements) {
        kotlin.jvm.internal.s.i(elements, "elements");
        Iterator<? extends Object> it = elements.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection<? extends Object> elements) {
        kotlin.jvm.internal.s.i(elements, "elements");
        boolean z11 = false;
        for (int iG = g() - 1; -1 < iG; iG--) {
            if (!kotlin.collections.u.h0(elements, getArray()[iG])) {
                h(iG);
                z11 = true;
            }
        }
        return z11;
    }

    @Override // java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return get_size();
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return kotlin.collections.n.v(this.array, 0, this._size);
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(g() * 14);
        sb2.append('{');
        int iG = g();
        for (int i11 = 0; i11 < iG; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            E eN = n(i11);
            if (eN != this) {
                sb2.append(eN);
            } else {
                sb2.append("(this Set)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        kotlin.jvm.internal.s.h(string, "toString(...)");
        return string;
    }

    public b(int i11) {
        this.hashes = g2.a.f30846a;
        this.array = g2.a.f30848c;
        if (i11 > 0) {
            d.a(this, i11);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final <T> T[] toArray(T[] array) {
        kotlin.jvm.internal.s.i(array, "array");
        T[] tArr = (T[]) c.a(array, this._size);
        kotlin.collections.n.n(this.array, tArr, 0, 0, this._size);
        kotlin.jvm.internal.s.f(tArr);
        return tArr;
    }

    public /* synthetic */ b(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i11);
    }
}
