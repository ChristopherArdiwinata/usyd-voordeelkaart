package kotlin;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;

/* JADX INFO: renamed from: z3.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Applier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0007H$¢\u0006\u0004\b\f\u0010\nJ)\u0010\u0011\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0004¢\u0006\u0004\b\u0011\u0010\u0012J1\u0010\u0015\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0004¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR*\u0010\"\u001a\u00028\u00002\u0006\u0010\u001f\u001a\u00028\u00008\u0016@TX\u0096\u000e¢\u0006\u0012\n\u0004\b \u0010\u0018\u001a\u0004\b\u0017\u0010\u001a\"\u0004\b!\u0010\u0005¨\u0006#"}, d2 = {"Lz3/a;", "T", "Lz3/d;", "root", "<init>", "(Ljava/lang/Object;)V", "node", "Ll30/j0;", "g", "j", "()V", "clear", "n", "", "", "index", "count", "o", "(Ljava/util/List;II)V", "from", "to", "m", "(Ljava/util/List;III)V", "a", "Ljava/lang/Object;", "l", "()Ljava/lang/Object;", "Lz3/s5;", "b", "Ljava/util/ArrayList;", "stack", "value", "c", "p", "current", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class AbstractC3788a<T> implements InterfaceC3810d<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f91418d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final T root;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<T> stack = C3921s5.c(null, 1, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private T current;

    public AbstractC3788a(T t11) {
        this.root = t11;
        this.current = t11;
    }

    @Override // kotlin.InterfaceC3810d
    public T a() {
        return this.current;
    }

    @Override // kotlin.InterfaceC3810d
    public final void clear() {
        C3921s5.a(this.stack);
        p(this.root);
        n();
    }

    @Override // kotlin.InterfaceC3810d
    public void g(T node) {
        C3921s5.j(this.stack, a());
        p(node);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.InterfaceC3810d
    public void j() {
        p(C3921s5.i(this.stack));
    }

    public final T l() {
        return this.root;
    }

    protected final void m(List<T> list, int i11, int i12, int i13) {
        int i14 = i11 > i12 ? i12 : i12 - i13;
        if (i13 != 1) {
            List<T> listSubList = list.subList(i11, i13 + i11);
            List listN1 = u.n1(listSubList);
            listSubList.clear();
            list.addAll(i14, listN1);
            return;
        }
        if (i11 == i12 + 1 || i11 == i12 - 1) {
            list.set(i11, list.set(i12, list.get(i11)));
        } else {
            list.add(i14, list.remove(i11));
        }
    }

    protected abstract void n();

    protected final void o(List<T> list, int i11, int i12) {
        if (i12 == 1) {
            list.remove(i11);
        } else {
            list.subList(i11, i12 + i11).clear();
        }
    }

    protected void p(T t11) {
        this.current = t11;
    }
}
