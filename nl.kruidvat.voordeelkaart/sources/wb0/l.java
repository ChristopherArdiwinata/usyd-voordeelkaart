package wb0;

import b6.FontWeight;
import c80.AccessibleIconParams;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import d90.b;
import i6.j;
import kotlin.C3013e8;
import kotlin.C3027g2;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3833g1;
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
import n2.k1;
import n5.g;
import o4.e;
import o4.m;
import t2.a4;
import t2.e3;
import t2.j;
import t2.x3;
import x5.TextStyle;

/* JADX INFO: compiled from: RegistrationDoneScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a;\u0010\u0006\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001aq\u0010\u0010\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0003¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0014²\u0006\u000e\u0010\u0013\u001a\u00020\u00128\n@\nX\u008a\u008e\u0002"}, d2 = {"", "cardNumber", "Lkotlin/Function0;", "Ll30/j0;", "onContinue", "addCardToWallet", "j", "(Ljava/lang/String;Lz30/a;Lz30/a;Lz3/q;II)V", OTUXParamsKeys.OT_UX_TITLE, "Lz4/c;", "image", "subtitle", "Lv4/r1;", "background", OTUXParamsKeys.OT_UX_TEXT_COLOR, "onCardNumberCopied", "t", "(Ljava/lang/String;Ljava/lang/String;Lz4/c;Ljava/lang/String;JJLz30/a;Lz30/a;Lz30/a;Lz3/q;II)V", "", "showCopyConfirmationToast", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l {

    /* JADX INFO: compiled from: RegistrationDoneScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.credentials.registration.RegistrationDoneScreenKt$SignUpDoneScreen$2$1", f = "RegistrationDoneScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f83777a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f83778b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f83778b = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f83778b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f83777a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (this.f83778b != null) {
                d80.a.f23479a.e(new b.MemberCreateAccountPage(null, null, null, 7, null));
            } else {
                d80.a.f23479a.e(new b.NotMemberCreateAccountPage(null, null, null, 7, null));
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void j(final java.lang.String r31, z30.a<l30.j0> r32, z30.a<l30.j0> r33, kotlin.InterfaceC3901q r34, final int r35, final int r36) {
        /*
            Method dump skipped, instruction units count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wb0.l.j(java.lang.String, z30.a, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k() {
        return l30.j0.f45804a;
    }

    private static final boolean l(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void m(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n(final InterfaceC3848i2 interfaceC3848i2, t2.x KVScaffold, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(KVScaffold, "$this$KVScaffold");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(KVScaffold) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1623295597, i12, -1, "nl.kruidvat.customer.app.ui.credentials.registration.RegistrationDoneScreen.<anonymous> (RegistrationDoneScreen.kt:58)");
            }
            boolean zL = l(interfaceC3848i2);
            o4.m mVarH = x3.h(KVScaffold.j(o4.m.INSTANCE, o4.e.INSTANCE.m()), 0.0f, 1, null);
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: wb0.g
                    @Override // z30.a
                    public final Object invoke() {
                        return l.o(interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            eg.o(mVarH, zL, 0L, nl.kruidvat.voordeelkaart.R.string.clipboard_card_number_copied, null, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, (z30.a) objE, interfaceC3901q, 3072, 48, 2036);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o(InterfaceC3848i2 interfaceC3848i2) {
        m(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p(String str, z30.a aVar, z30.a aVar2, final InterfaceC3848i2 interfaceC3848i2, t2.x KVScaffold, z30.l it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(KVScaffold, "$this$KVScaffold");
        kotlin.jvm.internal.s.i(it, "it");
        if (interfaceC3901q.q((i11 & 129) != 128, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1497893535, i11, -1, "nl.kruidvat.customer.app.ui.credentials.registration.RegistrationDoneScreen.<anonymous> (RegistrationDoneScreen.kt:68)");
            }
            if (str != null) {
                interfaceC3901q.Y(963970225);
                String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.registration_done_club_title, interfaceC3901q, 6);
                String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.registration_done_club_subtitle, interfaceC3901q, 6);
                z4.c cVarC = s5.d.c(2131165323, interfaceC3901q, 6);
                long jJ0 = ce0.a.j0();
                long jU0 = ce0.a.u0();
                Object objE = interfaceC3901q.E();
                if (objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.a() { // from class: wb0.h
                        @Override // z30.a
                        public final Object invoke() {
                            return l.q(interfaceC3848i2);
                        }
                    };
                    interfaceC3901q.w(objE);
                }
                t(str, strB, cVarC, strB2, jJ0, jU0, (z30.a) objE, aVar, aVar2, interfaceC3901q, (z4.c.f91912g << 6) | 1794048, 0);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(964585668);
                String strB3 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.registration_done_nomember_title, interfaceC3901q, 6);
                String strB4 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.registration_done_nomember_subtitle, interfaceC3901q, 6);
                z4.c cVarC2 = s5.d.c(2131165782, interfaceC3901q, 6);
                long jG0 = ce0.a.g0();
                long jT0 = ce0.a.t0();
                Object objE2 = interfaceC3901q.E();
                if (objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new z30.a() { // from class: wb0.i
                        @Override // z30.a
                        public final Object invoke() {
                            return l.r(interfaceC3848i2);
                        }
                    };
                    interfaceC3901q.w(objE2);
                }
                t(null, strB3, cVarC2, strB4, jG0, jT0, (z30.a) objE2, aVar, null, interfaceC3901q, (z4.c.f91912g << 6) | 1794054, 256);
                interfaceC3901q.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q(InterfaceC3848i2 interfaceC3848i2) {
        m(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r(InterfaceC3848i2 interfaceC3848i2) {
        m(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s(String str, z30.a aVar, z30.a aVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        j(str, aVar, aVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    private static final void t(final String str, final String str2, final z4.c cVar, final String str3, final long j11, final long j12, final z30.a<l30.j0> aVar, z30.a<l30.j0> aVar2, z30.a<l30.j0> aVar3, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        long j13;
        z30.a<l30.j0> aVar4;
        final z30.a<l30.j0> aVar5;
        final z30.a<l30.j0> aVar6;
        z30.a<l30.j0> aVar7;
        z30.a<l30.j0> aVar8;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1256214451);
        if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.X(str) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.X(str2) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= (i11 & 512) == 0 ? interfaceC3901qJ.X(cVar) : interfaceC3901qJ.G(cVar) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.X(str3) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            j13 = j11;
            i13 |= interfaceC3901qJ.e(j13) ? 16384 : 8192;
        } else {
            j13 = j11;
        }
        if ((196608 & i11) == 0) {
            i13 |= interfaceC3901qJ.e(j12) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((1572864 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(aVar) ? 1048576 : 524288;
        }
        int i14 = i12 & 128;
        if (i14 != 0) {
            i13 |= 12582912;
            aVar4 = aVar2;
        } else {
            aVar4 = aVar2;
            if ((i11 & 12582912) == 0) {
                i13 |= interfaceC3901qJ.G(aVar4) ? 8388608 : 4194304;
            }
        }
        int i15 = i12 & 256;
        if (i15 != 0) {
            i13 |= 100663296;
        } else if ((i11 & 100663296) == 0) {
            i13 |= interfaceC3901qJ.G(aVar3) ? 67108864 : 33554432;
        }
        if (interfaceC3901qJ.q((i13 & 38347923) != 38347922, i13 & 1)) {
            if (i14 != 0) {
                Object objE = interfaceC3901qJ.E();
                if (objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.a() { // from class: wb0.j
                        @Override // z30.a
                        public final Object invoke() {
                            return l.u();
                        }
                    };
                    interfaceC3901qJ.w(objE);
                }
                aVar7 = (z30.a) objE;
            } else {
                aVar7 = aVar4;
            }
            z30.a<l30.j0> aVar9 = i15 != 0 ? null : aVar3;
            if (C3804c0.m()) {
                C3804c0.q(-1256214451, i13, -1, "nl.kruidvat.customer.app.ui.credentials.registration.SignUpDoneScreen (RegistrationDoneScreen.kt:106)");
            }
            l30.j0 j0Var = l30.j0.f45804a;
            boolean z11 = (i13 & 14) == 4;
            Object objE2 = interfaceC3901qJ.E();
            if (z11 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new a(str, null);
                interfaceC3901qJ.w(objE2);
            }
            C3833g1.f(j0Var, (z30.p) objE2, interfaceC3901qJ, 6);
            t2.j jVar = t2.j.f70622a;
            j.f fVarR = jVar.r(l6.i.j(8));
            m.Companion companion = o4.m.INSTANCE;
            int i16 = i13;
            o4.m mVarD = n2.j.d(x3.f(companion, 0.0f, 1, null), j13, null, 2, null);
            e.Companion companion2 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(fVarR, companion2.k(), interfaceC3901qJ, 6);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarD);
            g.Companion companion3 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion3.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
            C3970z5.g(interfaceC3901qC, companion3.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
            t2.j0 j0Var2 = t2.j0.f70646a;
            o4.m mVarE2 = t2.i0.e(j0Var2, companion, 1.0f, false, 2, null);
            InterfaceC2455v0 interfaceC2455v0A2 = t2.f0.a(jVar.k(), companion2.k(), interfaceC3901qJ, 0);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            o4.m mVarE3 = o4.k.e(interfaceC3901qJ, mVarE2);
            z30.a<n5.g> aVarB2 = companion3.b();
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
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0A2, companion3.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion3.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion3.c());
            C3970z5.g(interfaceC3901qC2, companion3.a());
            C3970z5.i(interfaceC3901qC2, mVarE3, companion3.e());
            a4.a(t2.i0.e(j0Var2, companion, 1.0f, false, 2, null), interfaceC3901qJ, 0);
            long jG = l6.x.g(30);
            long jG2 = l6.x.g(36);
            b6.m mVarB = ce0.c.b();
            FontWeight fontWeight = new FontWeight(700);
            j.Companion companion4 = i6.j.INSTANCE;
            float f11 = 16;
            C3423nc.o(str2, x3.h(e3.p(companion, l6.i.j(f11), 0.0f, 2, null), 0.0f, 1, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(j12, jG, fontWeight, null, null, mVarB, null, 0L, null, null, null, 0L, null, null, null, companion4.a(), 0, jG2, null, null, null, 0, 0, null, 16613336, null), interfaceC3901qJ, ((i16 >> 3) & 14) | 48, 0, 131068);
            int i17 = i16 >> 9;
            C3423nc.o(str3, x3.h(e3.p(companion, l6.i.j(f11), 0.0f, 2, null), 0.0f, 1, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(j12, k00.a.j(interfaceC3901qJ, 0) ? l6.x.g(16) : l6.x.g(21), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, companion4.a(), 0, l6.x.g(k00.a.j(interfaceC3901qJ, 0) ? 20 : 24), null, null, null, 0, 0, null, 16613336, null), interfaceC3901qJ, (i17 & 14) | 48, 0, 131068);
            k1.c(cVar, null, j0Var2.c(companion, companion2.g()), null, null, 0.0f, null, interfaceC3901qJ, z4.c.f91912g | 48 | ((i16 >> 6) & 14), R.styleable.AppCompatTheme_windowFixedHeightMajor);
            interfaceC3901qJ = interfaceC3901qJ;
            a4.a(t2.i0.e(j0Var2, companion, 1.0f, false, 2, null), interfaceC3901qJ, 0);
            interfaceC3901qJ.y();
            j.f fVarR2 = jVar.r(l6.i.j(f11));
            e.b bVarG = companion2.g();
            float f12 = 10;
            o4.m mVarO = e3.o(n2.j.c(companion, ce0.a.c0(), b3.g.e(l6.i.j(f12), l6.i.j(f12), 0.0f, 0.0f, 12, null)), l6.i.j(f11), l6.i.j(f11));
            InterfaceC2455v0 interfaceC2455v0A3 = t2.f0.a(fVarR2, bVarG, interfaceC3901qJ, 54);
            int iHashCode3 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901qJ.t();
            o4.m mVarE4 = o4.k.e(interfaceC3901qJ, mVarO);
            z30.a<n5.g> aVarB3 = companion3.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB3);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC3 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC3, interfaceC2455v0A3, companion3.d());
            C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion3.f());
            C3970z5.d(interfaceC3901qC3, Integer.valueOf(iHashCode3), companion3.c());
            C3970z5.g(interfaceC3901qC3, companion3.a());
            C3970z5.i(interfaceC3901qC3, mVarE4, companion3.e());
            if (str == null) {
                interfaceC3901qJ.Y(-1617549343);
                interfaceC3901qJ.R();
                aVar8 = aVar9;
            } else {
                interfaceC3901qJ.Y(-1617549342);
                aVar8 = aVar9;
                C3013e8.B(str, l6.i.j(80), aVar8, aVar, interfaceC3901qJ, ((i16 >> 18) & 896) | 48 | (i17 & 7168), 0);
                interfaceC3901qJ.R();
            }
            z30.a<l30.j0> aVar10 = aVar7;
            C3027g2.b(s5.f.b(nl.kruidvat.voordeelkaart.R.string.registration_done_action, interfaceC3901qJ, 6), x3.h(companion, 0.0f, 1, null), null, false, new AccessibleIconParams(nl.kruidvat.voordeelkaart.R.drawable.ic_chevron_right_brand, null, null, null, 14, null), false, 0.0f, 0.0f, 0.0f, aVar10, interfaceC3901qJ, (1879048192 & (i16 << 6)) | 48, 492);
            interfaceC3901qJ.y();
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            aVar5 = aVar8;
            aVar6 = aVar10;
        } else {
            interfaceC3901qJ.N();
            aVar5 = aVar3;
            aVar6 = aVar4;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: wb0.k
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return l.v(str, str2, cVar, str3, j11, j12, aVar, aVar6, aVar5, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v(String str, String str2, z4.c cVar, String str3, long j11, long j12, z30.a aVar, z30.a aVar2, z30.a aVar3, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        t(str, str2, cVar, str3, j11, j12, aVar, aVar2, aVar3, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
