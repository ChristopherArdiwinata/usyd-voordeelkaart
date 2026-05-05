package kotlin;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import f70.o0;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC2370a;
import kotlin.EnumC2622y1;
import kotlin.InterfaceC2381c2;
import kotlin.InterfaceC2458w0;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import l6.e;
import l6.s;
import q2.o;
import z30.l;

/* JADX INFO: renamed from: y2.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PagerMeasureResult.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b3\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002BÑ\u0001\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0006\u0012\u0006\u0010\u0016\u001a\u00020\u000e\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u0002\u0012\u0006\u0010\u001a\u001a\u00020\u000e\u0012\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u0004\u0018\u00010\u00002\u0006\u0010%\u001a\u00020\u0006¢\u0006\u0004\b&\u0010'J\u0010\u0010)\u001a\u00020(H\u0096\u0001¢\u0006\u0004\b)\u0010*R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001a\u0010\b\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b3\u00100\u001a\u0004\b4\u00102R\u001a\u0010\t\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b5\u00100\u001a\u0004\b5\u00102R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b6\u00108R\u001a\u0010\f\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b9\u00100\u001a\u0004\b:\u00102R\u001a\u0010\r\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b;\u00100\u001a\u0004\b9\u00102R\u001a\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b;\u0010>R\u001a\u0010\u0010\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b:\u00100\u001a\u0004\b?\u00102R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b1\u0010@\u001a\u0004\bA\u0010BR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b-\u0010@\u001a\u0004\bC\u0010BR\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0017\u0010\u0015\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b)\u00100\u001a\u0004\bH\u00102R\u0017\u0010\u0016\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\bI\u0010=\u001a\u0004\bJ\u0010>R\u001a\u0010\u0018\u001a\u00020\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b4\u0010K\u001a\u0004\bL\u0010MR\u0014\u0010\u0019\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010NR\u0017\u0010\u001a\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\bL\u0010=\u001a\u0004\bO\u0010>R\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b&\u0010,\u001a\u0004\bP\u0010.R\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\bQ\u0010,\u001a\u0004\bR\u0010.R\u0017\u0010\u001e\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\bJ\u0010S\u001a\u0004\bT\u0010UR\u0017\u0010 \u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u0017\u0010\"\u001a\u00020!8\u0006¢\u0006\f\n\u0004\bT\u0010Z\u001a\u0004\bV\u0010[R\u0014\u0010]\u001a\u00020\\8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010[R\u0014\u0010^\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u00102R\u0011\u0010_\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\bQ\u0010>R\u0014\u0010`\u001a\u00020\u00068\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b3\u00102R\u0014\u0010a\u001a\u00020\u00068\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b/\u00102R \u0010e\u001a\u000e\u0012\u0004\u0012\u00020c\u0012\u0004\u0012\u00020\u00060b8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bD\u0010dR\"\u0010i\u001a\u0010\u0012\u0004\u0012\u00020g\u0012\u0004\u0012\u00020(\u0018\u00010f8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bI\u0010h¨\u0006j"}, d2 = {"Ly2/t0;", "Ly2/f0;", "Ll5/w0;", "", "Ly2/m;", "visiblePagesInfo", "", "pageSize", "pageSpacing", "afterContentPadding", "Lp2/y1;", "orientation", "viewportStartOffset", "viewportEndOffset", "", "reverseLayout", "beyondViewportPageCount", "firstVisiblePage", "currentPage", "", "currentPageOffsetFraction", "firstVisiblePageScrollOffset", "canScrollForward", "Lq2/o;", "snapPosition", "measureResult", "remeasureNeeded", "extraPagesBefore", "extraPagesAfter", "Lf70/o0;", "coroutineScope", "Ll6/e;", "density", "Ll6/c;", "childConstraints", "<init>", "(Ljava/util/List;IIILp2/y1;IIZILy2/m;Ly2/m;FIZLq2/o;Ll5/w0;ZLjava/util/List;Ljava/util/List;Lf70/o0;Ll6/e;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "delta", "r", "(I)Ly2/t0;", "Ll30/j0;", "m", "()V", "a", "Ljava/util/List;", "k", "()Ljava/util/List;", "b", "I", "j", "()I", "c", "o", "d", "e", "Lp2/y1;", "()Lp2/y1;", "f", "i", "g", "h", "Z", "()Z", "p", "Ly2/m;", "B", "()Ly2/m;", "w", "l", "F", "x", "()F", "C", "n", "t", "Lq2/o;", "q", "()Lq2/o;", "Ll5/w0;", "getRemeasureNeeded", "A", "s", "z", "Lf70/o0;", "v", "()Lf70/o0;", "u", "Ll6/e;", "y", "()Ll6/e;", "J", "()J", "Ll6/s;", "viewportSize", "beforeContentPadding", "canScrollBackward", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "", "Ll5/a;", "()Ljava/util/Map;", "alignmentLines", "Lkotlin/Function1;", "Ll5/c2;", "()Lz30/l;", "rulers", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3775t0 implements InterfaceC3738f0, InterfaceC2458w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<C3758m> visiblePagesInfo;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int pageSize;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int pageSpacing;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int afterContentPadding;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final EnumC2622y1 orientation;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final int viewportStartOffset;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final int viewportEndOffset;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final boolean reverseLayout;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final int beyondViewportPageCount;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final C3758m firstVisiblePage;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final C3758m currentPage;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final float currentPageOffsetFraction;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final int firstVisiblePageScrollOffset;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final boolean canScrollForward;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final o snapPosition;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2458w0 measureResult;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final boolean remeasureNeeded;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final List<C3758m> extraPagesBefore;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final List<C3758m> extraPagesAfter;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final o0 coroutineScope;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final e density;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final long childConstraints;

    public /* synthetic */ C3775t0(List list, int i11, int i12, int i13, EnumC2622y1 enumC2622y1, int i14, int i15, boolean z11, int i16, C3758m c3758m, C3758m c3758m2, float f11, int i17, boolean z12, o oVar, InterfaceC2458w0 interfaceC2458w0, boolean z13, List list2, List list3, o0 o0Var, e eVar, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, i11, i12, i13, enumC2622y1, i14, i15, z11, i16, c3758m, c3758m2, f11, i17, z12, oVar, interfaceC2458w0, z13, list2, list3, o0Var, eVar, j11);
    }

    public final List<C3758m> A() {
        return this.extraPagesBefore;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final C3758m getFirstVisiblePage() {
        return this.firstVisiblePage;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final int getFirstVisiblePageScrollOffset() {
        return this.firstVisiblePageScrollOffset;
    }

    @Override // kotlin.InterfaceC3738f0
    public long a() {
        return s.c((((long) getF45906b()) & 4294967295L) | (((long) getF45905a()) << 32));
    }

    @Override // kotlin.InterfaceC2458w0
    /* JADX INFO: renamed from: b */
    public int getF45906b() {
        return this.measureResult.getF45906b();
    }

    @Override // kotlin.InterfaceC2458w0
    /* JADX INFO: renamed from: c */
    public int getF45905a() {
        return this.measureResult.getF45905a();
    }

    @Override // kotlin.InterfaceC3738f0
    /* JADX INFO: renamed from: d, reason: from getter */
    public int getAfterContentPadding() {
        return this.afterContentPadding;
    }

    @Override // kotlin.InterfaceC3738f0
    /* JADX INFO: renamed from: e, reason: from getter */
    public EnumC2622y1 getOrientation() {
        return this.orientation;
    }

    @Override // kotlin.InterfaceC3738f0
    /* JADX INFO: renamed from: f, reason: from getter */
    public int getViewportEndOffset() {
        return this.viewportEndOffset;
    }

    @Override // kotlin.InterfaceC3738f0
    /* JADX INFO: renamed from: g, reason: from getter */
    public boolean getReverseLayout() {
        return this.reverseLayout;
    }

    @Override // kotlin.InterfaceC3738f0
    public int h() {
        return -getViewportStartOffset();
    }

    @Override // kotlin.InterfaceC3738f0
    /* JADX INFO: renamed from: i, reason: from getter */
    public int getViewportStartOffset() {
        return this.viewportStartOffset;
    }

    @Override // kotlin.InterfaceC3738f0
    /* JADX INFO: renamed from: j, reason: from getter */
    public int getPageSize() {
        return this.pageSize;
    }

    @Override // kotlin.InterfaceC3738f0
    public List<C3758m> k() {
        return this.visiblePagesInfo;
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
    public l<InterfaceC2381c2, j0> n() {
        return this.measureResult.n();
    }

    @Override // kotlin.InterfaceC3738f0
    /* JADX INFO: renamed from: o, reason: from getter */
    public int getPageSpacing() {
        return this.pageSpacing;
    }

    @Override // kotlin.InterfaceC3738f0
    /* JADX INFO: renamed from: p, reason: from getter */
    public int getBeyondViewportPageCount() {
        return this.beyondViewportPageCount;
    }

    @Override // kotlin.InterfaceC3738f0
    /* JADX INFO: renamed from: q, reason: from getter */
    public o getSnapPosition() {
        return this.snapPosition;
    }

    public final C3775t0 r(int delta) {
        int i11;
        int pageSize = getPageSize() + getPageSpacing();
        if (!this.remeasureNeeded && !k().isEmpty() && this.firstVisiblePage != null && (i11 = this.firstVisiblePageScrollOffset - delta) >= 0 && i11 < pageSize) {
            float f11 = pageSize != 0 ? delta / pageSize : 0.0f;
            float f12 = this.currentPageOffsetFraction - f11;
            if (this.currentPage != null && f12 < 0.5f && f12 > -0.5f) {
                C3758m c3758m = (C3758m) u.s0(k());
                C3758m c3758m2 = (C3758m) u.E0(k());
                if (delta >= 0 ? Math.min(getViewportStartOffset() - c3758m.getOffset(), getViewportEndOffset() - c3758m2.getOffset()) > delta : Math.min((c3758m.getOffset() + pageSize) - getViewportStartOffset(), (c3758m2.getOffset() + pageSize) - getViewportEndOffset()) > (-delta)) {
                    List<C3758m> listK = k();
                    int size = listK.size();
                    for (int i12 = 0; i12 < size; i12++) {
                        listK.get(i12).a(delta);
                    }
                    List<C3758m> list = this.extraPagesBefore;
                    int size2 = list.size();
                    for (int i13 = 0; i13 < size2; i13++) {
                        list.get(i13).a(delta);
                    }
                    List<C3758m> list2 = this.extraPagesAfter;
                    int size3 = list2.size();
                    for (int i14 = 0; i14 < size3; i14++) {
                        list2.get(i14).a(delta);
                    }
                    return new C3775t0(k(), getPageSize(), getPageSpacing(), getAfterContentPadding(), getOrientation(), getViewportStartOffset(), getViewportEndOffset(), getReverseLayout(), getBeyondViewportPageCount(), this.firstVisiblePage, this.currentPage, this.currentPageOffsetFraction - f11, this.firstVisiblePageScrollOffset - delta, this.canScrollForward || delta > 0, getSnapPosition(), this.measureResult, this.remeasureNeeded, this.extraPagesBefore, this.extraPagesAfter, this.coroutineScope, this.density, this.childConstraints, null);
                }
            }
        }
        return null;
    }

    public final boolean s() {
        C3758m c3758m = this.firstVisiblePage;
        return ((c3758m != null ? c3758m.getIndex() : 0) == 0 && this.firstVisiblePageScrollOffset == 0) ? false : true;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final boolean getCanScrollForward() {
        return this.canScrollForward;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final long getChildConstraints() {
        return this.childConstraints;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final o0 getCoroutineScope() {
        return this.coroutineScope;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final C3758m getCurrentPage() {
        return this.currentPage;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final float getCurrentPageOffsetFraction() {
        return this.currentPageOffsetFraction;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final e getDensity() {
        return this.density;
    }

    public final List<C3758m> z() {
        return this.extraPagesAfter;
    }

    private C3775t0(List<C3758m> list, int i11, int i12, int i13, EnumC2622y1 enumC2622y1, int i14, int i15, boolean z11, int i16, C3758m c3758m, C3758m c3758m2, float f11, int i17, boolean z12, o oVar, InterfaceC2458w0 interfaceC2458w0, boolean z13, List<C3758m> list2, List<C3758m> list3, o0 o0Var, e eVar, long j11) {
        this.visiblePagesInfo = list;
        this.pageSize = i11;
        this.pageSpacing = i12;
        this.afterContentPadding = i13;
        this.orientation = enumC2622y1;
        this.viewportStartOffset = i14;
        this.viewportEndOffset = i15;
        this.reverseLayout = z11;
        this.beyondViewportPageCount = i16;
        this.firstVisiblePage = c3758m;
        this.currentPage = c3758m2;
        this.currentPageOffsetFraction = f11;
        this.firstVisiblePageScrollOffset = i17;
        this.canScrollForward = z12;
        this.snapPosition = oVar;
        this.measureResult = interfaceC2458w0;
        this.remeasureNeeded = z13;
        this.extraPagesBefore = list2;
        this.extraPagesAfter = list3;
        this.coroutineScope = o0Var;
        this.density = eVar;
        this.childConstraints = j11;
    }

    public /* synthetic */ C3775t0(List list, int i11, int i12, int i13, EnumC2622y1 enumC2622y1, int i14, int i15, boolean z11, int i16, C3758m c3758m, C3758m c3758m2, float f11, int i17, boolean z12, o oVar, InterfaceC2458w0 interfaceC2458w0, boolean z13, List list2, List list3, o0 o0Var, e eVar, long j11, int i18, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, i11, i12, i13, enumC2622y1, i14, i15, z11, i16, c3758m, c3758m2, f11, i17, z12, oVar, interfaceC2458w0, z13, (i18 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? u.n() : list2, (i18 & 262144) != 0 ? u.n() : list3, o0Var, eVar, j11, null);
    }
}
