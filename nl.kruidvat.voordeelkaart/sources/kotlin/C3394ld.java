package kotlin;

import b40.a;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import f40.k;
import java.util.List;
import kotlin.AbstractC2444s1;
import kotlin.C2374b;
import kotlin.C2387e0;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2454v;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC2457w;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l6.c;
import n6.b;
import o4.e;
import t2.j;
import w3.l1;
import z30.l;

/* JADX INFO: renamed from: v3.ld, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppBar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJK\u0010\u0019\u001a\u00020\u0018*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001e\u001a\u00020\u0018*\u00020\u000e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010\"\u001a\u00020\b*\u00020 2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020!0\u001b2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010#J)\u0010%\u001a\u00020\b*\u00020 2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020!0\u001b2\u0006\u0010$\u001a\u00020\bH\u0016¢\u0006\u0004\b%\u0010#J)\u0010&\u001a\u00020\b*\u00020 2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020!0\u001b2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010#J)\u0010'\u001a\u00020\b*\u00020 2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020!0\u001b2\u0006\u0010$\u001a\u00020\bH\u0016¢\u0006\u0004\b'\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b&\u00102\u001a\u0004\b3\u00104R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108¨\u00069"}, d2 = {"Lv3/ld;", "Ll5/v0;", "Lw3/l1;", "scrolledOffset", "Lt2/j$m;", "titleVerticalArrangement", "Lo4/e$b;", "titleHorizontalAlignment", "", "titleBottomPadding", "Ll6/i;", OTUXParamsKeys.OT_UX_HEIGHT, "<init>", "(Lw3/l1;Lt2/j$m;Lo4/e$b;IFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ll5/x0;", "Ll6/c;", "constraints", "layoutHeight", "maxLayoutHeight", "Ll5/s1;", "navigationIconPlaceable", "titlePlaceable", "actionIconsPlaceable", "titleBaseline", "Ll5/w0;", "c", "(Ll5/x0;JIILl5/s1;Ll5/s1;Ll5/s1;I)Ll5/w0;", "", "Ll5/u0;", "measurables", "f", "(Ll5/x0;Ljava/util/List;J)Ll5/w0;", "Ll5/w;", "Ll5/v;", "a", "(Ll5/w;Ljava/util/List;I)I", OTUXParamsKeys.OT_UX_WIDTH, "i", "d", "j", "Lw3/l1;", "getScrolledOffset", "()Lw3/l1;", "b", "Lt2/j$m;", "getTitleVerticalArrangement", "()Lt2/j$m;", "Lo4/e$b;", "getTitleHorizontalAlignment", "()Lo4/e$b;", "I", "getTitleBottomPadding", "()I", "e", "F", "getHeight-D9Ej5fM", "()F", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C3394ld implements InterfaceC2455v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final l1 scrolledOffset;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final j.m titleVerticalArrangement;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final e.b titleHorizontalAlignment;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int titleBottomPadding;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final float height;

    public /* synthetic */ C3394ld(l1 l1Var, j.m mVar, e.b bVar, int i11, float f11, DefaultConstructorMarker defaultConstructorMarker) {
        this(l1Var, mVar, bVar, i11, f11);
    }

    private final InterfaceC2458w0 c(final InterfaceC2461x0 interfaceC2461x0, final long j11, final int i11, final int i12, final AbstractC2444s1 abstractC2444s1, final AbstractC2444s1 abstractC2444s12, final AbstractC2444s1 abstractC2444s13, final int i13) {
        return InterfaceC2461x0.U1(interfaceC2461x0, c.l(j11), i11, null, new l() { // from class: v3.kd
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C3394ld.e(abstractC2444s1, i11, abstractC2444s12, abstractC2444s13, j11, interfaceC2461x0, this, i13, i12, (AbstractC2444s1.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final l30.j0 e(kotlin.AbstractC2444s1 r10, int r11, kotlin.AbstractC2444s1 r12, kotlin.AbstractC2444s1 r13, long r14, kotlin.InterfaceC2461x0 r16, kotlin.C3394ld r17, int r18, int r19, kotlin.AbstractC2444s1.a r20) {
        /*
            r0 = r17
            r1 = r19
            int r2 = r10.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()
            int r2 = r11 - r2
            int r6 = r2 / 2
            r8 = 4
            r9 = 0
            r5 = 0
            r7 = 0
            r4 = r10
            r3 = r20
            kotlin.AbstractC2444s1.a.M(r3, r4, r5, r6, r7, r8, r9)
            float r2 = kotlin.C3246c0.E()
            r3 = r16
            int r2 = r3.O0(r2)
            int r10 = r10.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()
            int r10 = java.lang.Math.max(r2, r10)
            int r2 = r13.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()
            o4.e$b r3 = r0.titleHorizontalAlignment
            int r4 = r12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()
            int r5 = l6.c.l(r14)
            l6.u r6 = l6.u.Ltr
            int r3 = r3.a(r4, r5, r6)
            if (r3 >= r10) goto L42
            int r10 = r10 - r3
        L3f:
            int r3 = r3 + r10
        L40:
            r2 = r3
            goto L5a
        L42:
            int r10 = r12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()
            int r10 = r10 + r3
            int r4 = l6.c.l(r14)
            int r4 = r4 - r2
            if (r10 <= r4) goto L40
            int r10 = l6.c.l(r14)
            int r10 = r10 - r2
            int r2 = r12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()
            int r2 = r2 + r3
            int r10 = r10 - r2
            goto L3f
        L5a:
            t2.j$m r10 = r0.titleVerticalArrangement
            t2.j r3 = t2.j.f70622a
            t2.j$f r4 = r3.e()
            boolean r4 = kotlin.jvm.internal.s.e(r10, r4)
            if (r4 == 0) goto L72
            int r10 = r12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()
            int r10 = r11 - r10
            int r10 = r10 / 2
        L70:
            r3 = r10
            goto La5
        L72:
            t2.j$m r3 = r3.d()
            boolean r10 = kotlin.jvm.internal.s.e(r10, r3)
            r3 = 0
            if (r10 == 0) goto La5
            int r10 = r0.titleBottomPadding
            if (r10 != 0) goto L88
            int r10 = r12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()
            int r10 = r11 - r10
            goto L70
        L88:
            int r0 = r12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()
            int r0 = r0 - r18
            int r10 = r10 - r0
            int r0 = r12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()
            int r0 = r0 + r10
            if (r0 <= r1) goto L98
            int r0 = r0 - r1
            int r10 = r10 - r0
        L98:
            int r0 = r12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()
            int r0 = r11 - r0
            int r10 = java.lang.Math.max(r3, r10)
            int r10 = r0 - r10
            goto L70
        La5:
            r5 = 4
            r6 = 0
            r4 = 0
            r1 = r12
            r0 = r20
            kotlin.AbstractC2444s1.a.M(r0, r1, r2, r3, r4, r5, r6)
            int r10 = l6.c.l(r14)
            int r12 = r13.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()
            int r2 = r10 - r12
            int r10 = r13.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()
            int r11 = r11 - r10
            int r3 = r11 / 2
            r1 = r13
            kotlin.AbstractC2444s1.a.M(r0, r1, r2, r3, r4, r5, r6)
            l30.j0 r10 = l30.j0.f45804a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3394ld.e(l5.s1, int, l5.s1, l5.s1, long, l5.x0, v3.ld, int, int, l5.s1$a):l30.j0");
    }

    @Override // kotlin.InterfaceC2455v0
    public int a(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11) {
        int size = list.size();
        int iJ0 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            iJ0 += list.get(i12).j0(i11);
        }
        return iJ0;
    }

    @Override // kotlin.InterfaceC2455v0
    public int d(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11) {
        int size = list.size();
        int iM0 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            iM0 += list.get(i12).m0(i11);
        }
        return iM0;
    }

    @Override // kotlin.InterfaceC2455v0
    public InterfaceC2458w0 f(InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, long j11) {
        int iF;
        InterfaceC2461x0 interfaceC2461x02;
        int i11;
        C3394ld c3394ld = this;
        int size = list.size();
        int i12 = 0;
        while (i12 < size) {
            InterfaceC2451u0 interfaceC2451u0 = list.get(i12);
            if (s.e(C2387e0.a(interfaceC2451u0), "navigationIcon")) {
                AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(c.d(j11, 0, 0, 0, 0, 14, null));
                int size2 = list.size();
                int i13 = 0;
                while (i13 < size2) {
                    InterfaceC2451u0 interfaceC2451u02 = list.get(i13);
                    if (s.e(C2387e0.a(interfaceC2451u02), "actionIcons")) {
                        AbstractC2444s1 abstractC2444s1N02 = interfaceC2451u02.n0(c.d(j11, 0, 0, 0, 0, 14, null));
                        int iL = c.l(j11) == Integer.MAX_VALUE ? c.l(j11) : k.f((c.l(j11) - abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) - abstractC2444s1N02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), 0);
                        int size3 = list.size();
                        int i14 = 0;
                        while (i14 < size3) {
                            InterfaceC2451u0 interfaceC2451u03 = list.get(i14);
                            if (s.e(C2387e0.a(interfaceC2451u03), OTUXParamsKeys.OT_UX_TITLE)) {
                                AbstractC2444s1 abstractC2444s1N03 = interfaceC2451u03.n0(c.d(j11, 0, iL, 0, 0, 12, null));
                                int iP = abstractC2444s1N03.P(C2374b.b()) != Integer.MIN_VALUE ? abstractC2444s1N03.P(C2374b.b()) : 0;
                                float fInvoke = c3394ld.scrolledOffset.invoke();
                                int iE = Float.isNaN(fInvoke) ? 0 : a.e(fInvoke);
                                int iMax = Math.max(interfaceC2461x0.O0(c3394ld.height), abstractC2444s1N03.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String());
                                if (c.k(j11) == Integer.MAX_VALUE) {
                                    iF = iMax;
                                    interfaceC2461x02 = interfaceC2461x0;
                                    i11 = iF;
                                } else {
                                    iF = k.f(iE + iMax, 0);
                                    interfaceC2461x02 = interfaceC2461x0;
                                    i11 = iMax;
                                }
                                return c3394ld.c(interfaceC2461x02, j11, iF, i11, abstractC2444s1N0, abstractC2444s1N03, abstractC2444s1N02, iP);
                            }
                            i14++;
                            c3394ld = this;
                        }
                        b.f("Collection contains no element matching the predicate.");
                        throw new KotlinNothingValueException();
                    }
                    i13++;
                    c3394ld = this;
                }
                b.f("Collection contains no element matching the predicate.");
                throw new KotlinNothingValueException();
            }
            i12++;
            c3394ld = this;
        }
        b.f("Collection contains no element matching the predicate.");
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.InterfaceC2455v0
    public int i(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11) {
        Integer num;
        int iO0 = interfaceC2457w.O0(this.height);
        if (list.isEmpty()) {
            num = null;
        } else {
            Integer numValueOf = Integer.valueOf(list.get(0).W(i11));
            int iP = u.p(list);
            int i12 = 1;
            if (1 <= iP) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(list.get(i12).W(i11));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i12 == iP) {
                        break;
                    }
                    i12++;
                }
            }
            num = numValueOf;
        }
        return Math.max(iO0, num != null ? num.intValue() : 0);
    }

    @Override // kotlin.InterfaceC2455v0
    public int j(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11) {
        Integer num;
        int iO0 = interfaceC2457w.O0(this.height);
        if (list.isEmpty()) {
            num = null;
        } else {
            Integer numValueOf = Integer.valueOf(list.get(0).s(i11));
            int iP = u.p(list);
            int i12 = 1;
            if (1 <= iP) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(list.get(i12).s(i11));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i12 == iP) {
                        break;
                    }
                    i12++;
                }
            }
            num = numValueOf;
        }
        return Math.max(iO0, num != null ? num.intValue() : 0);
    }

    private C3394ld(l1 l1Var, j.m mVar, e.b bVar, int i11, float f11) {
        this.scrolledOffset = l1Var;
        this.titleVerticalArrangement = mVar;
        this.titleHorizontalAlignment = bVar;
        this.titleBottomPadding = i11;
        this.height = f11;
    }
}
