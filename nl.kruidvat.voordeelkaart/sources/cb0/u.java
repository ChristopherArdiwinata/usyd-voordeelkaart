package cb0;

import cb0.u;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import f70.o0;
import kc0.FormStepUIState;
import kc0.a1;
import kotlin.C3042h7;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3905q3;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import l4.SnapshotStateMap;
import t2.x3;

/* JADX INFO: compiled from: BabyClubJoinPregnancyScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a=\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\f²\u0006\f\u0010\u000b\u001a\u00020\n8\nX\u008a\u0084\u0002"}, d2 = {"Lo4/m;", "modifier", "Lkc0/a1;", "formStepUseCase", "Lkotlin/Function0;", "Ll30/j0;", "onSubmitted", "onError", "b", "(Lo4/m;Lkc0/a1;Lz30/a;Lz30/a;Lz3/q;II)V", "Lkc0/y0;", "state", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class u {

    /* JADX INFO: compiled from: BabyClubJoinPregnancyScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.babyclub.join.BabyClubJoinPregnancyScreenKt$BabyClubJoinPregnancyScreen$1$1", f = "BabyClubJoinPregnancyScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f12715a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a1 f12716b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<FormStepUIState> f12717c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f12718d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f12719e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(a1 a1Var, InterfaceC3928t5<FormStepUIState> interfaceC3928t5, z30.a<j0> aVar, z30.a<j0> aVar2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f12716b = a1Var;
            this.f12717c = interfaceC3928t5;
            this.f12718d = aVar;
            this.f12719e = aVar2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 l(z30.a aVar, z30.a aVar2, boolean z11) {
            if (z11) {
                aVar.invoke();
            } else {
                aVar2.invoke();
            }
            return j0.f45804a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f12716b, this.f12717c, this.f12718d, this.f12719e, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f12715a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            SnapshotStateMap<String, Object> snapshotStateMapK = u.c(this.f12717c).k();
            if (snapshotStateMapK != null && !snapshotStateMapK.isEmpty()) {
                a1 a1Var = this.f12716b;
                final z30.a<j0> aVar = this.f12718d;
                final z30.a<j0> aVar2 = this.f12719e;
                a1Var.B(true, new z30.l() { // from class: cb0.t
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return u.a.l(aVar, aVar2, ((Boolean) obj2).booleanValue());
                    }
                });
            }
            return j0.f45804a;
        }
    }

    public static final void b(o4.m mVar, final a1 formStepUseCase, final z30.a<j0> onSubmitted, final z30.a<j0> onError, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        final o4.m mVar3;
        Object aVar;
        int i14;
        o4.m mVar4;
        int i15;
        kotlin.jvm.internal.s.i(formStepUseCase, "formStepUseCase");
        kotlin.jvm.internal.s.i(onSubmitted, "onSubmitted");
        kotlin.jvm.internal.s.i(onError, "onError");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1226557561);
        int i16 = i12 & 1;
        if (i16 != 0) {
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
            i13 |= interfaceC3901qJ.G(formStepUseCase) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(onSubmitted) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(onError) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((i13 & 1171) != 1170, i13 & 1)) {
            o4.m mVar5 = i16 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-1226557561, i13, -1, "nl.kruidvat.customer.app.ui.babyclub.join.BabyClubJoinPregnancyScreen (BabyClubJoinPregnancyScreen.kt:21)");
            }
            int i17 = i13;
            InterfaceC3928t5 interfaceC3928t5C = v8.a.c(formStepUseCase.o(), null, null, null, interfaceC3901qJ, 0, 7);
            FormStepUIState formStepUIStateC = c(interfaceC3928t5C);
            boolean zX = interfaceC3901qJ.X(interfaceC3928t5C) | interfaceC3901qJ.G(formStepUseCase) | ((i17 & 896) == 256) | ((i17 & 7168) == 2048);
            Object objE = interfaceC3901qJ.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                i14 = 1;
                mVar4 = mVar5;
                i15 = 0;
                aVar = new a(formStepUseCase, interfaceC3928t5C, onSubmitted, onError, null);
                interfaceC3901qJ.w(aVar);
            } else {
                mVar4 = mVar5;
                aVar = objE;
                i15 = 0;
                i14 = 1;
            }
            C3833g1.f(formStepUIStateC, (z30.p) aVar, interfaceC3901qJ, i15);
            C3042h7.b(x3.i(n2.j.d(x3.h(mVar4, 0.0f, i14, null), ce0.a.c(), null, 2, null), l6.i.j(200)), 0L, 0.0f, 0.0f, interfaceC3901qJ, 0, 14);
            interfaceC3901qJ = interfaceC3901qJ;
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar4;
        } else {
            interfaceC3901qJ.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: cb0.s
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return u.d(mVar3, formStepUseCase, onSubmitted, onError, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FormStepUIState c(InterfaceC3928t5<FormStepUIState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 d(o4.m mVar, a1 a1Var, z30.a aVar, z30.a aVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        b(mVar, a1Var, aVar, aVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
