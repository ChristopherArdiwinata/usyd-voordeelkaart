package v2;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC2370a;
import kotlin.EnumC2622y1;
import kotlin.InterfaceC2381c2;
import kotlin.InterfaceC2458w0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LazyListMeasureResult.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u009f\u0001\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0014\u0012\u0006\u0010\u0016\u001a\u00020\u0005\u0012\u0006\u0010\u0017\u001a\u00020\u0005\u0012\u0006\u0010\u0018\u001a\u00020\u0005\u0012\u0006\u0010\u0019\u001a\u00020\u0007\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001c\u001a\u00020\u0005\u0012\u0006\u0010\u001d\u001a\u00020\u0005¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u0004\u0018\u00010\u00002\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0007¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$H\u0096\u0001¢\u0006\u0004\b%\u0010&R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0017\u0010\f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b9\u00104\u001a\u0004\b:\u00106R\u0017\u0010\r\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b;\u00100\u001a\u0004\b<\u00102R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bI\u0010KR\u001a\u0010\u0016\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bL\u0010,\u001a\u0004\bA\u0010.R\u001a\u0010\u0017\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010,\u001a\u0004\b9\u0010.R\u001a\u0010\u0018\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bM\u0010,\u001a\u0004\b;\u0010.R\u001a\u0010\u0019\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u00100\u001a\u0004\bN\u00102R\u001a\u0010\u001b\u001a\u00020\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\b7\u0010QR\u001a\u0010\u001c\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u0010,\u001a\u0004\b3\u0010.R\u001a\u0010\u001d\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bG\u0010,\u001a\u0004\bE\u0010.R\u0011\u0010R\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bO\u00102R\u0014\u0010T\u001a\u00020S8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010HR\u0014\u0010U\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b=\u0010.R\u0014\u0010V\u001a\u00020\u00058\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b/\u0010.R\u0014\u0010W\u001a\u00020\u00058\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b+\u0010.R \u0010[\u001a\u000e\u0012\u0004\u0012\u00020Y\u0012\u0004\u0012\u00020\u00050X8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bL\u0010ZR\"\u0010_\u001a\u0010\u0012\u0004\u0012\u00020]\u0012\u0004\u0012\u00020$\u0018\u00010\\8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bM\u0010^¨\u0006`"}, d2 = {"Lv2/j0;", "Lv2/c0;", "Ll5/w0;", "Lv2/k0;", "firstVisibleItem", "", "firstVisibleItemScrollOffset", "", "canScrollForward", "", "consumedScroll", "measureResult", "scrollBackAmount", "remeasureNeeded", "Lf70/o0;", "coroutineScope", "Ll6/e;", "density", "Ll6/c;", "childConstraints", "", "visibleItemsInfo", "viewportStartOffset", "viewportEndOffset", "totalItemsCount", "reverseLayout", "Lp2/y1;", "orientation", "afterContentPadding", "mainAxisItemSpacing", "<init>", "(Lv2/k0;IZFLl5/w0;FZLf70/o0;Ll6/e;JLjava/util/List;IIIZLp2/y1;IILkotlin/jvm/internal/DefaultConstructorMarker;)V", "delta", "updateAnimations", "o", "(IZ)Lv2/j0;", "Ll30/j0;", "m", "()V", "a", "Lv2/k0;", "v", "()Lv2/k0;", "b", "I", "w", "()I", "c", "Z", "q", "()Z", "d", "F", "s", "()F", "e", "Ll5/w0;", "f", "y", "g", "getRemeasureNeeded", "h", "Lf70/o0;", "t", "()Lf70/o0;", "i", "Ll6/e;", "u", "()Ll6/e;", "j", "J", "r", "()J", "k", "Ljava/util/List;", "()Ljava/util/List;", "l", "n", "x", "p", "Lp2/y1;", "()Lp2/y1;", "canScrollBackward", "Ll6/s;", "viewportSize", "beforeContentPadding", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "", "Ll5/a;", "()Ljava/util/Map;", "alignmentLines", "Lkotlin/Function1;", "Ll5/c2;", "()Lz30/l;", "rulers", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j0 implements c0, InterfaceC2458w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final k0 firstVisibleItem;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int firstVisibleItemScrollOffset;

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
    private final long childConstraints;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final List<k0> visibleItemsInfo;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final int viewportStartOffset;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final int viewportEndOffset;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final int totalItemsCount;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final boolean reverseLayout;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final EnumC2622y1 orientation;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final int afterContentPadding;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final int mainAxisItemSpacing;

    public /* synthetic */ j0(k0 k0Var, int i11, boolean z11, float f11, InterfaceC2458w0 interfaceC2458w0, float f12, boolean z12, f70.o0 o0Var, l6.e eVar, long j11, List list, int i12, int i13, int i14, boolean z13, EnumC2622y1 enumC2622y1, int i15, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this(k0Var, i11, z11, f11, interfaceC2458w0, f12, z12, o0Var, eVar, j11, list, i12, i13, i14, z13, enumC2622y1, i15, i16);
    }

    @Override // v2.c0
    public long a() {
        return l6.s.c((((long) getF51352b()) & 4294967295L) | (((long) getF51351a()) << 32));
    }

    @Override // kotlin.InterfaceC2458w0
    /* JADX INFO: renamed from: b */
    public int getF51352b() {
        return this.measureResult.getF51352b();
    }

    @Override // kotlin.InterfaceC2458w0
    /* JADX INFO: renamed from: c */
    public int getF51351a() {
        return this.measureResult.getF51351a();
    }

    @Override // v2.c0
    /* JADX INFO: renamed from: d, reason: from getter */
    public int getAfterContentPadding() {
        return this.afterContentPadding;
    }

    @Override // v2.c0
    /* JADX INFO: renamed from: e, reason: from getter */
    public EnumC2622y1 getOrientation() {
        return this.orientation;
    }

    @Override // v2.c0
    /* JADX INFO: renamed from: f, reason: from getter */
    public int getViewportEndOffset() {
        return this.viewportEndOffset;
    }

    @Override // v2.c0
    /* JADX INFO: renamed from: g, reason: from getter */
    public int getTotalItemsCount() {
        return this.totalItemsCount;
    }

    @Override // v2.c0
    public int h() {
        return -getViewportStartOffset();
    }

    @Override // v2.c0
    /* JADX INFO: renamed from: i, reason: from getter */
    public int getViewportStartOffset() {
        return this.viewportStartOffset;
    }

    @Override // v2.c0
    /* JADX INFO: renamed from: j, reason: from getter */
    public int getMainAxisItemSpacing() {
        return this.mainAxisItemSpacing;
    }

    @Override // v2.c0
    public List<k0> k() {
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

    public final j0 o(int delta, boolean updateAnimations) {
        k0 k0Var;
        if (!this.remeasureNeeded && !k().isEmpty() && (k0Var = this.firstVisibleItem) != null) {
            int mainAxisSizeWithSpacings = k0Var.getMainAxisSizeWithSpacings();
            int i11 = this.firstVisibleItemScrollOffset - delta;
            if (i11 >= 0 && i11 < mainAxisSizeWithSpacings) {
                k0 k0Var2 = (k0) kotlin.collections.u.s0(k());
                k0 k0Var3 = (k0) kotlin.collections.u.E0(k());
                if (!k0Var2.getNonScrollableItem() && !k0Var3.getNonScrollableItem() && (delta >= 0 ? Math.min(getViewportStartOffset() - k0Var2.getOffset(), getViewportEndOffset() - k0Var3.getOffset()) > delta : Math.min((k0Var2.getOffset() + k0Var2.getMainAxisSizeWithSpacings()) - getViewportStartOffset(), (k0Var3.getOffset() + k0Var3.getMainAxisSizeWithSpacings()) - getViewportEndOffset()) > (-delta))) {
                    List<k0> listK = k();
                    int size = listK.size();
                    for (int i12 = 0; i12 < size; i12++) {
                        listK.get(i12).b(delta, updateAnimations);
                    }
                    return new j0(this.firstVisibleItem, this.firstVisibleItemScrollOffset - delta, this.canScrollForward || delta > 0, delta, this.measureResult, this.scrollBackAmount, this.remeasureNeeded, this.coroutineScope, this.density, this.childConstraints, k(), getViewportStartOffset(), getViewportEndOffset(), getTotalItemsCount(), getReverseLayout(), getOrientation(), getAfterContentPadding(), getMainAxisItemSpacing(), null);
                }
            }
        }
        return null;
    }

    public final boolean p() {
        k0 k0Var = this.firstVisibleItem;
        return ((k0Var != null ? k0Var.getIndex() : 0) == 0 && this.firstVisibleItemScrollOffset == 0) ? false : true;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final boolean getCanScrollForward() {
        return this.canScrollForward;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final long getChildConstraints() {
        return this.childConstraints;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final float getConsumedScroll() {
        return this.consumedScroll;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final f70.o0 getCoroutineScope() {
        return this.coroutineScope;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final l6.e getDensity() {
        return this.density;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final k0 getFirstVisibleItem() {
        return this.firstVisibleItem;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final int getFirstVisibleItemScrollOffset() {
        return this.firstVisibleItemScrollOffset;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public boolean getReverseLayout() {
        return this.reverseLayout;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final float getScrollBackAmount() {
        return this.scrollBackAmount;
    }

    private j0(k0 k0Var, int i11, boolean z11, float f11, InterfaceC2458w0 interfaceC2458w0, float f12, boolean z12, f70.o0 o0Var, l6.e eVar, long j11, List<k0> list, int i12, int i13, int i14, boolean z13, EnumC2622y1 enumC2622y1, int i15, int i16) {
        this.firstVisibleItem = k0Var;
        this.firstVisibleItemScrollOffset = i11;
        this.canScrollForward = z11;
        this.consumedScroll = f11;
        this.measureResult = interfaceC2458w0;
        this.scrollBackAmount = f12;
        this.remeasureNeeded = z12;
        this.coroutineScope = o0Var;
        this.density = eVar;
        this.childConstraints = j11;
        this.visibleItemsInfo = list;
        this.viewportStartOffset = i12;
        this.viewportEndOffset = i13;
        this.totalItemsCount = i14;
        this.reverseLayout = z13;
        this.orientation = enumC2622y1;
        this.afterContentPadding = i15;
        this.mainAxisItemSpacing = i16;
    }
}
