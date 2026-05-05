package w2;

import com.adyen.threeds2.R;
import kotlin.C3660k1;
import kotlin.EnumC2622y1;
import kotlin.InterfaceC3685q2;
import kotlin.Metadata;

/* JADX INFO: compiled from: LazyGridPrefetchStrategy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\r\u001a\u00020\u0002*\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u000f\u001a\u00020\u0002*\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0016\u001a\u00020\n*\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0018\u001a\u00020\n*\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001c\u001a\u00020\n*\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001eR\u0016\u0010 \u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010#R\u0016\u0010&\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010%R\u0016\u0010'\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001eR\u0016\u0010)\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010(¨\u0006*"}, d2 = {"Lw2/a;", "Lw2/v0;", "", "initialNestedPrefetchItemCount", "<init>", "(I)V", "Lw2/h0;", "currentPrefetchingLineIndex", "", "scrollingForward", "Ll30/j0;", "g", "(Lw2/h0;IZ)V", "f", "(Lw2/h0;Z)I", "e", "h", "()V", "Lw2/u0;", "", "delta", "layoutInfo", "c", "(Lw2/u0;FLw2/h0;)V", "d", "(Lw2/u0;Lw2/h0;)V", "Lx2/q2;", "firstVisibleItemIndex", "a", "(Lx2/q2;I)V", "I", "b", "lineToPrefetch", "Lb4/c;", "Lx2/k1$b;", "Lb4/c;", "currentLinePrefetchHandles", "Z", "wasScrollingForward", "previousPassItemCount", "F", "previousPassDelta", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class a implements v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int initialNestedPrefetchItemCount;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean wasScrollingForward;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private float previousPassDelta;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int lineToPrefetch = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final b4.c<C3660k1.b> currentLinePrefetchHandles = new b4.c<>(new C3660k1.b[16], 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int previousPassItemCount = -1;

    public a(int i11) {
        this.initialNestedPrefetchItemCount = i11;
    }

    private final int e(h0 h0Var, boolean z11) {
        return z11 ? ((q) kotlin.collections.u.E0(h0Var.k())).getIndex() + 1 : ((q) kotlin.collections.u.s0(h0Var.k())).getIndex() - 1;
    }

    private final int f(h0 h0Var, boolean z11) {
        if (z11) {
            q qVar = (q) kotlin.collections.u.E0(h0Var.k());
            return (h0Var.e() == EnumC2622y1.Vertical ? qVar.a() : qVar.h()) + 1;
        }
        q qVar2 = (q) kotlin.collections.u.s0(h0Var.k());
        return (h0Var.e() == EnumC2622y1.Vertical ? qVar2.a() : qVar2.h()) - 1;
    }

    private final void g(h0 h0Var, int i11, boolean z11) {
        if (i11 == -1 || h0Var.k().isEmpty() || i11 == f(h0Var, z11)) {
            return;
        }
        h();
    }

    private final void h() {
        this.lineToPrefetch = -1;
        b4.c<C3660k1.b> cVar = this.currentLinePrefetchHandles;
        C3660k1.b[] bVarArr = cVar.content;
        int size = cVar.getSize();
        for (int i11 = 0; i11 < size; i11++) {
            bVarArr[i11].cancel();
        }
        this.currentLinePrefetchHandles.h();
    }

    @Override // w2.v0
    public void a(InterfaceC3685q2 interfaceC3685q2, int i11) {
        int nestedPrefetchItemCount = interfaceC3685q2.getNestedPrefetchItemCount() == -1 ? this.initialNestedPrefetchItemCount : interfaceC3685q2.getNestedPrefetchItemCount();
        for (int i12 = 0; i12 < nestedPrefetchItemCount; i12++) {
            interfaceC3685q2.a(i11 + i12);
        }
    }

    @Override // w2.v0
    public void c(u0 u0Var, float f11, h0 h0Var) {
        if (!h0Var.k().isEmpty()) {
            int i11 = 0;
            boolean z11 = f11 < 0.0f;
            int iF = f(h0Var, z11);
            int iE = e(h0Var, z11);
            if (iE >= 0 && iE < h0Var.g()) {
                if (iF != this.lineToPrefetch && iF >= 0) {
                    if (this.wasScrollingForward != z11) {
                        b4.c<C3660k1.b> cVar = this.currentLinePrefetchHandles;
                        C3660k1.b[] bVarArr = cVar.content;
                        int size = cVar.getSize();
                        for (int i12 = 0; i12 < size; i12++) {
                            bVarArr[i12].cancel();
                        }
                    }
                    this.wasScrollingForward = z11;
                    this.lineToPrefetch = iF;
                    this.currentLinePrefetchHandles.h();
                    b4.c<C3660k1.b> cVar2 = this.currentLinePrefetchHandles;
                    cVar2.e(cVar2.getSize(), u0Var.a(iF));
                }
                if (z11) {
                    q qVar = (q) kotlin.collections.u.E0(h0Var.k());
                    if (((q2.e.b(qVar, h0Var.e()) + q2.e.c(qVar, h0Var.e())) + h0Var.j()) - h0Var.f() < (-f11)) {
                        b4.c<C3660k1.b> cVar3 = this.currentLinePrefetchHandles;
                        C3660k1.b[] bVarArr2 = cVar3.content;
                        int size2 = cVar3.getSize();
                        while (i11 < size2) {
                            bVarArr2[i11].a();
                            i11++;
                        }
                    }
                } else if (h0Var.i() - q2.e.b((q) kotlin.collections.u.s0(h0Var.k()), h0Var.e()) < f11) {
                    b4.c<C3660k1.b> cVar4 = this.currentLinePrefetchHandles;
                    C3660k1.b[] bVarArr3 = cVar4.content;
                    int size3 = cVar4.getSize();
                    while (i11 < size3) {
                        bVarArr3[i11].a();
                        i11++;
                    }
                }
            }
        }
        this.previousPassDelta = f11;
    }

    @Override // w2.v0
    public void d(u0 u0Var, h0 h0Var) {
        g(h0Var, this.lineToPrefetch, this.wasScrollingForward);
        int iG = h0Var.g();
        int i11 = this.previousPassItemCount;
        if (i11 != -1 && this.previousPassDelta != 0.0f && i11 != iG && !h0Var.k().isEmpty()) {
            int iF = f(h0Var, this.previousPassDelta < 0.0f);
            int iE = e(h0Var, this.previousPassDelta < 0.0f);
            if (iE >= 0 && iE < h0Var.g() && iF != this.lineToPrefetch && iF >= 0) {
                this.lineToPrefetch = iF;
                this.currentLinePrefetchHandles.h();
                b4.c<C3660k1.b> cVar = this.currentLinePrefetchHandles;
                cVar.e(cVar.getSize(), u0Var.a(iF));
            }
        }
        this.previousPassItemCount = iG;
    }
}
