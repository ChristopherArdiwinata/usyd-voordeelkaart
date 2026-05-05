package cb0;

import b3.RoundedCornerShape;
import b6.FontWeight;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import d90.b;
import f70.o0;
import kotlin.C3232b1;
import kotlin.C3423nc;
import kotlin.C3571y0;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import n2.k1;
import n5.g;
import o4.e;
import o4.m;
import t2.e3;
import t2.q3;
import t2.t3;
import t2.u3;
import t2.x3;
import x5.TextStyle;

/* JADX INFO: compiled from: BabyClubJoinActiveScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001aI\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\f\u0010\r\u001a)\u0010\u0010\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lo4/m;", "modifier", "Lz4/c;", "image", "", OTUXParamsKeys.OT_UX_TITLE, "content", "", "showBabyClubBox", "Lkotlin/Function0;", "Ll30/j0;", "onNavigateToMyKVPage", "g", "(Lo4/m;Lz4/c;Ljava/lang/String;Ljava/lang/String;ZLz30/a;Lz3/q;II)V", "text", "endImage", "d", "(Lo4/m;Ljava/lang/String;Lz4/c;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {

    /* JADX INFO: compiled from: BabyClubJoinActiveScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.babyclub.join.BabyClubJoinActiveScreenKt$BabyClubJoinActiveScreen$1$1", f = "BabyClubJoinActiveScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f12627a;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f12627a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            d80.a.f23479a.e(new b.BabyClubPage("Baby Club confirmation", null, null, null, 14, null));
            return j0.f45804a;
        }
    }

    public static final void d(o4.m mVar, final String text, final z4.c endImage, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        final o4.m mVar3;
        kotlin.jvm.internal.s.i(text, "text");
        kotlin.jvm.internal.s.i(endImage, "endImage");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(534998554);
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
            i13 |= interfaceC3901qJ.X(text) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= (i11 & 512) == 0 ? interfaceC3901qJ.X(endImage) : interfaceC3901qJ.G(endImage) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(534998554, i13, -1, "nl.kruidvat.customer.app.ui.babyclub.join.BabyClubBoxComposable (BabyClubJoinActiveScreen.kt:131)");
            }
            e.Companion companion = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVar4);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.y yVar = t2.y.f70889a;
            m.Companion companion3 = o4.m.INSTANCE;
            o4.m mVarH = x3.h(companion3, 0.0f, 1, null);
            RoundedCornerShape roundedCornerShapeC = b3.g.c(l6.i.j(12));
            C3571y0 c3571y0 = C3571y0.f79730a;
            float fJ = l6.i.j(4);
            int i15 = C3571y0.f79731b;
            o4.m mVar5 = mVar4;
            C3232b1.b(mVarH, roundedCornerShapeC, c3571y0.b(ce0.a.c0(), 0L, 0L, 0L, interfaceC3901qJ, (i15 << 12) | 6, 14), c3571y0.c(fJ, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, interfaceC3901qJ, (i15 << 18) | 6, 62), null, h4.m.e(1228567314, true, new z30.q() { // from class: cb0.b
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return d.e(text, endImage, (t2.i0) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901qJ, 196614, 16);
            interfaceC3901qJ = interfaceC3901qJ;
            k1.c(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_speech, interfaceC3901qJ, 6), "speech", o4.t.a(s4.t.a(yVar.j(companion3, companion.n()), 70.0f), 2.0f), null, null, 0.0f, null, interfaceC3901qJ, z4.c.f91912g | 48, R.styleable.AppCompatTheme_windowFixedHeightMajor);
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
            interfaceC3878m4M.a(new z30.p() { // from class: cb0.c
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return d.f(mVar3, text, endImage, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(String str, z4.c cVar, t2.i0 Card, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(Card, "$this$Card");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1228567314, i11, -1, "nl.kruidvat.customer.app.ui.babyclub.join.BabyClubBoxComposable.<anonymous>.<anonymous> (BabyClubJoinActiveScreen.kt:141)");
            }
            m.Companion companion = o4.m.INSTANCE;
            float f11 = 16;
            o4.m mVarN = e3.n(companion, l6.i.j(f11));
            InterfaceC2455v0 interfaceC2455v0B = q3.b(t2.j.f70622a.j(), o4.e.INSTANCE.i(), interfaceC3901q, 48);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            C3423nc.o(str, e3.r(t3.e(u3.f70811a, companion, 1.0f, false, 2, null), 0.0f, 0.0f, l6.i.j(f11), 0.0f, 11, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), FontWeight.INSTANCE.k(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131068);
            k1.c(cVar, "baby club box", x3.r(companion, l6.i.j(80)), null, null, 0.0f, null, interfaceC3901q, z4.c.f91912g | 432, R.styleable.AppCompatTheme_windowFixedHeightMajor);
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
    public static final j0 f(o4.m mVar, String str, z4.c cVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        d(mVar, str, cVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void g(o4.m r101, final z4.c r102, final java.lang.String r103, final java.lang.String r104, boolean r105, final z30.a<l30.j0> r106, kotlin.InterfaceC3901q r107, final int r108, final int r109) {
        /*
            Method dump skipped, instruction units count: 1057
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cb0.d.g(o4.m, z4.c, java.lang.String, java.lang.String, boolean, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h(o4.m mVar, z4.c cVar, String str, String str2, boolean z11, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        g(mVar, cVar, str, str2, z11, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
