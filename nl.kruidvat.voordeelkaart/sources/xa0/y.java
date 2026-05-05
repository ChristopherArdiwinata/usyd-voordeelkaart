package xa0;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import d90.b;
import java.util.List;
import java.util.Locale;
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

/* JADX INFO: compiled from: AccountPrivacySettingsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aC\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lo4/m;", "modifier", "Le9/s1;", "navController", "", "Lra0/x0;", "privacyItems", "Lkotlin/Function1;", "Lra0/a;", "Ll30/j0;", "onItemClick", "f", "(Lo4/m;Le9/s1;Ljava/util/List;Lz30/l;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class y {

    /* JADX INFO: compiled from: AccountPrivacySettingsScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.account.misc.AccountPrivacySettingsScreenKt$AccountPrivacySettingsScreen$1$1", f = "AccountPrivacySettingsScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f86482a;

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
            if (this.f86482a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            d80.a.f23479a.e(new b.AppSettingsScreen(null, null, null, 7, null));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AccountPrivacySettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ra0.x0 f86483a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<ra0.a, l30.j0> f86484b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f86485c;

        /* JADX WARN: Multi-variable type inference failed */
        b(ra0.x0 x0Var, z30.l<? super ra0.a, l30.j0> lVar, Context context) {
            this.f86483a = x0Var;
            this.f86484b = lVar;
            this.f86485c = context;
        }

        public final void a() {
            String lowerCase;
            String string;
            ra0.a action = ((AccountNavItem) this.f86483a).getAction();
            if (action != null) {
                ra0.x0 x0Var = this.f86483a;
                z30.l<ra0.a, l30.j0> lVar = this.f86484b;
                Context context = this.f86485c;
                e90.a aVar = e90.a.f25306a;
                Integer title = ((AccountNavItem) x0Var).getTitle();
                if (title == null || (string = context.getString(title.intValue())) == null) {
                    lowerCase = null;
                } else {
                    lowerCase = string.toLowerCase(Locale.ROOT);
                    kotlin.jvm.internal.s.h(lowerCase, "toLowerCase(...)");
                }
                if (lowerCase == null) {
                    lowerCase = "";
                }
                aVar.a(new i80.g(lowerCase));
                lVar.invoke(action);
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
        public static final c f86486a = new c();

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
        final /* synthetic */ z30.l f86487a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f86488b;

        public d(z30.l lVar, List list) {
            this.f86487a = lVar;
            this.f86488b = list;
        }

        public final Object a(int i11) {
            return this.f86487a.invoke(this.f86488b.get(i11));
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
        final /* synthetic */ List f86489a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f86490b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.l f86491c;

        public e(List list, Context context, z30.l lVar) {
            this.f86489a = list;
            this.f86490b = context;
            this.f86491c = lVar;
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
            ra0.x0 x0Var = (ra0.x0) this.f86489a.get(i11);
            interfaceC3901q.Y(1834220584);
            String strB = null;
            if (x0Var instanceof AccountNavItem) {
                interfaceC3901q.Y(1834283110);
                m.Companion companion = o4.m.INSTANCE;
                boolean zX = interfaceC3901q.X(x0Var) | interfaceC3901q.G(this.f86490b) | interfaceC3901q.X(this.f86491c);
                Object objE = interfaceC3901q.E();
                if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new b(x0Var, this.f86491c, this.f86490b);
                    interfaceC3901q.w(objE);
                }
                o4.m mVarH = x3.h(e3.p(ee0.l0.l(companion, (z30.a) objE), l6.i.j(16), 0.0f, 2, null), 0.0f, 1, null);
                AccountNavItem accountNavItem = (AccountNavItem) x0Var;
                Integer icon = accountNavItem.getIcon();
                if (icon == null) {
                    interfaceC3901q.Y(1835200182);
                    interfaceC3901q.R();
                    cVar = null;
                } else {
                    interfaceC3901q.Y(1835200183);
                    z4.c cVarC = s5.d.c(icon.intValue(), interfaceC3901q, 0);
                    interfaceC3901q.R();
                    cVar = cVarC;
                }
                Integer title = accountNavItem.getTitle();
                if (title == null) {
                    interfaceC3901q.Y(1835281340);
                } else {
                    interfaceC3901q.Y(1835281341);
                    strB = s5.f.b(title.intValue(), interfaceC3901q, 0);
                }
                interfaceC3901q.R();
                sa0.k.b(mVarH, accountNavItem.getBadgeText(), accountNavItem.getInnerText(), cVar, strB, null, kotlin.jvm.internal.s.e(accountNavItem.getAction(), a.m.f64970a) ? ce0.a.s0() : ce0.a.u0(), interfaceC3901q, z4.c.f91912g << 9, 32);
                interfaceC3901q.R();
            } else if (x0Var instanceof AccountTitleItem) {
                interfaceC3901q.Y(1835637748);
                float f11 = 16;
                o4.m mVarR = e3.r(x3.h(o4.m.INSTANCE, 0.0f, 1, null), l6.i.j(f11), l6.i.j(32), l6.i.j(f11), 0.0f, 8, null);
                Integer title2 = ((AccountTitleItem) x0Var).getTitle();
                if (title2 == null) {
                    interfaceC3901q.Y(1835896380);
                } else {
                    interfaceC3901q.Y(1835896381);
                    strB = s5.f.b(title2.intValue(), interfaceC3901q, 0);
                }
                interfaceC3901q.R();
                if (strB == null) {
                    strB = "";
                }
                sa0.m.b(mVarR, strB, interfaceC3901q, 0, 0);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(1836009407);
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

    public static final void f(o4.m mVar, final C1876s1 navController, final List<? extends ra0.x0> privacyItems, final z30.l<? super ra0.a, l30.j0> onItemClick, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        kotlin.jvm.internal.s.i(navController, "navController");
        kotlin.jvm.internal.s.i(privacyItems, "privacyItems");
        kotlin.jvm.internal.s.i(onItemClick, "onItemClick");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(512805995);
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
            i13 |= interfaceC3901qJ.G(privacyItems) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(onItemClick) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((i13 & 1171) != 1170, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(512805995, i13, -1, "nl.kruidvat.customer.app.ui.account.misc.AccountPrivacySettingsScreen (AccountPrivacySettingsScreen.kt:40)");
            }
            final Context context = (Context) interfaceC3901qJ.Q(AndroidCompositionLocals_androidKt.d());
            l30.j0 j0Var = l30.j0.f45804a;
            Object objE = interfaceC3901qJ.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new a(null);
                interfaceC3901qJ.w(objE);
            }
            C3833g1.f(j0Var, (z30.p) objE, interfaceC3901qJ, 6);
            interfaceC3901q2 = interfaceC3901qJ;
            C3238b7.f(mVar4, h4.m.e(412553519, true, new z30.p() { // from class: xa0.t
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return y.g(navController, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901qJ, 54), null, null, null, 0, ce0.a.c(), 0L, null, h4.m.e(1413219322, true, new z30.q() { // from class: xa0.u
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return y.i(privacyItems, context, onItemClick, (h3) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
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
            interfaceC3878m4M.a(new z30.p() { // from class: xa0.v
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return y.k(mVar3, navController, privacyItems, onItemClick, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g(final C1876s1 c1876s1, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(412553519, i11, -1, "nl.kruidvat.customer.app.ui.account.misc.AccountPrivacySettingsScreen.<anonymous> (AccountPrivacySettingsScreen.kt:50)");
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
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_privacy_settings, interfaceC3901q, 6);
            long jU0 = ce0.a.u0();
            boolean zG = interfaceC3901q.G(c1876s1);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: xa0.w
                    @Override // z30.a
                    public final Object invoke() {
                        return y.h(c1876s1);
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
    public static final l30.j0 i(final List list, final Context context, final z30.l lVar, h3 innerPadding, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(innerPadding, "innerPadding");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(innerPadding) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1413219322, i12, -1, "nl.kruidvat.customer.app.ui.account.misc.AccountPrivacySettingsScreen.<anonymous> (AccountPrivacySettingsScreen.kt:64)");
            }
            o4.m mVarL = e3.l(o4.m.INSTANCE, innerPadding);
            boolean zG = interfaceC3901q.G(list) | interfaceC3901q.G(context) | interfaceC3901q.X(lVar);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: xa0.x
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return y.j(list, context, lVar, (v2.r0) obj);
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
    public static final l30.j0 j(List list, Context context, z30.l lVar, v2.r0 LazyColumn) {
        kotlin.jvm.internal.s.i(LazyColumn, "$this$LazyColumn");
        LazyColumn.c(list.size(), null, new d(c.f86486a, list), h4.m.c(802480018, true, new e(list, context, lVar)));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k(o4.m mVar, C1876s1 c1876s1, List list, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        f(mVar, c1876s1, list, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
