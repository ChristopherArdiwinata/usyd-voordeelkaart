package t2;

import com.adyen.threeds2.R;
import kotlin.AbstractC2444s1;
import kotlin.InterfaceC2451u0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import t2.e1;

/* JADX INFO: compiled from: FlowLayoutBuildingBlocks.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0001\u0018\u00002\u00020\u0001:\u0002 \u0016B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017JW\u0010 \u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u000f¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\"R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\"R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\"¨\u0006)"}, d2 = {"Lt2/v0;", "", "", "maxItemsInMainAxis", "Lt2/h1;", "overflow", "Lt2/y2;", "constraints", "maxLines", "mainAxisSpacing", "crossAxisSpacing", "<init>", "(ILt2/h1;JIIILkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lt2/v0$b;", "wrapInfo", "", "hasNext", "lastContentLineIndex", "totalCrossAxisSize", "leftOverMainAxis", "nextIndexInLine", "Lt2/v0$a;", "a", "(Lt2/v0$b;ZIIII)Lt2/v0$a;", "nextItemHasNext", "Lf2/n;", "leftOver", "nextSize", "lineIndex", "currentLineCrossAxisSize", "isWrappingRound", "isEllipsisWrap", "b", "(ZIJLf2/n;IIIZZ)Lt2/v0$b;", "I", "Lt2/h1;", "c", "J", "d", "e", "f", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int maxItemsInMainAxis;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final FlowLayoutOverflowState overflow;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final long constraints;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int maxLines;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final int mainAxisSpacing;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final int crossAxisSpacing;

    /* JADX INFO: compiled from: FlowLayoutBuildingBlocks.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000f\u0010\u0015R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0016\u001a\u0004\b\u0013\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lt2/v0$a;", "", "Ll5/u0;", "ellipsis", "Ll5/s1;", "placeable", "Lf2/n;", "ellipsisSize", "", "placeEllipsisOnLastContentLine", "<init>", "(Ll5/u0;Ll5/s1;JZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "Ll5/u0;", "()Ll5/u0;", "b", "Ll5/s1;", "d", "()Ll5/s1;", "c", "J", "()J", "Z", "()Z", "e", "(Z)V", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final InterfaceC2451u0 ellipsis;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final AbstractC2444s1 placeable;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final long ellipsisSize;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private boolean placeEllipsisOnLastContentLine;

        public /* synthetic */ a(InterfaceC2451u0 interfaceC2451u0, AbstractC2444s1 abstractC2444s1, long j11, boolean z11, DefaultConstructorMarker defaultConstructorMarker) {
            this(interfaceC2451u0, abstractC2444s1, j11, z11);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final InterfaceC2451u0 getEllipsis() {
            return this.ellipsis;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getEllipsisSize() {
            return this.ellipsisSize;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getPlaceEllipsisOnLastContentLine() {
            return this.placeEllipsisOnLastContentLine;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final AbstractC2444s1 getPlaceable() {
            return this.placeable;
        }

        public final void e(boolean z11) {
            this.placeEllipsisOnLastContentLine = z11;
        }

        private a(InterfaceC2451u0 interfaceC2451u0, AbstractC2444s1 abstractC2444s1, long j11, boolean z11) {
            this.ellipsis = interfaceC2451u0;
            this.placeable = abstractC2444s1;
            this.ellipsisSize = j11;
            this.placeEllipsisOnLastContentLine = z11;
        }

        public /* synthetic */ a(InterfaceC2451u0 interfaceC2451u0, AbstractC2444s1 abstractC2444s1, long j11, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(interfaceC2451u0, abstractC2444s1, j11, (i11 & 8) != 0 ? true : z11, null);
        }
    }

    /* JADX INFO: compiled from: FlowLayoutBuildingBlocks.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b\u0007\u0010\n¨\u0006\u000b"}, d2 = {"Lt2/v0$b;", "", "", "isLastItemInLine", "isLastItemInContainer", "<init>", "(ZZ)V", "a", "Z", "b", "()Z", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final boolean isLastItemInLine;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final boolean isLastItemInContainer;

        public b(boolean z11, boolean z12) {
            this.isLastItemInLine = z11;
            this.isLastItemInContainer = z12;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getIsLastItemInContainer() {
            return this.isLastItemInContainer;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getIsLastItemInLine() {
            return this.isLastItemInLine;
        }
    }

    public /* synthetic */ v0(int i11, FlowLayoutOverflowState flowLayoutOverflowState, long j11, int i12, int i13, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, flowLayoutOverflowState, j11, i12, i13, i14);
    }

    public final a a(b wrapInfo, boolean hasNext, int lastContentLineIndex, int totalCrossAxisSize, int leftOverMainAxis, int nextIndexInLine) {
        a aVarC;
        if (!wrapInfo.getIsLastItemInContainer() || (aVarC = this.overflow.c(hasNext, lastContentLineIndex, totalCrossAxisSize)) == null) {
            return null;
        }
        aVarC.e(lastContentLineIndex >= 0 && (nextIndexInLine == 0 || (leftOverMainAxis - f2.n.e(aVarC.getEllipsisSize()) >= 0 && nextIndexInLine < this.maxItemsInMainAxis)));
        return aVarC;
    }

    public final b b(boolean nextItemHasNext, int nextIndexInLine, long leftOver, f2.n nextSize, int lineIndex, int totalCrossAxisSize, int currentLineCrossAxisSize, boolean isWrappingRound, boolean isEllipsisWrap) {
        int i11 = totalCrossAxisSize + currentLineCrossAxisSize;
        if (nextSize == null) {
            return new b(true, true);
        }
        if (this.overflow.getType() != e1.a.Visible && (lineIndex >= this.maxLines || f2.n.f(leftOver) - f2.n.f(nextSize.getPackedValue()) < 0)) {
            return new b(true, true);
        }
        if (nextIndexInLine != 0 && (nextIndexInLine >= this.maxItemsInMainAxis || f2.n.e(leftOver) - f2.n.e(nextSize.getPackedValue()) < 0)) {
            return isWrappingRound ? new b(true, true) : new b(true, b(nextItemHasNext, 0, f2.n.b(l6.c.l(this.constraints), (f2.n.f(leftOver) - this.crossAxisSpacing) - currentLineCrossAxisSize), f2.n.a(f2.n.b(f2.n.e(nextSize.getPackedValue()) - this.mainAxisSpacing, f2.n.f(nextSize.getPackedValue()))), lineIndex + 1, i11, 0, true, false).getIsLastItemInContainer());
        }
        int iMax = totalCrossAxisSize + Math.max(currentLineCrossAxisSize, f2.n.f(nextSize.getPackedValue()));
        f2.n nVarD = isEllipsisWrap ? null : this.overflow.d(nextItemHasNext, lineIndex, iMax);
        if (nVarD != null) {
            nVarD.getPackedValue();
            if (nextIndexInLine + 1 >= this.maxItemsInMainAxis || ((f2.n.e(leftOver) - f2.n.e(nextSize.getPackedValue())) - this.mainAxisSpacing) - f2.n.e(nVarD.getPackedValue()) < 0) {
                if (isEllipsisWrap) {
                    return new b(true, true);
                }
                b bVarB = b(false, 0, f2.n.b(l6.c.l(this.constraints), (f2.n.f(leftOver) - this.crossAxisSpacing) - Math.max(currentLineCrossAxisSize, f2.n.f(nextSize.getPackedValue()))), nVarD, lineIndex + 1, iMax, 0, true, true);
                return new b(bVarB.getIsLastItemInContainer(), bVarB.getIsLastItemInContainer());
            }
        }
        return new b(false, false);
    }

    private v0(int i11, FlowLayoutOverflowState flowLayoutOverflowState, long j11, int i12, int i13, int i14) {
        this.maxItemsInMainAxis = i11;
        this.overflow = flowLayoutOverflowState;
        this.constraints = j11;
        this.maxLines = i12;
        this.mainAxisSpacing = i13;
        this.crossAxisSpacing = i14;
    }
}
