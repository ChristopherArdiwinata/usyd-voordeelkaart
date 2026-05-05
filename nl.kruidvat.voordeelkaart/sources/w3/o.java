package w3;

import com.adyen.threeds2.R;
import kotlin.AbstractC2444s1;
import kotlin.C2415l0;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.Metadata;
import o4.m;
import t2.e3;

/* JADX INFO: compiled from: AccessibilityUtil.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\" \u0010\u0007\u001a\u00020\u00008\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0001\u0010\u0002\u0012\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0003\u0010\u0004\" \u0010\u000b\u001a\u00020\u00008\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0002\u0012\u0004\b\n\u0010\u0006\u001a\u0004\b\t\u0010\u0004\"\u001a\u0010\u0011\u001a\u00020\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u001a\u0010\u0014\u001a\u00020\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010¨\u0006\u0015"}, d2 = {"Ll6/i;", "a", "F", "getHorizontalSemanticsBoundsPadding", "()F", "getHorizontalSemanticsBoundsPadding$annotations", "()V", "HorizontalSemanticsBoundsPadding", "b", "getVerticalSemanticsBoundsPadding", "getVerticalSemanticsBoundsPadding$annotations", "VerticalSemanticsBoundsPadding", "Lo4/m;", "c", "Lo4/m;", "m", "()Lo4/m;", "IncreaseHorizontalSemanticsBounds", "d", "n", "IncreaseVerticalSemanticsBounds", "material3"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f82659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f82660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final o4.m f82661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final o4.m f82662d;

    static {
        float f11 = 10;
        float fJ = l6.i.j(f11);
        f82659a = fJ;
        float fJ2 = l6.i.j(f11);
        f82660b = fJ2;
        m.Companion companion = o4.m.INSTANCE;
        f82661c = e3.p(u5.w.c(C2415l0.a(companion, new z30.q() { // from class: w3.i
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return o.g((InterfaceC2461x0) obj, (InterfaceC2451u0) obj2, (l6.c) obj3);
            }
        }), true, new z30.l() { // from class: w3.j
            @Override // z30.l
            public final Object invoke(Object obj) {
                return o.i((u5.i0) obj);
            }
        }), fJ, 0.0f, 2, null);
        f82662d = e3.p(u5.w.c(C2415l0.a(companion, new z30.q() { // from class: w3.k
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return o.j((InterfaceC2461x0) obj, (InterfaceC2451u0) obj2, (l6.c) obj3);
            }
        }), true, new z30.l() { // from class: w3.l
            @Override // z30.l
            public final Object invoke(Object obj) {
                return o.l((u5.i0) obj);
            }
        }), 0.0f, fJ2, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2458w0 g(InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, l6.c cVar) {
        final int iO0 = interfaceC2461x0.O0(f82659a);
        long value = cVar.getValue();
        int i11 = iO0 * 2;
        final AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(l6.d.i(value, i11, 0));
        return InterfaceC2461x0.U1(interfaceC2461x0, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() - i11, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new z30.l() { // from class: w3.n
            @Override // z30.l
            public final Object invoke(Object obj) {
                return o.h(abstractC2444s1N0, iO0, (AbstractC2444s1.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h(AbstractC2444s1 abstractC2444s1, int i11, AbstractC2444s1.a aVar) {
        AbstractC2444s1.a.C(aVar, abstractC2444s1, -i11, 0, 0.0f, 4, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i(u5.i0 i0Var) {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2458w0 j(InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, l6.c cVar) {
        final int iO0 = interfaceC2461x0.O0(f82660b);
        long value = cVar.getValue();
        int i11 = iO0 * 2;
        final AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(l6.d.i(value, 0, i11));
        return InterfaceC2461x0.U1(interfaceC2461x0, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() - i11, null, new z30.l() { // from class: w3.m
            @Override // z30.l
            public final Object invoke(Object obj) {
                return o.k(abstractC2444s1N0, iO0, (AbstractC2444s1.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k(AbstractC2444s1 abstractC2444s1, int i11, AbstractC2444s1.a aVar) {
        AbstractC2444s1.a.C(aVar, abstractC2444s1, 0, -i11, 0.0f, 4, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l(u5.i0 i0Var) {
        return l30.j0.f45804a;
    }

    public static final o4.m m() {
        return f82661c;
    }

    public static final o4.m n() {
        return f82662d;
    }
}
