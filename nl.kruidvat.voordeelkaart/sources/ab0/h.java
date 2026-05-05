package ab0;

import b6.FontWeight;
import com.adyen.checkout.components.core.paymentmethod.EContextPaymentMethod;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import f70.o0;
import kotlin.C3007e2;
import kotlin.C3423nc;
import kotlin.C3430o4;
import kotlin.C3493s7;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.EnumC3523u7;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.a9;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import l6.x;
import n5.g;
import nl.kruidvat.customer.utils.g0;
import o4.e;
import o4.m;
import t2.a4;
import t2.e3;
import t2.f0;
import t2.i0;
import t2.j;
import t2.x3;
import x5.TextStyle;
import z30.p;
import z30.r;

/* JADX INFO: compiled from: BabyClubInfoSheet.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001aC\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010²\u0006\f\u0010\u000f\u001a\u00020\u000e8\nX\u008a\u0084\u0002²\u0006\f\u0010\u000f\u001a\u00020\u000e8\nX\u008a\u0084\u0002"}, d2 = {"", "fieldName", "Lkotlin/Function0;", "Ll30/j0;", "onDismiss", "k", "(Ljava/lang/String;Lz30/a;Lz3/q;I)V", "Lo4/m;", "modifier", OTUXParamsKeys.OT_UX_TITLE, "content", "buttonText", "g", "(Lo4/m;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lz30/a;Lz3/q;II)V", "", "isHuawei", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h {

    /* JADX INFO: compiled from: BabyClubInfoSheet.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.babyclub.BabyClubInfoSheetKt$BabyClubInfoSheet$1$1", f = "BabyClubInfoSheet.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1387a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f1388b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Integer> f1389c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Integer> f1390d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Integer> f1391e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, InterfaceC3848i2<Integer> interfaceC3848i2, InterfaceC3848i2<Integer> interfaceC3848i22, InterfaceC3848i2<Integer> interfaceC3848i23, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f1388b = str;
            this.f1389c = interfaceC3848i2;
            this.f1390d = interfaceC3848i22;
            this.f1391e = interfaceC3848i23;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f1388b, this.f1389c, this.f1390d, this.f1391e, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f1387a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            if (s.e(this.f1388b, EContextPaymentMethod.FIRST_NAME)) {
                this.f1389c.setValue(kotlin.coroutines.jvm.internal.b.d(nl.kruidvat.voordeelkaart.R.string.enrollment_baby_info_title));
                this.f1390d.setValue(kotlin.coroutines.jvm.internal.b.d(nl.kruidvat.voordeelkaart.R.string.enrollment_baby_name_info_content));
                this.f1391e.setValue(kotlin.coroutines.jvm.internal.b.d(nl.kruidvat.voordeelkaart.R.string.enrollment_baby_info_button));
            } else {
                this.f1389c.setValue(kotlin.coroutines.jvm.internal.b.d(nl.kruidvat.voordeelkaart.R.string.enrollment_baby_info_title));
                this.f1390d.setValue(kotlin.coroutines.jvm.internal.b.d(nl.kruidvat.voordeelkaart.R.string.enrollment_baby_date_info_content));
                this.f1391e.setValue(kotlin.coroutines.jvm.internal.b.d(nl.kruidvat.voordeelkaart.R.string.enrollment_baby_info_button));
            }
            return j0.f45804a;
        }
    }

    private static final void g(o4.m mVar, final String str, final String str2, final String str3, final z30.a<j0> aVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        final o4.m mVar3;
        m.Companion companion;
        m.Companion companion2;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1963730460);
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
            i13 |= interfaceC3901qJ.X(str) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.X(str2) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.X(str3) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i13 |= interfaceC3901qJ.G(aVar) ? 16384 : 8192;
        }
        if (interfaceC3901qJ.q((i13 & 9363) != 9362, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(1963730460, i13, -1, "nl.kruidvat.customer.app.ui.babyclub.BabyClubInfoScreen (BabyClubInfoSheet.kt:107)");
            }
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion3 = InterfaceC3901q.INSTANCE;
            if (objE == companion3.a()) {
                objE = C3886n5.e(Boolean.valueOf(g0.a()), null, 2, null);
                interfaceC3901qJ.w(objE);
            }
            InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
            t2.j jVar = t2.j.f70622a;
            j.m mVarK = jVar.k();
            e.Companion companion4 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = f0.a(mVarK, companion4.k(), interfaceC3901qJ, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVar4);
            g.Companion companion5 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion5.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion5.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion5.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion5.c());
            C3970z5.g(interfaceC3901qC, companion5.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion5.e());
            t2.j0 j0Var = t2.j0.f70646a;
            m.Companion companion6 = o4.m.INSTANCE;
            o4.m mVarH = x3.h(n2.j.d(companion6, ce0.a.c(), null, 2, null), 0.0f, 1, null);
            if (h(interfaceC3848i2)) {
                mVarH = i0.e(j0Var, mVarH, 1.2f, false, 2, null);
            }
            InterfaceC2455v0 interfaceC2455v0A2 = f0.a(jVar.k(), companion4.k(), interfaceC3901qJ, 0);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901qJ, mVarH);
            z30.a<n5.g> aVarB2 = companion5.b();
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
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0A2, companion5.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion5.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion5.c());
            C3970z5.g(interfaceC3901qC2, companion5.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion5.e());
            long jG = x.g(21);
            long jG2 = x.g(24);
            b6.m mVarA = ce0.c.a();
            FontWeight.Companion companion7 = FontWeight.INSTANCE;
            o4.m mVar5 = mVar4;
            int i15 = i13;
            C3423nc.o(str, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), jG, companion7.k(), null, null, mVarA, null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, (i13 >> 3) & 14, 0, 131070);
            interfaceC3901qJ = interfaceC3901qJ;
            if (str2 == null) {
                interfaceC3901qJ.Y(2040180558);
                interfaceC3901qJ.R();
                companion = companion6;
            } else {
                interfaceC3901qJ.Y(2040180559);
                companion = companion6;
                C3423nc.o(str2, e3.r(companion6, 0.0f, 0.0f, 0.0f, l6.i.j(16), 7, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(16), companion7.h(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, ((i15 >> 6) & 14) | 48, 0, 131068);
                interfaceC3901qJ = interfaceC3901qJ;
                j0 j0Var2 = j0.f45804a;
                interfaceC3901qJ.R();
            }
            if (str3 == null) {
                interfaceC3901qJ.Y(2040663879);
                interfaceC3901qJ.R();
                companion2 = companion;
            } else {
                interfaceC3901qJ.Y(2040663880);
                m.Companion companion8 = companion;
                float f11 = 16;
                o4.m mVarR = e3.r(x3.h(companion8, 0.0f, 1, null), l6.i.j(f11), 0.0f, l6.i.j(f11), l6.i.j(f11), 2, null);
                float fJ = l6.i.j(1);
                long jY = ce0.a.Y();
                TextStyle textStyle = new TextStyle(ce0.a.u0(), x.g(21), companion7.b(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(24), null, null, null, 0, 0, null, 16646104, null);
                long jU0 = ce0.a.u0();
                boolean z11 = (i15 & 57344) == 16384;
                Object objE2 = interfaceC3901qJ.E();
                if (z11 || objE2 == companion3.a()) {
                    objE2 = new z30.a() { // from class: ab0.f
                        @Override // z30.a
                        public final Object invoke() {
                            return h.i(aVar);
                        }
                    };
                    interfaceC3901qJ.w(objE2);
                }
                InterfaceC3901q interfaceC3901q2 = interfaceC3901qJ;
                companion2 = companion8;
                C3007e2.h(str3, textStyle, mVarR, jY, 0L, jU0, fJ, null, false, null, null, null, false, 0.0f, 0.0f, 0.0f, null, 0, null, false, false, null, null, (z30.a) objE2, interfaceC3901q2, ((i15 >> 9) & 14) | 1772544, 0, 0, 8388496);
                interfaceC3901qJ = interfaceC3901q2;
                j0 j0Var3 = j0.f45804a;
                interfaceC3901qJ.R();
            }
            if (h(interfaceC3848i2)) {
                interfaceC3901qJ.Y(2041442538);
                a4.a(i0.e(j0Var, companion2, 0.8f, false, 2, null), interfaceC3901qJ, 0);
            } else {
                interfaceC3901qJ.Y(2035745234);
            }
            interfaceC3901qJ.R();
            interfaceC3901qJ.y();
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar5;
        } else {
            interfaceC3901qJ.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: ab0.g
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return h.j(mVar3, str, str2, str3, aVar, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean h(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(z30.a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j(o4.m mVar, String str, String str2, String str3, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        g(mVar, str, str2, str3, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    public static final void k(final String fieldName, z30.a<j0> aVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        final InterfaceC3848i2 interfaceC3848i2;
        Object aVar2;
        final InterfaceC3848i2 interfaceC3848i22;
        final InterfaceC3848i2 interfaceC3848i23;
        final z30.a<j0> onDismiss = aVar;
        s.i(fieldName, "fieldName");
        s.i(onDismiss, "onDismiss");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(855556748);
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901qJ.X(fieldName) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(onDismiss) ? 32 : 16;
        }
        int i13 = i12;
        if (interfaceC3901qJ.q((i13 & 19) != 18, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(855556748, i13, -1, "nl.kruidvat.customer.app.ui.babyclub.BabyClubInfoSheet (BabyClubInfoSheet.kt:42)");
            }
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = new z30.l() { // from class: ab0.b
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(h.l((EnumC3523u7) obj));
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            C3493s7 c3493s7T = C3430o4.T(true, (z30.l) objE, interfaceC3901qJ, 54, 0);
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == companion.a()) {
                objE2 = C3886n5.e(null, null, 2, null);
                interfaceC3901qJ.w(objE2);
            }
            InterfaceC3848i2 interfaceC3848i24 = (InterfaceC3848i2) objE2;
            Object objE3 = interfaceC3901qJ.E();
            if (objE3 == companion.a()) {
                objE3 = C3886n5.e(null, null, 2, null);
                interfaceC3901qJ.w(objE3);
            }
            InterfaceC3848i2 interfaceC3848i25 = (InterfaceC3848i2) objE3;
            Object objE4 = interfaceC3901qJ.E();
            if (objE4 == companion.a()) {
                objE4 = C3886n5.e(null, null, 2, null);
                interfaceC3901qJ.w(objE4);
            }
            InterfaceC3848i2 interfaceC3848i26 = (InterfaceC3848i2) objE4;
            Object objE5 = interfaceC3901qJ.E();
            if (objE5 == companion.a()) {
                objE5 = C3886n5.e(Boolean.valueOf(g0.a()), null, 2, null);
                interfaceC3901qJ.w(objE5);
            }
            final InterfaceC3848i2 interfaceC3848i27 = (InterfaceC3848i2) objE5;
            j0 j0Var = j0.f45804a;
            boolean z11 = (i13 & 14) == 4;
            Object objE6 = interfaceC3901qJ.E();
            if (z11 || objE6 == companion.a()) {
                interfaceC3848i2 = interfaceC3848i24;
                interfaceC3848i22 = interfaceC3848i25;
                interfaceC3848i23 = interfaceC3848i26;
                aVar2 = new a(fieldName, interfaceC3848i2, interfaceC3848i22, interfaceC3848i23, null);
                interfaceC3901qJ.w(aVar2);
            } else {
                interfaceC3848i2 = interfaceC3848i24;
                aVar2 = objE6;
                interfaceC3848i22 = interfaceC3848i25;
                interfaceC3848i23 = interfaceC3848i26;
            }
            C3833g1.f(j0Var, (p) aVar2, interfaceC3901qJ, 6);
            interfaceC3901q2 = interfaceC3901qJ;
            a9.p(x3.h(o4.m.INSTANCE, 0.0f, 1, null), c3493s7T, s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_close_icon, interfaceC3901qJ, 6), null, 0L, 0L, null, null, 0L, 0.0f, true, 0.0f, false, null, null, aVar, null, null, null, null, h4.m.e(2115873684, true, new r() { // from class: ab0.c
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return h.n(interfaceC3848i2, interfaceC3848i22, interfaceC3848i23, interfaceC3848i27, (o4.m) obj, (z30.a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901q2, (z4.c.f91912g << 6) | 6, ((i13 << 12) & 458752) | 6, 6, 1014776);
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
            interfaceC3878m4M.a(new p() { // from class: ab0.d
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return h.p(fieldName, onDismiss, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(EnumC3523u7 it) {
        s.i(it, "it");
        return it != EnumC3523u7.PartiallyExpanded;
    }

    private static final boolean m(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n(InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22, InterfaceC3848i2 interfaceC3848i23, InterfaceC3848i2 interfaceC3848i24, o4.m modifier, final z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        String strB;
        String strB2;
        s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(modifier) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901q.G(aVar) ? 32 : 16;
        }
        int i13 = i12;
        if (interfaceC3901q.q((i13 & 147) != 146, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(2115873684, i13, -1, "nl.kruidvat.customer.app.ui.babyclub.BabyClubInfoSheet.<anonymous> (BabyClubInfoSheet.kt:88)");
            }
            float f11 = 16;
            o4.m mVarR = e3.r(modifier, l6.i.j(f11), 0.0f, l6.i.j(f11), 0.0f, 10, null);
            String strB3 = null;
            if (m(interfaceC3848i24)) {
                mVarR = x3.f(mVarR, 0.0f, 1, null);
            }
            Integer num = (Integer) interfaceC3848i2.getValue();
            if (num == null) {
                interfaceC3901q.Y(1053116046);
                interfaceC3901q.R();
                strB = null;
            } else {
                interfaceC3901q.Y(1053116047);
                strB = s5.f.b(num.intValue(), interfaceC3901q, 0);
                interfaceC3901q.R();
            }
            if (strB == null) {
                strB = "";
            }
            Integer num2 = (Integer) interfaceC3848i22.getValue();
            if (num2 == null) {
                interfaceC3901q.Y(1053191438);
                interfaceC3901q.R();
                strB2 = null;
            } else {
                interfaceC3901q.Y(1053191439);
                strB2 = s5.f.b(num2.intValue(), interfaceC3901q, 0);
                interfaceC3901q.R();
            }
            if (strB2 == null) {
                strB2 = "";
            }
            Integer num3 = (Integer) interfaceC3848i23.getValue();
            if (num3 == null) {
                interfaceC3901q.Y(1053272782);
            } else {
                interfaceC3901q.Y(1053272783);
                strB3 = s5.f.b(num3.intValue(), interfaceC3901q, 0);
            }
            interfaceC3901q.R();
            String str = strB3 == null ? "" : strB3;
            boolean z11 = (i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32;
            Object objE = interfaceC3901q.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: ab0.e
                    @Override // z30.a
                    public final Object invoke() {
                        return h.o(aVar);
                    }
                };
                interfaceC3901q.w(objE);
            }
            g(mVarR, strB, strB2, str, (z30.a) objE, interfaceC3901q, 0, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o(z30.a aVar) {
        if (aVar != null) {
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(String str, z30.a aVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        k(str, aVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }
}
