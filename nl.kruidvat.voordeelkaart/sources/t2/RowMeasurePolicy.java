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

/* JADX INFO: renamed from: t2.s3, reason: from toString */
/* JADX INFO: compiled from: Row.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0081\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ1\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\r*\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\r*\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J)\u0010\u001c\u001a\u00020\u001b*\u00020\u00152\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010$\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u0015H\u0016¢\u0006\u0004\b$\u0010%Ji\u0010,\u001a\u00020\u001b2\u000e\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0&2\u0006\u0010\"\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010(\u001a\u0004\u0018\u00010\u001f2\u0006\u0010)\u001a\u00020\r2\u0006\u0010*\u001a\u00020\r2\u0006\u0010+\u001a\u00020\rH\u0016¢\u0006\u0004\b,\u0010-J7\u00104\u001a\u00020\u00192\u0006\u0010.\u001a\u00020\r2\u0006\u0010/\u001a\u00020\r2\u0006\u00100\u001a\u00020\r2\u0006\u00101\u001a\u00020\r2\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J)\u00109\u001a\u00020\r*\u0002062\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002070\u00162\u0006\u00108\u001a\u00020\rH\u0016¢\u0006\u0004\b9\u0010:J)\u0010<\u001a\u00020\r*\u0002062\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002070\u00162\u0006\u0010;\u001a\u00020\rH\u0016¢\u0006\u0004\b<\u0010:J)\u0010=\u001a\u00020\r*\u0002062\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002070\u00162\u0006\u00108\u001a\u00020\rH\u0016¢\u0006\u0004\b=\u0010:J)\u0010>\u001a\u00020\r*\u0002062\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002070\u00162\u0006\u0010;\u001a\u00020\rH\u0016¢\u0006\u0004\b>\u0010:J\u0010\u0010@\u001a\u00020?HÖ\u0001¢\u0006\u0004\b@\u0010AJ\u0010\u0010B\u001a\u00020\rHÖ\u0001¢\u0006\u0004\bB\u0010CJ\u001a\u0010F\u001a\u0002022\b\u0010E\u001a\u0004\u0018\u00010DHÖ\u0003¢\u0006\u0004\bF\u0010GR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010HR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010I¨\u0006J"}, d2 = {"Lt2/s3;", "Ll5/v0;", "Lt2/n3;", "Lt2/j$e;", "horizontalArrangement", "Lo4/e$c;", "verticalAlignment", "<init>", "(Lt2/j$e;Lo4/e$c;)V", "Ll5/s1;", "placeable", "Lt2/p3;", "parentData", "", "crossAxisLayoutSize", "beforeCrossAxisAlignmentLine", "t", "(Ll5/s1;Lt2/p3;II)I", "h", "(Ll5/s1;)I", "b", "Ll5/x0;", "", "Ll5/u0;", "measurables", "Ll6/c;", "constraints", "Ll5/w0;", "f", "(Ll5/x0;Ljava/util/List;J)Ll5/w0;", "mainAxisLayoutSize", "", "childrenMainAxisSize", "mainAxisPositions", "measureScope", "Ll30/j0;", "g", "(I[I[ILl5/x0;)V", "", "placeables", "crossAxisOffset", "currentLineIndex", "startIndex", "endIndex", "k", "([Ll5/s1;Ll5/x0;I[III[IIII)Ll5/w0;", "mainAxisMin", "crossAxisMin", "mainAxisMax", "crossAxisMax", "", "isPrioritizing", "c", "(IIIIZ)J", "Ll5/w;", "Ll5/v;", OTUXParamsKeys.OT_UX_HEIGHT, "a", "(Ll5/w;Ljava/util/List;I)I", OTUXParamsKeys.OT_UX_WIDTH, "i", "d", "j", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lt2/j$e;", "Lo4/e$c;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class RowMeasurePolicy implements InterfaceC2455v0, n3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final j.e horizontalArrangement;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final e.c verticalAlignment;

    public RowMeasurePolicy(j.e eVar, e.c cVar) {
        this.horizontalArrangement = eVar;
        this.verticalAlignment = cVar;
    }

    private final int t(AbstractC2444s1 placeable, RowColumnParentData parentData, int crossAxisLayoutSize, int beforeCrossAxisAlignmentLine) {
        n0 crossAxisAlignment = parentData != null ? parentData.getCrossAxisAlignment() : null;
        return crossAxisAlignment != null ? crossAxisAlignment.a(crossAxisLayoutSize, l6.u.Ltr, placeable, beforeCrossAxisAlignmentLine) : this.verticalAlignment.a(placeable.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), crossAxisLayoutSize);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u(AbstractC2444s1[] abstractC2444s1Arr, RowMeasurePolicy rowMeasurePolicy, int i11, int i12, int[] iArr, AbstractC2444s1.a aVar) {
        int length = abstractC2444s1Arr.length;
        int i13 = 0;
        int i14 = 0;
        while (i13 < length) {
            AbstractC2444s1 abstractC2444s1 = abstractC2444s1Arr[i13];
            kotlin.jvm.internal.s.f(abstractC2444s1);
            AbstractC2444s1.a.C(aVar, abstractC2444s1, iArr[i14], rowMeasurePolicy.t(abstractC2444s1, m3.d(abstractC2444s1), i11, i12), 0.0f, 4, null);
            i13++;
            i14++;
        }
        return l30.j0.f45804a;
    }

    @Override // kotlin.InterfaceC2455v0
    public int a(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11) {
        return f2.f70560a.d(list, i11, interfaceC2457w.O0(this.horizontalArrangement.getSpacing()));
    }

    @Override // t2.n3
    public int b(AbstractC2444s1 abstractC2444s1) {
        return abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
    }

    @Override // t2.n3
    public long c(int mainAxisMin, int crossAxisMin, int mainAxisMax, int crossAxisMax, boolean isPrioritizing) {
        return q3.a(isPrioritizing, mainAxisMin, crossAxisMin, mainAxisMax, crossAxisMax);
    }

    @Override // kotlin.InterfaceC2455v0
    public int d(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11) {
        return f2.f70560a.b(list, i11, interfaceC2457w.O0(this.horizontalArrangement.getSpacing()));
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RowMeasurePolicy)) {
            return false;
        }
        RowMeasurePolicy rowMeasurePolicy = (RowMeasurePolicy) other;
        return kotlin.jvm.internal.s.e(this.horizontalArrangement, rowMeasurePolicy.horizontalArrangement) && kotlin.jvm.internal.s.e(this.verticalAlignment, rowMeasurePolicy.verticalAlignment);
    }

    @Override // kotlin.InterfaceC2455v0
    public InterfaceC2458w0 f(InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, long j11) {
        return o3.a(this, l6.c.n(j11), l6.c.m(j11), l6.c.l(j11), l6.c.k(j11), interfaceC2461x0.O0(this.horizontalArrangement.getSpacing()), interfaceC2461x0, list, new AbstractC2444s1[list.size()], 0, list.size(), (3072 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : null, (3072 & 2048) != 0 ? 0 : 0);
    }

    @Override // t2.n3
    public void g(int mainAxisLayoutSize, int[] childrenMainAxisSize, int[] mainAxisPositions, InterfaceC2461x0 measureScope) {
        this.horizontalArrangement.c(measureScope, mainAxisLayoutSize, childrenMainAxisSize, measureScope.getLayoutDirection(), mainAxisPositions);
    }

    @Override // t2.n3
    public int h(AbstractC2444s1 abstractC2444s1) {
        return abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
    }

    public int hashCode() {
        return (this.horizontalArrangement.hashCode() * 31) + this.verticalAlignment.hashCode();
    }

    @Override // kotlin.InterfaceC2455v0
    public int i(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11) {
        return f2.f70560a.c(list, i11, interfaceC2457w.O0(this.horizontalArrangement.getSpacing()));
    }

    @Override // kotlin.InterfaceC2455v0
    public int j(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11) {
        return f2.f70560a.a(list, i11, interfaceC2457w.O0(this.horizontalArrangement.getSpacing()));
    }

    @Override // t2.n3
    public InterfaceC2458w0 k(final AbstractC2444s1[] placeables, InterfaceC2461x0 measureScope, final int beforeCrossAxisAlignmentLine, final int[] mainAxisPositions, int mainAxisLayoutSize, final int crossAxisLayoutSize, int[] crossAxisOffset, int currentLineIndex, int startIndex, int endIndex) {
        return InterfaceC2461x0.U1(measureScope, mainAxisLayoutSize, crossAxisLayoutSize, null, new z30.l() { // from class: t2.r3
            @Override // z30.l
            public final Object invoke(Object obj) {
                return RowMeasurePolicy.u(placeables, this, crossAxisLayoutSize, beforeCrossAxisAlignmentLine, mainAxisPositions, (AbstractC2444s1.a) obj);
            }
        }, 4, null);
    }

    public String toString() {
        return "RowMeasurePolicy(horizontalArrangement=" + this.horizontalArrangement + ", verticalAlignment=" + this.verticalAlignment + ')';
    }
}
