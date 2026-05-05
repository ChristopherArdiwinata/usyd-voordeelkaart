package ge0;

import android.net.Uri;
import b6.FontWeight;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.product.Product;
import f70.e1;
import f70.o0;
import id0.ProductListParams;
import id0.e4;
import id0.q0;
import kotlin.C1434o;
import kotlin.C1851m0;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.rg;
import l30.j0;
import nl.kruidvat.customer.app.ui.main.MainTabActivity;
import nl.kruidvat.customer.model.PLPType;
import o4.m;
import pc0.z0;
import t2.x3;
import tj0.DefinitionParameters;
import v4.r1;
import x5.TextStyle;

/* JADX INFO: compiled from: WebScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001am\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0017²\u0006\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u00158\n@\nX\u008a\u008e\u0002"}, d2 = {"", "pageUrl", OTUXParamsKeys.OT_UX_TITLE, "Lv4/r1;", "titleColor", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "Lnl/kruidvat/customer/app/core/c;", "urlManager", "Lnl/kruidvat/customer/app/ui/main/MainTabActivity;", "activity", "Le9/m0;", "navController", "Lpc0/z0;", "mainViewModel", "Lwd0/j;", "searchByScanViewModel", "Lna0/h;", "cartState", "Ll30/j0;", "q", "(Ljava/lang/String;Ljava/lang/String;Lv4/r1;Lv4/r1;Lnl/kruidvat/customer/app/core/c;Lnl/kruidvat/customer/app/ui/main/MainTabActivity;Le9/m0;Lpc0/z0;Lwd0/j;Lna0/h;Lz3/q;II)V", "Lid0/r0;", "plpParamsForModal", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h0 {

    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class a extends kotlin.jvm.internal.a implements z30.a<j0> {
        a(Object obj) {
            super(0, obj, C1851m0.class, "popBackStack", "popBackStack()Z", 8);
        }

        public final void a() {
            ((C1851m0) this.f45098a).V();
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class b extends kotlin.jvm.internal.a implements z30.a<j0> {
        b(Object obj) {
            super(0, obj, C1851m0.class, "popBackStack", "popBackStack()Z", 8);
        }

        public final void a() {
            ((C1851m0) this.f45098a).V();
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: WebScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.web.WebScreenKt$WebScreen$4$1$shouldIntercept$1$1", f = "WebScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f32237a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MainTabActivity f32238b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f32239c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(MainTabActivity mainTabActivity, String str, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f32238b = mainTabActivity;
            this.f32239c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new c(this.f32238b, this.f32239c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f32237a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            MainTabActivity mainTabActivity = this.f32238b;
            if (mainTabActivity == null) {
                mainTabActivity = null;
            }
            MainTabActivity mainTabActivity2 = mainTabActivity;
            if (mainTabActivity2 != null) {
                MainTabActivity.v1(mainTabActivity2, this.f32239c, false, false, 6, null);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32240a;

        static {
            int[] iArr = new int[PLPType.values().length];
            try {
                iArr[PLPType.BRAND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PLPType.CATEGORY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PLPType.PROMOTION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PLPType.SEARCH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PLPType.PURCHASED_PRODUCTS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PLPType.PURCHASED_PRODUCTS_IN_OFFER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f32240a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DefinitionParameters A(ProductListParams productListParams) {
        return new DefinitionParameters(null, null, 3, null).a(ProductListParams.e(productListParams, null, null, null, null, null, null, true, false, null, 447, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 B(InterfaceC3848i2 interfaceC3848i2) {
        t(interfaceC3848i2, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 C(e4 e4Var, final wd0.j jVar, final z0 z0Var, final C1851m0 c1851m0, final MainTabActivity mainTabActivity, o4.m modifier, final z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(modifier) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901q.G(aVar) ? 32 : 16;
        }
        if (interfaceC3901q.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1208997486, i12, -1, "nl.kruidvat.customer.app.ui.web.WebScreen.<anonymous>.<anonymous> (WebScreen.kt:171)");
            }
            int i13 = i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
            boolean z11 = i13 == 32;
            Object objE = interfaceC3901q.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: ge0.g0
                    @Override // z30.a
                    public final Object invoke() {
                        return h0.D(aVar);
                    }
                };
                interfaceC3901q.w(objE);
            }
            z30.a aVar2 = (z30.a) objE;
            boolean zG = (i13 == 32) | interfaceC3901q.G(jVar) | interfaceC3901q.G(z0Var);
            Object objE2 = interfaceC3901q.E();
            if (zG || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: ge0.s
                    @Override // z30.a
                    public final Object invoke() {
                        return h0.E(aVar, jVar, z0Var);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            z30.a aVar3 = (z30.a) objE2;
            boolean zG2 = (i13 == 32) | interfaceC3901q.G(c1851m0);
            Object objE3 = interfaceC3901q.E();
            if (zG2 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                objE3 = new z30.a() { // from class: ge0.t
                    @Override // z30.a
                    public final Object invoke() {
                        return h0.F(aVar, c1851m0);
                    }
                };
                interfaceC3901q.w(objE3);
            }
            z30.a aVar4 = (z30.a) objE3;
            boolean zG3 = interfaceC3901q.G(mainTabActivity) | (i13 == 32);
            Object objE4 = interfaceC3901q.E();
            if (zG3 || objE4 == InterfaceC3901q.INSTANCE.a()) {
                objE4 = new z30.a() { // from class: ge0.u
                    @Override // z30.a
                    public final Object invoke() {
                        return h0.G(aVar, mainTabActivity);
                    }
                };
                interfaceC3901q.w(objE4);
            }
            z30.a aVar5 = (z30.a) objE4;
            boolean zG4 = interfaceC3901q.G(mainTabActivity);
            Object objE5 = interfaceC3901q.E();
            if (zG4 || objE5 == InterfaceC3901q.INSTANCE.a()) {
                objE5 = new z30.p() { // from class: ge0.v
                    @Override // z30.p
                    public final Object invoke(Object obj, Object obj2) {
                        return h0.H(mainTabActivity, (Product) obj, ((Boolean) obj2).booleanValue());
                    }
                };
                interfaceC3901q.w(objE5);
            }
            q0.s(modifier, e4Var, aVar2, aVar3, aVar4, aVar5, (z30.p) objE5, interfaceC3901q, i12 & 14, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 D(z30.a aVar) {
        if (aVar != null) {
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 E(z30.a aVar, wd0.j jVar, z0 z0Var) {
        if (aVar != null) {
        }
        jVar.H();
        z0Var.f0();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 F(z30.a aVar, C1851m0 c1851m0) {
        if (aVar != null) {
        }
        C1434o.c(c1851m0, nl.kruidvat.voordeelkaart.R.id.wishlistFragment, null, null, false, 14, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 G(z30.a aVar, MainTabActivity mainTabActivity) {
        if (aVar != null) {
        }
        if (mainTabActivity != null) {
            mainTabActivity.w1(new ProductListParams(PLPType.PURCHASED_PRODUCTS, null, null, null, null, null, false, false, null, 510, null));
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 H(MainTabActivity mainTabActivity, Product product, boolean z11) {
        if (mainTabActivity != null) {
            MainTabActivity.v1(mainTabActivity, product != null ? product.getCode() : null, z11, false, 4, null);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 I(String str, String str2, r1 r1Var, r1 r1Var2, nl.kruidvat.customer.app.core.c cVar, MainTabActivity mainTabActivity, C1851m0 c1851m0, z0 z0Var, wd0.j jVar, na0.h hVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        q(str, str2, r1Var, r1Var2, cVar, mainTabActivity, c1851m0, z0Var, jVar, hVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:182:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:187:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void q(final java.lang.String r35, java.lang.String r36, v4.r1 r37, v4.r1 r38, final nl.kruidvat.customer.app.core.c r39, final nl.kruidvat.customer.app.ui.main.MainTabActivity r40, final kotlin.C1851m0 r41, final pc0.z0 r42, final wd0.j r43, final na0.h r44, kotlin.InterfaceC3901q r45, final int r46, final int r47) {
        /*
            Method dump skipped, instruction units count: 1072
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ge0.h0.q(java.lang.String, java.lang.String, v4.r1, v4.r1, nl.kruidvat.customer.app.core.c, nl.kruidvat.customer.app.ui.main.MainTabActivity, e9.m0, pc0.z0, wd0.j, na0.h, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3848i2 r() {
        return C3886n5.e(null, null, 2, null);
    }

    private static final ProductListParams s(InterfaceC3848i2<ProductListParams> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void t(InterfaceC3848i2<ProductListParams> interfaceC3848i2, ProductListParams productListParams) {
        interfaceC3848i2.setValue(productListParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u(r1 r1Var, C1851m0 c1851m0, final String str, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1252996660, i11, -1, "nl.kruidvat.customer.app.ui.web.WebScreen.<anonymous> (WebScreen.kt:76)");
            }
            long value = r1Var != null ? r1Var.getValue() : ce0.a.c();
            boolean zG = interfaceC3901q.G(c1851m0);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new a(c1851m0);
                interfaceC3901q.w(objE);
            }
            rg.h(x3.h(o4.m.INSTANCE, 0.0f, 1, null), value, false, null, h4.m.e(1085850003, true, new z30.p() { // from class: ge0.f0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return h0.v(str, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901q, 54), null, null, 0L, null, false, null, (z30.a) objE, interfaceC3901q, 24582, 0, 2028);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 v(String str, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1085850003, i11, -1, "nl.kruidvat.customer.app.ui.web.WebScreen.<anonymous>.<anonymous> (WebScreen.kt:78)");
            }
            String str2 = str == null ? "" : str;
            TextStyle textStyle = new TextStyle(0L, l6.x.g(16), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777177, null);
            m.Companion companion = o4.m.INSTANCE;
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: ge0.x
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return h0.w((u5.i0) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            C3423nc.o(str2, u5.w.d(companion, false, (z30.l) objE, 1, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, interfaceC3901q, 0, 0, 131068);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 w(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.r(semantics);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean x(nl.kruidvat.customer.app.core.c cVar, MainTabActivity mainTabActivity, boolean z11, InterfaceC3848i2 interfaceC3848i2, final C1851m0 c1851m0, Uri uri, final boolean z12) {
        kotlin.jvm.internal.s.i(uri, "uri");
        String string = uri.toString();
        kotlin.jvm.internal.s.h(string, "toString(...)");
        boolean zI = true;
        if (cVar.k(string)) {
            cVar.F(mainTabActivity, uri.toString());
        } else if (z11) {
            ProductListParams productListParamsQ = cVar.q(uri);
            if (productListParamsQ != null) {
                t(interfaceC3848i2, productListParamsQ);
            } else {
                zI = nl.kruidvat.customer.app.core.c.j(cVar, mainTabActivity, uri, true, null, 8, null);
            }
        } else {
            zI = cVar.i(mainTabActivity, uri, false, new z30.a() { // from class: ge0.w
                @Override // z30.a
                public final Object invoke() {
                    return h0.y(z12, c1851m0);
                }
            });
        }
        lk0.a.INSTANCE.h("webFragment").a("onShouldOverrideUrlLoading " + zI + " " + uri, new Object[0]);
        return zI;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 y(boolean z11, C1851m0 c1851m0) {
        if (z11) {
            c1851m0.V();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z(o0 o0Var, MainTabActivity mainTabActivity, Uri uri) {
        boolean z11;
        kotlin.jvm.internal.s.i(uri, "uri");
        String strI = nl.kruidvat.customer.app.core.c.INSTANCE.i(uri);
        if (strI != null) {
            f70.k.d(o0Var, e1.c(), null, new c(mainTabActivity, strI, null), 2, null);
            z11 = true;
        } else {
            z11 = false;
        }
        lk0.a.INSTANCE.h("webFragment").a("shouldInterceptRequest " + z11 + " " + uri, new Object[0]);
        return z11;
    }
}
