package t2;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.AbstractC2444s1;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.Metadata;

/* JADX INFO: renamed from: t2.w, reason: from toString */
/* JADX INFO: compiled from: Box.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\u000f\u001a\u00020\u000e*\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lt2/w;", "Ll5/v0;", "Lo4/e;", "alignment", "", "propagateMinConstraints", "<init>", "(Lo4/e;Z)V", "Ll5/x0;", "", "Ll5/u0;", "measurables", "Ll6/c;", "constraints", "Ll5/w0;", "f", "(Ll5/x0;Ljava/util/List;J)Ll5/w0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lo4/e;", "b", "Z", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final /* data */ class BoxMeasurePolicy implements InterfaceC2455v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final o4.e alignment;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean propagateMinConstraints;

    public BoxMeasurePolicy(o4.e eVar, boolean z11) {
        this.alignment = eVar;
        this.propagateMinConstraints = z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g(AbstractC2444s1.a aVar) {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h(AbstractC2444s1 abstractC2444s1, InterfaceC2451u0 interfaceC2451u0, InterfaceC2461x0 interfaceC2461x0, int i11, int i12, BoxMeasurePolicy boxMeasurePolicy, AbstractC2444s1.a aVar) {
        s.j(aVar, abstractC2444s1, interfaceC2451u0, interfaceC2461x0.getLayoutDirection(), i11, i12, boxMeasurePolicy.alignment);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k(AbstractC2444s1[] abstractC2444s1Arr, List list, InterfaceC2461x0 interfaceC2461x0, kotlin.jvm.internal.l0 l0Var, kotlin.jvm.internal.l0 l0Var2, BoxMeasurePolicy boxMeasurePolicy, AbstractC2444s1.a aVar) {
        int length = abstractC2444s1Arr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            AbstractC2444s1 abstractC2444s1 = abstractC2444s1Arr[i11];
            kotlin.jvm.internal.s.g(abstractC2444s1, "null cannot be cast to non-null type androidx.compose.ui.layout.Placeable");
            s.j(aVar, abstractC2444s1, (InterfaceC2451u0) list.get(i12), interfaceC2461x0.getLayoutDirection(), l0Var.f45121a, l0Var2.f45121a, boxMeasurePolicy.alignment);
            i11++;
            i12++;
        }
        return l30.j0.f45804a;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BoxMeasurePolicy)) {
            return false;
        }
        BoxMeasurePolicy boxMeasurePolicy = (BoxMeasurePolicy) other;
        return kotlin.jvm.internal.s.e(this.alignment, boxMeasurePolicy.alignment) && this.propagateMinConstraints == boxMeasurePolicy.propagateMinConstraints;
    }

    @Override // kotlin.InterfaceC2455v0
    public InterfaceC2458w0 f(final InterfaceC2461x0 interfaceC2461x0, final List<? extends InterfaceC2451u0> list, long j11) {
        int iM;
        final int i11;
        final AbstractC2444s1 abstractC2444s1N0;
        if (list.isEmpty()) {
            return InterfaceC2461x0.U1(interfaceC2461x0, l6.c.n(j11), l6.c.m(j11), null, new z30.l() { // from class: t2.t
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return BoxMeasurePolicy.g((AbstractC2444s1.a) obj);
                }
            }, 4, null);
        }
        long jB = this.propagateMinConstraints ? j11 : l6.c.b((-8589934589L) & j11);
        if (list.size() == 1) {
            final InterfaceC2451u0 interfaceC2451u0 = list.get(0);
            if (s.h(interfaceC2451u0)) {
                int iN = l6.c.n(j11);
                iM = l6.c.m(j11);
                i11 = iN;
                abstractC2444s1N0 = interfaceC2451u0.n0(l6.c.INSTANCE.c(l6.c.n(j11), l6.c.m(j11)));
            } else {
                AbstractC2444s1 abstractC2444s1N02 = interfaceC2451u0.n0(jB);
                int iMax = Math.max(l6.c.n(j11), abstractC2444s1N02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String());
                iM = Math.max(l6.c.m(j11), abstractC2444s1N02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String());
                i11 = iMax;
                abstractC2444s1N0 = abstractC2444s1N02;
            }
            final int i12 = iM;
            return InterfaceC2461x0.U1(interfaceC2461x0, i11, i12, null, new z30.l() { // from class: t2.u
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return BoxMeasurePolicy.h(abstractC2444s1N0, interfaceC2451u0, interfaceC2461x0, i11, i12, this, (AbstractC2444s1.a) obj);
                }
            }, 4, null);
        }
        final AbstractC2444s1[] abstractC2444s1Arr = new AbstractC2444s1[list.size()];
        final kotlin.jvm.internal.l0 l0Var = new kotlin.jvm.internal.l0();
        l0Var.f45121a = l6.c.n(j11);
        final kotlin.jvm.internal.l0 l0Var2 = new kotlin.jvm.internal.l0();
        l0Var2.f45121a = l6.c.m(j11);
        int size = list.size();
        boolean z11 = false;
        for (int i13 = 0; i13 < size; i13++) {
            InterfaceC2451u0 interfaceC2451u02 = list.get(i13);
            if (s.h(interfaceC2451u02)) {
                z11 = true;
            } else {
                AbstractC2444s1 abstractC2444s1N03 = interfaceC2451u02.n0(jB);
                abstractC2444s1Arr[i13] = abstractC2444s1N03;
                l0Var.f45121a = Math.max(l0Var.f45121a, abstractC2444s1N03.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String());
                l0Var2.f45121a = Math.max(l0Var2.f45121a, abstractC2444s1N03.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String());
            }
        }
        if (z11) {
            int i14 = l0Var.f45121a;
            int i15 = i14 != Integer.MAX_VALUE ? i14 : 0;
            int i16 = l0Var2.f45121a;
            long jA = l6.d.a(i15, i14, i16 != Integer.MAX_VALUE ? i16 : 0, i16);
            int size2 = list.size();
            for (int i17 = 0; i17 < size2; i17++) {
                InterfaceC2451u0 interfaceC2451u03 = list.get(i17);
                if (s.h(interfaceC2451u03)) {
                    abstractC2444s1Arr[i17] = interfaceC2451u03.n0(jA);
                }
            }
        }
        return InterfaceC2461x0.U1(interfaceC2461x0, l0Var.f45121a, l0Var2.f45121a, null, new z30.l() { // from class: t2.v
            @Override // z30.l
            public final Object invoke(Object obj) {
                return BoxMeasurePolicy.k(abstractC2444s1Arr, list, interfaceC2461x0, l0Var, l0Var2, this, (AbstractC2444s1.a) obj);
            }
        }, 4, null);
    }

    public int hashCode() {
        return (this.alignment.hashCode() * 31) + Boolean.hashCode(this.propagateMinConstraints);
    }

    public String toString() {
        return "BoxMeasurePolicy(alignment=" + this.alignment + ", propagateMinConstraints=" + this.propagateMinConstraints + ')';
    }
}
