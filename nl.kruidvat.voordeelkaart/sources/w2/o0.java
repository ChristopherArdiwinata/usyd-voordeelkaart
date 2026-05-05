package w2;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC2370a;
import kotlin.EnumC2622y1;
import kotlin.InterfaceC2381c2;
import kotlin.InterfaceC2458w0;
import kotlin.Metadata;

/* JADX INFO: compiled from: LazyGridMeasureResult.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002BÙ\u0001\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0005\u0012$\u0010\u0017\u001a \u0012\u0004\u0012\u00020\u0005\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00160\u00150\u00140\u0013\u0012\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0013\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0014\u0012\u0006\u0010\u001b\u001a\u00020\u0005\u0012\u0006\u0010\u001c\u001a\u00020\u0005\u0012\u0006\u0010\u001d\u001a\u00020\u0005\u0012\u0006\u0010\u001e\u001a\u00020\u0007\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010!\u001a\u00020\u0005\u0012\u0006\u0010\"\u001a\u00020\u0005¢\u0006\u0004\b#\u0010$J\u001f\u0010'\u001a\u0004\u0018\u00010\u00002\u0006\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u0007¢\u0006\u0004\b'\u0010(J\u0010\u0010*\u001a\u00020)H\u0096\u0001¢\u0006\u0004\b*\u0010+R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0017\u0010\f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b>\u00109\u001a\u0004\b?\u0010;R\u0017\u0010\r\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b@\u00105\u001a\u0004\bA\u00107R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0017\u0010\u0012\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bJ\u00101\u001a\u0004\bK\u00103R5\u0010\u0017\u001a \u0012\u0004\u0012\u00020\u0005\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00160\u00150\u00140\u00138\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR#\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00138\u0006¢\u0006\f\n\u0004\bP\u0010M\u001a\u0004\bQ\u0010OR \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010R\u001a\u0004\bL\u0010SR\u001a\u0010\u001b\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bT\u00101\u001a\u0004\bF\u00103R\u001a\u0010\u001c\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u00101\u001a\u0004\b>\u00103R\u001a\u0010\u001d\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bU\u00101\u001a\u0004\b@\u00103R\u001a\u0010\u001e\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u00105\u001a\u0004\bV\u00107R\u001a\u0010 \u001a\u00020\u001f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b:\u0010W\u001a\u0004\b<\u0010XR\u001a\u0010!\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bD\u00101\u001a\u0004\b8\u00103R\u001a\u0010\"\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bH\u00101\u001a\u0004\bJ\u00103R\u0011\u0010Y\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bU\u00107R\u0014\u0010\\\u001a\u00020Z8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010[R\u0014\u0010]\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u00103R\u0014\u0010^\u001a\u00020\u00058\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b4\u00103R\u0014\u0010_\u001a\u00020\u00058\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b0\u00103R \u0010c\u001a\u000e\u0012\u0004\u0012\u00020a\u0012\u0004\u0012\u00020\u00050`8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bP\u0010bR\"\u0010e\u001a\u0010\u0012\u0004\u0012\u00020d\u0012\u0004\u0012\u00020)\u0018\u00010\u00138VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bT\u0010O¨\u0006f"}, d2 = {"Lw2/o0;", "Lw2/h0;", "Ll5/w0;", "Lw2/r0;", "firstVisibleLine", "", "firstVisibleLineScrollOffset", "", "canScrollForward", "", "consumedScroll", "measureResult", "scrollBackAmount", "remeasureNeeded", "Lf70/o0;", "coroutineScope", "Ll6/e;", "density", "slotsPerLine", "Lkotlin/Function1;", "", "Ll30/s;", "Ll6/c;", "prefetchInfoRetriever", "lineIndexProvider", "Lw2/p0;", "visibleItemsInfo", "viewportStartOffset", "viewportEndOffset", "totalItemsCount", "reverseLayout", "Lp2/y1;", "orientation", "afterContentPadding", "mainAxisItemSpacing", "<init>", "(Lw2/r0;IZFLl5/w0;FZLf70/o0;Ll6/e;ILz30/l;Lz30/l;Ljava/util/List;IIIZLp2/y1;II)V", "delta", "updateAnimations", "o", "(IZ)Lw2/o0;", "Ll30/j0;", "m", "()V", "a", "Lw2/r0;", "u", "()Lw2/r0;", "b", "I", "v", "()I", "c", "Z", "q", "()Z", "d", "F", "r", "()F", "e", "Ll5/w0;", "f", "y", "g", "getRemeasureNeeded", "h", "Lf70/o0;", "s", "()Lf70/o0;", "i", "Ll6/e;", "t", "()Ll6/e;", "j", "getSlotsPerLine", "k", "Lz30/l;", "w", "()Lz30/l;", "l", "getLineIndexProvider", "Ljava/util/List;", "()Ljava/util/List;", "n", "p", "x", "Lp2/y1;", "()Lp2/y1;", "canScrollBackward", "Ll6/s;", "()J", "viewportSize", "beforeContentPadding", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "", "Ll5/a;", "()Ljava/util/Map;", "alignmentLines", "Ll5/c2;", "rulers", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o0 implements h0, InterfaceC2458w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final r0 firstVisibleLine;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int firstVisibleLineScrollOffset;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean canScrollForward;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final float consumedScroll;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2458w0 measureResult;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final float scrollBackAmount;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final boolean remeasureNeeded;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final f70.o0 coroutineScope;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final l6.e density;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final int slotsPerLine;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final z30.l<Integer, List<l30.s<Integer, l6.c>>> prefetchInfoRetriever;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final z30.l<Integer, Integer> lineIndexProvider;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final List<p0> visibleItemsInfo;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final int viewportStartOffset;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final int viewportEndOffset;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final int totalItemsCount;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final boolean reverseLayout;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final EnumC2622y1 orientation;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final int afterContentPadding;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final int mainAxisItemSpacing;

    /* JADX WARN: Multi-variable type inference failed */
    public o0(r0 r0Var, int i11, boolean z11, float f11, InterfaceC2458w0 interfaceC2458w0, float f12, boolean z12, f70.o0 o0Var, l6.e eVar, int i12, z30.l<? super Integer, ? extends List<l30.s<Integer, l6.c>>> lVar, z30.l<? super Integer, Integer> lVar2, List<p0> list, int i13, int i14, int i15, boolean z13, EnumC2622y1 enumC2622y1, int i16, int i17) {
        this.firstVisibleLine = r0Var;
        this.firstVisibleLineScrollOffset = i11;
        this.canScrollForward = z11;
        this.consumedScroll = f11;
        this.measureResult = interfaceC2458w0;
        this.scrollBackAmount = f12;
        this.remeasureNeeded = z12;
        this.coroutineScope = o0Var;
        this.density = eVar;
        this.slotsPerLine = i12;
        this.prefetchInfoRetriever = lVar;
        this.lineIndexProvider = lVar2;
        this.visibleItemsInfo = list;
        this.viewportStartOffset = i13;
        this.viewportEndOffset = i14;
        this.totalItemsCount = i15;
        this.reverseLayout = z13;
        this.orientation = enumC2622y1;
        this.afterContentPadding = i16;
        this.mainAxisItemSpacing = i17;
    }

    @Override // w2.h0
    public long a() {
        return l6.s.c((((long) getHeight()) & 4294967295L) | (((long) getWidth()) << 32));
    }

    @Override // kotlin.InterfaceC2458w0
    /* JADX INFO: renamed from: b */
    public int getHeight() {
        return this.measureResult.getHeight();
    }

    @Override // kotlin.InterfaceC2458w0
    /* JADX INFO: renamed from: c */
    public int getWidth() {
        return this.measureResult.getWidth();
    }

    @Override // w2.h0
    /* JADX INFO: renamed from: d, reason: from getter */
    public int getAfterContentPadding() {
        return this.afterContentPadding;
    }

    @Override // w2.h0
    /* JADX INFO: renamed from: e, reason: from getter */
    public EnumC2622y1 getOrientation() {
        return this.orientation;
    }

    @Override // w2.h0
    /* JADX INFO: renamed from: f, reason: from getter */
    public int getViewportEndOffset() {
        return this.viewportEndOffset;
    }

    @Override // w2.h0
    /* JADX INFO: renamed from: g, reason: from getter */
    public int getTotalItemsCount() {
        return this.totalItemsCount;
    }

    @Override // w2.h0
    public int h() {
        return -getViewportStartOffset();
    }

    @Override // w2.h0
    /* JADX INFO: renamed from: i, reason: from getter */
    public int getViewportStartOffset() {
        return this.viewportStartOffset;
    }

    @Override // w2.h0
    /* JADX INFO: renamed from: j, reason: from getter */
    public int getMainAxisItemSpacing() {
        return this.mainAxisItemSpacing;
    }

    @Override // w2.h0
    public List<p0> k() {
        return this.visibleItemsInfo;
    }

    @Override // kotlin.InterfaceC2458w0
    public Map<AbstractC2370a, Integer> l() {
        return this.measureResult.l();
    }

    @Override // kotlin.InterfaceC2458w0
    public void m() {
        this.measureResult.m();
    }

    @Override // kotlin.InterfaceC2458w0
    public z30.l<InterfaceC2381c2, l30.j0> n() {
        return this.measureResult.n();
    }

    public final o0 o(int delta, boolean updateAnimations) {
        r0 r0Var;
        if (!this.remeasureNeeded && !k().isEmpty() && (r0Var = this.firstVisibleLine) != null) {
            int mainAxisSizeWithSpacings = r0Var.getMainAxisSizeWithSpacings();
            int i11 = this.firstVisibleLineScrollOffset - delta;
            if (i11 >= 0 && i11 < mainAxisSizeWithSpacings) {
                p0 p0Var = (p0) kotlin.collections.u.s0(k());
                p0 p0Var2 = (p0) kotlin.collections.u.E0(k());
                if (!p0Var.getNonScrollableItem() && !p0Var2.getNonScrollableItem() && (delta >= 0 ? Math.min(getViewportStartOffset() - q2.e.b(p0Var, getOrientation()), getViewportEndOffset() - q2.e.b(p0Var2, getOrientation())) > delta : Math.min((q2.e.b(p0Var, getOrientation()) + p0Var.getMainAxisSizeWithSpacings()) - getViewportStartOffset(), (q2.e.b(p0Var2, getOrientation()) + p0Var2.getMainAxisSizeWithSpacings()) - getViewportEndOffset()) > (-delta))) {
                    List<p0> listK = k();
                    int size = listK.size();
                    for (int i12 = 0; i12 < size; i12++) {
                        listK.get(i12).o(delta, updateAnimations);
                    }
                    return new o0(this.firstVisibleLine, this.firstVisibleLineScrollOffset - delta, this.canScrollForward || delta > 0, delta, this.measureResult, this.scrollBackAmount, this.remeasureNeeded, this.coroutineScope, this.density, this.slotsPerLine, this.prefetchInfoRetriever, this.lineIndexProvider, k(), getViewportStartOffset(), getViewportEndOffset(), getTotalItemsCount(), getReverseLayout(), getOrientation(), getAfterContentPadding(), getMainAxisItemSpacing());
                }
            }
        }
        return null;
    }

    public final boolean p() {
        r0 r0Var = this.firstVisibleLine;
        return ((r0Var != null ? r0Var.getIndex() : 0) == 0 && this.firstVisibleLineScrollOffset == 0) ? false : true;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final boolean getCanScrollForward() {
        return this.canScrollForward;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final float getConsumedScroll() {
        return this.consumedScroll;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final f70.o0 getCoroutineScope() {
        return this.coroutineScope;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final l6.e getDensity() {
        return this.density;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final r0 getFirstVisibleLine() {
        return this.firstVisibleLine;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final int getFirstVisibleLineScrollOffset() {
        return this.firstVisibleLineScrollOffset;
    }

    public final z30.l<Integer, List<l30.s<Integer, l6.c>>> w() {
        return this.prefetchInfoRetriever;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public boolean getReverseLayout() {
        return this.reverseLayout;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final float getScrollBackAmount() {
        return this.scrollBackAmount;
    }
}
