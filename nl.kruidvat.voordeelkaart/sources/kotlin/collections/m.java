package kotlin.collections;

import com.adyen.threeds2.R;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;

/* JADX INFO: compiled from: ArrayDeque.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\f\b\u0007\u0018\u0000 \u0017*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001MB\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\t\b\u0016¢\u0006\u0004\b\u0005\u0010\u0007B\u0017\b\u0016\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\u0005\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\u0006J\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\u0006J\u0017\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0014\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0015\u0010\u0012J%\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ\u001f\u0010 \u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b \u0010\u001cJ\u000f\u0010!\u001a\u00020\fH\u0002¢\u0006\u0004\b!\u0010\u0007J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00028\u0000¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b'\u0010&J\r\u0010(\u001a\u00028\u0000¢\u0006\u0004\b(\u0010&J\u000f\u0010)\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b)\u0010&J\u0015\u0010+\u001a\u00020\f2\u0006\u0010*\u001a\u00028\u0000¢\u0006\u0004\b+\u0010,J\u0015\u0010-\u001a\u00020\f2\u0006\u0010*\u001a\u00028\u0000¢\u0006\u0004\b-\u0010,J\u000f\u0010.\u001a\u00028\u0000H\u0007¢\u0006\u0004\b.\u0010&J\u0011\u0010/\u001a\u0004\u0018\u00018\u0000H\u0007¢\u0006\u0004\b/\u0010&J\u000f\u00100\u001a\u00028\u0000H\u0007¢\u0006\u0004\b0\u0010&J\u0011\u00101\u001a\u0004\u0018\u00018\u0000H\u0007¢\u0006\u0004\b1\u0010&J\u0017\u00102\u001a\u00020\"2\u0006\u0010*\u001a\u00028\u0000H\u0017¢\u0006\u0004\b2\u00103J\u001f\u00102\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010*\u001a\u00028\u0000H\u0016¢\u0006\u0004\b2\u00104J\u001d\u00105\u001a\u00020\"2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0017¢\u0006\u0004\b5\u00106J%\u00105\u001a\u00020\"2\u0006\u0010\u0010\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0017¢\u0006\u0004\b5\u00107J\u0018\u00108\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b8\u00109J \u0010:\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010*\u001a\u00028\u0000H\u0097\u0002¢\u0006\u0004\b:\u0010;J\u0018\u0010<\u001a\u00020\"2\u0006\u0010*\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b<\u00103J\u0017\u0010=\u001a\u00020\u00032\u0006\u0010*\u001a\u00028\u0000H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u00020\u00032\u0006\u0010*\u001a\u00028\u0000H\u0016¢\u0006\u0004\b?\u0010>J\u0017\u0010@\u001a\u00020\"2\u0006\u0010*\u001a\u00028\u0000H\u0017¢\u0006\u0004\b@\u00103J\u0017\u0010A\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0017¢\u0006\u0004\bA\u00109J\u001d\u0010B\u001a\u00020\"2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0017¢\u0006\u0004\bB\u00106J\u001d\u0010C\u001a\u00020\"2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0017¢\u0006\u0004\bC\u00106J\u000f\u0010D\u001a\u00020\fH\u0016¢\u0006\u0004\bD\u0010\u0007J)\u0010H\u001a\b\u0012\u0004\u0012\u00028\u00010F\"\u0004\b\u0001\u0010E2\f\u0010G\u001a\b\u0012\u0004\u0012\u00028\u00010FH\u0016¢\u0006\u0004\bH\u0010IJ\u0017\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010J0FH\u0016¢\u0006\u0004\bH\u0010KJ\u001f\u0010L\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0003H\u0014¢\u0006\u0004\bL\u0010\u001cR\u0016\u0010O\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u001e\u0010R\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010J0F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR$\u0010U\u001a\u00020\u00032\u0006\u0010S\u001a\u00020\u00038\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bA\u0010N\u001a\u0004\bP\u0010T¨\u0006V"}, d2 = {"Lkotlin/collections/m;", "E", "Lkotlin/collections/h;", "", "initialCapacity", "<init>", "(I)V", "()V", "", "elements", "(Ljava/util/Collection;)V", "minCapacity", "Ll30/j0;", "h", "newCapacity", "f", "index", "p", "(I)I", "n", "l", "g", "internalIndex", "d", "(ILjava/util/Collection;)V", "fromIndex", "toIndex", "v", "(II)V", "x", "internalFromIndex", "internalToIndex", "o", "q", "", "isEmpty", "()Z", "first", "()Ljava/lang/Object;", "j", "last", "m", "element", "addFirst", "(Ljava/lang/Object;)V", "addLast", "removeFirst", "r", "removeLast", "t", "add", "(Ljava/lang/Object;)Z", "(ILjava/lang/Object;)V", "addAll", "(Ljava/util/Collection;)Z", "(ILjava/util/Collection;)Z", "get", "(I)Ljava/lang/Object;", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "contains", "indexOf", "(Ljava/lang/Object;)I", "lastIndexOf", "remove", "c", "removeAll", "retainAll", "clear", "T", "", "array", "toArray", "([Ljava/lang/Object;)[Ljava/lang/Object;", "", "()[Ljava/lang/Object;", "removeRange", "a", "I", "head", "b", "[Ljava/lang/Object;", "elementData", "value", "()I", "size", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m<E> extends h<E> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object[] f45066e = new Object[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int head;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Object[] elementData;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int size;

    public m(int i11) {
        Object[] objArr;
        if (i11 == 0) {
            objArr = f45066e;
        } else {
            if (i11 <= 0) {
                throw new IllegalArgumentException("Illegal Capacity: " + i11);
            }
            objArr = new Object[i11];
        }
        this.elementData = objArr;
    }

    private final void d(int internalIndex, Collection<? extends E> elements) {
        Iterator<? extends E> it = elements.iterator();
        int length = this.elementData.length;
        while (internalIndex < length && it.hasNext()) {
            this.elementData[internalIndex] = it.next();
            internalIndex++;
        }
        int i11 = this.head;
        for (int i12 = 0; i12 < i11 && it.hasNext(); i12++) {
            this.elementData[i12] = it.next();
        }
        this.size = size() + elements.size();
    }

    private final void f(int newCapacity) {
        Object[] objArr = new Object[newCapacity];
        Object[] objArr2 = this.elementData;
        q.n(objArr2, objArr, 0, this.head, objArr2.length);
        Object[] objArr3 = this.elementData;
        int length = objArr3.length;
        int i11 = this.head;
        q.n(objArr3, objArr, length - i11, 0, i11);
        this.head = 0;
        this.elementData = objArr;
    }

    private final int g(int index) {
        return index == 0 ? s.r0(this.elementData) : index - 1;
    }

    private final void h(int minCapacity) {
        if (minCapacity < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.elementData;
        if (minCapacity <= objArr.length) {
            return;
        }
        if (objArr == f45066e) {
            this.elementData = new Object[f40.k.f(minCapacity, 10)];
        } else {
            f(d.INSTANCE.e(objArr.length, minCapacity));
        }
    }

    private final int l(int index) {
        if (index == s.r0(this.elementData)) {
            return 0;
        }
        return index + 1;
    }

    private final int n(int index) {
        return index < 0 ? index + this.elementData.length : index;
    }

    private final void o(int internalFromIndex, int internalToIndex) {
        if (internalFromIndex < internalToIndex) {
            q.y(this.elementData, null, internalFromIndex, internalToIndex);
            return;
        }
        Object[] objArr = this.elementData;
        q.y(objArr, null, internalFromIndex, objArr.length);
        q.y(this.elementData, null, 0, internalToIndex);
    }

    private final int p(int index) {
        Object[] objArr = this.elementData;
        return index >= objArr.length ? index - objArr.length : index;
    }

    private final void q() {
        ((AbstractList) this).modCount++;
    }

    private final void v(int fromIndex, int toIndex) {
        int iP = p(this.head + (fromIndex - 1));
        int iP2 = p(this.head + (toIndex - 1));
        while (fromIndex > 0) {
            int i11 = iP + 1;
            int iMin = Math.min(fromIndex, Math.min(i11, iP2 + 1));
            Object[] objArr = this.elementData;
            int i12 = iP2 - iMin;
            int i13 = iP - iMin;
            q.n(objArr, objArr, i12 + 1, i13 + 1, i11);
            iP = n(i13);
            iP2 = n(i12);
            fromIndex -= iMin;
        }
    }

    private final void x(int fromIndex, int toIndex) {
        int iP = p(this.head + toIndex);
        int iP2 = p(this.head + fromIndex);
        int size = size();
        while (true) {
            size -= toIndex;
            if (size <= 0) {
                return;
            }
            Object[] objArr = this.elementData;
            toIndex = Math.min(size, Math.min(objArr.length - iP, objArr.length - iP2));
            Object[] objArr2 = this.elementData;
            int i11 = iP + toIndex;
            q.n(objArr2, objArr2, iP2, iP, i11);
            iP = p(i11);
            iP2 = p(iP2 + toIndex);
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E element) {
        addLast(element);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends E> elements) {
        kotlin.jvm.internal.s.i(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        q();
        h(size() + elements.size());
        d(p(this.head + size()), elements);
        return true;
    }

    public final void addFirst(E element) {
        q();
        h(size() + 1);
        int iG = g(this.head);
        this.head = iG;
        this.elementData[iG] = element;
        this.size = size() + 1;
    }

    public final void addLast(E element) {
        q();
        h(size() + 1);
        this.elementData[p(this.head + size())] = element;
        this.size = size() + 1;
    }

    @Override // kotlin.collections.h
    /* JADX INFO: renamed from: b, reason: from getter */
    public int getSize() {
        return this.size;
    }

    @Override // kotlin.collections.h
    public E c(int index) {
        d.INSTANCE.b(index, size());
        if (index == w.p(this)) {
            return removeLast();
        }
        if (index == 0) {
            return removeFirst();
        }
        q();
        int iP = p(this.head + index);
        E e11 = (E) this.elementData[iP];
        if (index < (size() >> 1)) {
            int i11 = this.head;
            if (iP >= i11) {
                Object[] objArr = this.elementData;
                q.n(objArr, objArr, i11 + 1, i11, iP);
            } else {
                Object[] objArr2 = this.elementData;
                q.n(objArr2, objArr2, 1, 0, iP);
                Object[] objArr3 = this.elementData;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i12 = this.head;
                q.n(objArr3, objArr3, i12 + 1, i12, objArr3.length - 1);
            }
            Object[] objArr4 = this.elementData;
            int i13 = this.head;
            objArr4[i13] = null;
            this.head = l(i13);
        } else {
            int iP2 = p(this.head + w.p(this));
            if (iP <= iP2) {
                Object[] objArr5 = this.elementData;
                q.n(objArr5, objArr5, iP, iP + 1, iP2 + 1);
            } else {
                Object[] objArr6 = this.elementData;
                q.n(objArr6, objArr6, iP, iP + 1, objArr6.length);
                Object[] objArr7 = this.elementData;
                objArr7[objArr7.length - 1] = objArr7[0];
                q.n(objArr7, objArr7, 0, 1, iP2 + 1);
            }
            this.elementData[iP2] = null;
        }
        this.size = size() - 1;
        return e11;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        if (!isEmpty()) {
            q();
            o(this.head, p(this.head + size()));
        }
        this.head = 0;
        this.size = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object element) {
        return indexOf(element) != -1;
    }

    public final E first() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return (E) this.elementData[this.head];
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int index) {
        d.INSTANCE.b(index, size());
        return (E) this.elementData[p(this.head + index)];
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object element) {
        int i11;
        int iP = p(this.head + size());
        int length = this.head;
        if (length < iP) {
            while (length < iP) {
                if (kotlin.jvm.internal.s.e(element, this.elementData[length])) {
                    i11 = this.head;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (isEmpty() || (length = this.head) < iP) {
            return -1;
        }
        int length2 = this.elementData.length;
        while (true) {
            if (length >= length2) {
                for (int i12 = 0; i12 < iP; i12++) {
                    if (kotlin.jvm.internal.s.e(element, this.elementData[i12])) {
                        length = i12 + this.elementData.length;
                        i11 = this.head;
                    }
                }
                return -1;
            }
            if (kotlin.jvm.internal.s.e(element, this.elementData[length])) {
                i11 = this.head;
                break;
            }
            length++;
        }
        return length - i11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return size() == 0;
    }

    public final E j() {
        if (isEmpty()) {
            return null;
        }
        return (E) this.elementData[this.head];
    }

    public final E last() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return (E) this.elementData[p(this.head + w.p(this))];
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object element) {
        int iR0;
        int i11;
        int iP = p(this.head + size());
        int i12 = this.head;
        if (i12 < iP) {
            iR0 = iP - 1;
            if (i12 <= iR0) {
                while (!kotlin.jvm.internal.s.e(element, this.elementData[iR0])) {
                    if (iR0 != i12) {
                        iR0--;
                    }
                }
                i11 = this.head;
                return iR0 - i11;
            }
            return -1;
        }
        if (!isEmpty() && this.head >= iP) {
            int i13 = iP - 1;
            while (true) {
                if (-1 >= i13) {
                    iR0 = s.r0(this.elementData);
                    int i14 = this.head;
                    if (i14 <= iR0) {
                        while (!kotlin.jvm.internal.s.e(element, this.elementData[iR0])) {
                            if (iR0 != i14) {
                                iR0--;
                            }
                        }
                        i11 = this.head;
                    }
                } else {
                    if (kotlin.jvm.internal.s.e(element, this.elementData[i13])) {
                        iR0 = i13 + this.elementData.length;
                        i11 = this.head;
                        break;
                    }
                    i13--;
                }
            }
            return iR0 - i11;
        }
        return -1;
    }

    public final E m() {
        if (isEmpty()) {
            return null;
        }
        return (E) this.elementData[p(this.head + w.p(this))];
    }

    public final E r() {
        if (isEmpty()) {
            return null;
        }
        return removeFirst();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object element) {
        int iIndexOf = indexOf(element);
        if (iIndexOf == -1) {
            return false;
        }
        c(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection<?> elements) {
        int iP;
        kotlin.jvm.internal.s.i(elements, "elements");
        boolean z11 = false;
        z11 = false;
        z11 = false;
        if (!isEmpty() && this.elementData.length != 0) {
            int iP2 = p(this.head + size());
            int i11 = this.head;
            if (i11 < iP2) {
                iP = i11;
                while (i11 < iP2) {
                    Object obj = this.elementData[i11];
                    if (elements.contains(obj)) {
                        z11 = true;
                    } else {
                        this.elementData[iP] = obj;
                        iP++;
                    }
                    i11++;
                }
                q.y(this.elementData, null, iP, iP2);
            } else {
                int length = this.elementData.length;
                boolean z12 = false;
                int i12 = i11;
                while (i11 < length) {
                    Object[] objArr = this.elementData;
                    Object obj2 = objArr[i11];
                    objArr[i11] = null;
                    if (elements.contains(obj2)) {
                        z12 = true;
                    } else {
                        this.elementData[i12] = obj2;
                        i12++;
                    }
                    i11++;
                }
                iP = p(i12);
                for (int i13 = 0; i13 < iP2; i13++) {
                    Object[] objArr2 = this.elementData;
                    Object obj3 = objArr2[i13];
                    objArr2[i13] = null;
                    if (elements.contains(obj3)) {
                        z12 = true;
                    } else {
                        this.elementData[iP] = obj3;
                        iP = l(iP);
                    }
                }
                z11 = z12;
            }
            if (z11) {
                q();
                this.size = n(iP - this.head);
            }
        }
        return z11;
    }

    public final E removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        q();
        Object[] objArr = this.elementData;
        int i11 = this.head;
        E e11 = (E) objArr[i11];
        objArr[i11] = null;
        this.head = l(i11);
        this.size = size() - 1;
        return e11;
    }

    public final E removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        q();
        int iP = p(this.head + w.p(this));
        Object[] objArr = this.elementData;
        E e11 = (E) objArr[iP];
        objArr[iP] = null;
        this.size = size() - 1;
        return e11;
    }

    @Override // java.util.AbstractList
    protected void removeRange(int fromIndex, int toIndex) {
        d.INSTANCE.d(fromIndex, toIndex, size());
        int i11 = toIndex - fromIndex;
        if (i11 == 0) {
            return;
        }
        if (i11 == size()) {
            clear();
            return;
        }
        if (i11 == 1) {
            c(fromIndex);
            return;
        }
        q();
        if (fromIndex < size() - toIndex) {
            v(fromIndex, toIndex);
            int iP = p(this.head + i11);
            o(this.head, iP);
            this.head = iP;
        } else {
            x(fromIndex, toIndex);
            int iP2 = p(this.head + size());
            o(n(iP2 - i11), iP2);
        }
        this.size = size() - i11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection<?> elements) {
        int iP;
        kotlin.jvm.internal.s.i(elements, "elements");
        boolean z11 = false;
        z11 = false;
        z11 = false;
        if (!isEmpty() && this.elementData.length != 0) {
            int iP2 = p(this.head + size());
            int i11 = this.head;
            if (i11 < iP2) {
                iP = i11;
                while (i11 < iP2) {
                    Object obj = this.elementData[i11];
                    if (elements.contains(obj)) {
                        this.elementData[iP] = obj;
                        iP++;
                    } else {
                        z11 = true;
                    }
                    i11++;
                }
                q.y(this.elementData, null, iP, iP2);
            } else {
                int length = this.elementData.length;
                boolean z12 = false;
                int i12 = i11;
                while (i11 < length) {
                    Object[] objArr = this.elementData;
                    Object obj2 = objArr[i11];
                    objArr[i11] = null;
                    if (elements.contains(obj2)) {
                        this.elementData[i12] = obj2;
                        i12++;
                    } else {
                        z12 = true;
                    }
                    i11++;
                }
                iP = p(i12);
                for (int i13 = 0; i13 < iP2; i13++) {
                    Object[] objArr2 = this.elementData;
                    Object obj3 = objArr2[i13];
                    objArr2[i13] = null;
                    if (elements.contains(obj3)) {
                        this.elementData[iP] = obj3;
                        iP = l(iP);
                    } else {
                        z12 = true;
                    }
                }
                z11 = z12;
            }
            if (z11) {
                q();
                this.size = n(iP - this.head);
            }
        }
        return z11;
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int index, E element) {
        d.INSTANCE.b(index, size());
        int iP = p(this.head + index);
        Object[] objArr = this.elementData;
        E e11 = (E) objArr[iP];
        objArr[iP] = element;
        return e11;
    }

    public final E t() {
        if (isEmpty()) {
            return null;
        }
        return removeLast();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public <T> T[] toArray(T[] array) {
        kotlin.jvm.internal.s.i(array, "array");
        if (array.length < size()) {
            array = (T[]) o.a(array, size());
        }
        T[] tArr = array;
        int iP = p(this.head + size());
        int i11 = this.head;
        if (i11 < iP) {
            q.s(this.elementData, tArr, 0, i11, iP, 2, null);
        } else if (!isEmpty()) {
            Object[] objArr = this.elementData;
            q.n(objArr, tArr, 0, this.head, objArr.length);
            Object[] objArr2 = this.elementData;
            q.n(objArr2, tArr, objArr2.length - this.head, 0, iP);
        }
        return (T[]) v.f(size(), tArr);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int index, E element) {
        d.INSTANCE.c(index, size());
        if (index == size()) {
            addLast(element);
            return;
        }
        if (index == 0) {
            addFirst(element);
            return;
        }
        q();
        h(size() + 1);
        int iP = p(this.head + index);
        if (index < ((size() + 1) >> 1)) {
            int iG = g(iP);
            int iG2 = g(this.head);
            int i11 = this.head;
            if (iG >= i11) {
                Object[] objArr = this.elementData;
                objArr[iG2] = objArr[i11];
                q.n(objArr, objArr, i11, i11 + 1, iG + 1);
            } else {
                Object[] objArr2 = this.elementData;
                q.n(objArr2, objArr2, i11 - 1, i11, objArr2.length);
                Object[] objArr3 = this.elementData;
                objArr3[objArr3.length - 1] = objArr3[0];
                q.n(objArr3, objArr3, 0, 1, iG + 1);
            }
            this.elementData[iG] = element;
            this.head = iG2;
        } else {
            int iP2 = p(this.head + size());
            if (iP < iP2) {
                Object[] objArr4 = this.elementData;
                q.n(objArr4, objArr4, iP + 1, iP, iP2);
            } else {
                Object[] objArr5 = this.elementData;
                q.n(objArr5, objArr5, 1, 0, iP2);
                Object[] objArr6 = this.elementData;
                objArr6[0] = objArr6[objArr6.length - 1];
                q.n(objArr6, objArr6, iP + 1, iP, objArr6.length - 1);
            }
            this.elementData[iP] = element;
        }
        this.size = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int index, Collection<? extends E> elements) {
        kotlin.jvm.internal.s.i(elements, "elements");
        d.INSTANCE.c(index, size());
        if (elements.isEmpty()) {
            return false;
        }
        if (index == size()) {
            return addAll(elements);
        }
        q();
        h(size() + elements.size());
        int iP = p(this.head + size());
        int iP2 = p(this.head + index);
        int size = elements.size();
        if (index < ((size() + 1) >> 1)) {
            int i11 = this.head;
            int length = i11 - size;
            if (iP2 < i11) {
                Object[] objArr = this.elementData;
                q.n(objArr, objArr, length, i11, objArr.length);
                if (size >= iP2) {
                    Object[] objArr2 = this.elementData;
                    q.n(objArr2, objArr2, objArr2.length - size, 0, iP2);
                } else {
                    Object[] objArr3 = this.elementData;
                    q.n(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.elementData;
                    q.n(objArr4, objArr4, 0, size, iP2);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.elementData;
                q.n(objArr5, objArr5, length, i11, iP2);
            } else {
                Object[] objArr6 = this.elementData;
                length += objArr6.length;
                int i12 = iP2 - i11;
                int length2 = objArr6.length - length;
                if (length2 >= i12) {
                    q.n(objArr6, objArr6, length, i11, iP2);
                } else {
                    q.n(objArr6, objArr6, length, i11, i11 + length2);
                    Object[] objArr7 = this.elementData;
                    q.n(objArr7, objArr7, 0, this.head + length2, iP2);
                }
            }
            this.head = length;
            d(n(iP2 - size), elements);
        } else {
            int i13 = iP2 + size;
            if (iP2 < iP) {
                int i14 = size + iP;
                Object[] objArr8 = this.elementData;
                if (i14 <= objArr8.length) {
                    q.n(objArr8, objArr8, i13, iP2, iP);
                } else if (i13 >= objArr8.length) {
                    q.n(objArr8, objArr8, i13 - objArr8.length, iP2, iP);
                } else {
                    int length3 = iP - (i14 - objArr8.length);
                    q.n(objArr8, objArr8, 0, length3, iP);
                    Object[] objArr9 = this.elementData;
                    q.n(objArr9, objArr9, i13, iP2, length3);
                }
            } else {
                Object[] objArr10 = this.elementData;
                q.n(objArr10, objArr10, size, 0, iP);
                Object[] objArr11 = this.elementData;
                if (i13 >= objArr11.length) {
                    q.n(objArr11, objArr11, i13 - objArr11.length, iP2, objArr11.length);
                } else {
                    q.n(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.elementData;
                    q.n(objArr12, objArr12, i13, iP2, objArr12.length - size);
                }
            }
            d(iP2, elements);
        }
        return true;
    }

    public m() {
        this.elementData = f45066e;
    }

    public m(Collection<? extends E> elements) {
        kotlin.jvm.internal.s.i(elements, "elements");
        Object[] array = elements.toArray(new Object[0]);
        this.elementData = array;
        this.size = array.length;
        if (array.length == 0) {
            this.elementData = f45066e;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
