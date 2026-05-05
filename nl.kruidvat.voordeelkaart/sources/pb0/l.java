package pb0;

import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.MissedPromotion;
import com.ovolab.asw.consumer2.network.model.product.Product;
import f70.o0;
import java.util.List;
import kotlin.AbstractC3745h1;
import kotlin.C1815d0;
import kotlin.C1864p1;
import kotlin.C1876s1;
import kotlin.C3007e2;
import kotlin.C3423nc;
import kotlin.C3735e0;
import kotlin.C3757l1;
import kotlin.C3780w;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3941v4;
import kotlin.C3970z5;
import kotlin.InterfaceC2205g;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3724a1;
import kotlin.InterfaceC3764o;
import kotlin.InterfaceC3777u0;
import kotlin.InterfaceC3834g2;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import l6.x;
import n5.g;
import nl.kruidvat.customer.utils.h0;
import o4.e;
import o4.m;
import t2.e3;
import t2.f0;
import t2.j;
import t2.q3;
import t2.u3;
import t2.x3;
import v4.t1;
import x5.SpanStyle;
import x5.TextStyle;
import x5.e;
import z30.p;
import z30.r;

/* JADX INFO: compiled from: UpsellFreeProductsComposable.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\u001aw\u0010\u0012\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a9\u0010\u0018\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\n2\b\b\u0002\u0010\u0016\u001a\u00020\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u000eH\u0007¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001b²\u0006\u000e\u0010\u001a\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "", "Lcom/ovolab/asw/consumer2/network/model/product/MissedPromotion;", "promotions", "", "currentDestination", "Le9/s1;", "navController", "Lkotlin/Function2;", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "", "Ll30/j0;", "onSelectProduct", "Lkotlin/Function0;", "onDismiss", "Lkotlin/Function1;", "onPageChange", "k", "(Lo4/m;Ljava/util/List;Ljava/lang/String;Le9/s1;Lz30/p;Lz30/a;Lz30/l;Lz3/q;II)V", "product", "", "isChecked", "onProductSelect", "v", "(Lo4/m;Lcom/ovolab/asw/consumer2/network/model/product/Product;ZLz30/a;Lz3/q;II)V", "selectedProductIndex", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l {

    /* JADX INFO: compiled from: UpsellFreeProductsComposable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.upsell.UpsellFreeProductsComposableKt$UpsellFreeProductsComposable$2$1", f = "UpsellFreeProductsComposable.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f61210a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f61211b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C1876s1 f61212c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, C1876s1 c1876s1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f61211b = str;
            this.f61212c = c1876s1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f61211b, this.f61212c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f61210a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            if (this.f61211b.length() > 0) {
                h0.a(this.f61212c, this.f61211b);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: UpsellFreeProductsComposable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.upsell.UpsellFreeProductsComposableKt$UpsellFreeProductsComposable$3$1$1$1$1$1$1", f = "UpsellFreeProductsComposable.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f61213a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<Integer, j0> f61214b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AbstractC3745h1 f61215c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(z30.l<? super Integer, j0> lVar, AbstractC3745h1 abstractC3745h1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f61214b = lVar;
            this.f61215c = abstractC3745h1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f61214b, this.f61215c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f61213a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            this.f61214b.invoke(kotlin.coroutines.jvm.internal.b.d(this.f61215c.A()));
            return j0.f45804a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void k(o4.m r25, java.util.List<com.ovolab.asw.consumer2.network.model.product.MissedPromotion> r26, final java.lang.String r27, final kotlin.C1876s1 r28, final z30.p<? super com.ovolab.asw.consumer2.network.model.product.Product, ? super java.lang.Integer, l30.j0> r29, final z30.a<l30.j0> r30, final z30.l<? super java.lang.Integer, l30.j0> r31, kotlin.InterfaceC3901q r32, final int r33, final int r34) {
        /*
            Method dump skipped, instruction units count: 516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pb0.l.k(o4.m, java.util.List, java.lang.String, e9.s1, z30.p, z30.a, z30.l, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(o4.m mVar, List list, String str, C1876s1 c1876s1, p pVar, z30.a aVar, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        k(mVar, list, str, c1876s1, pVar, aVar, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m(List list, final o4.m mVar, final z30.l lVar, final p pVar, final z30.a aVar, C1864p1 c1864p1) {
        C1864p1 KVNavHost = c1864p1;
        s.i(KVNavHost, "$this$KVNavHost");
        if (list != null) {
            final int i11 = 0;
            for (Object obj : list) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    u.x();
                }
                final MissedPromotion missedPromotion = (MissedPromotion) obj;
                g9.s.c(KVNavHost, pb0.a.INSTANCE.a(i11, missedPromotion), null, null, null, null, null, null, null, h4.m.c(211286284, true, new r() { // from class: pb0.h
                    @Override // z30.r
                    public final Object f(Object obj2, Object obj3, Object obj4, Object obj5) {
                        return l.n(mVar, missedPromotion, lVar, pVar, i11, aVar, (InterfaceC2205g) obj2, (C1815d0) obj3, (InterfaceC3901q) obj4, ((Integer) obj5).intValue());
                    }
                }), 254, null);
                KVNavHost = c1864p1;
                i11 = i12;
            }
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n(o4.m mVar, MissedPromotion missedPromotion, z30.l lVar, final p pVar, final int i11, z30.a aVar, InterfaceC2205g composable, C1815d0 backStackEntry, InterfaceC3901q interfaceC3901q, int i12) {
        Object obj;
        s.i(composable, "$this$composable");
        s.i(backStackEntry, "backStackEntry");
        if (C3804c0.m()) {
            C3804c0.q(211286284, i12, -1, "nl.kruidvat.customer.app.ui.cart.upsell.UpsellFreeProductsComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous> (UpsellFreeProductsComposable.kt:94)");
        }
        float f11 = 16;
        o4.m mVarN = e3.n(n2.j.d(mVar, ce0.a.c(), null, 2, null), l6.i.j(f11));
        t2.j jVar = t2.j.f70622a;
        j.m mVarK = jVar.k();
        e.Companion companion = o4.e.INSTANCE;
        InterfaceC2455v0 interfaceC2455v0A = f0.a(mVarK, companion.k(), interfaceC3901q, 0);
        int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
        InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
        o4.m mVarE = o4.k.e(interfaceC3901q, mVarN);
        g.Companion companion2 = n5.g.INSTANCE;
        z30.a<n5.g> aVarB = companion2.b();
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
        C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
        C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
        C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
        C3970z5.g(interfaceC3901qC, companion2.a());
        C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
        t2.j0 j0Var = t2.j0.f70646a;
        interfaceC3901q.Y(600698707);
        e.b bVar = new e.b(0, 1, null);
        interfaceC3901q.Y(600699132);
        int iQ = bVar.q(new SpanStyle(ce0.a.u0(), x.g(24), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, null, 65496, null));
        try {
            bVar.h(s5.f.b(nl.kruidvat.voordeelkaart.R.string.upsell_yes, interfaceC3901q, 6));
            j0 j0Var2 = j0.f45804a;
            bVar.n(iQ);
            interfaceC3901q.R();
            bVar.h(" ");
            interfaceC3901q.Y(600715230);
            iQ = bVar.q(new SpanStyle(ce0.a.Q(), x.g(24), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, null, 65496, null));
            try {
                bVar.h(s5.f.b(nl.kruidvat.voordeelkaart.R.string.upsell_gratis, interfaceC3901q, 6));
                bVar.n(iQ);
                interfaceC3901q.R();
                bVar.h(" ");
                interfaceC3901q.Y(600731390);
                iQ = bVar.q(new SpanStyle(ce0.a.u0(), x.g(24), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, null, 65496, null));
                try {
                    bVar.h(s5.f.b(nl.kruidvat.voordeelkaart.R.string.upsell_title, interfaceC3901q, 6));
                    bVar.n(iQ);
                    interfaceC3901q.R();
                    x5.e eVarR = bVar.r();
                    interfaceC3901q.R();
                    C3423nc.p(eVarR, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, new TextStyle(ce0.a.u0(), x.g(24), new FontWeight(700), null, null, ce0.c.a(), null, x.e(0.24d), null, null, null, 0L, null, null, null, 0, 0, x.g(32), null, null, null, 0, 0, null, 16645976, null), interfaceC3901q, 0, 0, 262142);
                    InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
                    List<Product> rewardProducts = missedPromotion.getRewardProducts();
                    if ((rewardProducts != null ? rewardProducts.size() : 0) > 1) {
                        interfaceC3901q2.Y(1443827497);
                        o4.m mVarR = e3.r(o4.m.INSTANCE, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null);
                        C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.upsell_choose_variant, interfaceC3901q2, 6), mVarR, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(t1.d(4278190080L), x.g(20), new FontWeight(700), null, null, ce0.c.a(), null, x.e(0.2d), null, null, null, 0L, null, null, null, 0, 0, x.g(26), null, null, null, 0, 0, null, 16645976, null), interfaceC3901q, 48, 0, 131068);
                        interfaceC3901q2 = interfaceC3901q;
                    } else {
                        interfaceC3901q2.Y(1437443264);
                    }
                    interfaceC3901q2.R();
                    C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.upsell_hint, interfaceC3901q2, 6), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, x.e(0.32d), null, null, null, 0L, null, null, null, 0, 0, x.g(24), null, null, null, 0, 0, null, 16645976, null), interfaceC3901q, 0, 0, 131070);
                    List<Product> rewardProducts2 = missedPromotion.getRewardProducts();
                    if (rewardProducts2 == null) {
                        rewardProducts2 = u.n();
                    }
                    final List<Product> list = rewardProducts2;
                    boolean zG = interfaceC3901q.G(list);
                    Object objE = interfaceC3901q.E();
                    if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                        objE = new z30.a() { // from class: pb0.i
                            @Override // z30.a
                            public final Object invoke() {
                                return Integer.valueOf(l.o(list));
                            }
                        };
                        interfaceC3901q.w(objE);
                    }
                    AbstractC3745h1 abstractC3745h1N = C3757l1.n(0, 0.0f, (z30.a) objE, interfaceC3901q, 0, 3);
                    Integer numValueOf = Integer.valueOf(abstractC3745h1N.A());
                    boolean zX = interfaceC3901q.X(lVar) | interfaceC3901q.X(abstractC3745h1N);
                    Object objE2 = interfaceC3901q.E();
                    if (zX || objE2 == InterfaceC3901q.INSTANCE.a()) {
                        obj = null;
                        objE2 = new b(lVar, abstractC3745h1N, null);
                        interfaceC3901q.w(objE2);
                    } else {
                        obj = null;
                    }
                    C3833g1.f(numValueOf, (p) objE2, interfaceC3901q, 0);
                    Object objE3 = interfaceC3901q.E();
                    if (objE3 == InterfaceC3901q.INSTANCE.a()) {
                        objE3 = C3941v4.a(0);
                        interfaceC3901q.w(objE3);
                    }
                    final InterfaceC3834g2 interfaceC3834g2 = (InterfaceC3834g2) objE3;
                    m.Companion companion3 = o4.m.INSTANCE;
                    float f12 = 8;
                    Object obj2 = obj;
                    C3735e0.g(abstractC3745h1N, e3.r(companion3, 0.0f, l6.i.j(f12), 0.0f, 0.0f, 13, null), null, InterfaceC3764o.a.f88775a, 0, l6.i.j(f12), null, C3780w.f88845a.b(abstractC3745h1N, InterfaceC3724a1.INSTANCE.a(0), null, null, 0.0f, interfaceC3901q, C3780w.f88846b << 15, 28), false, false, null, null, null, null, h4.m.e(-354842109, true, new r() { // from class: pb0.j
                        @Override // z30.r
                        public final Object f(Object obj3, Object obj4, Object obj5, Object obj6) {
                            return l.r(list, interfaceC3834g2, (InterfaceC3777u0) obj3, ((Integer) obj4).intValue(), (InterfaceC3901q) obj5, ((Integer) obj6).intValue());
                        }
                    }, interfaceC3901q, 54), interfaceC3901q, 199728, 24576, 16212);
                    if (abstractC3745h1N.N() > 1) {
                        interfaceC3901q.Y(1446330530);
                        o4.m mVarC = j0Var.c(e3.p(companion3, l6.i.j(f11), 0.0f, 2, obj2), companion.g());
                        InterfaceC2455v0 interfaceC2455v0B = q3.b(jVar.r(l6.i.j(f12)), companion.i(), interfaceC3901q, 54);
                        int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q, 0));
                        InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q.t();
                        o4.m mVarE2 = o4.k.e(interfaceC3901q, mVarC);
                        z30.a<n5.g> aVarB2 = companion2.b();
                        if (interfaceC3901q.l() == null) {
                            C3873m.d();
                        }
                        interfaceC3901q.J();
                        if (interfaceC3901q.getInserting()) {
                            interfaceC3901q.M(aVarB2);
                        } else {
                            interfaceC3901q.u();
                        }
                        InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901q);
                        C3970z5.i(interfaceC3901qC2, interfaceC2455v0B, companion2.d());
                        C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion2.f());
                        C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion2.c());
                        C3970z5.g(interfaceC3901qC2, companion2.a());
                        C3970z5.i(interfaceC3901qC2, mVarE2, companion2.e());
                        u3 u3Var = u3.f70811a;
                        interfaceC3901q.Y(-1263992735);
                        int iN = abstractC3745h1N.N();
                        int i13 = 0;
                        while (i13 < iN) {
                            t2.s.b(n2.j.d(x3.r(s4.f.a(e3.r(o4.m.INSTANCE, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null), b3.g.f()), l6.i.j(f12)), i13 == abstractC3745h1N.A() ? ce0.a.Q() : ce0.a.j(), null, 2, null), interfaceC3901q, 0);
                            i13++;
                        }
                        interfaceC3901q.R();
                        interfaceC3901q.y();
                    } else {
                        interfaceC3901q.Y(1437443264);
                    }
                    interfaceC3901q.R();
                    m.Companion companion4 = o4.m.INSTANCE;
                    o4.m mVarH = x3.h(e3.r(companion4, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null), 0.0f, 1, obj2);
                    String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.upsell_positive_btn, interfaceC3901q, 6);
                    long jU = ce0.a.U();
                    TextStyle textStyle = new TextStyle(ce0.a.r(), x.g(20), FontWeight.INSTANCE.k(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(26), null, null, null, 0, 0, null, 16646104, null);
                    boolean zG2 = interfaceC3901q.G(list) | interfaceC3901q.X(pVar) | interfaceC3901q.d(i11);
                    Object objE4 = interfaceC3901q.E();
                    if (zG2 || objE4 == InterfaceC3901q.INSTANCE.a()) {
                        objE4 = new z30.a() { // from class: pb0.k
                            @Override // z30.a
                            public final Object invoke() {
                                return l.t(list, interfaceC3834g2, pVar, i11);
                            }
                        };
                        interfaceC3901q.w(objE4);
                    }
                    C3007e2.h(strB, textStyle, mVarH, jU, 0L, 0L, 0.0f, null, false, null, null, null, false, 0.0f, 0.0f, 0.0f, null, 0, null, false, false, null, null, (z30.a) objE4, interfaceC3901q, 3456, 0, 0, 8388592);
                    o4.m mVarH2 = x3.h(e3.r(companion4, 0.0f, l6.i.j(f12), 0.0f, 0.0f, 13, null), 0.0f, 1, null);
                    C3007e2.h(s5.f.b(nl.kruidvat.voordeelkaart.R.string.upsell_negative_btn, interfaceC3901q, 6), new TextStyle(ce0.a.s(), x.g(20), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(26), null, null, null, 0, 0, null, 16646104, null), mVarH2, ce0.a.Y(), 0L, 0L, 0.0f, null, false, null, null, null, false, 0.0f, 0.0f, 0.0f, null, 0, null, false, false, null, null, aVar, interfaceC3901q, 3456, 0, 0, 8388592);
                    interfaceC3901q.y();
                    if (C3804c0.m()) {
                        C3804c0.p();
                    }
                    return j0.f45804a;
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int o(List list) {
        return list.size();
    }

    private static final int p(InterfaceC3834g2 interfaceC3834g2) {
        return interfaceC3834g2.g();
    }

    private static final void q(InterfaceC3834g2 interfaceC3834g2, int i11) {
        interfaceC3834g2.k(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r(List list, final InterfaceC3834g2 interfaceC3834g2, InterfaceC3777u0 HorizontalPager, final int i11, InterfaceC3901q interfaceC3901q, int i12) {
        boolean z11;
        s.i(HorizontalPager, "$this$HorizontalPager");
        if (C3804c0.m()) {
            C3804c0.q(-354842109, i12, -1, "nl.kruidvat.customer.app.ui.cart.upsell.UpsellFreeProductsComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (UpsellFreeProductsComposable.kt:198)");
        }
        Product product = (Product) list.get(i11);
        boolean z12 = true;
        o4.m mVarH = x3.h(o4.m.INSTANCE, 0.0f, 1, null);
        if (i11 == p(interfaceC3834g2)) {
            z11 = true;
        } else {
            z11 = true;
            z12 = false;
        }
        if ((((i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) ^ 48) <= 32 || !interfaceC3901q.d(i11)) && (i12 & 48) != 32) {
            z11 = false;
        }
        Object objE = interfaceC3901q.E();
        if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new z30.a() { // from class: pb0.b
                @Override // z30.a
                public final Object invoke() {
                    return l.s(i11, interfaceC3834g2);
                }
            };
            interfaceC3901q.w(objE);
        }
        v(mVarH, product, z12, (z30.a) objE, interfaceC3901q, 6, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s(int i11, InterfaceC3834g2 interfaceC3834g2) {
        q(interfaceC3834g2, i11);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t(List list, InterfaceC3834g2 interfaceC3834g2, p pVar, int i11) {
        Product product = (Product) u.v0(list, p(interfaceC3834g2));
        if (product != null) {
            pVar.invoke(product, Integer.valueOf(i11));
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u(o4.m mVar, List list, String str, C1876s1 c1876s1, p pVar, z30.a aVar, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        k(mVar, list, str, c1876s1, pVar, aVar, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void v(o4.m r65, final com.ovolab.asw.consumer2.network.model.product.Product r66, boolean r67, final z30.a<l30.j0> r68, kotlin.InterfaceC3901q r69, final int r70, final int r71) {
        /*
            Method dump skipped, instruction units count: 1085
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pb0.l.v(o4.m, com.ovolab.asw.consumer2.network.model.product.Product, boolean, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 w(z30.a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 x(o4.m mVar, Product product, boolean z11, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        v(mVar, product, z11, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
