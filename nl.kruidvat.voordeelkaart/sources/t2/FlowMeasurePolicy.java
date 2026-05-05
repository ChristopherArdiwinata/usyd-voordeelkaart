package t2;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.AbstractC2444s1;
import kotlin.InterfaceC2372a1;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2454v;
import kotlin.InterfaceC2457w;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import t2.e1;
import t2.j;
import t2.v0;

/* JADX INFO: renamed from: t2.n1, reason: from toString */
/* JADX INFO: compiled from: FlowLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0017\b\u0082\b\u0018\u00002\u00020\u00012\u00020\u0002BO\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\t\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u001c\u001a\u00020\u001b*\u00020\u00152\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00162\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010!\u001a\u00020\u000e*\u00020\u001e2\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u00160\u00162\u0006\u0010 \u001a\u00020\u000eH\u0016¢\u0006\u0004\b!\u0010\"J/\u0010$\u001a\u00020\u000e*\u00020\u001e2\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u00160\u00162\u0006\u0010#\u001a\u00020\u000eH\u0016¢\u0006\u0004\b$\u0010\"J/\u0010%\u001a\u00020\u000e*\u00020\u001e2\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u00160\u00162\u0006\u0010#\u001a\u00020\u000eH\u0016¢\u0006\u0004\b%\u0010\"J/\u0010&\u001a\u00020\u000e*\u00020\u001e2\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u00160\u00162\u0006\u0010 \u001a\u00020\u000eH\u0016¢\u0006\u0004\b&\u0010\"JK\u0010)\u001a\u00020\u000e2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00162\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b)\u0010*J+\u0010,\u001a\u00020\u000e2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00162\u0006\u0010 \u001a\u00020\u000e2\u0006\u0010+\u001a\u00020\u000e¢\u0006\u0004\b,\u0010-JK\u0010/\u001a\u00020\u000e2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00162\u0006\u0010.\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b/\u0010*J\u0019\u00101\u001a\u00020\u000e*\u00020\u001f2\u0006\u00100\u001a\u00020\u000e¢\u0006\u0004\b1\u00102J\u0019\u00103\u001a\u00020\u000e*\u00020\u001f2\u0006\u00100\u001a\u00020\u000e¢\u0006\u0004\b3\u00102J\u0019\u00104\u001a\u00020\u000e*\u00020\u001f2\u0006\u00100\u001a\u00020\u000e¢\u0006\u0004\b4\u00102J\u0010\u00106\u001a\u000205HÖ\u0001¢\u0006\u0004\b6\u00107J\u0010\u00108\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b8\u00109J\u001a\u0010<\u001a\u00020\u00032\b\u0010;\u001a\u0004\u0018\u00010:HÖ\u0003¢\u0006\u0004\b<\u0010=R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010>\u001a\u0004\b?\u0010@R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010IR\u001a\u0010\f\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b?\u0010J\u001a\u0004\bK\u0010LR\u0014\u0010\r\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010IR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010NR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010P¨\u0006Q"}, d2 = {"Lt2/n1;", "Ll5/a1;", "Lt2/k1;", "", "isHorizontal", "Lt2/j$e;", "horizontalArrangement", "Lt2/j$m;", "verticalArrangement", "Ll6/i;", "mainAxisSpacing", "Lt2/n0;", "crossAxisAlignment", "crossAxisArrangementSpacing", "", "maxItemsInMainAxis", "maxLines", "Lt2/h1;", "overflow", "<init>", "(ZLt2/j$e;Lt2/j$m;FLt2/n0;FIILt2/h1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ll5/x0;", "", "Ll5/u0;", "measurables", "Ll6/c;", "constraints", "Ll5/w0;", "f", "(Ll5/x0;Ljava/util/List;J)Ll5/w0;", "Ll5/w;", "Ll5/v;", OTUXParamsKeys.OT_UX_HEIGHT, "a", "(Ll5/w;Ljava/util/List;I)I", OTUXParamsKeys.OT_UX_WIDTH, "i", "j", "d", "crossAxisAvailable", "crossAxisSpacing", "A", "(Ljava/util/List;IIIIILt2/h1;)I", "arrangementSpacing", "v", "(Ljava/util/List;II)I", "mainAxisAvailable", "u", "size", "w", "(Ll5/v;I)I", "z", "B", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "e", "()Z", "b", "Lt2/j$e;", "q", "()Lt2/j$e;", "c", "Lt2/j$m;", "r", "()Lt2/j$m;", "F", "Lt2/n0;", "l", "()Lt2/n0;", "g", "I", "h", "Lt2/h1;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final /* data */ class FlowMeasurePolicy implements InterfaceC2372a1, k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isHorizontal;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final j.e horizontalArrangement;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final j.m verticalArrangement;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final float mainAxisSpacing;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final n0 crossAxisAlignment;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final float crossAxisArrangementSpacing;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final int maxItemsInMainAxis;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final int maxLines;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final FlowLayoutOverflowState overflow;

    public /* synthetic */ FlowMeasurePolicy(boolean z11, j.e eVar, j.m mVar, float f11, n0 n0Var, float f12, int i11, int i12, FlowLayoutOverflowState flowLayoutOverflowState, DefaultConstructorMarker defaultConstructorMarker) {
        this(z11, eVar, mVar, f11, n0Var, f12, i11, i12, flowLayoutOverflowState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 x(AbstractC2444s1.a aVar) {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 y(AbstractC2444s1.a aVar) {
        return l30.j0.f45804a;
    }

    public final int A(List<? extends InterfaceC2454v> measurables, int crossAxisAvailable, int mainAxisSpacing, int crossAxisSpacing, int maxItemsInMainAxis, int maxLines, FlowLayoutOverflowState overflow) {
        int i11 = maxItemsInMainAxis;
        int i12 = maxLines;
        if (measurables.isEmpty()) {
            return 0;
        }
        int size = measurables.size();
        int[] iArr = new int[size];
        int size2 = measurables.size();
        int[] iArr2 = new int[size2];
        int size3 = measurables.size();
        for (int i13 = 0; i13 < size3; i13++) {
            InterfaceC2454v interfaceC2454v = measurables.get(i13);
            int iB = B(interfaceC2454v, crossAxisAvailable);
            iArr[i13] = iB;
            iArr2[i13] = z(interfaceC2454v, iB);
        }
        List<? extends InterfaceC2454v> list = measurables;
        int i14 = Integer.MAX_VALUE;
        if (i12 != Integer.MAX_VALUE && i11 != Integer.MAX_VALUE) {
            i14 = i11 * i12;
        }
        int i15 = 1;
        int iMin = Math.min(i14 - (((i14 >= list.size() || !(overflow.getType() == e1.a.ExpandIndicator || overflow.getType() == e1.a.ExpandOrCollapseIndicator)) && (i14 < list.size() || i12 < overflow.getMinLinesToShowCollapse() || overflow.getType() != e1.a.ExpandOrCollapseIndicator)) ? 0 : 1), list.size());
        int iZ0 = kotlin.collections.n.Z0(iArr) + ((list.size() - 1) * mainAxisSpacing);
        if (size2 == 0) {
            throw new NoSuchElementException();
        }
        int i16 = iArr2[0];
        int iP0 = kotlin.collections.n.p0(iArr2);
        if (1 <= iP0) {
            int i17 = 1;
            while (true) {
                int i18 = iArr2[i17];
                if (i16 < i18) {
                    i16 = i18;
                }
                if (i17 == iP0) {
                    break;
                }
                i17++;
            }
        }
        if (size == 0) {
            throw new NoSuchElementException();
        }
        int i19 = iArr[0];
        int iP02 = kotlin.collections.n.p0(iArr);
        if (1 <= iP02) {
            while (true) {
                int i21 = iArr[i15];
                if (i19 < i21) {
                    i19 = i21;
                }
                if (i15 == iP02) {
                    break;
                }
                i15++;
            }
        }
        int i22 = i19;
        int i23 = iZ0;
        while (i22 <= i23 && i16 != crossAxisAvailable) {
            int i24 = (i22 + i23) / 2;
            long jQ = d1.q(list, iArr, iArr2, i24, mainAxisSpacing, crossAxisSpacing, i11, i12, overflow);
            int iE = f2.n.e(jQ);
            int iF = f2.n.f(jQ);
            if (iE > crossAxisAvailable || iF < iMin) {
                i22 = i24 + 1;
                if (i22 > i23) {
                    return i22;
                }
            } else {
                if (iE >= crossAxisAvailable) {
                    return i24;
                }
                i23 = i24 - 1;
            }
            list = measurables;
            i11 = maxItemsInMainAxis;
            i12 = maxLines;
            iZ0 = i24;
            i16 = iE;
        }
        return iZ0;
    }

    public final int B(InterfaceC2454v interfaceC2454v, int i11) {
        return getIsHorizontal() ? interfaceC2454v.j0(i11) : interfaceC2454v.W(i11);
    }

    @Override // kotlin.InterfaceC2372a1
    public int a(InterfaceC2457w interfaceC2457w, List<? extends List<? extends InterfaceC2454v>> list, int i11) {
        FlowLayoutOverflowState flowLayoutOverflowState = this.overflow;
        List list2 = (List) kotlin.collections.u.v0(list, 1);
        InterfaceC2454v interfaceC2454v = list2 != null ? (InterfaceC2454v) kotlin.collections.u.u0(list2) : null;
        List list3 = (List) kotlin.collections.u.v0(list, 2);
        flowLayoutOverflowState.j(interfaceC2454v, list3 != null ? (InterfaceC2454v) kotlin.collections.u.u0(list3) : null, getIsHorizontal(), l6.d.b(0, 0, 0, i11, 7, null));
        if (getIsHorizontal()) {
            List<? extends InterfaceC2454v> listN = (List) kotlin.collections.u.u0(list);
            if (listN == null) {
                listN = kotlin.collections.u.n();
            }
            return A(listN, i11, interfaceC2457w.O0(this.mainAxisSpacing), interfaceC2457w.O0(this.crossAxisArrangementSpacing), this.maxItemsInMainAxis, this.maxLines, this.overflow);
        }
        List<? extends InterfaceC2454v> listN2 = (List) kotlin.collections.u.u0(list);
        if (listN2 == null) {
            listN2 = kotlin.collections.u.n();
        }
        return u(listN2, i11, interfaceC2457w.O0(this.mainAxisSpacing), interfaceC2457w.O0(this.crossAxisArrangementSpacing), this.maxItemsInMainAxis, this.maxLines, this.overflow);
    }

    @Override // kotlin.InterfaceC2372a1
    public int d(InterfaceC2457w interfaceC2457w, List<? extends List<? extends InterfaceC2454v>> list, int i11) {
        FlowLayoutOverflowState flowLayoutOverflowState = this.overflow;
        List list2 = (List) kotlin.collections.u.v0(list, 1);
        InterfaceC2454v interfaceC2454v = list2 != null ? (InterfaceC2454v) kotlin.collections.u.u0(list2) : null;
        List list3 = (List) kotlin.collections.u.v0(list, 2);
        flowLayoutOverflowState.j(interfaceC2454v, list3 != null ? (InterfaceC2454v) kotlin.collections.u.u0(list3) : null, getIsHorizontal(), l6.d.b(0, 0, 0, i11, 7, null));
        if (getIsHorizontal()) {
            List<? extends InterfaceC2454v> listN = (List) kotlin.collections.u.u0(list);
            if (listN == null) {
                listN = kotlin.collections.u.n();
            }
            return v(listN, i11, interfaceC2457w.O0(this.mainAxisSpacing));
        }
        List<? extends InterfaceC2454v> listN2 = (List) kotlin.collections.u.u0(list);
        if (listN2 == null) {
            listN2 = kotlin.collections.u.n();
        }
        return u(listN2, i11, interfaceC2457w.O0(this.mainAxisSpacing), interfaceC2457w.O0(this.crossAxisArrangementSpacing), this.maxItemsInMainAxis, this.maxLines, this.overflow);
    }

    @Override // t2.k1
    /* JADX INFO: renamed from: e, reason: from getter */
    public boolean getIsHorizontal() {
        return this.isHorizontal;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlowMeasurePolicy)) {
            return false;
        }
        FlowMeasurePolicy flowMeasurePolicy = (FlowMeasurePolicy) other;
        return this.isHorizontal == flowMeasurePolicy.isHorizontal && kotlin.jvm.internal.s.e(this.horizontalArrangement, flowMeasurePolicy.horizontalArrangement) && kotlin.jvm.internal.s.e(this.verticalArrangement, flowMeasurePolicy.verticalArrangement) && l6.i.l(this.mainAxisSpacing, flowMeasurePolicy.mainAxisSpacing) && kotlin.jvm.internal.s.e(this.crossAxisAlignment, flowMeasurePolicy.crossAxisAlignment) && l6.i.l(this.crossAxisArrangementSpacing, flowMeasurePolicy.crossAxisArrangementSpacing) && this.maxItemsInMainAxis == flowMeasurePolicy.maxItemsInMainAxis && this.maxLines == flowMeasurePolicy.maxLines && kotlin.jvm.internal.s.e(this.overflow, flowMeasurePolicy.overflow);
    }

    @Override // kotlin.InterfaceC2372a1
    public InterfaceC2458w0 f(InterfaceC2461x0 interfaceC2461x0, List<? extends List<? extends InterfaceC2451u0>> list, long j11) {
        if (this.maxLines == 0 || this.maxItemsInMainAxis == 0 || list.isEmpty() || (l6.c.k(j11) == 0 && this.overflow.getType() != e1.a.Visible)) {
            return InterfaceC2461x0.U1(interfaceC2461x0, 0, 0, null, new z30.l() { // from class: t2.l1
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return FlowMeasurePolicy.x((AbstractC2444s1.a) obj);
                }
            }, 4, null);
        }
        List list2 = (List) kotlin.collections.u.s0(list);
        if (list2.isEmpty()) {
            return InterfaceC2461x0.U1(interfaceC2461x0, 0, 0, null, new z30.l() { // from class: t2.m1
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return FlowMeasurePolicy.y((AbstractC2444s1.a) obj);
                }
            }, 4, null);
        }
        List list3 = (List) kotlin.collections.u.v0(list, 1);
        InterfaceC2451u0 interfaceC2451u0 = list3 != null ? (InterfaceC2451u0) kotlin.collections.u.u0(list3) : null;
        List list4 = (List) kotlin.collections.u.v0(list, 2);
        InterfaceC2451u0 interfaceC2451u02 = list4 != null ? (InterfaceC2451u0) kotlin.collections.u.u0(list4) : null;
        this.overflow.h(list2.size());
        this.overflow.k(this, interfaceC2451u0, interfaceC2451u02, j11);
        return d1.m(interfaceC2461x0, this, list2.iterator(), this.mainAxisSpacing, this.crossAxisArrangementSpacing, y2.c(j11, getIsHorizontal() ? l2.Horizontal : l2.Vertical), this.maxItemsInMainAxis, this.maxLines, this.overflow);
    }

    public int hashCode() {
        return (((((((((((((((Boolean.hashCode(this.isHorizontal) * 31) + this.horizontalArrangement.hashCode()) * 31) + this.verticalArrangement.hashCode()) * 31) + l6.i.m(this.mainAxisSpacing)) * 31) + this.crossAxisAlignment.hashCode()) * 31) + l6.i.m(this.crossAxisArrangementSpacing)) * 31) + Integer.hashCode(this.maxItemsInMainAxis)) * 31) + Integer.hashCode(this.maxLines)) * 31) + this.overflow.hashCode();
    }

    @Override // kotlin.InterfaceC2372a1
    public int i(InterfaceC2457w interfaceC2457w, List<? extends List<? extends InterfaceC2454v>> list, int i11) {
        FlowLayoutOverflowState flowLayoutOverflowState = this.overflow;
        List list2 = (List) kotlin.collections.u.v0(list, 1);
        InterfaceC2454v interfaceC2454v = list2 != null ? (InterfaceC2454v) kotlin.collections.u.u0(list2) : null;
        List list3 = (List) kotlin.collections.u.v0(list, 2);
        flowLayoutOverflowState.j(interfaceC2454v, list3 != null ? (InterfaceC2454v) kotlin.collections.u.u0(list3) : null, getIsHorizontal(), l6.d.b(0, i11, 0, 0, 13, null));
        if (getIsHorizontal()) {
            List<? extends InterfaceC2454v> listN = (List) kotlin.collections.u.u0(list);
            if (listN == null) {
                listN = kotlin.collections.u.n();
            }
            return u(listN, i11, interfaceC2457w.O0(this.mainAxisSpacing), interfaceC2457w.O0(this.crossAxisArrangementSpacing), this.maxItemsInMainAxis, this.maxLines, this.overflow);
        }
        List<? extends InterfaceC2454v> listN2 = (List) kotlin.collections.u.u0(list);
        if (listN2 == null) {
            listN2 = kotlin.collections.u.n();
        }
        return A(listN2, i11, interfaceC2457w.O0(this.mainAxisSpacing), interfaceC2457w.O0(this.crossAxisArrangementSpacing), this.maxItemsInMainAxis, this.maxLines, this.overflow);
    }

    @Override // kotlin.InterfaceC2372a1
    public int j(InterfaceC2457w interfaceC2457w, List<? extends List<? extends InterfaceC2454v>> list, int i11) {
        FlowLayoutOverflowState flowLayoutOverflowState = this.overflow;
        List list2 = (List) kotlin.collections.u.v0(list, 1);
        InterfaceC2454v interfaceC2454v = list2 != null ? (InterfaceC2454v) kotlin.collections.u.u0(list2) : null;
        List list3 = (List) kotlin.collections.u.v0(list, 2);
        flowLayoutOverflowState.j(interfaceC2454v, list3 != null ? (InterfaceC2454v) kotlin.collections.u.u0(list3) : null, getIsHorizontal(), l6.d.b(0, i11, 0, 0, 13, null));
        if (getIsHorizontal()) {
            List<? extends InterfaceC2454v> listN = (List) kotlin.collections.u.u0(list);
            if (listN == null) {
                listN = kotlin.collections.u.n();
            }
            return u(listN, i11, interfaceC2457w.O0(this.mainAxisSpacing), interfaceC2457w.O0(this.crossAxisArrangementSpacing), this.maxItemsInMainAxis, this.maxLines, this.overflow);
        }
        List<? extends InterfaceC2454v> listN2 = (List) kotlin.collections.u.u0(list);
        if (listN2 == null) {
            listN2 = kotlin.collections.u.n();
        }
        return v(listN2, i11, interfaceC2457w.O0(this.mainAxisSpacing));
    }

    @Override // t2.k1
    /* JADX INFO: renamed from: l, reason: from getter */
    public n0 getCrossAxisAlignment() {
        return this.crossAxisAlignment;
    }

    @Override // t2.k1
    /* JADX INFO: renamed from: q, reason: from getter */
    public j.e getHorizontalArrangement() {
        return this.horizontalArrangement;
    }

    @Override // t2.k1
    /* JADX INFO: renamed from: r, reason: from getter */
    public j.m getVerticalArrangement() {
        return this.verticalArrangement;
    }

    public String toString() {
        return "FlowMeasurePolicy(isHorizontal=" + this.isHorizontal + ", horizontalArrangement=" + this.horizontalArrangement + ", verticalArrangement=" + this.verticalArrangement + ", mainAxisSpacing=" + ((Object) l6.i.n(this.mainAxisSpacing)) + ", crossAxisAlignment=" + this.crossAxisAlignment + ", crossAxisArrangementSpacing=" + ((Object) l6.i.n(this.crossAxisArrangementSpacing)) + ", maxItemsInMainAxis=" + this.maxItemsInMainAxis + ", maxLines=" + this.maxLines + ", overflow=" + this.overflow + ')';
    }

    public final int u(List<? extends InterfaceC2454v> measurables, int mainAxisAvailable, int mainAxisSpacing, int crossAxisSpacing, int maxItemsInMainAxis, int maxLines, FlowLayoutOverflowState overflow) {
        long jB;
        int i11 = 0;
        if (measurables.isEmpty()) {
            jB = f2.n.b(0, 0);
        } else {
            v0 v0Var = new v0(maxItemsInMainAxis, overflow, y2.a(0, mainAxisAvailable, 0, Integer.MAX_VALUE), maxLines, mainAxisSpacing, crossAxisSpacing, null);
            InterfaceC2454v interfaceC2454v = (InterfaceC2454v) kotlin.collections.u.v0(measurables, 0);
            int iZ = interfaceC2454v != null ? z(interfaceC2454v, mainAxisAvailable) : 0;
            int iB = interfaceC2454v != null ? B(interfaceC2454v, iZ) : 0;
            int i12 = 0;
            if (v0Var.b(measurables.size() > 1, 0, f2.n.b(mainAxisAvailable, Integer.MAX_VALUE), interfaceC2454v == null ? null : f2.n.a(f2.n.b(iB, iZ)), 0, 0, 0, false, false).getIsLastItemInContainer()) {
                f2.n nVarD = overflow.d(interfaceC2454v != null, 0, 0);
                jB = f2.n.b(nVarD != null ? f2.n.f(nVarD.getPackedValue()) : 0, 0);
            } else {
                int size = measurables.size();
                int i13 = mainAxisAvailable;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                int i17 = 0;
                int i18 = 0;
                while (true) {
                    if (i14 >= size) {
                        break;
                    }
                    int i19 = i13 - iB;
                    int i21 = i14 + 1;
                    int iMax = Math.max(i18, iZ);
                    InterfaceC2454v interfaceC2454v2 = (InterfaceC2454v) kotlin.collections.u.v0(measurables, i21);
                    int iZ2 = interfaceC2454v2 != null ? z(interfaceC2454v2, mainAxisAvailable) : i11;
                    int iB2 = interfaceC2454v2 != null ? B(interfaceC2454v2, iZ2) + mainAxisSpacing : i11;
                    boolean z11 = i14 + 2 < measurables.size();
                    int i22 = i21 - i16;
                    int i23 = i17;
                    int i24 = iB2;
                    int i25 = iZ2;
                    v0.b bVarB = v0Var.b(z11, i22, f2.n.b(i19, Integer.MAX_VALUE), interfaceC2454v2 == null ? null : f2.n.a(f2.n.b(iB2, iZ2)), i23, i12, iMax, false, false);
                    if (bVarB.getIsLastItemInLine()) {
                        int iF = i12 + iMax + crossAxisSpacing;
                        v0.a aVarA = v0Var.a(bVarB, interfaceC2454v2 != null, i23, iF, i19, i22);
                        int i26 = i24 - mainAxisSpacing;
                        i17 = i23 + 1;
                        if (bVarB.getIsLastItemInContainer()) {
                            if (aVarA != null) {
                                long ellipsisSize = aVarA.getEllipsisSize();
                                if (!aVarA.getPlaceEllipsisOnLastContentLine()) {
                                    iF += f2.n.f(ellipsisSize) + crossAxisSpacing;
                                }
                            }
                            i12 = iF;
                            i15 = i21;
                        } else {
                            i12 = iF;
                            iB = i26;
                            i16 = i21;
                            i18 = 0;
                            i13 = mainAxisAvailable;
                        }
                    } else {
                        i13 = i19;
                        i17 = i23;
                        i18 = iMax;
                        iB = i24;
                    }
                    iZ = i25;
                    i14 = i21;
                    i15 = i14;
                    i11 = 0;
                }
                jB = f2.n.b(i12 - crossAxisSpacing, i15);
            }
        }
        return f2.n.e(jB);
    }

    public final int v(List<? extends InterfaceC2454v> measurables, int height, int arrangementSpacing) {
        int i11 = this.maxItemsInMainAxis;
        int size = measurables.size();
        int i12 = 0;
        int iMax = 0;
        int i13 = 0;
        int i14 = 0;
        while (i12 < size) {
            int iW = w(measurables.get(i12), height) + arrangementSpacing;
            int i15 = i12 + 1;
            if (i15 - i13 == i11 || i15 == measurables.size()) {
                iMax = Math.max(iMax, (i14 + iW) - arrangementSpacing);
                i14 = 0;
                i13 = i12;
            } else {
                i14 += iW;
            }
            i12 = i15;
        }
        return iMax;
    }

    public final int w(InterfaceC2454v interfaceC2454v, int i11) {
        return getIsHorizontal() ? interfaceC2454v.m0(i11) : interfaceC2454v.s(i11);
    }

    public final int z(InterfaceC2454v interfaceC2454v, int i11) {
        return getIsHorizontal() ? interfaceC2454v.W(i11) : interfaceC2454v.j0(i11);
    }

    private FlowMeasurePolicy(boolean z11, j.e eVar, j.m mVar, float f11, n0 n0Var, float f12, int i11, int i12, FlowLayoutOverflowState flowLayoutOverflowState) {
        this.isHorizontal = z11;
        this.horizontalArrangement = eVar;
        this.verticalArrangement = mVar;
        this.mainAxisSpacing = f11;
        this.crossAxisAlignment = n0Var;
        this.crossAxisArrangementSpacing = f12;
        this.maxItemsInMainAxis = i11;
        this.maxLines = i12;
        this.overflow = flowLayoutOverflowState;
    }
}
