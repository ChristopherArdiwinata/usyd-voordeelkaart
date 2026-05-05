package xa0;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import d90.b;
import java.util.List;
import kotlin.C1876s1;
import kotlin.C3238b7;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.ug;
import n5.g;
import o4.m;
import ra0.AccountNavItem;
import ra0.AccountTitleItem;
import ra0.a;
import t2.e3;
import t2.h3;
import t2.x3;

/* JADX INFO: compiled from: AccountTermsConditionsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aC\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lo4/m;", "modifier", "Le9/s1;", "navController", "", "Lra0/x0;", "termsAndConditionsItems", "Lkotlin/Function1;", "Lra0/a;", "Ll30/j0;", "onItemClick", "f", "(Lo4/m;Le9/s1;Ljava/util/List;Lz30/l;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e0 {

    /* JADX INFO: compiled from: AccountTermsConditionsScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.account.misc.AccountTermsConditionsScreenKt$AccountTermsConditionsScreen$1$1", f = "AccountTermsConditionsScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f86363a;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f86363a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            d80.a.f23479a.e(new b.TermsAndConditionsPage(null, null, null, 7, null));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AccountTermsConditionsScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ra0.x0 f86364a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<ra0.a, l30.j0> f86365b;

        /* JADX WARN: Multi-variable type inference failed */
        b(ra0.x0 x0Var, z30.l<? super ra0.a, l30.j0> lVar) {
            this.f86364a = x0Var;
            this.f86365b = lVar;
        }

        public final void a() {
            ra0.a action = ((AccountNavItem) this.f86364a).getAction();
            if (action != null) {
                this.f86365b.invoke(action);
            }
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements z30.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f86366a = new c();

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(ra0.x0 x0Var) {
            return null;
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d implements z30.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l f86367a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f86368b;

        public d(z30.l lVar, List list) {
            this.f86367a = lVar;
            this.f86368b = list;
        }

        public final Object a(int i11) {
            return this.f86367a.invoke(this.f86368b.get(i11));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e implements z30.r<v2.f, Integer, InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f86369a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l f86370b;

        public e(List list, z30.l lVar) {
            this.f86369a = list;
            this.f86370b = lVar;
        }

        public final void a(v2.f fVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
            int i13;
            z4.c cVar;
            if ((i12 & 6) == 0) {
                i13 = i12 | (interfaceC3901q.X(fVar) ? 4 : 2);
            } else {
                i13 = i12;
            }
            if ((i12 & 48) == 0) {
                i13 |= interfaceC3901q.d(i11) ? 32 : 16;
            }
            if (!interfaceC3901q.q((i13 & 147) != 146, i13 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(802480018, i13, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
            }
            ra0.x0 x0Var = (ra0.x0) this.f86369a.get(i11);
            interfaceC3901q.Y(-1527383905);
            String strB = null;
            if (x0Var instanceof AccountNavItem) {
                interfaceC3901q.Y(-1527321379);
                m.Companion companion = o4.m.INSTANCE;
                boolean zX = interfaceC3901q.X(x0Var) | interfaceC3901q.X(this.f86370b);
                Object objE = interfaceC3901q.E();
                if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new b(x0Var, this.f86370b);
                    interfaceC3901q.w(objE);
                }
                o4.m mVarH = x3.h(e3.p(ee0.l0.l(companion, (z30.a) objE), l6.i.j(16), 0.0f, 2, null), 0.0f, 1, null);
                AccountNavItem accountNavItem = (AccountNavItem) x0Var;
                Integer icon = accountNavItem.getIcon();
                if (icon == null) {
                    interfaceC3901q.Y(-1526891906);
                    interfaceC3901q.R();
                    cVar = null;
                } else {
                    interfaceC3901q.Y(-1526891905);
                    z4.c cVarC = s5.d.c(icon.intValue(), interfaceC3901q, 0);
                    interfaceC3901q.R();
                    cVar = cVarC;
                }
                z4.c cVarC2 = s5.d.c(accountNavItem.getEndIcon(), interfaceC3901q, 0);
                Integer title = accountNavItem.getTitle();
                if (title == null) {
                    interfaceC3901q.Y(-1526737340);
                } else {
                    interfaceC3901q.Y(-1526737339);
                    strB = s5.f.b(title.intValue(), interfaceC3901q, 0);
                }
                interfaceC3901q.R();
                String str = strB;
                String innerText = accountNavItem.getInnerText();
                long jS0 = kotlin.jvm.internal.s.e(accountNavItem.getAction(), a.m.f64970a) ? ce0.a.s0() : ce0.a.u0();
                String badgeText = accountNavItem.getBadgeText();
                int i14 = z4.c.f91912g;
                sa0.k.b(mVarH, badgeText, innerText, cVar, str, cVarC2, jS0, interfaceC3901q, (i14 << 15) | (i14 << 9), 0);
                interfaceC3901q.R();
            } else if (x0Var instanceof AccountTitleItem) {
                interfaceC3901q.Y(-1526380932);
                float f11 = 16;
                o4.m mVarR = e3.r(x3.h(o4.m.INSTANCE, 0.0f, 1, null), l6.i.j(f11), l6.i.j(32), l6.i.j(f11), 0.0f, 8, null);
                Integer title2 = ((AccountTitleItem) x0Var).getTitle();
                if (title2 == null) {
                    interfaceC3901q.Y(-1526122300);
                } else {
                    interfaceC3901q.Y(-1526122299);
                    strB = s5.f.b(title2.intValue(), interfaceC3901q, 0);
                }
                interfaceC3901q.R();
                if (strB == null) {
                    strB = "";
                }
                sa0.m.b(mVarR, strB, interfaceC3901q, 0, 0);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(-1526009273);
                interfaceC3901q.R();
            }
            interfaceC3901q.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.r
        public /* bridge */ /* synthetic */ l30.j0 f(v2.f fVar, Integer num, InterfaceC3901q interfaceC3901q, Integer num2) {
            a(fVar, num.intValue(), interfaceC3901q, num2.intValue());
            return l30.j0.f45804a;
        }
    }

    public static final void f(o4.m mVar, final C1876s1 navController, final List<? extends ra0.x0> termsAndConditionsItems, final z30.l<? super ra0.a, l30.j0> onItemClick, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        kotlin.jvm.internal.s.i(navController, "navController");
        kotlin.jvm.internal.s.i(termsAndConditionsItems, "termsAndConditionsItems");
        kotlin.jvm.internal.s.i(onItemClick, "onItemClick");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1262183229);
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
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(navController) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(termsAndConditionsItems) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(onItemClick) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((i13 & 1171) != 1170, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-1262183229, i13, -1, "nl.kruidvat.customer.app.ui.account.misc.AccountTermsConditionsScreen (AccountTermsConditionsScreen.kt:38)");
            }
            l30.j0 j0Var = l30.j0.f45804a;
            Object objE = interfaceC3901qJ.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new a(null);
                interfaceC3901qJ.w(objE);
            }
            C3833g1.f(j0Var, (z30.p) objE, interfaceC3901qJ, 6);
            interfaceC3901q2 = interfaceC3901qJ;
            C3238b7.f(mVar4, h4.m.e(-1362435705, true, new z30.p() { // from class: xa0.z
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return e0.g(navController, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901qJ, 54), null, null, null, 0, ce0.a.c(), 0L, null, h4.m.e(-361769902, true, new z30.q() { // from class: xa0.a0
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return e0.i(termsAndConditionsItems, onItemClick, (h3) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901q2, (i13 & 14) | 806879280, 444);
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar4;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: xa0.b0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return e0.k(mVar3, navController, termsAndConditionsItems, onItemClick, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g(final C1876s1 c1876s1, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1362435705, i11, -1, "nl.kruidvat.customer.app.ui.account.misc.AccountTermsConditionsScreen.<anonymous> (AccountTermsConditionsScreen.kt:47)");
            }
            m.Companion companion = o4.m.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901q, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, companion);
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
            o4.m mVarH = x3.h(companion, 0.0f, 1, null);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_conditions, interfaceC3901q, 6);
            long jU0 = ce0.a.u0();
            boolean zG = interfaceC3901q.G(c1876s1);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: xa0.d0
                    @Override // z30.a
                    public final Object invoke() {
                        return e0.h(c1876s1);
                    }
                };
                interfaceC3901q.w(objE);
            }
            ug.c(mVarH, strB, null, null, null, null, false, 0L, 0L, 0.0f, 0.0f, null, true, null, jU0, null, false, (z30.a) objE, null, interfaceC3901q, 6, 24960, 372732);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h(C1876s1 c1876s1) {
        c1876s1.V();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i(final List list, final z30.l lVar, h3 innerPadding, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(innerPadding, "innerPadding");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(innerPadding) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-361769902, i12, -1, "nl.kruidvat.customer.app.ui.account.misc.AccountTermsConditionsScreen.<anonymous> (AccountTermsConditionsScreen.kt:61)");
            }
            o4.m mVarL = e3.l(o4.m.INSTANCE, innerPadding);
            boolean zG = interfaceC3901q.G(list) | interfaceC3901q.X(lVar);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: xa0.c0
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return e0.j(list, lVar, (v2.r0) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            v2.e.d(mVarL, null, null, false, null, null, null, false, null, (z30.l) objE, interfaceC3901q, 0, 510);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j(List list, z30.l lVar, v2.r0 LazyColumn) {
        kotlin.jvm.internal.s.i(LazyColumn, "$this$LazyColumn");
        LazyColumn.c(list.size(), null, new d(c.f86366a, list), h4.m.c(802480018, true, new e(list, lVar)));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k(o4.m mVar, C1876s1 c1876s1, List list, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        f(mVar, c1876s1, list, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
