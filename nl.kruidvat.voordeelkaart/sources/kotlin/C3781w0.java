package kotlin;

import com.adyen.threeds2.R;
import kotlin.C3634e1;
import kotlin.C3675o0;
import kotlin.C3835g3;
import kotlin.C3941v4;
import kotlin.InterfaceC3827f2;
import kotlin.InterfaceC3834g2;
import kotlin.Metadata;

/* JADX INFO: renamed from: y2.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PagerScrollPosition.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u000eJ\u001d\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001f\u0010 R+\u0010\u0003\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$\"\u0004\b%\u0010\u001dR+\u0010\u0005\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00048F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(\"\u0004\b)\u0010\u001aR\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010/\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010.R\u0017\u00103\u001a\u0002008\u0006¢\u0006\f\n\u0004\b\u0014\u00101\u001a\u0004\b+\u00102¨\u00064"}, d2 = {"Ly2/w0;", "", "", "currentPage", "", "currentPageOffsetFraction", "Ly2/h1;", "state", "<init>", "(IFLy2/h1;)V", "page", "offsetFraction", "Ll30/j0;", "i", "(IF)V", "Ly2/t0;", "measureResult", "k", "(Ly2/t0;)V", "index", "f", "Ly2/k0;", "itemProvider", "e", "(Ly2/k0;I)I", "j", "(F)V", "delta", "a", "(I)V", "Ly2/h1;", "getState", "()Ly2/h1;", "<set-?>", "b", "Lz3/g2;", "()I", "g", "c", "Lz3/f2;", "()F", "h", "", "d", "Z", "hadFirstNotEmptyLayout", "Ljava/lang/Object;", "lastKnownCurrentPageKey", "Lx2/e1;", "Lx2/e1;", "()Lx2/e1;", "nearestRangeState", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3781w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final AbstractC3745h1 state;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3834g2 currentPage;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3827f2 currentPageOffsetFraction;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean hadFirstNotEmptyLayout;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private Object lastKnownCurrentPageKey;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final C3634e1 nearestRangeState;

    public C3781w0(int i11, float f11, AbstractC3745h1 abstractC3745h1) {
        this.state = abstractC3745h1;
        this.currentPage = C3941v4.a(i11);
        this.currentPageOffsetFraction = C3835g3.a(f11);
        this.nearestRangeState = new C3634e1(i11, 30, 100);
    }

    private final void g(int i11) {
        this.currentPage.k(i11);
    }

    private final void h(float f11) {
        this.currentPageOffsetFraction.J(f11);
    }

    private final void i(int page, float offsetFraction) {
        g(page);
        this.nearestRangeState.d(page);
        h(offsetFraction);
    }

    public final void a(int delta) {
        h(c() + (this.state.P() == 0 ? 0.0f : delta / this.state.P()));
    }

    public final int b() {
        return this.currentPage.g();
    }

    public final float c() {
        return this.currentPageOffsetFraction.a();
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final C3634e1 getNearestRangeState() {
        return this.nearestRangeState;
    }

    public final int e(C3753k0 itemProvider, int index) {
        int iA = C3675o0.a(itemProvider, this.lastKnownCurrentPageKey, index);
        if (index != iA) {
            g(iA);
            this.nearestRangeState.d(index);
        }
        return iA;
    }

    public final void f(int index, float offsetFraction) {
        i(index, offsetFraction);
        this.lastKnownCurrentPageKey = null;
    }

    public final void j(float offsetFraction) {
        h(offsetFraction);
    }

    public final void k(C3775t0 measureResult) {
        C3758m currentPage = measureResult.getCurrentPage();
        this.lastKnownCurrentPageKey = currentPage != null ? currentPage.getKey() : null;
        if (this.hadFirstNotEmptyLayout || !measureResult.k().isEmpty()) {
            this.hadFirstNotEmptyLayout = true;
            C3758m currentPage2 = measureResult.getCurrentPage();
            i(currentPage2 != null ? currentPage2.getIndex() : 0, measureResult.getCurrentPageOffsetFraction());
        }
    }
}
