package f2;

import com.adyen.threeds2.R;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SparseArrayCompat.jvm.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001a\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\n\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u0006J!\u0010\u0010\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001b\u0010\u000bJ\u0017\u0010\u001c\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001c\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\rH\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b#\u0010\u0013J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&R\u0016\u0010(\u001a\u00020\u00168\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b#\u0010'R\u0016\u0010+\u001a\u00020)8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b!\u0010*R\u001e\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010-0,8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010.R\u0016\u00101\u001a\u00020\u00038\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u001f\u00100R\u0011\u00103\u001a\u00020\u00168G¢\u0006\u0006\u001a\u0004\b2\u0010\u0018¨\u00064"}, d2 = {"Lf2/m1;", "E", "", "", "initialCapacity", "<init>", "(I)V", "c", "()Lf2/m1;", "key", "e", "(I)Ljava/lang/Object;", "index", "Ll30/j0;", "o", "value", "p", "(ILjava/lang/Object;)Ljava/lang/Object;", "n", "(ILjava/lang/Object;)V", "q", "()I", "", "l", "()Z", "m", "(I)I", "r", "j", "k", "(Ljava/lang/Object;)I", "d", "(I)Z", "b", "()V", "a", "", "toString", "()Ljava/lang/String;", "Z", "garbage", "", "[I", "keys", "", "", "[Ljava/lang/Object;", "values", "I", "size", "i", "isEmpty", "collection"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class m1<E> implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public /* synthetic */ boolean garbage;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public /* synthetic */ int[] keys;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public /* synthetic */ Object[] values;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public /* synthetic */ int size;

    public m1() {
        this(0, 1, null);
    }

    public void a(int key, E value) {
        int i11 = this.size;
        if (i11 != 0 && key <= this.keys[i11 - 1]) {
            n(key, value);
            return;
        }
        if (this.garbage && i11 >= this.keys.length) {
            n1.d(this);
        }
        int i12 = this.size;
        if (i12 >= this.keys.length) {
            int iE = g2.a.e(i12 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.keys, iE);
            kotlin.jvm.internal.s.h(iArrCopyOf, "copyOf(...)");
            this.keys = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.values, iE);
            kotlin.jvm.internal.s.h(objArrCopyOf, "copyOf(...)");
            this.values = objArrCopyOf;
        }
        this.keys[i12] = key;
        this.values[i12] = value;
        this.size = i12 + 1;
    }

    public void b() {
        int i11 = this.size;
        Object[] objArr = this.values;
        for (int i12 = 0; i12 < i11; i12++) {
            objArr[i12] = null;
        }
        this.size = 0;
        this.garbage = false;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public m1<E> clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        kotlin.jvm.internal.s.g(objClone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        m1<E> m1Var = (m1) objClone;
        m1Var.keys = (int[]) this.keys.clone();
        m1Var.values = (Object[]) this.values.clone();
        return m1Var;
    }

    public boolean d(int key) {
        return j(key) >= 0;
    }

    public E e(int key) {
        return (E) n1.c(this, key);
    }

    public final boolean i() {
        return l();
    }

    public int j(int key) {
        if (this.garbage) {
            n1.d(this);
        }
        return g2.a.a(this.keys, this.size, key);
    }

    public int k(E value) {
        if (this.garbage) {
            n1.d(this);
        }
        int i11 = this.size;
        for (int i12 = 0; i12 < i11; i12++) {
            if (this.values[i12] == value) {
                return i12;
            }
        }
        return -1;
    }

    public boolean l() {
        return q() == 0;
    }

    public int m(int index) {
        if (this.garbage) {
            n1.d(this);
        }
        return this.keys[index];
    }

    public void n(int key, E value) {
        int iA = g2.a.a(this.keys, this.size, key);
        if (iA >= 0) {
            this.values[iA] = value;
            return;
        }
        int i11 = ~iA;
        if (i11 < this.size && this.values[i11] == n1.f26999a) {
            this.keys[i11] = key;
            this.values[i11] = value;
            return;
        }
        if (this.garbage && this.size >= this.keys.length) {
            n1.d(this);
            i11 = ~g2.a.a(this.keys, this.size, key);
        }
        int i12 = this.size;
        if (i12 >= this.keys.length) {
            int iE = g2.a.e(i12 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.keys, iE);
            kotlin.jvm.internal.s.h(iArrCopyOf, "copyOf(...)");
            this.keys = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.values, iE);
            kotlin.jvm.internal.s.h(objArrCopyOf, "copyOf(...)");
            this.values = objArrCopyOf;
        }
        int i13 = this.size;
        if (i13 - i11 != 0) {
            int[] iArr = this.keys;
            int i14 = i11 + 1;
            kotlin.collections.n.l(iArr, iArr, i14, i11, i13);
            Object[] objArr = this.values;
            kotlin.collections.n.n(objArr, objArr, i14, i11, this.size);
        }
        this.keys[i11] = key;
        this.values[i11] = value;
        this.size++;
    }

    public void o(int index) {
        if (this.values[index] != n1.f26999a) {
            this.values[index] = n1.f26999a;
            this.garbage = true;
        }
    }

    public E p(int key, E value) {
        int iJ = j(key);
        if (iJ < 0) {
            return null;
        }
        Object[] objArr = this.values;
        E e11 = (E) objArr[iJ];
        objArr[iJ] = value;
        return e11;
    }

    public int q() {
        if (this.garbage) {
            n1.d(this);
        }
        return this.size;
    }

    public E r(int index) {
        if (this.garbage) {
            n1.d(this);
        }
        Object[] objArr = this.values;
        if (index < objArr.length) {
            return (E) objArr[index];
        }
        f fVar = f.f26933a;
        throw new ArrayIndexOutOfBoundsException();
    }

    public String toString() {
        if (q() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.size * 28);
        sb2.append('{');
        int i11 = this.size;
        for (int i12 = 0; i12 < i11; i12++) {
            if (i12 > 0) {
                sb2.append(", ");
            }
            sb2.append(m(i12));
            sb2.append('=');
            E eR = r(i12);
            if (eR != this) {
                sb2.append(eR);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        kotlin.jvm.internal.s.h(string, "toString(...)");
        return string;
    }

    public m1(int i11) {
        if (i11 == 0) {
            this.keys = g2.a.f30846a;
            this.values = g2.a.f30848c;
        } else {
            int iE = g2.a.e(i11);
            this.keys = new int[iE];
            this.values = new Object[iE];
        }
    }

    public /* synthetic */ m1(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 10 : i11);
    }
}
