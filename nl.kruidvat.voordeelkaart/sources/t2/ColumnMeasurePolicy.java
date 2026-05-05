package t2;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.List;
import kotlin.AbstractC2444s1;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2454v;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC2457w;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.Metadata;
import o4.e;
import t2.j;

/* JADX INFO: renamed from: t2.h0, reason: from toString */
/* JADX INFO: compiled from: Column.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0081\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0012\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\r*\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\r*\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0015J/\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJi\u0010'\u001a\u00020&2\u000e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0 2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\"\u001a\u0004\u0018\u00010\u00182\u0006\u0010#\u001a\u00020\r2\u0006\u0010$\u001a\u00020\r2\u0006\u0010%\u001a\u00020\rH\u0016¢\u0006\u0004\b'\u0010(J7\u00100\u001a\u00020/2\u0006\u0010)\u001a\u00020\r2\u0006\u0010*\u001a\u00020\r2\u0006\u0010+\u001a\u00020\r2\u0006\u0010,\u001a\u00020\r2\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b0\u00101J)\u00106\u001a\u00020&*\u00020\u001b2\f\u00104\u001a\b\u0012\u0004\u0012\u000203022\u0006\u00105\u001a\u00020/H\u0016¢\u0006\u0004\b6\u00107J)\u0010;\u001a\u00020\r*\u0002082\f\u00104\u001a\b\u0012\u0004\u0012\u000209022\u0006\u0010:\u001a\u00020\rH\u0016¢\u0006\u0004\b;\u0010<J)\u0010>\u001a\u00020\r*\u0002082\f\u00104\u001a\b\u0012\u0004\u0012\u000209022\u0006\u0010=\u001a\u00020\rH\u0016¢\u0006\u0004\b>\u0010<J)\u0010?\u001a\u00020\r*\u0002082\f\u00104\u001a\b\u0012\u0004\u0012\u000209022\u0006\u0010:\u001a\u00020\rH\u0016¢\u0006\u0004\b?\u0010<J)\u0010@\u001a\u00020\r*\u0002082\f\u00104\u001a\b\u0012\u0004\u0012\u000209022\u0006\u0010=\u001a\u00020\rH\u0016¢\u0006\u0004\b@\u0010<J\u0010\u0010B\u001a\u00020AHÖ\u0001¢\u0006\u0004\bB\u0010CJ\u0010\u0010D\u001a\u00020\rHÖ\u0001¢\u0006\u0004\bD\u0010EJ\u001a\u0010H\u001a\u00020-2\b\u0010G\u001a\u0004\u0018\u00010FHÖ\u0003¢\u0006\u0004\bH\u0010IR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010JR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010K¨\u0006L"}, d2 = {"Lt2/h0;", "Ll5/v0;", "Lt2/n3;", "Lt2/j$m;", "verticalArrangement", "Lo4/e$b;", "horizontalAlignment", "<init>", "(Lt2/j$m;Lo4/e$b;)V", "Ll5/s1;", "placeable", "Lt2/p3;", "parentData", "", "crossAxisLayoutSize", "beforeCrossAxisAlignmentLine", "Ll6/u;", "layoutDirection", "t", "(Ll5/s1;Lt2/p3;IILl6/u;)I", "h", "(Ll5/s1;)I", "b", "mainAxisLayoutSize", "", "childrenMainAxisSize", "mainAxisPositions", "Ll5/x0;", "measureScope", "Ll30/j0;", "g", "(I[I[ILl5/x0;)V", "", "placeables", "crossAxisOffset", "currentLineIndex", "startIndex", "endIndex", "Ll5/w0;", "k", "([Ll5/s1;Ll5/x0;I[III[IIII)Ll5/w0;", "mainAxisMin", "crossAxisMin", "mainAxisMax", "crossAxisMax", "", "isPrioritizing", "Ll6/c;", "c", "(IIIIZ)J", "", "Ll5/u0;", "measurables", "constraints", "f", "(Ll5/x0;Ljava/util/List;J)Ll5/w0;", "Ll5/w;", "Ll5/v;", OTUXParamsKeys.OT_UX_HEIGHT, "a", "(Ll5/w;Ljava/util/List;I)I", OTUXParamsKeys.OT_UX_WIDTH, "i", "d", "j", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lt2/j$m;", "Lo4/e$b;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ColumnMeasurePolicy implements InterfaceC2455v0, n3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final j.m verticalArrangement;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final e.b horizontalAlignment;

    public ColumnMeasurePolicy(j.m mVar, e.b bVar) {
        this.verticalArrangement = mVar;
        this.horizontalAlignment = bVar;
    }

    private final int t(AbstractC2444s1 placeable, RowColumnParentData parentData, int crossAxisLayoutSize, int beforeCrossAxisAlignmentLine, l6.u layoutDirection) {
        n0 crossAxisAlignment = parentData != null ? parentData.getCrossAxisAlignment() : null;
        return crossAxisAlignment != null ? crossAxisAlignment.a(crossAxisLayoutSize, layoutDirection, placeable, beforeCrossAxisAlignmentLine) : this.horizontalAlignment.a(placeable.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), crossAxisLayoutSize, layoutDirection);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u(AbstractC2444s1[] abstractC2444s1Arr, ColumnMeasurePolicy columnMeasurePolicy, int i11, int i12, InterfaceC2461x0 interfaceC2461x0, int[] iArr, AbstractC2444s1.a aVar) {
        int length = abstractC2444s1Arr.length;
        int i13 = 0;
        int i14 = 0;
        while (i13 < length) {
            AbstractC2444s1 abstractC2444s1 = abstractC2444s1Arr[i13];
            kotlin.jvm.internal.s.f(abstractC2444s1);
            AbstractC2444s1.a.C(aVar, abstractC2444s1, columnMeasurePolicy.t(abstractC2444s1, m3.d(abstractC2444s1), i11, i12, interfaceC2461x0.getLayoutDirection()), iArr[i14], 0.0f, 4, null);
            i13++;
            i14++;
        }
        return l30.j0.f45804a;
    }

    @Override // kotlin.InterfaceC2455v0
    public int a(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11) {
        return f2.f70560a.h(list, i11, interfaceC2457w.O0(this.verticalArrangement.getSpacing()));
    }

    @Override // t2.n3
    public int b(AbstractC2444s1 abstractC2444s1) {
        return abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
    }

    @Override // t2.n3
    public long c(int mainAxisMin, int crossAxisMin, int mainAxisMax, int crossAxisMax, boolean isPrioritizing) {
        return f0.b(isPrioritizing, mainAxisMin, crossAxisMin, mainAxisMax, crossAxisMax);
    }

    @Override // kotlin.InterfaceC2455v0
    public int d(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11) {
        return f2.f70560a.f(list, i11, interfaceC2457w.O0(this.verticalArrangement.getSpacing()));
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ColumnMeasurePolicy)) {
            return false;
        }
        ColumnMeasurePolicy columnMeasurePolicy = (ColumnMeasurePolicy) other;
        return kotlin.jvm.internal.s.e(this.verticalArrangement, columnMeasurePolicy.verticalArrangement) && kotlin.jvm.internal.s.e(this.horizontalAlignment, columnMeasurePolicy.horizontalAlignment);
    }

    @Override // kotlin.InterfaceC2455v0
    public InterfaceC2458w0 f(InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, long j11) {
        return o3.a(this, l6.c.m(j11), l6.c.n(j11), l6.c.k(j11), l6.c.l(j11), interfaceC2461x0.O0(this.verticalArrangement.getSpacing()), interfaceC2461x0, list, new AbstractC2444s1[list.size()], 0, list.size(), (3072 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : null, (3072 & 2048) != 0 ? 0 : 0);
    }

    @Override // t2.n3
    public void g(int mainAxisLayoutSize, int[] childrenMainAxisSize, int[] mainAxisPositions, InterfaceC2461x0 measureScope) {
        this.verticalArrangement.b(measureScope, mainAxisLayoutSize, childrenMainAxisSize, mainAxisPositions);
    }

    @Override // t2.n3
    public int h(AbstractC2444s1 abstractC2444s1) {
        return abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
    }

    public int hashCode() {
        return (this.verticalArrangement.hashCode() * 31) + this.horizontalAlignment.hashCode();
    }

    @Override // kotlin.InterfaceC2455v0
    public int i(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11) {
        return f2.f70560a.g(list, i11, interfaceC2457w.O0(this.verticalArrangement.getSpacing()));
    }

    @Override // kotlin.InterfaceC2455v0
    public int j(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11) {
        return f2.f70560a.e(list, i11, interfaceC2457w.O0(this.verticalArrangement.getSpacing()));
    }

    @Override // t2.n3
    public InterfaceC2458w0 k(final AbstractC2444s1[] placeables, final InterfaceC2461x0 measureScope, final int beforeCrossAxisAlignmentLine, final int[] mainAxisPositions, int mainAxisLayoutSize, final int crossAxisLayoutSize, int[] crossAxisOffset, int currentLineIndex, int startIndex, int endIndex) {
        return InterfaceC2461x0.U1(measureScope, crossAxisLayoutSize, mainAxisLayoutSize, null, new z30.l() { // from class: t2.g0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return ColumnMeasurePolicy.u(placeables, this, crossAxisLayoutSize, beforeCrossAxisAlignmentLine, measureScope, mainAxisPositions, (AbstractC2444s1.a) obj);
            }
        }, 4, null);
    }

    public String toString() {
        return "ColumnMeasurePolicy(verticalArrangement=" + this.verticalArrangement + ", horizontalAlignment=" + this.horizontalAlignment + ')';
    }
}
