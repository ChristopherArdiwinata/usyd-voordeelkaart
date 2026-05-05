package kotlin;

import b6.FontWeight;
import c80.AccessibleIconParams;
import ce0.c;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import f70.o0;
import g9.t;
import ie0.ProductMedicalInfo;
import kotlin.AbstractC1837i2;
import kotlin.C1815d0;
import kotlin.C1851m0;
import kotlin.C1864p1;
import kotlin.C1876s1;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2205g;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import l6.i;
import l6.x;
import n2.v2;
import n5.g;
import o4.e;
import o4.k;
import o4.m;
import t2.e3;
import t2.f0;
import t2.i0;
import t2.j;
import t2.x3;
import t2.x4;
import v4.r1;
import x5.TextStyle;
import z30.a;
import z30.l;
import z30.p;
import z30.r;

/* JADX INFO: renamed from: tb0.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AddToCartMedicalProductSheet.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a5\u0010\u0006\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\n\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a\u0019\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010²\u0006\u000e\u0010\u000f\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lie0/d0;", "medicalInfo", "Lkotlin/Function0;", "Ll30/j0;", "onAddToCart", "onDismiss", "l", "(Lie0/d0;Lz30/a;Lz30/a;Lz3/q;I)V", "Lo4/m;", "modifier", "x", "(Lie0/d0;Lo4/m;Lz3/q;II)V", "z", "(Lo4/m;Lz3/q;II)V", "", "showBack", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3104o {

    /* JADX INFO: renamed from: tb0.o$a */
    /* JADX INFO: compiled from: AddToCartMedicalProductSheet.kt */
    @f(c = "nl.kruidvat.customer.app.ui.common.AddToCartMedicalProductSheetKt$AddToCartMedicalProductSheet$2$1$1$1$1$1", f = "AddToCartMedicalProductSheet.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f72514a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f72515b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC3848i2<Boolean> interfaceC3848i2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f72515b = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f72515b, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f72514a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            C3104o.n(this.f72515b, false);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: tb0.o$b */
    /* JADX INFO: compiled from: AddToCartMedicalProductSheet.kt */
    @f(c = "nl.kruidvat.customer.app.ui.common.AddToCartMedicalProductSheetKt$AddToCartMedicalProductSheet$2$1$1$2$1$1", f = "AddToCartMedicalProductSheet.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f72516a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f72517b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(InterfaceC3848i2<Boolean> interfaceC3848i2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f72517b = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f72517b, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f72516a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            C3104o.n(this.f72517b, true);
            return j0.f45804a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 A(o4.m mVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        z(mVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    public static final void l(final ProductMedicalInfo productMedicalInfo, final z30.a<j0> onAddToCart, z30.a<j0> aVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        final z30.a<j0> onDismiss = aVar;
        s.i(onAddToCart, "onAddToCart");
        s.i(onDismiss, "onDismiss");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1085526442);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(productMedicalInfo) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(onAddToCart) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(onDismiss) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1085526442, i12, -1, "nl.kruidvat.customer.app.ui.common.AddToCartMedicalProductSheet (AddToCartMedicalProductSheet.kt:42)");
            }
            final C1876s1 c1876s1B = t.b(new AbstractC1837i2[0], interfaceC3901qJ, 0);
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            z30.a aVar2 = null;
            if (objE == companion.a()) {
                objE = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE);
            }
            final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
            float fJ = i.j(32);
            if (m(interfaceC3848i2)) {
                interfaceC3901qJ.Y(2109784192);
                boolean zG = interfaceC3901qJ.G(c1876s1B);
                Object objE2 = interfaceC3901qJ.E();
                if (zG || objE2 == companion.a()) {
                    objE2 = new z30.a() { // from class: tb0.j
                        @Override // z30.a
                        public final Object invoke() {
                            return C3104o.o(c1876s1B);
                        }
                    };
                    interfaceC3901qJ.w(objE2);
                }
                aVar2 = (z30.a) objE2;
                interfaceC3901qJ.R();
            } else {
                interfaceC3901qJ.Y(2109844083);
                interfaceC3901qJ.R();
            }
            interfaceC3901q2 = interfaceC3901qJ;
            a9.p(null, null, null, null, 0L, 0L, null, null, 0L, 0.0f, false, fJ, false, null, aVar2, aVar, null, null, null, null, h4.m.e(2116743346, true, new r() { // from class: tb0.k
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return C3104o.p(c1876s1B, productMedicalInfo, onAddToCart, interfaceC3848i2, (o4.m) obj, (a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901q2, 0, ((i12 << 9) & 458752) | 48, 6, 997375);
            onDismiss = aVar;
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: tb0.l
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3104o.w(productMedicalInfo, onAddToCart, onDismiss, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean m(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o(C1876s1 c1876s1) {
        c1876s1.V();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(final C1876s1 c1876s1, final ProductMedicalInfo productMedicalInfo, final z30.a aVar, final InterfaceC3848i2 interfaceC3848i2, o4.m modifier, final z30.a aVar2, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(modifier) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901q.G(aVar2) ? 32 : 16;
        }
        if (interfaceC3901q.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(2116743346, i12, -1, "nl.kruidvat.customer.app.ui.common.AddToCartMedicalProductSheet.<anonymous> (AddToCartMedicalProductSheet.kt:54)");
            }
            o4.m mVarG = x4.g(modifier);
            boolean zG = interfaceC3901q.G(productMedicalInfo) | interfaceC3901q.X(aVar) | ((i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32) | interfaceC3901q.G(c1876s1);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                l lVar = new l() { // from class: tb0.m
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C3104o.q(interfaceC3848i2, productMedicalInfo, aVar, aVar2, c1876s1, (C1864p1) obj);
                    }
                };
                interfaceC3901q.w(lVar);
                objE = lVar;
            }
            g9.f(c1876s1, "disclaimer_start", mVarG, null, null, null, null, null, null, (l) objE, interfaceC3901q, 48, 504);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q(final InterfaceC3848i2 interfaceC3848i2, final ProductMedicalInfo productMedicalInfo, final z30.a aVar, final z30.a aVar2, final C1876s1 c1876s1, C1864p1 KVNavHost) {
        s.i(KVNavHost, "$this$KVNavHost");
        g9.s.c(KVNavHost, "disclaimer_start", null, null, null, null, null, null, null, h4.m.c(1304662052, true, new r() { // from class: tb0.n
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return C3104o.r(interfaceC3848i2, productMedicalInfo, aVar, aVar2, c1876s1, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        g9.s.c(KVNavHost, "disclaimer_details", null, null, null, null, null, null, null, h4.m.c(354401357, true, new r() { // from class: tb0.e
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return C3104o.u(interfaceC3848i2, aVar, aVar2, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r(InterfaceC3848i2 interfaceC3848i2, ProductMedicalInfo productMedicalInfo, final z30.a aVar, final z30.a aVar2, final C1876s1 c1876s1, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(composable, "$this$composable");
        s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(1304662052, i11, -1, "nl.kruidvat.customer.app.ui.common.AddToCartMedicalProductSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AddToCartMedicalProductSheet.kt:62)");
        }
        j0 j0Var = j0.f45804a;
        Object objE = interfaceC3901q.E();
        InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
        if (objE == companion.a()) {
            objE = new a(interfaceC3848i2, null);
            interfaceC3901q.w(objE);
        }
        C3833g1.f(j0Var, (p) objE, interfaceC3901q, 6);
        m.Companion companion2 = o4.m.INSTANCE;
        o4.m mVarH = x3.h(companion2, 0.0f, 1, null);
        InterfaceC2455v0 interfaceC2455v0A = f0.a(j.f70622a.k(), e.INSTANCE.k(), interfaceC3901q, 0);
        int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
        InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
        o4.m mVarE = k.e(interfaceC3901q, mVarH);
        g.Companion companion3 = g.INSTANCE;
        z30.a<g> aVarB = companion3.b();
        if (interfaceC3901q.l() == null) {
            C3873m.d();
        }
        interfaceC3901q.J();
        if (interfaceC3901q.getInserting()) {
            interfaceC3901q.M(aVarB);
        } else {
            interfaceC3901q.u();
        }
        InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
        C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion3.d());
        C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
        C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
        C3970z5.g(interfaceC3901qC, companion3.a());
        C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
        x(productMedicalInfo, t2.j0.f70646a.a(companion2, 1.0f, false), interfaceC3901q, 0, 0);
        String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.pharmacy_disclaimer_question, interfaceC3901q, 6);
        long jG = x.g(21);
        long jG2 = x.g(24);
        float f11 = 16;
        C3423nc.o(strB, e3.n(companion2, i.j(f11)), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), jG, new FontWeight(700), null, null, c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 48, 0, 131068);
        String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.plp_add_to_cart, interfaceC3901q, 6);
        long jG3 = x.g(16);
        long jG4 = x.g(20);
        TextStyle textStyle = new TextStyle(ce0.a.r(), jG3, new FontWeight(700), null, null, c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG4, null, null, null, 0, 0, null, 16646104, null);
        AccessibleIconParams accessibleIconParams = new AccessibleIconParams(nl.kruidvat.voordeelkaart.R.drawable.icon_add_small, null, null, Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.accessibility_icon_add), 6, null);
        o4.m mVarP = e3.p(x3.h(companion2, 0.0f, 1, null), i.j(f11), 0.0f, 2, null);
        boolean zX = interfaceC3901q.X(aVar) | interfaceC3901q.X(aVar2);
        Object objE2 = interfaceC3901q.E();
        if (zX || objE2 == companion.a()) {
            objE2 = new z30.a() { // from class: tb0.f
                @Override // z30.a
                public final Object invoke() {
                    return C3104o.s(aVar, aVar2);
                }
            };
            interfaceC3901q.w(objE2);
        }
        C3007e2.h(strB2, textStyle, mVarP, 0L, 0L, 0L, 0.0f, null, false, accessibleIconParams, null, null, false, 0.0f, 0.0f, 0.0f, null, 0, null, false, false, null, null, (z30.a) objE2, interfaceC3901q, 384, 0, 0, 8388088);
        r1.Companion companion4 = r1.INSTANCE;
        long jG5 = companion4.g();
        long jG6 = companion4.g();
        o4.m mVarP2 = e3.p(e3.r(companion2, 0.0f, 0.0f, 0.0f, i.j(f11), 7, null), i.j(f11), 0.0f, 2, null);
        boolean zG = interfaceC3901q.G(c1876s1);
        Object objE3 = interfaceC3901q.E();
        if (zG || objE3 == companion.a()) {
            objE3 = new z30.a() { // from class: tb0.g
                @Override // z30.a
                public final Object invoke() {
                    return C3104o.t(c1876s1);
                }
            };
            interfaceC3901q.w(objE3);
        }
        C3007e2.i(mVarP2, jG5, 0L, jG6, null, 0.0f, false, 0.0f, 0.0f, 0.0f, null, false, null, (z30.a) objE3, C2965a0.f71475a.b(), interfaceC3901q, 3126, 24576, 8180);
        interfaceC3901q.y();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s(z30.a aVar, z30.a aVar2) {
        aVar.invoke();
        if (aVar2 != null) {
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t(C1876s1 c1876s1) {
        C1851m0.T(c1876s1, "disclaimer_details", null, null, 6, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u(InterfaceC3848i2 interfaceC3848i2, final z30.a aVar, final z30.a aVar2, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(composable, "$this$composable");
        s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(354401357, i11, -1, "nl.kruidvat.customer.app.ui.common.AddToCartMedicalProductSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AddToCartMedicalProductSheet.kt:137)");
        }
        j0 j0Var = j0.f45804a;
        Object objE = interfaceC3901q.E();
        InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
        if (objE == companion.a()) {
            objE = new b(interfaceC3848i2, null);
            interfaceC3901q.w(objE);
        }
        C3833g1.f(j0Var, (p) objE, interfaceC3901q, 6);
        float f11 = 16;
        j.f fVarR = j.f70622a.r(i.j(f11));
        m.Companion companion2 = o4.m.INSTANCE;
        o4.m mVarH = x3.h(companion2, 0.0f, 1, null);
        InterfaceC2455v0 interfaceC2455v0A = f0.a(fVarR, e.INSTANCE.k(), interfaceC3901q, 6);
        int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
        InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
        o4.m mVarE = k.e(interfaceC3901q, mVarH);
        g.Companion companion3 = g.INSTANCE;
        z30.a<g> aVarB = companion3.b();
        if (interfaceC3901q.l() == null) {
            C3873m.d();
        }
        interfaceC3901q.J();
        if (interfaceC3901q.getInserting()) {
            interfaceC3901q.M(aVarB);
        } else {
            interfaceC3901q.u();
        }
        InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
        C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion3.d());
        C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
        C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
        C3970z5.g(interfaceC3901qC, companion3.a());
        C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
        z(i0.e(t2.j0.f70646a, companion2, 1.0f, false, 2, null), interfaceC3901q, 0, 0);
        String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.plp_add_to_cart, interfaceC3901q, 6);
        long jG = x.g(16);
        long jG2 = x.g(20);
        TextStyle textStyle = new TextStyle(ce0.a.r(), jG, new FontWeight(700), null, null, c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null);
        AccessibleIconParams accessibleIconParams = new AccessibleIconParams(nl.kruidvat.voordeelkaart.R.drawable.icon_add_small, null, null, null, 14, null);
        o4.m mVarR = e3.r(e3.p(x3.h(companion2, 0.0f, 1, null), i.j(f11), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, i.j(f11), 7, null);
        boolean zX = interfaceC3901q.X(aVar) | interfaceC3901q.X(aVar2);
        Object objE2 = interfaceC3901q.E();
        if (zX || objE2 == companion.a()) {
            objE2 = new z30.a() { // from class: tb0.d
                @Override // z30.a
                public final Object invoke() {
                    return C3104o.v(aVar, aVar2);
                }
            };
            interfaceC3901q.w(objE2);
        }
        C3007e2.h(strB, textStyle, mVarR, 0L, 0L, 0L, 0.0f, null, false, accessibleIconParams, null, null, false, 0.0f, 0.0f, 0.0f, null, 0, null, false, false, null, null, (z30.a) objE2, interfaceC3901q, 384, 0, 0, 8388088);
        interfaceC3901q.y();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 v(z30.a aVar, z30.a aVar2) {
        aVar.invoke();
        if (aVar2 != null) {
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 w(ProductMedicalInfo productMedicalInfo, z30.a aVar, z30.a aVar2, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        l(productMedicalInfo, aVar, aVar2, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void x(final ie0.ProductMedicalInfo r67, o4.m r68, kotlin.InterfaceC3901q r69, final int r70, final int r71) {
        /*
            Method dump skipped, instruction units count: 829
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3104o.x(ie0.d0, o4.m, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 y(ProductMedicalInfo productMedicalInfo, o4.m mVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        x(productMedicalInfo, mVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    private static final void z(o4.m mVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        final o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(231283716);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
            mVar2 = mVar;
        } else if ((i11 & 6) == 0) {
            mVar2 = mVar;
            i13 = (interfaceC3901qJ.X(mVar2) ? 4 : 2) | i11;
        } else {
            mVar2 = mVar;
            i13 = i11;
        }
        if (interfaceC3901qJ.q((i13 & 3) != 2, i13 & 1)) {
            o4.m mVar3 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(231283716, i13, -1, "nl.kruidvat.customer.app.ui.common.MedicalProductMoreInfoComposable (AddToCartMedicalProductSheet.kt:249)");
            }
            float f11 = 16;
            j.f fVarR = j.f70622a.r(i.j(f11));
            o4.m mVar4 = mVar3;
            o4.m mVarP = e3.p(v2.i(mVar3, v2.d(0, interfaceC3901qJ, 0, 1), false, null, false, 14, null), i.j(f11), 0.0f, 2, null);
            InterfaceC2455v0 interfaceC2455v0A = f0.a(fVarR, e.INSTANCE.k(), interfaceC3901qJ, 6);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = k.e(interfaceC3901qJ, mVarP);
            g.Companion companion = g.INSTANCE;
            z30.a<g> aVarB = companion.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.j0 j0Var = t2.j0.f70646a;
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.sheet_pharmacy_details_title, interfaceC3901qJ, 6);
            long jG = x.g(24);
            long jG2 = x.g(30);
            b6.m mVarB = c.b();
            FontWeight.Companion companion2 = FontWeight.INSTANCE;
            interfaceC3901q2 = interfaceC3901qJ;
            C3423nc.o(strB, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), jG, companion2.b(), null, null, mVarB, null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null), interfaceC3901q2, 0, 0, 131070);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.sheet_pharmacy_details_subtitle, interfaceC3901q2, 6), e3.r(o4.m.INSTANCE, 0.0f, i.j(8), 0.0f, 0.0f, 13, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(24), companion2.b(), null, null, c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(30), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q2, 48, 0, 131068);
            lf.h(s5.f.b(nl.kruidvat.voordeelkaart.R.string.sheet_pharmacy_details_content, interfaceC3901q2, 6), null, new TextStyle(ce0.a.u0(), x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null), true, interfaceC3901q2, 3072, 2);
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar2 = mVar4;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: tb0.h
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3104o.A(mVar2, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
