package xd0;

import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyInformation;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import d90.b;
import f70.o0;
import i6.j;
import kotlin.C3007e2;
import kotlin.C3013e8;
import kotlin.C3423nc;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.eg;
import kotlin.rg;
import l30.j0;
import n2.v2;
import n5.g;
import o4.e;
import o4.m;
import t2.e3;
import t2.f0;
import t2.j;
import t2.x3;
import v4.r1;
import x5.TextStyle;

/* JADX INFO: compiled from: LoadingErrorScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u001a]\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001aE\u0010\u0014\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a1\u0010\u0016\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u001a²\u0006\u000e\u0010\u0018\u001a\u00020\t8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0019\u001a\u00020\t8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "", OTUXParamsKeys.OT_UX_TITLE, "subtitle", "Lz4/c;", "icon", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "", "isTracked", "showLogo", "Lkotlin/Function0;", "Ll30/j0;", "onRetry", "o", "(Lo4/m;Ljava/lang/String;Ljava/lang/String;Lz4/c;Lcom/ovolab/asw/consumer2/network/model/user/User;ZZLz30/a;Lz3/q;II)V", "Lkotlin/Function1;", "onShowExpandedCard", "onCardNumberCopied", "m", "(Lo4/m;Lcom/ovolab/asw/consumer2/network/model/user/User;Lz30/l;Lz30/a;Lz3/q;II)V", m20.a.f49006c, "(Lo4/m;Lz4/c;Ljava/lang/String;Ljava/lang/String;Lz3/q;II)V", "showExpandedCard", "showCopyConfirmationToast", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m {

    /* JADX INFO: compiled from: LoadingErrorScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.splash.LoadingErrorScreenKt$LoadingErrorScreen$2$1", f = "LoadingErrorScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f87220a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f87221b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(boolean z11, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f87221b = z11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f87221b, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f87220a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (this.f87221b) {
                d80.a.f23479a.e(new b.ErrorPage(null, null, null, 7, null));
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 A(boolean z11, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(239513668, i11, -1, "nl.kruidvat.customer.app.ui.splash.LoadingErrorScreen.<anonymous> (LoadingErrorScreen.kt:74)");
            }
            rg.h(null, 0L, z11, null, null, null, null, 0L, null, false, null, null, interfaceC3901q, 0, 0, 4091);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 B(final InterfaceC3848i2 interfaceC3848i2, t2.x KVScaffold, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(KVScaffold, "$this$KVScaffold");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(KVScaffold) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(861438891, i12, -1, "nl.kruidvat.customer.app.ui.splash.LoadingErrorScreen.<anonymous> (LoadingErrorScreen.kt:76)");
            }
            boolean zY = y(interfaceC3848i2);
            o4.m mVarH = x3.h(KVScaffold.j(o4.m.INSTANCE, o4.e.INSTANCE.m()), 0.0f, 1, null);
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: xd0.j
                    @Override // z30.a
                    public final Object invoke() {
                        return m.C(interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            eg.o(mVarH, zY, 0L, nl.kruidvat.voordeelkaart.R.string.clipboard_card_number_copied, null, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, (z30.a) objE, interfaceC3901q, 3072, 48, 2036);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 C(InterfaceC3848i2 interfaceC3848i2) {
        z(interfaceC3848i2, false);
        return j0.f45804a;
    }

    private static final void D(o4.m mVar, final z4.c cVar, final String str, final String str2, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-602288159);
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
            i13 |= (i11 & 64) == 0 ? interfaceC3901qJ.X(cVar) : interfaceC3901qJ.G(cVar) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.X(str) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.X(str2) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        int i15 = i13;
        if (interfaceC3901qJ.q((i15 & 1171) != 1170, i15 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-602288159, i15, -1, "nl.kruidvat.customer.app.ui.splash.LoadingErrorText (LoadingErrorScreen.kt:196)");
            }
            InterfaceC2455v0 interfaceC2455v0A = f0.a(t2.j.f70622a.r(l6.i.j(8)), o4.e.INSTANCE.g(), interfaceC3901qJ, 54);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVar4);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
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
            C3559x2.e(cVar, null, x3.r(o4.m.INSTANCE, l6.i.j(64)), ce0.a.B(), interfaceC3901qJ, ((i15 >> 3) & 14) | z4.c.f91912g | 3504, 0);
            interfaceC3901q2 = interfaceC3901qJ;
            long jG = l6.x.g(21);
            long jG2 = l6.x.g(24);
            b6.m mVarB = ce0.c.b();
            FontWeight fontWeight = new FontWeight(700);
            long jU0 = ce0.a.u0();
            j.Companion companion2 = i6.j.INSTANCE;
            o4.m mVar5 = mVar4;
            C3423nc.o(str, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(jU0, jG, fontWeight, null, null, mVarB, null, 0L, null, null, null, 0L, null, null, null, companion2.a(), 0, jG2, null, null, null, 0, 0, null, 16613336, null), interfaceC3901q2, (i15 >> 6) & 14, 0, 131070);
            C3423nc.o(str2, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, companion2.a(), 0, l6.x.g(20), null, null, null, 0, 0, null, 16613336, null), interfaceC3901q2, (i15 >> 9) & 14, 0, 131070);
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar5;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: xd0.c
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return m.E(mVar3, cVar, str, str2, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 E(o4.m mVar, z4.c cVar, String str, String str2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        D(mVar, cVar, str, str2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    private static final void m(o4.m mVar, final User user, final z30.l<? super String, j0> lVar, final z30.a<j0> aVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        z30.l<? super String, j0> lVar2;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        LoyaltyInformation loyaltyInformation;
        LoyaltyInformation loyaltyInformation2;
        String pointsBalance;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1037606507);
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
            i13 |= interfaceC3901qJ.G(user) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            lVar2 = lVar;
            i13 |= interfaceC3901qJ.G(lVar2) ? 256 : 128;
        } else {
            lVar2 = lVar;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(aVar) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((i13 & 1171) != 1170, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(1037606507, i13, -1, "nl.kruidvat.customer.app.ui.splash.LoadingErrorLoyaltyCard (LoadingErrorScreen.kt:159)");
            }
            float f11 = 16;
            o4.m mVarN = e3.n(mVar4, l6.i.j(f11));
            InterfaceC2455v0 interfaceC2455v0A = f0.a(t2.j.f70622a.r(l6.i.j(8)), o4.e.INSTANCE.k(), interfaceC3901qJ, 6);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarN);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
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
            long j11 = (user == null || (loyaltyInformation2 = user.getLoyaltyInformation()) == null || (pointsBalance = loyaltyInformation2.getPointsBalance()) == null) ? 0L : Long.parseLong(pointsBalance);
            String cardNumber = (user == null || (loyaltyInformation = user.getLoyaltyInformation()) == null) ? null : loyaltyInformation.getCardNumber();
            if (cardNumber == null) {
                cardNumber = "";
            }
            int i15 = i13 << 3;
            C3013e8.E(Long.valueOf(j11), cardNumber, null, null, false, true, false, true ^ (user != null ? kotlin.jvm.internal.s.e(user.getLoyalty(), Boolean.TRUE) : false), false, 0.0f, l6.i.j(f11), false, null, lVar2, aVar, null, interfaceC3901qJ, 199680, (i15 & 7168) | 390 | (i15 & 57344), 35668);
            interfaceC3901q2 = interfaceC3901qJ;
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.offline_loyalty_card_label, interfaceC3901qJ, 6), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, i6.j.INSTANCE.a(), 0, l6.x.g(20), null, null, null, 0, 0, null, 16613336, null), interfaceC3901q2, 0, 0, 131070);
            interfaceC3901q2.y();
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
            interfaceC3878m4M.a(new z30.p() { // from class: xd0.b
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return m.n(mVar3, user, lVar, aVar, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n(o4.m mVar, User user, z30.l lVar, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        m(mVar, user, lVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void o(o4.m r40, final java.lang.String r41, final java.lang.String r42, final z4.c r43, final com.ovolab.asw.consumer2.network.model.user.User r44, final boolean r45, boolean r46, z30.a<l30.j0> r47, kotlin.InterfaceC3901q r48, final int r49, final int r50) {
        /*
            Method dump skipped, instruction units count: 664
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xd0.m.o(o4.m, java.lang.String, java.lang.String, z4.c, com.ovolab.asw.consumer2.network.model.user.User, boolean, boolean, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p() {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q(boolean z11, z30.a aVar, User user, z4.c cVar, String str, String str2, final InterfaceC3848i2 interfaceC3848i2, final InterfaceC3848i2 interfaceC3848i22, t2.x KVScaffold, z30.l it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(KVScaffold, "$this$KVScaffold");
        kotlin.jvm.internal.s.i(it, "it");
        if (interfaceC3901q.q((i11 & 129) != 128, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1618112413, i11, -1, "nl.kruidvat.customer.app.ui.splash.LoadingErrorScreen.<anonymous> (LoadingErrorScreen.kt:87)");
            }
            e.Companion companion = o4.e.INSTANCE;
            e.b bVarG = companion.g();
            j.m mVarR = z11 ? t2.j.f70622a.r(l6.i.j(32)) : t2.j.f70622a.t(l6.i.j(32), companion.i());
            m.Companion companion2 = o4.m.INSTANCE;
            o4.m mVarF = x3.f(companion2, 0.0f, 1, null);
            InterfaceC2455v0 interfaceC2455v0A = f0.a(mVarR, bVarG, interfaceC3901q, 48);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarF);
            g.Companion companion3 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion3.b();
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
            t2.j0 j0Var = t2.j0.f70646a;
            j.f fVarR = t2.j.f70622a.r(l6.i.j(32));
            o4.m mVarI = v2.i(j0Var.a(x3.h(companion2, 0.0f, 1, null), 1.0f, false), v2.d(0, interfaceC3901q, 0, 1), false, null, false, 14, null);
            InterfaceC2455v0 interfaceC2455v0A2 = f0.a(fVarR, companion.k(), interfaceC3901q, 6);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901q, mVarI);
            z30.a<n5.g> aVarB2 = companion3.b();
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
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0A2, companion3.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion3.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion3.c());
            C3970z5.g(interfaceC3901qC2, companion3.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion3.e());
            if (z11) {
                interfaceC3901q.Y(-474279366);
                Object objE = interfaceC3901q.E();
                InterfaceC3901q.Companion companion4 = InterfaceC3901q.INSTANCE;
                if (objE == companion4.a()) {
                    objE = new z30.l() { // from class: xd0.k
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return m.r(interfaceC3848i2, (String) obj);
                        }
                    };
                    interfaceC3901q.w(objE);
                }
                z30.l lVar = (z30.l) objE;
                Object objE2 = interfaceC3901q.E();
                if (objE2 == companion4.a()) {
                    objE2 = new z30.a() { // from class: xd0.l
                        @Override // z30.a
                        public final Object invoke() {
                            return m.s(interfaceC3848i22);
                        }
                    };
                    interfaceC3901q.w(objE2);
                }
                m(null, user, lVar, (z30.a) objE2, interfaceC3901q, 3456, 1);
            } else {
                interfaceC3901q.Y(-478513935);
            }
            interfaceC3901q.R();
            float f11 = 16;
            D(e3.p(companion2, l6.i.j(f11), 0.0f, 2, null), cVar, str, str2, interfaceC3901q, (z4.c.f91912g << 3) | 6, 0);
            interfaceC3901q.y();
            C3007e2.h(s5.f.b(nl.kruidvat.voordeelkaart.R.string.offline_action, interfaceC3901q, 6), new TextStyle(ce0.a.s(), l6.x.g(21), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null), e3.r(e3.p(companion2, l6.i.j(f11), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, l6.i.j(f11), 7, null), ce0.a.Y(), 0L, ce0.a.i(), 0.0f, r1.j(ce0.a.h()), false, null, null, null, false, 0.0f, 0.0f, 0.0f, null, 0, null, false, false, null, null, aVar, interfaceC3901q, 12782976, 0, 0, 8388432);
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
    public static final j0 r(InterfaceC3848i2 interfaceC3848i2, String it) {
        kotlin.jvm.internal.s.i(it, "it");
        x(interfaceC3848i2, true);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s(InterfaceC3848i2 interfaceC3848i2) {
        z(interfaceC3848i2, true);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t(InterfaceC3848i2 interfaceC3848i2) {
        x(interfaceC3848i2, false);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u(InterfaceC3848i2 interfaceC3848i2) {
        z(interfaceC3848i2, true);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 v(o4.m mVar, String str, String str2, z4.c cVar, User user, boolean z11, boolean z12, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        o(mVar, str, str2, cVar, user, z11, z12, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    private static final boolean w(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void x(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    private static final boolean y(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void z(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }
}
