package v2;

import com.adyen.threeds2.R;
import kotlin.C3660k1;
import kotlin.InterfaceC3685q2;
import kotlin.Metadata;

/* JADX INFO: compiled from: LazyListPrefetchStrategy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u00020\u0002*\u00020\t2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000f\u001a\u00020\u0006*\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0015\u001a\u00020\u0006*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0017\u001a\u00020\u0006*\u00020\u00112\u0006\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001b\u001a\u00020\u0006*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0018\u0010\"\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010!R\u0016\u0010$\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010#R\u0016\u0010%\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001dR\u0016\u0010'\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010&¨\u0006("}, d2 = {"Lv2/a;", "Lv2/o0;", "", "initialNestedPrefetchItemCount", "<init>", "(I)V", "Ll30/j0;", "g", "()V", "Lv2/c0;", "", "scrollingForward", "e", "(Lv2/c0;Z)I", "currentPrefetchingIndex", "f", "(Lv2/c0;IZ)V", "Lv2/n0;", "", "delta", "layoutInfo", "d", "(Lv2/n0;FLv2/c0;)V", "c", "(Lv2/n0;Lv2/c0;)V", "Lx2/q2;", "firstVisibleItemIndex", "a", "(Lx2/q2;I)V", "I", "b", "indexToPrefetch", "Lx2/k1$b;", "Lx2/k1$b;", "currentPrefetchHandle", "Z", "wasScrollingForward", "previousPassItemCount", "F", "previousPassDelta", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class a implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int initialNestedPrefetchItemCount;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private C3660k1.b currentPrefetchHandle;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean wasScrollingForward;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private float previousPassDelta;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int indexToPrefetch = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int previousPassItemCount = -1;

    public a(int i11) {
        this.initialNestedPrefetchItemCount = i11;
    }

    private final int e(c0 c0Var, boolean z11) {
        return z11 ? ((r) kotlin.collections.u.E0(c0Var.k())).getIndex() + 1 : ((r) kotlin.collections.u.s0(c0Var.k())).getIndex() - 1;
    }

    private final void f(c0 c0Var, int i11, boolean z11) {
        if (i11 == -1 || c0Var.k().isEmpty() || i11 == e(c0Var, z11)) {
            return;
        }
        g();
    }

    private final void g() {
        this.indexToPrefetch = -1;
        C3660k1.b bVar = this.currentPrefetchHandle;
        if (bVar != null) {
            bVar.cancel();
        }
        this.currentPrefetchHandle = null;
    }

    @Override // v2.o0
    public void a(InterfaceC3685q2 interfaceC3685q2, int i11) {
        int nestedPrefetchItemCount = interfaceC3685q2.getNestedPrefetchItemCount() == -1 ? this.initialNestedPrefetchItemCount : interfaceC3685q2.getNestedPrefetchItemCount();
        for (int i12 = 0; i12 < nestedPrefetchItemCount; i12++) {
            interfaceC3685q2.a(i11 + i12);
        }
    }

    @Override // v2.o0
    public void c(n0 n0Var, c0 c0Var) {
        f(c0Var, this.indexToPrefetch, this.wasScrollingForward);
        int iG = c0Var.g();
        int i11 = this.previousPassItemCount;
        if (i11 != -1 && this.previousPassDelta != 0.0f && i11 != iG && !c0Var.k().isEmpty()) {
            int iE = e(c0Var, this.previousPassDelta < 0.0f);
            if (iE >= 0 && iE < iG) {
                this.indexToPrefetch = iE;
                this.currentPrefetchHandle = n0.a(n0Var, iE, null, 2, null);
            }
        }
        this.previousPassItemCount = iG;
    }

    @Override // v2.o0
    public void d(n0 n0Var, float f11, c0 c0Var) {
        C3660k1.b bVar;
        C3660k1.b bVar2;
        if (!c0Var.k().isEmpty()) {
            boolean z11 = f11 < 0.0f;
            int iE = e(c0Var, z11);
            if (iE >= 0 && iE < c0Var.g()) {
                if (iE != this.indexToPrefetch) {
                    if (this.wasScrollingForward != z11) {
                        g();
                    }
                    this.wasScrollingForward = z11;
                    this.indexToPrefetch = iE;
                    this.currentPrefetchHandle = n0.a(n0Var, iE, null, 2, null);
                }
                if (z11) {
                    r rVar = (r) kotlin.collections.u.E0(c0Var.k());
                    if (((rVar.getOffset() + rVar.a()) + c0Var.j()) - c0Var.f() < (-f11) && (bVar2 = this.currentPrefetchHandle) != null) {
                        bVar2.a();
                    }
                } else if (c0Var.i() - ((r) kotlin.collections.u.s0(c0Var.k())).getOffset() < f11 && (bVar = this.currentPrefetchHandle) != null) {
                    bVar.a();
                }
            }
        }
        this.previousPassDelta = f11;
    }
}
