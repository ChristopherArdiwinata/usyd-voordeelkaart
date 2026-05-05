package sa0;

import com.adyen.threeds2.R;
import f70.o0;
import kc0.q2;
import kotlin.C3067k2;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import n5.g;
import o4.e;
import t2.e3;
import t2.f0;
import t2.j;
import z30.p;

/* JADX INFO: compiled from: AccountFooterItem.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\u001a?\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u0011²\u0006\u000e\u0010\f\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\u000e\u001a\u0004\u0018\u00010\r8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u000f\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0010\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "", "appVersion", "", "defaultShowInput", "Lkotlin/Function1;", "Ll30/j0;", "onCheckTestPage", "g", "(Lo4/m;Ljava/lang/String;ZLz30/l;Lz3/q;II)V", "", "clicksCount", "", "firstClickTimestamp", "showTestPagePopup", "password", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g {

    /* JADX INFO: compiled from: AccountFooterItem.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.account.common.AccountFooterItemKt$AccountFooterItem$1$1", f = "AccountFooterItem.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f67623a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f67624b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Integer> f67625c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Long> f67626d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC3848i2<Boolean> interfaceC3848i2, InterfaceC3848i2<Integer> interfaceC3848i22, InterfaceC3848i2<Long> interfaceC3848i23, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f67624b = interfaceC3848i2;
            this.f67625c = interfaceC3848i22;
            this.f67626d = interfaceC3848i23;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f67624b, this.f67625c, this.f67626d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f67623a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            if (g.t(this.f67624b)) {
                return j0.f45804a;
            }
            if (g.h(this.f67625c) == 1) {
                g.s(this.f67626d, kotlin.coroutines.jvm.internal.b.e(System.currentTimeMillis()));
            } else if (g.h(this.f67625c) >= 7) {
                Long lR = g.r(this.f67626d);
                if (lR == null) {
                    return j0.f45804a;
                }
                if (System.currentTimeMillis() - lR.longValue() < 3000) {
                    g.u(this.f67624b, true);
                } else {
                    g.q(this.f67625c, 1);
                }
            }
            return j0.f45804a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void g(o4.m r68, final java.lang.String r69, boolean r70, z30.l<? super java.lang.String, l30.j0> r71, kotlin.InterfaceC3901q r72, final int r73, final int r74) {
        /*
            Method dump skipped, instruction units count: 782
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sa0.g.g(o4.m, java.lang.String, boolean, z30.l, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int h(InterfaceC3848i2<Integer> interfaceC3848i2) {
        return interfaceC3848i2.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(InterfaceC3848i2 interfaceC3848i2) {
        q(interfaceC3848i2, h(interfaceC3848i2) + 1);
        return j0.f45804a;
    }

    private static final String j(InterfaceC3848i2<String> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void k(InterfaceC3848i2<String> interfaceC3848i2, String str) {
        interfaceC3848i2.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22, InterfaceC3848i2 interfaceC3848i23) {
        q(interfaceC3848i2, 0);
        k(interfaceC3848i22, "");
        u(interfaceC3848i23, false);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m(final z30.l lVar, final InterfaceC3848i2 interfaceC3848i2, o4.m modifier, z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(modifier) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 131) != 130, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-2052783601, i12, -1, "nl.kruidvat.customer.app.ui.account.common.AccountFooterItem.<anonymous> (AccountFooterItem.kt:113)");
            }
            float f11 = 16;
            j.f fVarR = t2.j.f70622a.r(l6.i.j(f11));
            o4.m mVarN = e3.n(modifier, l6.i.j(f11));
            e.Companion companion = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = f0.a(fVarR, companion.k(), interfaceC3901q, 6);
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
            String strJ = j(interfaceC3848i2);
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion3 = InterfaceC3901q.INSTANCE;
            if (objE == companion3.a()) {
                objE = new z30.l() { // from class: sa0.e
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return g.n(interfaceC3848i2, (String) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            q2.o(strJ, "Input", null, false, null, null, null, null, false, null, null, null, null, null, null, (z30.l) objE, null, interfaceC3901q, 24624, 196608, 98284);
            boolean z11 = j(interfaceC3848i2).length() > 0;
            String strB = s5.f.b(android.R.string.ok, interfaceC3901q, 6);
            float fJ = l6.i.j(32);
            o4.m mVarC = j0Var.c(o4.m.INSTANCE, companion.j());
            boolean zX = interfaceC3901q.X(lVar);
            Object objE2 = interfaceC3901q.E();
            if (zX || objE2 == companion3.a()) {
                objE2 = new z30.a() { // from class: sa0.f
                    @Override // z30.a
                    public final Object invoke() {
                        return g.o(lVar, interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            C3067k2.b(strB, mVarC, null, 0L, 0L, z11, fJ, 0.0f, (z30.a) objE2, interfaceC3901q, 1572864, 156);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n(InterfaceC3848i2 interfaceC3848i2, String it) {
        s.i(it, "it");
        k(interfaceC3848i2, it);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o(z30.l lVar, InterfaceC3848i2 interfaceC3848i2) {
        lVar.invoke(j(interfaceC3848i2));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(o4.m mVar, String str, boolean z11, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        g(mVar, str, z11, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(InterfaceC3848i2<Integer> interfaceC3848i2, int i11) {
        interfaceC3848i2.setValue(Integer.valueOf(i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Long r(InterfaceC3848i2<Long> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(InterfaceC3848i2<Long> interfaceC3848i2, Long l11) {
        interfaceC3848i2.setValue(l11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean t(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }
}
