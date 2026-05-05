package w2;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.AbstractC2444s1;
import kotlin.C3633e0;
import kotlin.C3718z;
import kotlin.InterfaceC3614a1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LazyGridMeasuredItem.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0095\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00000\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\u0006\u0010\u001b\u001a\u00020\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b \u0010!J/\u0010'\u001a\u00020&2\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u0003H\u0016¢\u0006\u0004\b'\u0010(J=\u0010+\u001a\u00020&2\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u0003¢\u0006\u0004\b+\u0010,J\u0015\u0010.\u001a\u00020&2\u0006\u0010-\u001a\u00020\u0003¢\u0006\u0004\b.\u0010/J\u001d\u00102\u001a\u00020&2\u0006\u00100\u001a\u00020\u00032\u0006\u00101\u001a\u00020\u0007¢\u0006\u0004\b2\u00103J\u001d\u00107\u001a\u00020&2\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u00020\u0007¢\u0006\u0004\b7\u00108R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0017\u0010\t\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\bE\u0010:\u001a\u0004\bF\u0010<R\u0014\u0010\u000b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010BR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010\u000e\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010:R\u0014\u0010\u000f\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010:R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010KR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010>\u001a\u0004\bN\u0010@R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00000\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010OR\u001a\u0010\u0019\u001a\u00020\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\bP\u0010M\u001a\u0004\bE\u0010QR\u001a\u0010\u001a\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\bR\u0010:\u001a\u0004\bP\u0010<R\u001a\u0010\u001b\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u0010:\u001a\u0004\bH\u0010<R\u0017\u0010U\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\bS\u0010:\u001a\u0004\bT\u0010<R\u001a\u0010V\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\bT\u0010:\u001a\u0004\bL\u0010<R\u0016\u0010-\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010:R\u0016\u0010Y\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010:R\u0016\u0010Z\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010:R\u001a\u0010\\\u001a\u00020[8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010M\u001a\u0004\b=\u0010QR$\u0010^\u001a\u00020\u00132\u0006\u0010]\u001a\u00020\u00138\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b.\u0010M\u001a\u0004\bR\u0010QR$\u0010)\u001a\u00020\u00032\u0006\u0010]\u001a\u00020\u00038\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b_\u0010:\u001a\u0004\b9\u0010<R$\u0010*\u001a\u00020\u00032\u0006\u0010]\u001a\u00020\u00038\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b`\u0010:\u001a\u0004\bJ\u0010<R\"\u0010c\u001a\u00020\u00078\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\ba\u0010B\u001a\u0004\bX\u0010D\"\u0004\bG\u0010bR\u0018\u0010e\u001a\u00020\u0003*\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bS\u0010dR\u0018\u0010U\u001a\u00020\u0003*\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bW\u0010fR\u0014\u0010g\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bA\u0010<¨\u0006h"}, d2 = {"Lw2/p0;", "Lw2/q;", "Lx2/a1;", "", "index", "", "key", "", "isVertical", "crossAxisSize", "mainAxisSpacing", "reverseLayout", "Ll6/u;", "layoutDirection", "beforeContentPadding", "afterContentPadding", "", "Ll5/s1;", "placeables", "Ll6/o;", "visualOffset", "contentType", "Lx2/e0;", "animator", "Ll6/c;", "constraints", "lane", "span", "<init>", "(ILjava/lang/Object;ZIIZLl6/u;IILjava/util/List;JLjava/lang/Object;Lx2/e0;JIILkotlin/jvm/internal/DefaultConstructorMarker;)V", "k", "(I)Ljava/lang/Object;", "l", "(I)J", "mainAxisOffset", "crossAxisOffset", "layoutWidth", "layoutHeight", "Ll30/j0;", "i", "(IIII)V", "row", "column", "u", "(IIIIII)V", "mainAxisLayoutSize", "v", "(I)V", "delta", "updateAnimations", "o", "(IZ)V", "Ll5/s1$a;", "scope", "isLookingAhead", "t", "(Ll5/s1$a;Z)V", "a", "I", "getIndex", "()I", "b", "Ljava/lang/Object;", "getKey", "()Ljava/lang/Object;", "c", "Z", "g", "()Z", "d", "getCrossAxisSize", "e", "f", "Ll6/u;", "h", "Ljava/util/List;", "j", "J", "getContentType", "Lx2/e0;", "m", "()J", "n", "p", "q", "mainAxisSize", "mainAxisSizeWithSpacings", "r", "s", "minMainAxisOffset", "maxMainAxisOffset", "Ll6/s;", "size", "value", "offset", "w", "x", "y", "(Z)V", "nonScrollableItem", "(J)I", "mainAxis", "(Ll5/s1;)I", "placeablesCount", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p0 implements q, InterfaceC3614a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int index;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Object key;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean isVertical;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int crossAxisSize;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final boolean reverseLayout;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final l6.u layoutDirection;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final int beforeContentPadding;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final int afterContentPadding;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final List<AbstractC2444s1> placeables;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final long visualOffset;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final Object contentType;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final C3633e0<p0> animator;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final long constraints;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final int lane;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final int span;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final int mainAxisSize;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final int mainAxisSizeWithSpacings;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private int mainAxisLayoutSize;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private int minMainAxisOffset;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private int maxMainAxisOffset;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final long size;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private long offset;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private int row;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private int column;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private boolean nonScrollableItem;

    public /* synthetic */ p0(int i11, Object obj, boolean z11, int i12, int i13, boolean z12, l6.u uVar, int i14, int i15, List list, long j11, Object obj2, C3633e0 c3633e0, long j12, int i16, int i17, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, obj, z11, i12, i13, z12, uVar, i14, i15, list, j11, obj2, c3633e0, j12, i16, i17);
    }

    private final int p(long j11) {
        return getIsVertical() ? l6.o.j(j11) : l6.o.i(j11);
    }

    private final int r(AbstractC2444s1 abstractC2444s1) {
        return getIsVertical() ? abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() : abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
    }

    @Override // w2.q
    /* JADX INFO: renamed from: a, reason: from getter */
    public int getRow() {
        return this.row;
    }

    @Override // w2.q
    /* JADX INFO: renamed from: b, reason: from getter */
    public long getSize() {
        return this.size;
    }

    @Override // kotlin.InterfaceC3614a1
    public int c() {
        return this.placeables.size();
    }

    @Override // kotlin.InterfaceC3614a1
    /* JADX INFO: renamed from: d, reason: from getter */
    public long getConstraints() {
        return this.constraints;
    }

    @Override // kotlin.InterfaceC3614a1
    public void e(boolean z11) {
        this.nonScrollableItem = z11;
    }

    @Override // kotlin.InterfaceC3614a1
    /* JADX INFO: renamed from: f, reason: from getter */
    public int getSpan() {
        return this.span;
    }

    @Override // kotlin.InterfaceC3614a1
    /* JADX INFO: renamed from: g, reason: from getter */
    public boolean getIsVertical() {
        return this.isVertical;
    }

    @Override // w2.q, kotlin.InterfaceC3614a1
    public int getIndex() {
        return this.index;
    }

    @Override // kotlin.InterfaceC3614a1
    public Object getKey() {
        return this.key;
    }

    @Override // w2.q
    /* JADX INFO: renamed from: h, reason: from getter */
    public int getColumn() {
        return this.column;
    }

    @Override // kotlin.InterfaceC3614a1
    public void i(int mainAxisOffset, int crossAxisOffset, int layoutWidth, int layoutHeight) {
        u(mainAxisOffset, crossAxisOffset, layoutWidth, layoutHeight, -1, -1);
    }

    @Override // kotlin.InterfaceC3614a1
    /* JADX INFO: renamed from: j, reason: from getter */
    public int getMainAxisSizeWithSpacings() {
        return this.mainAxisSizeWithSpacings;
    }

    @Override // kotlin.InterfaceC3614a1
    public Object k(int index) {
        return this.placeables.get(index).e();
    }

    @Override // kotlin.InterfaceC3614a1
    public long l(int index) {
        return getOffset();
    }

    @Override // kotlin.InterfaceC3614a1
    /* JADX INFO: renamed from: m, reason: from getter */
    public int getLane() {
        return this.lane;
    }

    @Override // w2.q
    /* JADX INFO: renamed from: n, reason: from getter */
    public long getOffset() {
        return this.offset;
    }

    public final void o(int delta, boolean updateAnimations) {
        if (getNonScrollableItem()) {
            return;
        }
        long offset = getOffset();
        int i11 = getIsVertical() ? l6.o.i(offset) : l6.o.i(offset) + delta;
        boolean isVertical = getIsVertical();
        int iJ = l6.o.j(offset);
        if (isVertical) {
            iJ += delta;
        }
        this.offset = l6.o.d((((long) i11) << 32) | (((long) iJ) & 4294967295L));
        if (updateAnimations) {
            int iC = c();
            for (int i12 = 0; i12 < iC; i12++) {
                C3718z c3718zE = this.animator.e(getKey(), i12);
                if (c3718zE != null) {
                    long rawOffset = c3718zE.getRawOffset();
                    int i13 = getIsVertical() ? l6.o.i(rawOffset) : Integer.valueOf(l6.o.i(rawOffset) + delta).intValue();
                    boolean isVertical2 = getIsVertical();
                    int iJ2 = l6.o.j(rawOffset);
                    if (isVertical2) {
                        iJ2 = Integer.valueOf(iJ2 + delta).intValue();
                    }
                    c3718zE.J(l6.o.d((((long) iJ2) & 4294967295L) | (((long) i13) << 32)));
                }
            }
        }
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final int getMainAxisSize() {
        return this.mainAxisSize;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public boolean getNonScrollableItem() {
        return this.nonScrollableItem;
    }

    public final void t(AbstractC2444s1.a scope, boolean isLookingAhead) {
        y4.c layer;
        AbstractC2444s1.a aVar;
        int i11 = 0;
        if (!(this.mainAxisLayoutSize != Integer.MIN_VALUE)) {
            s2.e.a("position() should be called first");
        }
        int iC = c();
        while (i11 < iC) {
            AbstractC2444s1 abstractC2444s1 = this.placeables.get(i11);
            int iR = this.minMainAxisOffset - r(abstractC2444s1);
            int i12 = this.maxMainAxisOffset;
            long offset = getOffset();
            C3718z c3718zE = this.animator.e(getKey(), i11);
            if (c3718zE != null) {
                if (isLookingAhead) {
                    c3718zE.F(offset);
                } else {
                    long jM = l6.o.m(!l6.o.h(c3718zE.getLookaheadOffset(), C3718z.INSTANCE.a()) ? c3718zE.getLookaheadOffset() : offset, c3718zE.r());
                    if ((p(offset) <= iR && p(jM) <= iR) || (p(offset) >= i12 && p(jM) >= i12)) {
                        c3718zE.n();
                    }
                    offset = jM;
                }
                layer = c3718zE.getLayer();
            } else {
                layer = null;
            }
            if (this.reverseLayout) {
                offset = l6.o.d((((long) (getIsVertical() ? (this.mainAxisLayoutSize - l6.o.j(offset)) - r(abstractC2444s1) : l6.o.j(offset))) & 4294967295L) | (((long) (getIsVertical() ? l6.o.i(offset) : (this.mainAxisLayoutSize - l6.o.i(offset)) - r(abstractC2444s1))) << 32));
            }
            long jM2 = l6.o.m(offset, this.visualOffset);
            if (!isLookingAhead && c3718zE != null) {
                c3718zE.E(jM2);
            }
            if (!getIsVertical()) {
                aVar = scope;
                y4.c cVar = layer;
                if (cVar != null) {
                    AbstractC2444s1.a.Y(aVar, abstractC2444s1, jM2, cVar, 0.0f, 4, null);
                } else {
                    AbstractC2444s1.a.W(aVar, abstractC2444s1, jM2, 0.0f, null, 6, null);
                }
            } else if (layer != null) {
                aVar = scope;
                AbstractC2444s1.a.m0(aVar, abstractC2444s1, jM2, layer, 0.0f, 4, null);
            } else {
                aVar = scope;
                AbstractC2444s1.a.l0(aVar, abstractC2444s1, jM2, 0.0f, null, 6, null);
            }
            i11++;
            scope = aVar;
        }
    }

    public final void u(int mainAxisOffset, int crossAxisOffset, int layoutWidth, int layoutHeight, int row, int column) {
        this.mainAxisLayoutSize = getIsVertical() ? layoutHeight : layoutWidth;
        if (!getIsVertical()) {
            layoutWidth = layoutHeight;
        }
        if (getIsVertical() && this.layoutDirection == l6.u.Rtl) {
            crossAxisOffset = (layoutWidth - crossAxisOffset) - this.crossAxisSize;
        }
        this.offset = getIsVertical() ? l6.o.d((((long) crossAxisOffset) << 32) | (4294967295L & ((long) mainAxisOffset))) : l6.o.d((((long) crossAxisOffset) & 4294967295L) | (((long) mainAxisOffset) << 32));
        this.row = row;
        this.column = column;
        this.minMainAxisOffset = -this.beforeContentPadding;
        this.maxMainAxisOffset = this.mainAxisLayoutSize + this.afterContentPadding;
    }

    public final void v(int mainAxisLayoutSize) {
        this.mainAxisLayoutSize = mainAxisLayoutSize;
        this.maxMainAxisOffset = mainAxisLayoutSize + this.afterContentPadding;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private p0(int i11, Object obj, boolean z11, int i12, int i13, boolean z12, l6.u uVar, int i14, int i15, List<? extends AbstractC2444s1> list, long j11, Object obj2, C3633e0<p0> c3633e0, long j12, int i16, int i17) {
        this.index = i11;
        this.key = obj;
        this.isVertical = z11;
        this.crossAxisSize = i12;
        this.reverseLayout = z12;
        this.layoutDirection = uVar;
        this.beforeContentPadding = i14;
        this.afterContentPadding = i15;
        this.placeables = list;
        this.visualOffset = j11;
        this.contentType = obj2;
        this.animator = c3633e0;
        this.constraints = j12;
        this.lane = i16;
        this.span = i17;
        this.mainAxisLayoutSize = Integer.MIN_VALUE;
        int size = list.size();
        int iMax = 0;
        for (int i18 = 0; i18 < size; i18++) {
            AbstractC2444s1 abstractC2444s1 = (AbstractC2444s1) list.get(i18);
            iMax = Math.max(iMax, getIsVertical() ? abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() : abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String());
        }
        this.mainAxisSize = iMax;
        this.mainAxisSizeWithSpacings = f40.k.f(i13 + iMax, 0);
        this.size = getIsVertical() ? l6.s.c((((long) iMax) & 4294967295L) | (((long) this.crossAxisSize) << 32)) : l6.s.c((((long) this.crossAxisSize) & 4294967295L) | (((long) iMax) << 32));
        this.offset = l6.o.INSTANCE.b();
        this.row = -1;
        this.column = -1;
    }
}
