package d8;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.AbstractC3788a;
import kotlin.Metadata;

/* JADX INFO: compiled from: Applier.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010!\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ'\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Ld8/b;", "Lz3/a;", "Ld8/k;", "Ld8/p;", "root", "<init>", "(Ld8/p;)V", "Ll30/j0;", "n", "()V", "", "index", "instance", "r", "(ILd8/k;)V", "s", "from", "to", "count", "c", "(III)V", "b", "(II)V", "e", "I", "newRootMaxDepth", "", "q", "()Ljava/util/List;", "currentChildren", "glance_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b extends AbstractC3788a<k> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final int newRootMaxDepth;

    public b(p pVar) {
        super(pVar);
        this.newRootMaxDepth = pVar.getMaxDepth();
    }

    private final List<k> q() {
        k kVarA = a();
        if (kVarA instanceof p) {
            return ((p) kVarA).b();
        }
        throw new IllegalStateException("Current node cannot accept children");
    }

    @Override // kotlin.InterfaceC3810d
    public void b(int index, int count) {
        o(q(), index, count);
    }

    @Override // kotlin.InterfaceC3810d
    public void c(int from, int to2, int count) {
        m(q(), from, to2, count);
    }

    @Override // kotlin.AbstractC3788a
    protected void n() {
        k kVarL = l();
        kotlin.jvm.internal.s.g(kVarL, "null cannot be cast to non-null type androidx.glance.EmittableWithChildren");
        ((p) kVarL).b().clear();
    }

    @Override // kotlin.InterfaceC3810d
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void d(int index, k instance) {
        k kVarA = a();
        kotlin.jvm.internal.s.g(kVarA, "null cannot be cast to non-null type androidx.glance.EmittableWithChildren");
        if (((p) kVarA).getMaxDepth() > 0) {
            if (instance instanceof p) {
                p pVar = (p) instance;
                pVar.g(pVar.getResetsDepthForChildren() ? this.newRootMaxDepth : r0.getMaxDepth() - 1);
            }
            q().add(index, instance);
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Too many embedded views for the current surface. The maximum depth is: ");
        k kVarL = l();
        kotlin.jvm.internal.s.g(kVarL, "null cannot be cast to non-null type androidx.glance.EmittableWithChildren");
        sb2.append(((p) kVarL).getMaxDepth());
        throw new IllegalArgumentException(sb2.toString().toString());
    }

    @Override // kotlin.InterfaceC3810d
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void f(int index, k instance) {
    }
}
