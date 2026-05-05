package d4;

import com.adyen.threeds2.R;
import java.util.Arrays;
import java.util.ListIterator;
import kotlin.C3828f3;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: PersistentVector.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010*\n\u0002\b\u000b\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B7\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJE\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012JA\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J7\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0016\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0019JI\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ=\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010!J5\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\"\u0010#JA\u0010%\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00042\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u001bH\u0002¢\u0006\u0004\b%\u0010&J?\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u001bH\u0002¢\u0006\u0004\b'\u0010&J\u001f\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b(\u0010)JA\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\b2\b\u0010*\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b+\u0010,J\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0017\u001a\u00028\u0000H\u0016¢\u0006\u0004\b-\u0010.J%\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00028\u0000H\u0016¢\u0006\u0004\b-\u0010/J\u001d\u0010\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0001\u00100J)\u00104\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020201H\u0016¢\u0006\u0004\b4\u00105J\u0015\u00107\u001a\b\u0012\u0004\u0012\u00028\u000006H\u0016¢\u0006\u0004\b7\u00108J\u001d\u0010:\u001a\b\u0012\u0004\u0012\u00028\u0000092\u0006\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b:\u0010;J\u0018\u0010<\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b<\u0010=J%\u0010>\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00028\u0000H\u0016¢\u0006\u0004\b>\u0010/R\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u001c\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010@R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bA\u0010\u000eR\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010C¨\u0006D"}, d2 = {"Ld4/f;", "E", "Lc4/e;", "Ld4/c;", "", "", "root", "tail", "", "size", "rootShift", "<init>", "([Ljava/lang/Object;[Ljava/lang/Object;II)V", "v", "()I", "filledTail", "newTail", "p", "([Ljava/lang/Object;[Ljava/lang/Object;[Ljava/lang/Object;)Ld4/f;", "shift", "q", "([Ljava/lang/Object;I[Ljava/lang/Object;)[Ljava/lang/Object;", "tailIndex", "element", "m", "([Ljava/lang/Object;ILjava/lang/Object;)Ld4/f;", "index", "Ld4/e;", "elementCarry", "l", "([Ljava/lang/Object;IILjava/lang/Object;Ld4/e;)[Ljava/lang/Object;", "rootSize", "t", "([Ljava/lang/Object;III)Lc4/e;", "o", "([Ljava/lang/Object;II)Lc4/e;", "tailCarry", "n", "([Ljava/lang/Object;IILd4/e;)[Ljava/lang/Object;", "r", "h", "(I)[Ljava/lang/Object;", "e", "x", "([Ljava/lang/Object;IILjava/lang/Object;)[Ljava/lang/Object;", "add", "(Ljava/lang/Object;)Lc4/e;", "(ILjava/lang/Object;)Lc4/e;", "(I)Lc4/e;", "Lkotlin/Function1;", "", "predicate", "C0", "(Lz30/l;)Lc4/e;", "Ld4/h;", "j", "()Ld4/h;", "", "listIterator", "(I)Ljava/util/ListIterator;", "get", "(I)Ljava/lang/Object;", "set", "b", "[Ljava/lang/Object;", "c", "d", "I", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f<E> extends c<E> implements c4.e<E> {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Object[] root;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Object[] tail;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int size;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final int rootShift;

    public f(Object[] objArr, Object[] objArr2, int i11, int i12) {
        this.root = objArr;
        this.tail = objArr2;
        this.size = i11;
        this.rootShift = i12;
        if (!(size() > 32)) {
            C3828f3.a("Trie-based persistent vector should have at least 33 elements, got " + size());
        }
        g4.a.a(size() - n.d(size()) <= f40.k.j(objArr2.length, 32));
    }

    private final Object[] h(int index) {
        if (v() <= index) {
            return this.tail;
        }
        Object[] objArr = this.root;
        for (int i11 = this.rootShift; i11 > 0; i11 -= 5) {
            Object[] objArr2 = objArr[n.a(index, i11)];
            s.g(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr = objArr2;
        }
        return objArr;
    }

    private final Object[] l(Object[] root, int shift, int index, Object element, e elementCarry) {
        Object[] objArrCopyOf;
        int iA = n.a(index, shift);
        if (shift == 0) {
            if (iA == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(root, 32);
                s.h(objArrCopyOf, "copyOf(...)");
            }
            kotlin.collections.n.n(root, objArrCopyOf, iA + 1, iA, 31);
            elementCarry.b(root[31]);
            objArrCopyOf[iA] = element;
            return objArrCopyOf;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(root, 32);
        s.h(objArrCopyOf2, "copyOf(...)");
        int i11 = shift - 5;
        Object obj = root[iA];
        s.g(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iA] = l((Object[]) obj, i11, index, element, elementCarry);
        while (true) {
            iA++;
            if (iA >= 32 || objArrCopyOf2[iA] == null) {
                break;
            }
            Object obj2 = root[iA];
            s.g(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrCopyOf2[iA] = l((Object[]) obj2, i11, 0, elementCarry.getValue(), elementCarry);
        }
        return objArrCopyOf2;
    }

    private final f<E> m(Object[] root, int tailIndex, Object element) {
        int size = size() - v();
        Object[] objArrCopyOf = Arrays.copyOf(this.tail, 32);
        s.h(objArrCopyOf, "copyOf(...)");
        if (size < 32) {
            kotlin.collections.n.n(this.tail, objArrCopyOf, tailIndex + 1, tailIndex, size);
            objArrCopyOf[tailIndex] = element;
            return new f<>(root, objArrCopyOf, size() + 1, this.rootShift);
        }
        Object[] objArr = this.tail;
        Object obj = objArr[31];
        kotlin.collections.n.n(objArr, objArrCopyOf, tailIndex + 1, tailIndex, size - 1);
        objArrCopyOf[tailIndex] = element;
        return p(root, objArrCopyOf, n.c(obj));
    }

    private final Object[] n(Object[] root, int shift, int index, e tailCarry) {
        Object[] objArrN;
        int iA = n.a(index, shift);
        if (shift == 5) {
            tailCarry.b(root[iA]);
            objArrN = null;
        } else {
            Object obj = root[iA];
            s.g(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrN = n((Object[]) obj, shift - 5, index, tailCarry);
        }
        if (objArrN == null && iA == 0) {
            return null;
        }
        Object[] objArrCopyOf = Arrays.copyOf(root, 32);
        s.h(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[iA] = objArrN;
        return objArrCopyOf;
    }

    private final c4.e<E> o(Object[] root, int rootSize, int shift) {
        if (shift == 0) {
            if (root.length == 33) {
                root = Arrays.copyOf(root, 32);
                s.h(root, "copyOf(...)");
            }
            return new l(root);
        }
        e eVar = new e(null);
        Object[] objArrN = n(root, shift, rootSize - 1, eVar);
        s.f(objArrN);
        Object value = eVar.getValue();
        s.g(value, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) value;
        if (objArrN[1] != null) {
            return new f(objArrN, objArr, rootSize, shift);
        }
        Object obj = objArrN[0];
        s.g(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        return new f((Object[]) obj, objArr, rootSize, shift - 5);
    }

    private final f<E> p(Object[] root, Object[] filledTail, Object[] newTail) {
        int size = size() >> 5;
        int i11 = this.rootShift;
        if (size <= (1 << i11)) {
            return new f<>(q(root, i11, filledTail), newTail, size() + 1, this.rootShift);
        }
        Object[] objArrC = n.c(root);
        int i12 = this.rootShift + 5;
        return new f<>(q(objArrC, i12, filledTail), newTail, size() + 1, i12);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object[] q(java.lang.Object[] r4, int r5, java.lang.Object[] r6) {
        /*
            r3 = this;
            int r0 = r3.size()
            int r0 = r0 + (-1)
            int r0 = d4.n.a(r0, r5)
            r1 = 32
            if (r4 == 0) goto L19
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r4, r1)
            java.lang.String r2 = "copyOf(...)"
            kotlin.jvm.internal.s.h(r4, r2)
            if (r4 != 0) goto L1b
        L19:
            java.lang.Object[] r4 = new java.lang.Object[r1]
        L1b:
            r1 = 5
            if (r5 != r1) goto L21
            r4[r0] = r6
            return r4
        L21:
            r2 = r4[r0]
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            int r5 = r5 - r1
            java.lang.Object[] r5 = r3.q(r2, r5, r6)
            r4[r0] = r5
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: d4.f.q(java.lang.Object[], int, java.lang.Object[]):java.lang.Object[]");
    }

    private final Object[] r(Object[] root, int shift, int index, e tailCarry) {
        Object[] objArrCopyOf;
        int iA = n.a(index, shift);
        if (shift == 0) {
            if (iA == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(root, 32);
                s.h(objArrCopyOf, "copyOf(...)");
            }
            kotlin.collections.n.n(root, objArrCopyOf, iA, iA + 1, 32);
            objArrCopyOf[31] = tailCarry.getValue();
            tailCarry.b(root[iA]);
            return objArrCopyOf;
        }
        int iA2 = root[31] == null ? n.a(v() - 1, shift) : 31;
        Object[] objArrCopyOf2 = Arrays.copyOf(root, 32);
        s.h(objArrCopyOf2, "copyOf(...)");
        int i11 = shift - 5;
        int i12 = iA + 1;
        if (i12 <= iA2) {
            while (true) {
                Object obj = objArrCopyOf2[iA2];
                s.g(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrCopyOf2[iA2] = r((Object[]) obj, i11, 0, tailCarry);
                if (iA2 == i12) {
                    break;
                }
                iA2--;
            }
        }
        Object obj2 = objArrCopyOf2[iA];
        s.g(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iA] = r((Object[]) obj2, i11, index, tailCarry);
        return objArrCopyOf2;
    }

    private final c4.e<E> t(Object[] root, int rootSize, int shift, int index) {
        int size = size() - rootSize;
        g4.a.a(index < size);
        if (size == 1) {
            return o(root, rootSize, shift);
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.tail, 32);
        s.h(objArrCopyOf, "copyOf(...)");
        int i11 = size - 1;
        if (index < i11) {
            kotlin.collections.n.n(this.tail, objArrCopyOf, index, index + 1, size);
        }
        objArrCopyOf[i11] = null;
        return new f(root, objArrCopyOf, (rootSize + size) - 1, shift);
    }

    private final int v() {
        return n.d(size());
    }

    private final Object[] x(Object[] root, int shift, int index, Object e11) {
        int iA = n.a(index, shift);
        Object[] objArrCopyOf = Arrays.copyOf(root, 32);
        s.h(objArrCopyOf, "copyOf(...)");
        if (shift == 0) {
            objArrCopyOf[iA] = e11;
            return objArrCopyOf;
        }
        Object obj = objArrCopyOf[iA];
        s.g(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf[iA] = x((Object[]) obj, shift - 5, index, e11);
        return objArrCopyOf;
    }

    @Override // c4.e
    public c4.e<E> C0(z30.l<? super E, Boolean> predicate) {
        h<E> hVarBuilder = builder();
        hVarBuilder.O(predicate);
        return hVarBuilder.build();
    }

    @Override // c4.e
    public c4.e<E> E(int index) {
        g4.d.a(index, size());
        int iV = v();
        return index >= iV ? t(this.root, iV, this.rootShift, index - iV) : t(r(this.root, this.rootShift, index, new e(this.tail[0])), iV, this.rootShift, 0);
    }

    @Override // java.util.Collection, java.util.List, c4.e
    public c4.e<E> add(E element) {
        int size = size() - v();
        if (size >= 32) {
            return p(this.root, this.tail, n.c(element));
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.tail, 32);
        s.h(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[size] = element;
        return new f(this.root, objArrCopyOf, size() + 1, this.rootShift);
    }

    @Override // kotlin.collections.b
    /* JADX INFO: renamed from: c, reason: from getter */
    public int getSize() {
        return this.size;
    }

    @Override // kotlin.collections.d, java.util.List
    public E get(int index) {
        g4.d.a(index, size());
        return (E) h(index)[index & 31];
    }

    @Override // c4.e
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public h<E> builder() {
        return new h<>(this, this.root, this.tail, this.rootShift);
    }

    @Override // kotlin.collections.d, java.util.List
    public ListIterator<E> listIterator(int index) {
        g4.d.b(index, size());
        return new i(this.root, this.tail, index, size(), (this.rootShift / 5) + 1);
    }

    @Override // kotlin.collections.d, java.util.List, c4.e
    public c4.e<E> set(int index, E element) {
        g4.d.a(index, size());
        if (v() > index) {
            return new f(x(this.root, this.rootShift, index, element), this.tail, size(), this.rootShift);
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.tail, 32);
        s.h(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[index & 31] = element;
        return new f(this.root, objArrCopyOf, size(), this.rootShift);
    }

    @Override // java.util.List, c4.e
    public c4.e<E> add(int index, E element) {
        g4.d.b(index, size());
        if (index == size()) {
            return add((Object) element);
        }
        int iV = v();
        if (index >= iV) {
            return m(this.root, index - iV, element);
        }
        e eVar = new e(null);
        return m(l(this.root, this.rootShift, index, element, eVar), 0, eVar.getValue());
    }
}
