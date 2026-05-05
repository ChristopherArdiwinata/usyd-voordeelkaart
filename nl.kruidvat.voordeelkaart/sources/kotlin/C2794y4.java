package kotlin;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import f40.k;
import java.util.ArrayList;
import java.util.List;
import kotlin.AbstractC2444s1;
import kotlin.C2374b;
import kotlin.C2387e0;
import kotlin.C2794y4;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3877m3;
import kotlin.C3881n0;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import l6.c;
import l6.i;
import n5.g;
import o4.e;
import o4.m;
import t2.e3;
import t2.f0;
import t2.j;
import t2.t3;
import t2.x3;
import t2.y;
import v4.e4;
import z30.l;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: p3.y4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Snackbar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001e\u001ak\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a]\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001d\u0010\u0016\u001a\u00020\u00032\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a+\u0010\u0019\u001a\u00020\u00032\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a+\u0010\u001b\u001a\u00020\u00032\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u001b\u0010\u001a\"\u0014\u0010\u001e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d\"\u0014\u0010 \u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001d\"\u0014\u0010\"\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001d\"\u0014\u0010$\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001d\"\u0014\u0010&\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u001d\"\u0014\u0010(\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u001d\"\u0014\u0010*\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u001d\"\u0014\u0010,\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u001d\"\u0014\u0010.\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u001d¨\u0006/"}, d2 = {"Lo4/m;", "modifier", "Lkotlin/Function0;", "Ll30/j0;", "action", "", "actionOnNewLine", "Lv4/e4;", "shape", "Lv4/r1;", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "contentColor", "Ll6/i;", "elevation", "content", "q", "(Lo4/m;Lz30/p;ZLv4/e4;JJFLz30/p;Lz3/q;II)V", "Lp3/x3;", "snackbarData", "actionColor", "r", "(Lp3/x3;Lo4/m;ZLv4/e4;JJJFLz3/q;II)V", "B", "(Lz30/p;Lz3/q;I)V", "text", "m", "(Lz30/p;Lz30/p;Lz3/q;I)V", "o", "a", "F", "HeightToFirstLine", "b", "HorizontalSpacing", "c", "HorizontalSpacingButtonSide", "d", "SeparateButtonExtraY", "e", "SnackbarVerticalPadding", "f", "TextEndExtraSpacing", "g", "LongButtonVerticalOffset", "h", "SnackbarMinHeightOneLine", "i", "SnackbarMinHeightTwoLines", "material"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2794y4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f60797c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f60800f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f60795a = i.j(30);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f60796b = i.j(16);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f60798d = i.j(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f60799e = i.j(6);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f60801g = i.j(12);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f60802h = i.j(48);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f60803i = i.j(68);

    /* JADX INFO: renamed from: p3.y4$a */
    /* JADX INFO: compiled from: Snackbar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements InterfaceC2455v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f60804a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f60805b;

        a(String str, String str2) {
            this.f60804a = str;
            this.f60805b = str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 c(AbstractC2444s1 abstractC2444s1, int i11, AbstractC2444s1 abstractC2444s12, int i12, int i13, AbstractC2444s1.a aVar) {
            AbstractC2444s1.a.M(aVar, abstractC2444s1, 0, i11, 0.0f, 4, null);
            AbstractC2444s1.a.M(aVar, abstractC2444s12, i12, i13, 0.0f, 4, null);
            return j0.f45804a;
        }

        @Override // kotlin.InterfaceC2455v0
        public final InterfaceC2458w0 f(InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, long j11) {
            int iO0;
            int iMax;
            InterfaceC2461x0 interfaceC2461x02 = interfaceC2461x0;
            String str = this.f60804a;
            int size = list.size();
            int i11 = 0;
            int i12 = 0;
            while (i12 < size) {
                InterfaceC2451u0 interfaceC2451u0 = list.get(i12);
                if (s.e(C2387e0.a(interfaceC2451u0), str)) {
                    long j12 = j11;
                    final AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(j12);
                    int iF = k.f((c.l(j12) - abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) - interfaceC2461x02.O0(C2794y4.f60800f), c.n(j12));
                    String str2 = this.f60805b;
                    int size2 = list.size();
                    int i13 = 0;
                    while (i13 < size2) {
                        InterfaceC2451u0 interfaceC2451u02 = list.get(i13);
                        if (s.e(C2387e0.a(interfaceC2451u02), str2)) {
                            final AbstractC2444s1 abstractC2444s1N02 = interfaceC2451u02.n0(c.d(j12, 0, iF, 0, 0, 9, null));
                            int iP = abstractC2444s1N02.P(C2374b.a());
                            int iP2 = abstractC2444s1N02.P(C2374b.b());
                            boolean z11 = true;
                            boolean z12 = (iP == Integer.MIN_VALUE || iP2 == Integer.MIN_VALUE) ? false : true;
                            if (iP != iP2 && z12) {
                                z11 = false;
                            }
                            final int iL = c.l(j11) - abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
                            if (z11) {
                                iMax = Math.max(interfaceC2461x02.O0(C2794y4.f60802h), abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String());
                                iO0 = (iMax - abstractC2444s1N02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) / 2;
                                int iP3 = abstractC2444s1N0.P(C2374b.a());
                                if (iP3 != Integer.MIN_VALUE) {
                                    i11 = (iP + iO0) - iP3;
                                }
                            } else {
                                iO0 = interfaceC2461x02.O0(C2794y4.f60795a) - iP;
                                iMax = Math.max(interfaceC2461x02.O0(C2794y4.f60803i), abstractC2444s1N02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() + iO0);
                                i11 = (iMax - abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) / 2;
                            }
                            final int i14 = i11;
                            final int i15 = iO0;
                            return InterfaceC2461x0.U1(interfaceC2461x02, c.l(j11), iMax, null, new l() { // from class: p3.x4
                                @Override // z30.l
                                public final Object invoke(Object obj) {
                                    return C2794y4.a.c(abstractC2444s1N02, i15, abstractC2444s1N0, iL, i14, (AbstractC2444s1.a) obj);
                                }
                            }, 4, null);
                        }
                        i13++;
                        interfaceC2461x02 = interfaceC2461x0;
                        j12 = j11;
                    }
                    n6.b.f("Collection contains no element matching the predicate.");
                    throw new KotlinNothingValueException();
                }
                i12++;
                interfaceC2461x02 = interfaceC2461x0;
            }
            n6.b.f("Collection contains no element matching the predicate.");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: p3.y4$b */
    /* JADX INFO: compiled from: Snackbar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements InterfaceC2455v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f60806a = new b();

        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 c(ArrayList arrayList, int i11, AbstractC2444s1.a aVar) {
            int size = arrayList.size();
            for (int i12 = 0; i12 < size; i12++) {
                AbstractC2444s1 abstractC2444s1 = (AbstractC2444s1) arrayList.get(i12);
                AbstractC2444s1.a.M(aVar, abstractC2444s1, 0, (i11 - abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) / 2, 0.0f, 4, null);
            }
            return j0.f45804a;
        }

        @Override // kotlin.InterfaceC2455v0
        public final InterfaceC2458w0 f(InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, long j11) {
            final ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            boolean z11 = false;
            int iP = Integer.MIN_VALUE;
            int iP2 = Integer.MIN_VALUE;
            int iMax = 0;
            for (int i11 = 0; i11 < size; i11++) {
                AbstractC2444s1 abstractC2444s1N0 = list.get(i11).n0(j11);
                arrayList.add(abstractC2444s1N0);
                if (abstractC2444s1N0.P(C2374b.a()) != Integer.MIN_VALUE && (iP == Integer.MIN_VALUE || abstractC2444s1N0.P(C2374b.a()) < iP)) {
                    iP = abstractC2444s1N0.P(C2374b.a());
                }
                if (abstractC2444s1N0.P(C2374b.b()) != Integer.MIN_VALUE && (iP2 == Integer.MIN_VALUE || abstractC2444s1N0.P(C2374b.b()) > iP2)) {
                    iP2 = abstractC2444s1N0.P(C2374b.b());
                }
                iMax = Math.max(iMax, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String());
            }
            if (iP != Integer.MIN_VALUE && iP2 != Integer.MIN_VALUE) {
                z11 = true;
            }
            final int iMax2 = Math.max(interfaceC2461x0.O0((iP == iP2 || !z11) ? C2794y4.f60802h : C2794y4.f60803i), iMax);
            return InterfaceC2461x0.U1(interfaceC2461x0, c.l(j11), iMax2, null, new l() { // from class: p3.z4
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return C2794y4.b.c(arrayList, iMax2, (AbstractC2444s1.a) obj);
                }
            }, 4, null);
        }
    }

    static {
        float f11 = 8;
        f60797c = i.j(f11);
        f60800f = i.j(f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 A(InterfaceC2787x3 interfaceC2787x3, m mVar, boolean z11, e4 e4Var, long j11, long j12, long j13, float f11, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        r(interfaceC2787x3, mVar, z11, e4Var, j11, j12, j13, f11, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    private static final void B(final p<? super InterfaceC3901q, ? super Integer, j0> pVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(343813818);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(pVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if (interfaceC3901qJ.q((i12 & 3) != 2, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(343813818, i12, -1, "androidx.compose.material.TextOnlySnackbar (Snackbar.kt:235)");
            }
            Object objE = interfaceC3901qJ.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = b.f60806a;
                interfaceC3901qJ.w(objE);
            }
            InterfaceC2455v0 interfaceC2455v0 = (InterfaceC2455v0) objE;
            m.Companion companion = m.INSTANCE;
            int iA = C3873m.a(interfaceC3901qJ, 0);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            m mVarE = o4.k.e(interfaceC3901qJ, companion);
            g.Companion companion2 = g.INSTANCE;
            z30.a<g> aVarB = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            p<g, Integer, j0> pVarC = companion2.c();
            if (interfaceC3901qC.getInserting() || !s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                interfaceC3901qC.w(Integer.valueOf(iA));
                interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
            }
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            m mVarO = e3.o(companion, f60796b, f60799e);
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(e.INSTANCE.o(), false);
            int iA2 = C3873m.a(interfaceC3901qJ, 0);
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            m mVarE2 = o4.k.e(interfaceC3901qJ, mVarO);
            z30.a<g> aVarB2 = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB2);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0I, companion2.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion2.f());
            p<g, Integer, j0> pVarC2 = companion2.c();
            if (interfaceC3901qC2.getInserting() || !s.e(interfaceC3901qC2.E(), Integer.valueOf(iA2))) {
                interfaceC3901qC2.w(Integer.valueOf(iA2));
                interfaceC3901qC2.f(Integer.valueOf(iA2), pVarC2);
            }
            C3970z5.i(interfaceC3901qC2, mVarE2, companion2.e());
            y yVar = y.f70889a;
            pVar.invoke(interfaceC3901qJ, Integer.valueOf(i12 & 14));
            interfaceC3901qJ.y();
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: p3.p4
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C2794y4.C(pVar, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 C(p pVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        B(pVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    private static final void m(final p<? super InterfaceC3901q, ? super Integer, j0> pVar, final p<? super InterfaceC3901q, ? super Integer, j0> pVar2, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1534293206);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(pVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(pVar2) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1534293206, i12, -1, "androidx.compose.material.NewLineButtonSnackbar (Snackbar.kt:289)");
            }
            m.Companion companion = m.INSTANCE;
            m mVarH = x3.h(companion, 0.0f, 1, null);
            float f11 = f60796b;
            float f12 = f60797c;
            m mVarR = e3.r(mVarH, f11, 0.0f, f12, f60798d, 2, null);
            j.m mVarK = j.f70622a.k();
            e.Companion companion2 = e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = f0.a(mVarK, companion2.k(), interfaceC3901qJ, 0);
            int iA = C3873m.a(interfaceC3901qJ, 0);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            m mVarE = o4.k.e(interfaceC3901qJ, mVarR);
            g.Companion companion3 = g.INSTANCE;
            z30.a<g> aVarB = companion3.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            p<g, Integer, j0> pVarC = companion3.c();
            if (interfaceC3901qC.getInserting() || !s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                interfaceC3901qC.w(Integer.valueOf(iA));
                interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
            }
            C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
            t2.j0 j0Var = t2.j0.f70646a;
            m mVarR2 = e3.r(t2.b.h(companion, f60795a, f60801g), 0.0f, 0.0f, f12, 0.0f, 11, null);
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion2.o(), false);
            int iA2 = C3873m.a(interfaceC3901qJ, 0);
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            m mVarE2 = o4.k.e(interfaceC3901qJ, mVarR2);
            z30.a<g> aVarB2 = companion3.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB2);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0I, companion3.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion3.f());
            p<g, Integer, j0> pVarC2 = companion3.c();
            if (interfaceC3901qC2.getInserting() || !s.e(interfaceC3901qC2.E(), Integer.valueOf(iA2))) {
                interfaceC3901qC2.w(Integer.valueOf(iA2));
                interfaceC3901qC2.f(Integer.valueOf(iA2), pVarC2);
            }
            C3970z5.i(interfaceC3901qC2, mVarE2, companion3.e());
            y yVar = y.f70889a;
            pVar.invoke(interfaceC3901qJ, Integer.valueOf(i12 & 14));
            interfaceC3901qJ.y();
            m mVarC = j0Var.c(companion, companion2.j());
            InterfaceC2455v0 interfaceC2455v0I2 = t2.s.i(companion2.o(), false);
            int iA3 = C3873m.a(interfaceC3901qJ, 0);
            InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901qJ.t();
            m mVarE3 = o4.k.e(interfaceC3901qJ, mVarC);
            z30.a<g> aVarB3 = companion3.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB3);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC3 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC3, interfaceC2455v0I2, companion3.d());
            C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion3.f());
            p<g, Integer, j0> pVarC3 = companion3.c();
            if (interfaceC3901qC3.getInserting() || !s.e(interfaceC3901qC3.E(), Integer.valueOf(iA3))) {
                interfaceC3901qC3.w(Integer.valueOf(iA3));
                interfaceC3901qC3.f(Integer.valueOf(iA3), pVarC3);
            }
            C3970z5.i(interfaceC3901qC3, mVarE3, companion3.e());
            pVar2.invoke(interfaceC3901qJ, Integer.valueOf((i12 >> 3) & 14));
            interfaceC3901qJ.y();
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: p3.r4
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C2794y4.n(pVar, pVar2, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n(p pVar, p pVar2, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        m(pVar, pVar2, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    private static final void o(final p<? super InterfaceC3901q, ? super Integer, j0> pVar, final p<? super InterfaceC3901q, ? super Integer, j0> pVar2, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1302703572);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(pVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(pVar2) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1302703572, i12, -1, "androidx.compose.material.OneRowSnackbar (Snackbar.kt:310)");
            }
            m.Companion companion = m.INSTANCE;
            m mVarR = e3.r(companion, f60796b, 0.0f, f60797c, 0.0f, 10, null);
            Object objE = interfaceC3901qJ.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new a("action", "text");
                interfaceC3901qJ.w(objE);
            }
            InterfaceC2455v0 interfaceC2455v0 = (InterfaceC2455v0) objE;
            int iA = C3873m.a(interfaceC3901qJ, 0);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            m mVarE = o4.k.e(interfaceC3901qJ, mVarR);
            g.Companion companion2 = g.INSTANCE;
            z30.a<g> aVarB = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            p<g, Integer, j0> pVarC = companion2.c();
            if (interfaceC3901qC.getInserting() || !s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                interfaceC3901qC.w(Integer.valueOf(iA));
                interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
            }
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            m mVarP = e3.p(C2387e0.b(companion, "text"), 0.0f, f60799e, 1, null);
            e.Companion companion3 = e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion3.o(), false);
            int iA2 = C3873m.a(interfaceC3901qJ, 0);
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            m mVarE2 = o4.k.e(interfaceC3901qJ, mVarP);
            z30.a<g> aVarB2 = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB2);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0I, companion2.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion2.f());
            p<g, Integer, j0> pVarC2 = companion2.c();
            if (interfaceC3901qC2.getInserting() || !s.e(interfaceC3901qC2.E(), Integer.valueOf(iA2))) {
                interfaceC3901qC2.w(Integer.valueOf(iA2));
                interfaceC3901qC2.f(Integer.valueOf(iA2), pVarC2);
            }
            C3970z5.i(interfaceC3901qC2, mVarE2, companion2.e());
            y yVar = y.f70889a;
            pVar.invoke(interfaceC3901qJ, Integer.valueOf(i12 & 14));
            interfaceC3901qJ.y();
            m mVarB = C2387e0.b(companion, "action");
            InterfaceC2455v0 interfaceC2455v0I2 = t2.s.i(companion3.o(), false);
            int iA3 = C3873m.a(interfaceC3901qJ, 0);
            InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901qJ.t();
            m mVarE3 = o4.k.e(interfaceC3901qJ, mVarB);
            z30.a<g> aVarB3 = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB3);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC3 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC3, interfaceC2455v0I2, companion2.d());
            C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion2.f());
            p<g, Integer, j0> pVarC3 = companion2.c();
            if (interfaceC3901qC3.getInserting() || !s.e(interfaceC3901qC3.E(), Integer.valueOf(iA3))) {
                interfaceC3901qC3.w(Integer.valueOf(iA3));
                interfaceC3901qC3.f(Integer.valueOf(iA3), pVarC3);
            }
            C3970z5.i(interfaceC3901qC3, mVarE3, companion2.e());
            pVar2.invoke(interfaceC3901qJ, Integer.valueOf((i12 >> 3) & 14));
            interfaceC3901qJ.y();
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: p3.q4
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C2794y4.p(pVar, pVar2, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(p pVar, p pVar2, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        o(pVar, pVar2, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void q(o4.m r24, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r25, boolean r26, v4.e4 r27, long r28, long r30, float r32, final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r33, kotlin.InterfaceC3901q r34, final int r35, final int r36) {
        /*
            Method dump skipped, instruction units count: 521
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2794y4.q(o4.m, z30.p, boolean, v4.e4, long, long, float, z30.p, z3.q, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void r(final kotlin.InterfaceC2787x3 r27, o4.m r28, boolean r29, v4.e4 r30, long r31, long r33, long r35, float r37, kotlin.InterfaceC3901q r38, final int r39, final int r40) {
        /*
            Method dump skipped, instruction units count: 588
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2794y4.r(p3.x3, o4.m, boolean, v4.e4, long, long, long, float, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s(final p pVar, final p pVar2, final boolean z11, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1429068516, i11, -1, "androidx.compose.material.Snackbar.<anonymous> (Snackbar.kt:101)");
            }
            C3881n0.c(C2692j0.c().d(Float.valueOf(C2678h0.f60377a.c(interfaceC3901q, 6))), h4.m.e(1236486620, true, new p() { // from class: p3.l4
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C2794y4.t(pVar, pVar2, z11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, C3877m3.f91614i | 48);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t(final p pVar, final p pVar2, final boolean z11, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1236486620, i11, -1, "androidx.compose.material.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:102)");
            }
            C2725n5.g(C2762t2.f60738a.c(interfaceC3901q, 6).getBody2(), h4.m.e(1789628237, true, new p() { // from class: p3.o4
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C2794y4.u(pVar, pVar2, z11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, 48);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u(p pVar, p pVar2, boolean z11, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1789628237, i11, -1, "androidx.compose.material.Snackbar.<anonymous>.<anonymous>.<anonymous> (Snackbar.kt:104)");
            }
            if (pVar == null) {
                interfaceC3901q.Y(1845819398);
                B(pVar2, interfaceC3901q, 0);
                interfaceC3901q.R();
            } else if (z11) {
                interfaceC3901q.Y(1845821491);
                m(pVar2, pVar, interfaceC3901q, 0);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(1845823628);
                o(pVar2, pVar, interfaceC3901q, 0);
                interfaceC3901q.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 v(m mVar, p pVar, boolean z11, e4 e4Var, long j11, long j12, float f11, p pVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        q(mVar, pVar, z11, e4Var, j11, j12, f11, pVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 w(long j11, final InterfaceC2787x3 interfaceC2787x3, final String str, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1843479216, i11, -1, "androidx.compose.material.Snackbar.<anonymous> (Snackbar.kt:170)");
            }
            InterfaceC2698k interfaceC2698kG = C2705l.f60488a.g(0L, j11, 0L, interfaceC3901q, 3072, 5);
            boolean zG = interfaceC3901q.G(interfaceC2787x3);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: p3.m4
                    @Override // z30.a
                    public final Object invoke() {
                        return C2794y4.x(interfaceC2787x3);
                    }
                };
                interfaceC3901q.w(objE);
            }
            C2753s.m((z30.a) objE, null, false, null, null, null, null, interfaceC2698kG, null, h4.m.e(-929149933, true, new q() { // from class: p3.n4
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return C2794y4.y(str, (t3) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, 805306368, 382);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 x(InterfaceC2787x3 interfaceC2787x3) {
        interfaceC2787x3.b();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 y(String str, t3 t3Var, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-929149933, i11, -1, "androidx.compose.material.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:173)");
            }
            C2725n5.i(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC3901q, 0, 0, 131070);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 z(InterfaceC2787x3 interfaceC2787x3, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-261845785, i11, -1, "androidx.compose.material.Snackbar.<anonymous> (Snackbar.kt:181)");
            }
            C2725n5.i(interfaceC2787x3.getMessage(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC3901q, 0, 0, 131070);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }
}
