package ac0;

import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfDigitalSavings;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import f70.o0;
import kotlin.C3423nc;
import kotlin.C3430o4;
import kotlin.C3493s7;
import kotlin.C3503t2;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.EnumC3523u7;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import kotlin.lf;
import l30.j0;
import l30.v;
import l6.x;
import n2.v2;
import n5.g;
import o4.e;
import o4.m;
import t2.e3;
import t2.f0;
import t2.i0;
import t2.j;
import t2.x3;
import t2.x4;
import t2.y;
import x5.TextStyle;
import z30.p;
import z30.q;

/* JADX INFO: compiled from: DigitalSavingsAboutDialog.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a7\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lo4/m;", "modifier", "", "showDialog", "Lcom/ovolab/aswgandalf/model/GandalfDigitalSavings;", "info", "Lkotlin/Function0;", "Ll30/j0;", "onDismissRequest", "f", "(Lo4/m;ZLcom/ovolab/aswgandalf/model/GandalfDigitalSavings;Lz30/a;Lz3/q;II)V", "k", "(Lcom/ovolab/aswgandalf/model/GandalfDigitalSavings;Lz30/a;Lz3/q;I)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h {

    /* JADX INFO: compiled from: DigitalSavingsAboutDialog.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.digital_saving.about.DigitalSavingsAboutDialogKt$DigitalSavingsAboutDialog$1$1$1$1", f = "DigitalSavingsAboutDialog.kt", l = {68}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1569a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C3493s7 f1570b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f1571c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(C3493s7 c3493s7, z30.a<j0> aVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f1570b = c3493s7;
            this.f1571c = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f1570b, this.f1571c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f1569a;
            if (i11 == 0) {
                v.b(obj);
                C3493s7 c3493s7 = this.f1570b;
                this.f1569a = 1;
                if (c3493s7.o(this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            this.f1571c.invoke();
            return j0.f45804a;
        }
    }

    public static final void f(o4.m mVar, final boolean z11, final GandalfDigitalSavings info, final z30.a<j0> onDismissRequest, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        o4.m mVar3;
        s.i(info, "info");
        s.i(onDismissRequest, "onDismissRequest");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1154664700);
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
            i13 |= interfaceC3901qJ.b(z11) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(info) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(onDismissRequest) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((i13 & 1171) != 1170, i13 & 1)) {
            mVar3 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-1154664700, i13, -1, "nl.kruidvat.customer.app.ui.digital_saving.about.DigitalSavingsAboutDialog (DigitalSavingsAboutDialog.kt:48)");
            }
            if (z11) {
                interfaceC3901qJ.Y(-222799682);
                Object objE = interfaceC3901qJ.E();
                InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
                if (objE == companion.a()) {
                    objE = C3833g1.j(p30.i.f60821a, interfaceC3901qJ);
                    interfaceC3901qJ.w(objE);
                }
                final o0 o0Var = (o0) objE;
                Object objE2 = interfaceC3901qJ.E();
                if (objE2 == companion.a()) {
                    objE2 = new z30.l() { // from class: ac0.e
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(h.g((EnumC3523u7) obj));
                        }
                    };
                    interfaceC3901qJ.w(objE2);
                }
                final C3493s7 c3493s7T = C3430o4.T(true, (z30.l) objE2, interfaceC3901qJ, 54, 0);
                C3430o4.s(onDismissRequest, x4.i(mVar3), c3493s7T, 0.0f, false, b3.g.c(l6.i.j(10)), ce0.a.c(), 0L, 0.0f, 0L, null, null, null, h4.m.e(-1390680981, true, new q() { // from class: ac0.f
                    @Override // z30.q
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return h.h(info, o0Var, c3493s7T, onDismissRequest, (i0) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                    }
                }, interfaceC3901qJ, 54), interfaceC3901qJ, ((i13 >> 9) & 14) | 1572864, 3072, 8088);
                interfaceC3901q2 = interfaceC3901qJ;
            } else {
                interfaceC3901q2 = interfaceC3901qJ;
                interfaceC3901q2.Y(-224903714);
            }
            interfaceC3901q2.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            final o4.m mVar4 = mVar3;
            interfaceC3878m4M.a(new p() { // from class: ac0.g
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return h.j(mVar4, z11, info, onDismissRequest, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g(EnumC3523u7 it) {
        s.i(it, "it");
        return it != EnumC3523u7.PartiallyExpanded;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h(GandalfDigitalSavings gandalfDigitalSavings, final o0 o0Var, final C3493s7 c3493s7, final z30.a aVar, i0 ModalBottomSheet, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(ModalBottomSheet, "$this$ModalBottomSheet");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1390680981, i11, -1, "nl.kruidvat.customer.app.ui.digital_saving.about.DigitalSavingsAboutDialog.<anonymous> (DigitalSavingsAboutDialog.kt:63)");
            }
            boolean zG = interfaceC3901q.G(o0Var) | interfaceC3901q.X(c3493s7) | interfaceC3901q.X(aVar);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: ac0.c
                    @Override // z30.a
                    public final Object invoke() {
                        return h.i(o0Var, c3493s7, aVar);
                    }
                };
                interfaceC3901q.w(objE);
            }
            k(gandalfDigitalSavings, (z30.a) objE, interfaceC3901q, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(o0 o0Var, C3493s7 c3493s7, z30.a aVar) {
        f70.k.d(o0Var, null, null, new a(c3493s7, aVar, null), 3, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j(o4.m mVar, boolean z11, GandalfDigitalSavings gandalfDigitalSavings, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        f(mVar, z11, gandalfDigitalSavings, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    public static final void k(final GandalfDigitalSavings info, final z30.a<j0> onDismissRequest, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        s.i(info, "info");
        s.i(onDismissRequest, "onDismissRequest");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1032516890);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(info) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(onDismissRequest) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1032516890, i12, -1, "nl.kruidvat.customer.app.ui.digital_saving.about.DigitalSavingsAboutDialogContent (DigitalSavingsAboutDialog.kt:79)");
            }
            m.Companion companion = o4.m.INSTANCE;
            o4.m mVarF = x3.f(companion, 0.0f, 1, null);
            t2.j jVar = t2.j.f70622a;
            j.m mVarK = jVar.k();
            e.Companion companion2 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = f0.a(mVarK, companion2.k(), interfaceC3901qJ, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarF);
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
            t2.j0 j0Var = t2.j0.f70646a;
            o4.m mVarH = x3.h(companion, 0.0f, 1, null);
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion2.o(), false);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901qJ, mVarH);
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
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0I, companion3.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion3.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion3.c());
            C3970z5.g(interfaceC3901qC2, companion3.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion3.e());
            C3503t2.c(onDismissRequest, y.f70889a.j(companion, companion2.n()), false, null, null, null, b.f1551a.b(), interfaceC3901qJ, ((i12 >> 3) & 14) | 1572864, 60);
            interfaceC3901qJ.y();
            float f11 = 16;
            o4.m mVarR = e3.r(e3.p(v2.i(companion, v2.d(0, interfaceC3901qJ, 0, 1), false, null, false, 14, null), l6.i.j(f11), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, l6.i.j(f11), 7, null);
            InterfaceC2455v0 interfaceC2455v0A2 = f0.a(jVar.k(), companion2.k(), interfaceC3901qJ, 0);
            int iHashCode3 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901qJ.t();
            o4.m mVarE3 = o4.k.e(interfaceC3901qJ, mVarR);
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
            C3970z5.i(interfaceC3901qC3, interfaceC2455v0A2, companion3.d());
            C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion3.f());
            C3970z5.d(interfaceC3901qC3, Integer.valueOf(iHashCode3), companion3.c());
            C3970z5.g(interfaceC3901qC3, companion3.a());
            C3970z5.i(interfaceC3901qC3, mVarE3, companion3.e());
            String termsConditionsTitle = info.getTermsConditionsTitle();
            if (termsConditionsTitle == null) {
                termsConditionsTitle = "";
            }
            String str = termsConditionsTitle;
            interfaceC3901q2 = interfaceC3901qJ;
            C3423nc.o(str, x3.h(e3.p(companion, 0.0f, l6.i.j(f11), 1, null), 0.0f, 1, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(24), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(32), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q2, 48, 0, 131068);
            o4.m mVarH2 = x3.h(companion, 0.0f, 1, null);
            String termsConditionsContent = info.getTermsConditionsContent();
            if (termsConditionsContent == null) {
                termsConditionsContent = "";
            }
            lf.h(termsConditionsContent, mVarH2, new TextStyle(ce0.a.u0(), x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null), false, interfaceC3901q2, 48, 8);
            interfaceC3901q2.y();
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: ac0.d
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return h.l(info, onDismissRequest, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(GandalfDigitalSavings gandalfDigitalSavings, z30.a aVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        k(gandalfDigitalSavings, aVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }
}
