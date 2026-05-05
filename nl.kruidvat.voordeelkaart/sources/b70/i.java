package b70;

import com.adyen.threeds2.R;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: PersistentVectorMutableIterator.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010+\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001d\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\fJ\u000f\u0010\u0010\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\fJ\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0017\u0010\u0015R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001e\u0010 \u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001b¨\u0006#"}, d2 = {"Lb70/i;", "T", "", "Lb70/a;", "Lb70/g;", "builder", "", "index", "<init>", "(Lb70/g;I)V", "Ll30/j0;", "l", "()V", "m", "h", "j", "previous", "()Ljava/lang/Object;", "next", "element", "add", "(Ljava/lang/Object;)V", "remove", "set", "c", "Lb70/g;", "d", "I", "expectedModCount", "Lb70/l;", "e", "Lb70/l;", "trieIterator", "f", "lastIteratedIndex", "kotlinx-collections-immutable"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i<T> extends a<T> implements ListIterator<T>, a40.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final g<T> builder;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int expectedModCount;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private l<? extends T> trieIterator;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int lastIteratedIndex;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(g<T> builder, int i11) {
        super(i11, builder.size());
        s.i(builder, "builder");
        this.builder = builder;
        this.expectedModCount = builder.h();
        this.lastIteratedIndex = -1;
        m();
    }

    private final void h() {
        if (this.expectedModCount != this.builder.h()) {
            throw new ConcurrentModificationException();
        }
    }

    private final void j() {
        if (this.lastIteratedIndex == -1) {
            throw new IllegalStateException();
        }
    }

    private final void l() {
        g(this.builder.size());
        this.expectedModCount = this.builder.h();
        this.lastIteratedIndex = -1;
        m();
    }

    private final void m() {
        Object[] objArrJ = this.builder.getRoot();
        if (objArrJ == null) {
            this.trieIterator = null;
            return;
        }
        int iC = m.c(this.builder.size());
        int iJ = f40.k.j(getIndex(), iC);
        int iL = (this.builder.getRootShift() / 5) + 1;
        l<? extends T> lVar = this.trieIterator;
        if (lVar == null) {
            this.trieIterator = new l<>(objArrJ, iJ, iC, iL);
        } else {
            s.f(lVar);
            lVar.m(objArrJ, iJ, iC, iL);
        }
    }

    @Override // b70.a, java.util.ListIterator
    public void add(T element) {
        h();
        this.builder.add(getIndex(), element);
        f(getIndex() + 1);
        l();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public T next() {
        h();
        b();
        this.lastIteratedIndex = getIndex();
        l<? extends T> lVar = this.trieIterator;
        if (lVar == null) {
            Object[] objArrM = this.builder.getTail();
            int index = getIndex();
            f(index + 1);
            return (T) objArrM[index];
        }
        if (lVar.hasNext()) {
            f(getIndex() + 1);
            return lVar.next();
        }
        Object[] objArrM2 = this.builder.getTail();
        int index2 = getIndex();
        f(index2 + 1);
        return (T) objArrM2[index2 - lVar.getSize()];
    }

    @Override // java.util.ListIterator
    public T previous() {
        h();
        c();
        this.lastIteratedIndex = getIndex() - 1;
        l<? extends T> lVar = this.trieIterator;
        if (lVar == null) {
            Object[] objArrM = this.builder.getTail();
            f(getIndex() - 1);
            return (T) objArrM[getIndex()];
        }
        if (getIndex() <= lVar.getSize()) {
            f(getIndex() - 1);
            return lVar.previous();
        }
        Object[] objArrM2 = this.builder.getTail();
        f(getIndex() - 1);
        return (T) objArrM2[getIndex() - lVar.getSize()];
    }

    @Override // b70.a, java.util.ListIterator, java.util.Iterator
    public void remove() {
        h();
        j();
        this.builder.remove(this.lastIteratedIndex);
        if (this.lastIteratedIndex < getIndex()) {
            f(this.lastIteratedIndex);
        }
        l();
    }

    @Override // b70.a, java.util.ListIterator
    public void set(T element) {
        h();
        j();
        this.builder.set(this.lastIteratedIndex, element);
        this.expectedModCount = this.builder.h();
        m();
    }
}
