package v2;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.AbstractC2444s1;
import kotlin.C3633e0;
import kotlin.C3718z;
import kotlin.InterfaceC3614a1;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import o4.e;

/* JADX INFO: compiled from: LazyListMeasuredItem.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0010\u0015\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0091\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\b\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00000\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001f\u0010 J/\u0010&\u001a\u00020%2\u0006\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0003H\u0016¢\u0006\u0004\b&\u0010'J%\u0010(\u001a\u00020%2\u0006\u0010!\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0003¢\u0006\u0004\b(\u0010)J\u0015\u0010+\u001a\u00020%2\u0006\u0010*\u001a\u00020\u0003¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b-\u0010.J\u001d\u00101\u001a\u00020%2\u0006\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u00020\b¢\u0006\u0004\b1\u00102J\u001d\u00106\u001a\u00020%2\u0006\u00104\u001a\u0002032\u0006\u00105\u001a\u00020\b¢\u0006\u0004\b6\u00107R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010<R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010\u0010\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010>R\u0014\u0010\u0011\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u00109R\u0014\u0010\u0012\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u00109R\u0014\u0010\u0013\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u00109R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010IR\u001a\u0010\u0017\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010J\u001a\u0004\bK\u0010LR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\bM\u0010J\u001a\u0004\bN\u0010LR\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00000\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u001a\u0010\u001c\u001a\u00020\u001b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bQ\u0010I\u001a\u0004\bA\u0010RR$\u0010V\u001a\u00020\u00032\u0006\u0010S\u001a\u00020\u00038\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bT\u00109\u001a\u0004\bU\u0010;R\u001a\u0010W\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u00109\u001a\u0004\b8\u0010;R\u001a\u0010X\u001a\u00020\u00038\u0016X\u0096D¢\u0006\f\n\u0004\b(\u00109\u001a\u0004\bM\u0010;R\u001a\u0010Y\u001a\u00020\u00038\u0016X\u0096D¢\u0006\f\n\u0004\b+\u00109\u001a\u0004\bE\u0010;R\u001a\u0010[\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\bZ\u00109\u001a\u0004\bH\u0010;R\u0017\u0010]\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\\\u00109\u001a\u0004\bG\u0010;R\"\u0010`\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b^\u0010>\u001a\u0004\bT\u0010@\"\u0004\bC\u0010_R\u0016\u0010*\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u00109R\u0016\u0010c\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u00109R\u0016\u0010e\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u00109R\u0014\u0010i\u001a\u00020f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u0018\u0010k\u001a\u00020\u0003*\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bO\u0010jR\u0018\u0010m\u001a\u00020\u0003*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010lR\u0014\u0010n\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b=\u0010;¨\u0006o"}, d2 = {"Lv2/k0;", "Lv2/r;", "Lx2/a1;", "", "index", "", "Ll5/s1;", "placeables", "", "isVertical", "Lo4/e$b;", "horizontalAlignment", "Lo4/e$c;", "verticalAlignment", "Ll6/u;", "layoutDirection", "reverseLayout", "beforeContentPadding", "afterContentPadding", "spacing", "Ll6/o;", "visualOffset", "", "key", "contentType", "Lx2/e0;", "animator", "Ll6/c;", "constraints", "<init>", "(ILjava/util/List;ZLo4/e$b;Lo4/e$c;Ll6/u;ZIIIJLjava/lang/Object;Ljava/lang/Object;Lx2/e0;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "k", "(I)Ljava/lang/Object;", "mainAxisOffset", "crossAxisOffset", "layoutWidth", "layoutHeight", "Ll30/j0;", "i", "(IIII)V", "r", "(III)V", "mainAxisLayoutSize", "s", "(I)V", "l", "(I)J", "delta", "updateAnimations", "b", "(IZ)V", "Ll5/s1$a;", "scope", "isLookingAhead", "q", "(Ll5/s1$a;Z)V", "a", "I", "getIndex", "()I", "Ljava/util/List;", "c", "Z", "g", "()Z", "d", "Lo4/e$b;", "e", "Lo4/e$c;", "f", "Ll6/u;", "h", "j", "J", "Ljava/lang/Object;", "getKey", "()Ljava/lang/Object;", "m", "getContentType", "n", "Lx2/e0;", "o", "()J", "value", "p", "getOffset", "offset", "size", "lane", "span", "t", "mainAxisSizeWithSpacings", "u", "crossAxisSize", "v", "(Z)V", "nonScrollableItem", "w", "x", "minMainAxisOffset", "y", "maxMainAxisOffset", "", "z", "[I", "placeableOffsets", "(J)I", "mainAxis", "(Ll5/s1;)I", "mainAxisSize", "placeablesCount", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k0 implements r, InterfaceC3614a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int index;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<AbstractC2444s1> placeables;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean isVertical;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final e.b horizontalAlignment;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final e.c verticalAlignment;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final l6.u layoutDirection;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final boolean reverseLayout;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final int beforeContentPadding;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final int afterContentPadding;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final int spacing;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final long visualOffset;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final Object key;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final Object contentType;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final C3633e0<k0> animator;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final long constraints;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private int offset;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final int size;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final int lane;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final int span;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final int mainAxisSizeWithSpacings;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final int crossAxisSize;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private boolean nonScrollableItem;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private int mainAxisLayoutSize;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private int minMainAxisOffset;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private int maxMainAxisOffset;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final int[] placeableOffsets;

    public /* synthetic */ k0(int i11, List list, boolean z11, e.b bVar, e.c cVar, l6.u uVar, boolean z12, int i12, int i13, int i14, long j11, Object obj, Object obj2, C3633e0 c3633e0, long j12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, list, z11, bVar, cVar, uVar, z12, i12, i13, i14, j11, obj, obj2, c3633e0, j12);
    }

    private final int n(long j11) {
        return getIsVertical() ? l6.o.j(j11) : l6.o.i(j11);
    }

    private final int o(AbstractC2444s1 abstractC2444s1) {
        return getIsVertical() ? abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() : abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
    }

    @Override // v2.r
    /* JADX INFO: renamed from: a, reason: from getter */
    public int getSize() {
        return this.size;
    }

    public final void b(int delta, boolean updateAnimations) {
        int iIntValue;
        int iJ;
        if (getNonScrollableItem()) {
            return;
        }
        this.offset = getOffset() + delta;
        int length = this.placeableOffsets.length;
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = i11 & 1;
            if ((getIsVertical() && i12 != 0) || (!getIsVertical() && i12 == 0)) {
                int[] iArr = this.placeableOffsets;
                iArr[i11] = iArr[i11] + delta;
            }
        }
        if (updateAnimations) {
            int iC = c();
            for (int i13 = 0; i13 < iC; i13++) {
                C3718z c3718zE = this.animator.e(getKey(), i13);
                if (c3718zE != null) {
                    long rawOffset = c3718zE.getRawOffset();
                    if (getIsVertical()) {
                        iIntValue = l6.o.i(rawOffset);
                        iJ = Integer.valueOf(l6.o.j(rawOffset) + delta).intValue();
                    } else {
                        iIntValue = Integer.valueOf(l6.o.i(rawOffset) + delta).intValue();
                        iJ = l6.o.j(rawOffset);
                    }
                    c3718zE.J(l6.o.d((((long) iIntValue) << 32) | (4294967295L & ((long) iJ))));
                }
            }
        }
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

    @Override // v2.r, kotlin.InterfaceC3614a1
    public int getIndex() {
        return this.index;
    }

    @Override // v2.r, kotlin.InterfaceC3614a1
    public Object getKey() {
        return this.key;
    }

    @Override // v2.r
    public int getOffset() {
        return this.offset;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getCrossAxisSize() {
        return this.crossAxisSize;
    }

    @Override // kotlin.InterfaceC3614a1
    public void i(int mainAxisOffset, int crossAxisOffset, int layoutWidth, int layoutHeight) {
        r(mainAxisOffset, layoutWidth, layoutHeight);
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
        if (index == 0 && c() == 0) {
            if (getIsVertical()) {
                return l6.o.d((4294967295L & ((long) getOffset())) | (((long) 0) << 32));
            }
            return l6.o.d((4294967295L & ((long) 0)) | (((long) getOffset()) << 32));
        }
        int[] iArr = this.placeableOffsets;
        int i11 = index * 2;
        int i12 = iArr[i11];
        return l6.o.d((4294967295L & ((long) iArr[i11 + 1])) | (((long) i12) << 32));
    }

    @Override // kotlin.InterfaceC3614a1
    /* JADX INFO: renamed from: m, reason: from getter */
    public int getLane() {
        return this.lane;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public boolean getNonScrollableItem() {
        return this.nonScrollableItem;
    }

    public final void q(AbstractC2444s1.a scope, boolean isLookingAhead) {
        y4.c layer;
        AbstractC2444s1.a aVar;
        long jI;
        int i11 = 0;
        if (!(this.mainAxisLayoutSize != Integer.MIN_VALUE)) {
            s2.e.a("position() should be called first");
        }
        int iC = c();
        while (i11 < iC) {
            AbstractC2444s1 abstractC2444s1 = this.placeables.get(i11);
            int iO = this.minMainAxisOffset - o(abstractC2444s1);
            int i12 = this.maxMainAxisOffset;
            long jL = l(i11);
            C3718z c3718zE = this.animator.e(getKey(), i11);
            if (c3718zE != null) {
                if (isLookingAhead) {
                    c3718zE.F(jL);
                } else {
                    if (!l6.o.h(c3718zE.getLookaheadOffset(), C3718z.INSTANCE.a())) {
                        jL = c3718zE.getLookaheadOffset();
                    }
                    long jM = l6.o.m(jL, c3718zE.r());
                    if ((n(jL) <= iO && n(jM) <= iO) || (n(jL) >= i12 && n(jM) >= i12)) {
                        c3718zE.n();
                    }
                    jL = jM;
                }
                layer = c3718zE.getLayer();
            } else {
                layer = null;
            }
            if (this.reverseLayout) {
                if (getIsVertical()) {
                    jI = (((long) ((this.mainAxisLayoutSize - l6.o.j(jL)) - o(abstractC2444s1))) & 4294967295L) | (((long) l6.o.i(jL)) << 32);
                } else {
                    jI = (((long) ((this.mainAxisLayoutSize - l6.o.i(jL)) - o(abstractC2444s1))) << 32) | (4294967295L & ((long) l6.o.j(jL)));
                }
                jL = l6.o.d(jI);
            }
            long jM2 = l6.o.m(jL, this.visualOffset);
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

    public final void r(int mainAxisOffset, int layoutWidth, int layoutHeight) {
        int i11;
        this.offset = mainAxisOffset;
        this.mainAxisLayoutSize = getIsVertical() ? layoutHeight : layoutWidth;
        List<AbstractC2444s1> list = this.placeables;
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            AbstractC2444s1 abstractC2444s1 = list.get(i12);
            int i13 = i12 * 2;
            if (getIsVertical()) {
                int[] iArr = this.placeableOffsets;
                e.b bVar = this.horizontalAlignment;
                if (bVar == null) {
                    s2.e.b("null horizontalAlignment when isVertical == true");
                    throw new KotlinNothingValueException();
                }
                iArr[i13] = bVar.a(abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), layoutWidth, this.layoutDirection);
                this.placeableOffsets[i13 + 1] = mainAxisOffset;
                i11 = abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
            } else {
                int[] iArr2 = this.placeableOffsets;
                iArr2[i13] = mainAxisOffset;
                int i14 = i13 + 1;
                e.c cVar = this.verticalAlignment;
                if (cVar == null) {
                    s2.e.b("null verticalAlignment when isVertical == false");
                    throw new KotlinNothingValueException();
                }
                iArr2[i14] = cVar.a(abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), layoutHeight);
                i11 = abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
            }
            mainAxisOffset += i11;
        }
        this.minMainAxisOffset = -this.beforeContentPadding;
        this.maxMainAxisOffset = this.mainAxisLayoutSize + this.afterContentPadding;
    }

    public final void s(int mainAxisLayoutSize) {
        this.mainAxisLayoutSize = mainAxisLayoutSize;
        this.maxMainAxisOffset = mainAxisLayoutSize + this.afterContentPadding;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private k0(int i11, List<? extends AbstractC2444s1> list, boolean z11, e.b bVar, e.c cVar, l6.u uVar, boolean z12, int i12, int i13, int i14, long j11, Object obj, Object obj2, C3633e0<k0> c3633e0, long j12) {
        this.index = i11;
        this.placeables = list;
        this.isVertical = z11;
        this.horizontalAlignment = bVar;
        this.verticalAlignment = cVar;
        this.layoutDirection = uVar;
        this.reverseLayout = z12;
        this.beforeContentPadding = i12;
        this.afterContentPadding = i13;
        this.spacing = i14;
        this.visualOffset = j11;
        this.key = obj;
        this.contentType = obj2;
        this.animator = c3633e0;
        this.constraints = j12;
        this.span = 1;
        this.mainAxisLayoutSize = Integer.MIN_VALUE;
        int size = list.size();
        int i15 = 0;
        int iMax = 0;
        for (int i16 = 0; i16 < size; i16++) {
            AbstractC2444s1 abstractC2444s1 = (AbstractC2444s1) list.get(i16);
            i15 += getIsVertical() ? abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() : abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
            iMax = Math.max(iMax, !getIsVertical() ? abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() : abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String());
        }
        this.size = i15;
        this.mainAxisSizeWithSpacings = f40.k.f(getSize() + this.spacing, 0);
        this.crossAxisSize = iMax;
        this.placeableOffsets = new int[this.placeables.size() * 2];
    }
}
