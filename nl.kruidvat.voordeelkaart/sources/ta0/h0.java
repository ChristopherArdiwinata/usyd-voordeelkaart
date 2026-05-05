package ta0;

import ab0.BabyClubJoinState;
import ab0.BabyClubState;
import b6.FontWeight;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.forms.models.Field;
import com.ovolab.asw.consumer2.forms.models.FormError;
import com.ovolab.asw.consumer2.forms.models.Step;
import com.ovolab.asw.consumer2.network.model.user.Child;
import com.ovolab.asw.consumer2.utils.Credentials;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import d90.b;
import ee0.l0;
import f70.o0;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kc0.FormStepUIState;
import kc0.a1;
import kc0.d1;
import kotlin.C3042h7;
import kotlin.C3156t4;
import kotlin.C3185w5;
import kotlin.C3423nc;
import kotlin.C3430o4;
import kotlin.C3493s7;
import kotlin.C3602e;
import kotlin.C3608k;
import kotlin.C3611n;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3837g5;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.EnumC3523u7;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3830f5;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.a9;
import kotlin.coroutines.Continuation;
import kotlin.eg;
import kotlin.pd;
import kotlin.rg;
import l30.j0;
import n2.v2;
import n5.g;
import o4.e;
import o4.m;
import t2.e3;
import t2.j;
import t2.x3;
import u5.i0;
import x5.TextStyle;

/* JADX INFO: compiled from: AccountDetailsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\u001aÃ\u0003\u0010+\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00022\u0014\u0010\u0016\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0004\u0012\u00020\t0\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\t0\u00142\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\t0\u00142\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\t0\u00142\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\t0\u00142\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\t0\u0006H\u0007¢\u0006\u0004\b+\u0010,¨\u0006:²\u0006\f\u0010.\u001a\u00020-8\nX\u008a\u0084\u0002²\u0006\f\u0010/\u001a\u00020-8\nX\u008a\u0084\u0002²\u0006\f\u00100\u001a\u00020-8\nX\u008a\u0084\u0002²\u0006\u000e\u00102\u001a\u0002018\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00103\u001a\u0002018\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00104\u001a\u0002018\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00105\u001a\u0002018\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00106\u001a\u0002018\n@\nX\u008a\u008e\u0002²\u0006\u0010\u00107\u001a\u0004\u0018\u00010$8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u00108\u001a\u0004\u0018\u00010\u001a8\n@\nX\u008a\u008e\u0002²\u0006\f\u00109\u001a\u0002018\nX\u008a\u0084\u0002"}, d2 = {"Lab0/k;", "babyClubState", "Lkc0/a1;", "accountFormStepUseCase", "editEmailFormStepUseCase", "editPasswordFormStepUseCase", "Lkotlin/Function0;", "Lcom/ovolab/asw/consumer2/utils/Credentials;", "credentialsProvider", "Ll30/j0;", "onBack", "onUpdateEmail", "onUpdatePassword", "onUpdatePersonalData", "onReloadPersonalData", "onSuggestAddress", "onDeleteAccount", "Lab0/i;", "babyClubJoinState", "babyClubJoinFormStepUseCase", "Lkotlin/Function1;", "", "onBabyClubBirthDateCheck", "onBabyClubBirthDateSelect", "onBabyClubReset", "onBabyClubAdded", "Lcom/ovolab/asw/consumer2/network/model/user/Child;", "onBabyClubRemove", "onBabyClubReload", "onBabyClubRemovePregnancy", "onNavigateToMyKVPage", "babyClubEditChildFormStepUseCase", "babyClubEditExpectedChildFormStepUseCase", "Lkc0/d1;", "babyClubEditBornChildFormUseCase", "onEditChild", "Lab0/k$a;", "onEditExpectedChild", "onUpdateChild", "onUpdateExpectedChild", "onUpdateBornChild", "onBabyClubOptOut", "onForgottenPassword", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "(Lab0/k;Lkc0/a1;Lkc0/a1;Lkc0/a1;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lab0/i;Lkc0/a1;Lz30/l;Lz30/a;Lz30/a;Lz30/a;Lz30/l;Lz30/a;Lz30/a;Lz30/a;Lkc0/a1;Lkc0/a1;Lkc0/d1;Lz30/l;Lz30/l;Lz30/l;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz3/q;IIIIII)V", "Lkc0/y0;", "accountFormState", "emailFormState", "passwordFormState", "", "showEmailEditor", "showPasswordEditor", "showSaveDialog", "showChildAdd", "showChildEditor", "expectedChildToEdit", "childToEdit", "isSaveEnabled", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h0 {

    /* JADX INFO: compiled from: AccountDetailsScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.account.details.AccountDetailsScreenKt$AccountPersonalDetailsScreen$3$1", f = "AccountDetailsScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f71442a;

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
            if (this.f71442a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            d80.a.f23479a.e(new b.PersonalDetailsPage(null, null, null, 7, null));
            return j0.f45804a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 A0(a1 a1Var, z30.a aVar, o4.m modifier, z30.a aVar2, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i11 |= interfaceC3901q.X(modifier) ? 4 : 2;
        }
        if (interfaceC3901q.q((i11 & 131) != 130, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-2035135407, i11, -1, "nl.kruidvat.customer.app.ui.account.details.AccountPersonalDetailsScreen.<anonymous>.<anonymous> (AccountDetailsScreen.kt:358)");
            }
            C3602e.e(a1Var, false, x3.f(modifier, 0.0f, 1, null), aVar, null, interfaceC3901q, 48, 16);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 B0(InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22) {
        R(interfaceC3848i2, false);
        V(interfaceC3848i22, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 C0(BabyClubState babyClubState, a1 a1Var, a1 a1Var2, a1 a1Var3, z30.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4, z30.a aVar5, z30.a aVar6, z30.a aVar7, z30.a aVar8, BabyClubJoinState babyClubJoinState, a1 a1Var4, z30.l lVar, z30.a aVar9, z30.a aVar10, z30.a aVar11, z30.l lVar2, z30.a aVar12, z30.a aVar13, z30.a aVar14, a1 a1Var5, a1 a1Var6, d1 d1Var, z30.l lVar3, z30.l lVar4, z30.l lVar5, z30.a aVar15, z30.a aVar16, z30.a aVar17, z30.a aVar18, int i11, int i12, int i13, int i14, int i15, int i16, InterfaceC3901q interfaceC3901q, int i17) {
        H(babyClubState, a1Var, a1Var2, a1Var3, aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, babyClubJoinState, a1Var4, lVar, aVar9, aVar10, aVar11, lVar2, aVar12, aVar13, aVar14, a1Var5, a1Var6, d1Var, lVar3, lVar4, lVar5, aVar15, aVar16, aVar17, aVar18, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), C3905q3.a(i13), C3905q3.a(i14), i15, i16);
        return j0.f45804a;
    }

    private static final FormStepUIState D0(InterfaceC3928t5<FormStepUIState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final FormStepUIState E0(InterfaceC3928t5<FormStepUIState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final boolean F0(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void G0(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    public static final void H(final BabyClubState babyClubState, final a1 accountFormStepUseCase, final a1 editEmailFormStepUseCase, final a1 editPasswordFormStepUseCase, final z30.a<Credentials> credentialsProvider, final z30.a<j0> onBack, final z30.a<j0> onUpdateEmail, final z30.a<j0> onUpdatePassword, final z30.a<j0> onUpdatePersonalData, final z30.a<j0> onReloadPersonalData, final z30.a<j0> onSuggestAddress, final z30.a<j0> onDeleteAccount, final BabyClubJoinState babyClubJoinState, final a1 a1Var, final z30.l<? super String, j0> onBabyClubBirthDateCheck, final z30.a<j0> onBabyClubBirthDateSelect, final z30.a<j0> onBabyClubReset, final z30.a<j0> onBabyClubAdded, final z30.l<? super Child, j0> onBabyClubRemove, z30.a<j0> aVar, z30.a<j0> aVar2, final z30.a<j0> onNavigateToMyKVPage, final a1 babyClubEditChildFormStepUseCase, final a1 babyClubEditExpectedChildFormStepUseCase, final d1 babyClubEditBornChildFormUseCase, final z30.l<? super Child, j0> onEditChild, final z30.l<? super BabyClubState.Pregnancy, j0> onEditExpectedChild, final z30.l<? super Child, j0> onUpdateChild, final z30.a<j0> onUpdateExpectedChild, final z30.a<j0> onUpdateBornChild, final z30.a<j0> onBabyClubOptOut, final z30.a<j0> onForgottenPassword, InterfaceC3901q interfaceC3901q, final int i11, final int i12, final int i13, final int i14, final int i15, final int i16) {
        int i17;
        int i18;
        int i19;
        int i21;
        int i22;
        InterfaceC3901q interfaceC3901q2;
        z30.a<j0> aVar3;
        final z30.a<j0> aVar4;
        z30.a<j0> aVar5;
        final z30.a<j0> aVar6;
        InterfaceC3830f5 interfaceC3830f5;
        int i23;
        kotlin.jvm.internal.s.i(babyClubState, "babyClubState");
        kotlin.jvm.internal.s.i(accountFormStepUseCase, "accountFormStepUseCase");
        kotlin.jvm.internal.s.i(editEmailFormStepUseCase, "editEmailFormStepUseCase");
        kotlin.jvm.internal.s.i(editPasswordFormStepUseCase, "editPasswordFormStepUseCase");
        kotlin.jvm.internal.s.i(credentialsProvider, "credentialsProvider");
        kotlin.jvm.internal.s.i(onBack, "onBack");
        kotlin.jvm.internal.s.i(onUpdateEmail, "onUpdateEmail");
        kotlin.jvm.internal.s.i(onUpdatePassword, "onUpdatePassword");
        kotlin.jvm.internal.s.i(onUpdatePersonalData, "onUpdatePersonalData");
        kotlin.jvm.internal.s.i(onReloadPersonalData, "onReloadPersonalData");
        kotlin.jvm.internal.s.i(onSuggestAddress, "onSuggestAddress");
        kotlin.jvm.internal.s.i(onDeleteAccount, "onDeleteAccount");
        kotlin.jvm.internal.s.i(onBabyClubBirthDateCheck, "onBabyClubBirthDateCheck");
        kotlin.jvm.internal.s.i(onBabyClubBirthDateSelect, "onBabyClubBirthDateSelect");
        kotlin.jvm.internal.s.i(onBabyClubReset, "onBabyClubReset");
        kotlin.jvm.internal.s.i(onBabyClubAdded, "onBabyClubAdded");
        kotlin.jvm.internal.s.i(onBabyClubRemove, "onBabyClubRemove");
        kotlin.jvm.internal.s.i(onNavigateToMyKVPage, "onNavigateToMyKVPage");
        kotlin.jvm.internal.s.i(babyClubEditChildFormStepUseCase, "babyClubEditChildFormStepUseCase");
        kotlin.jvm.internal.s.i(babyClubEditExpectedChildFormStepUseCase, "babyClubEditExpectedChildFormStepUseCase");
        kotlin.jvm.internal.s.i(babyClubEditBornChildFormUseCase, "babyClubEditBornChildFormUseCase");
        kotlin.jvm.internal.s.i(onEditChild, "onEditChild");
        kotlin.jvm.internal.s.i(onEditExpectedChild, "onEditExpectedChild");
        kotlin.jvm.internal.s.i(onUpdateChild, "onUpdateChild");
        kotlin.jvm.internal.s.i(onUpdateExpectedChild, "onUpdateExpectedChild");
        kotlin.jvm.internal.s.i(onUpdateBornChild, "onUpdateBornChild");
        kotlin.jvm.internal.s.i(onBabyClubOptOut, "onBabyClubOptOut");
        kotlin.jvm.internal.s.i(onForgottenPassword, "onForgottenPassword");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-632214194);
        if ((i11 & 6) == 0) {
            i17 = i11 | (interfaceC3901qJ.G(babyClubState) ? 4 : 2);
        } else {
            i17 = i11;
        }
        if ((i11 & 48) == 0) {
            i17 |= interfaceC3901qJ.G(accountFormStepUseCase) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i17 |= interfaceC3901qJ.G(editEmailFormStepUseCase) ? 256 : 128;
        }
        int i24 = i11 & 3072;
        int i25 = WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        if (i24 == 0) {
            i17 |= interfaceC3901qJ.G(editPasswordFormStepUseCase) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            i17 |= interfaceC3901qJ.G(credentialsProvider) ? 16384 : 8192;
        }
        int i26 = i11 & 196608;
        int i27 = WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT;
        if (i26 == 0) {
            i17 |= interfaceC3901qJ.G(onBack) ? 131072 : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((i11 & 1572864) == 0) {
            i17 |= interfaceC3901qJ.G(onUpdateEmail) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i17 |= interfaceC3901qJ.G(onUpdatePassword) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            i17 |= interfaceC3901qJ.G(onUpdatePersonalData) ? 67108864 : 33554432;
        }
        if ((i11 & 805306368) == 0) {
            i17 |= interfaceC3901qJ.G(onReloadPersonalData) ? 536870912 : 268435456;
        }
        int i28 = i17;
        if ((i12 & 6) == 0) {
            i18 = i12 | (interfaceC3901qJ.G(onSuggestAddress) ? 4 : 2);
        } else {
            i18 = i12;
        }
        if ((i12 & 48) == 0) {
            i18 |= interfaceC3901qJ.G(onDeleteAccount) ? 32 : 16;
        }
        if ((i12 & 384) == 0) {
            i18 |= interfaceC3901qJ.G(babyClubJoinState) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            i18 |= interfaceC3901qJ.G(a1Var) ? 2048 : 1024;
        }
        if ((i12 & 24576) == 0) {
            i18 |= interfaceC3901qJ.G(onBabyClubBirthDateCheck) ? 16384 : 8192;
        }
        if ((i12 & 196608) == 0) {
            i18 |= interfaceC3901qJ.G(onBabyClubBirthDateSelect) ? 131072 : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((i12 & 1572864) == 0) {
            i18 |= interfaceC3901qJ.G(onBabyClubReset) ? 1048576 : 524288;
        }
        if ((i12 & 12582912) == 0) {
            i18 |= interfaceC3901qJ.G(onBabyClubAdded) ? 8388608 : 4194304;
        }
        if ((i12 & 100663296) == 0) {
            i18 |= interfaceC3901qJ.G(onBabyClubRemove) ? 67108864 : 33554432;
        }
        int i29 = i15 & 524288;
        if (i29 != 0) {
            i18 |= 805306368;
        } else if ((i12 & 805306368) == 0) {
            i18 |= interfaceC3901qJ.G(aVar) ? 536870912 : 268435456;
        }
        int i31 = i18;
        int i32 = i15 & 1048576;
        if (i32 != 0) {
            i19 = i13;
            i21 = i19 | 6;
        } else {
            i19 = i13;
            if ((i19 & 6) == 0) {
                i21 = i19 | (interfaceC3901qJ.G(aVar2) ? 4 : 2);
            } else {
                i21 = i19;
            }
        }
        if ((i19 & 48) == 0) {
            i21 |= interfaceC3901qJ.G(onNavigateToMyKVPage) ? 32 : 16;
        }
        if ((i19 & 384) == 0) {
            i21 |= interfaceC3901qJ.G(babyClubEditChildFormStepUseCase) ? 256 : 128;
        }
        if ((i19 & 3072) == 0) {
            if (interfaceC3901qJ.G(babyClubEditExpectedChildFormStepUseCase)) {
                i25 = 2048;
            }
            i21 |= i25;
        }
        if ((i19 & 24576) == 0) {
            i21 |= interfaceC3901qJ.G(babyClubEditBornChildFormUseCase) ? 16384 : 8192;
        }
        if ((i19 & 196608) == 0) {
            if (!interfaceC3901qJ.G(onEditChild)) {
                i27 = WXMediaMessage.THUMB_LENGTH_LIMIT;
            }
            i21 |= i27;
        }
        if ((i19 & 1572864) == 0) {
            i21 |= interfaceC3901qJ.G(onEditExpectedChild) ? 1048576 : 524288;
        }
        if ((i19 & 12582912) == 0) {
            i21 |= interfaceC3901qJ.G(onUpdateChild) ? 8388608 : 4194304;
        }
        if ((i19 & 100663296) == 0) {
            i21 |= interfaceC3901qJ.G(onUpdateExpectedChild) ? 67108864 : 33554432;
        }
        if ((i19 & 805306368) == 0) {
            i21 |= interfaceC3901qJ.G(onUpdateBornChild) ? 536870912 : 268435456;
        }
        if ((i14 & 6) == 0) {
            i22 = i14 | (interfaceC3901qJ.G(onBabyClubOptOut) ? 4 : 2);
        } else {
            i22 = i14;
        }
        if ((i14 & 48) == 0) {
            i22 |= interfaceC3901qJ.G(onForgottenPassword) ? 32 : 16;
        }
        if (interfaceC3901qJ.q(((i28 & 306783379) == 306783378 && (306783379 & i31) == 306783378 && (i21 & 306783379) == 306783378 && (i22 & 19) == 18) ? false : true, i28 & 1)) {
            if (i29 != 0) {
                Object objE = interfaceC3901qJ.E();
                if (objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.a() { // from class: ta0.a
                        @Override // z30.a
                        public final Object invoke() {
                            return h0.I();
                        }
                    };
                    interfaceC3901qJ.w(objE);
                }
                aVar5 = (z30.a) objE;
            } else {
                aVar5 = aVar;
            }
            if (i32 != 0) {
                Object objE2 = interfaceC3901qJ.E();
                if (objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new z30.a() { // from class: ta0.l
                        @Override // z30.a
                        public final Object invoke() {
                            return h0.J();
                        }
                    };
                    interfaceC3901qJ.w(objE2);
                }
                aVar6 = (z30.a) objE2;
            } else {
                aVar6 = aVar2;
            }
            if (C3804c0.m()) {
                C3804c0.q(-632214194, i28, i31, "nl.kruidvat.customer.app.ui.account.details.AccountPersonalDetailsScreen (AccountDetailsScreen.kt:109)");
            }
            j0 j0Var = j0.f45804a;
            Object objE3 = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            final z30.a<j0> aVar7 = aVar5;
            if (objE3 == companion.a()) {
                objE3 = new a(null);
                interfaceC3901qJ.w(objE3);
            }
            C3833g1.f(j0Var, (z30.p) objE3, interfaceC3901qJ, 6);
            final InterfaceC3928t5 interfaceC3928t5C = v8.a.c(accountFormStepUseCase.o(), null, null, null, interfaceC3901qJ, 0, 7);
            final InterfaceC3928t5 interfaceC3928t5C2 = v8.a.c(editEmailFormStepUseCase.o(), null, null, null, interfaceC3901qJ, 0, 7);
            final InterfaceC3928t5 interfaceC3928t5C3 = v8.a.c(editPasswordFormStepUseCase.o(), null, null, null, interfaceC3901qJ, 0, 7);
            Object objE4 = interfaceC3901qJ.E();
            if (objE4 == companion.a()) {
                objE4 = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE4);
            }
            final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE4;
            Object objE5 = interfaceC3901qJ.E();
            if (objE5 == companion.a()) {
                objE5 = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE5);
            }
            final InterfaceC3848i2 interfaceC3848i22 = (InterfaceC3848i2) objE5;
            Object objE6 = interfaceC3901qJ.E();
            if (objE6 == companion.a()) {
                interfaceC3830f5 = null;
                objE6 = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE6);
            } else {
                interfaceC3830f5 = null;
            }
            final InterfaceC3848i2 interfaceC3848i23 = (InterfaceC3848i2) objE6;
            Object objE7 = interfaceC3901qJ.E();
            if (objE7 == companion.a()) {
                objE7 = C3886n5.e(Boolean.FALSE, interfaceC3830f5, 2, interfaceC3830f5);
                interfaceC3901qJ.w(objE7);
            }
            final InterfaceC3848i2 interfaceC3848i24 = (InterfaceC3848i2) objE7;
            Object objE8 = interfaceC3901qJ.E();
            if (objE8 == companion.a()) {
                i23 = 2;
                objE8 = C3886n5.e(Boolean.FALSE, interfaceC3830f5, 2, interfaceC3830f5);
                interfaceC3901qJ.w(objE8);
            } else {
                i23 = 2;
            }
            final InterfaceC3848i2 interfaceC3848i25 = (InterfaceC3848i2) objE8;
            Object objE9 = interfaceC3901qJ.E();
            if (objE9 == companion.a()) {
                objE9 = C3886n5.e(interfaceC3830f5, interfaceC3830f5, i23, interfaceC3830f5);
                interfaceC3901qJ.w(objE9);
            }
            final InterfaceC3848i2 interfaceC3848i26 = (InterfaceC3848i2) objE9;
            Object objE10 = interfaceC3901qJ.E();
            if (objE10 == companion.a()) {
                objE10 = C3886n5.e(interfaceC3830f5, interfaceC3830f5, i23, interfaceC3830f5);
                interfaceC3901qJ.w(objE10);
            }
            final InterfaceC3848i2 interfaceC3848i27 = (InterfaceC3848i2) objE10;
            Object objE11 = interfaceC3901qJ.E();
            if (objE11 == companion.a()) {
                objE11 = C3837g5.e(new z30.a() { // from class: ta0.w
                    @Override // z30.a
                    public final Object invoke() {
                        return Boolean.valueOf(h0.W(interfaceC3928t5C));
                    }
                });
                interfaceC3901qJ.w(objE11);
            }
            final InterfaceC3928t5 interfaceC3928t5 = (InterfaceC3928t5) objE11;
            boolean zX = interfaceC3901qJ.X(interfaceC3928t5C2) | interfaceC3901qJ.X(interfaceC3928t5C3);
            Object objE12 = interfaceC3901qJ.E();
            if (zX || objE12 == companion.a()) {
                objE12 = new z30.a() { // from class: ta0.a0
                    @Override // z30.a
                    public final Object invoke() {
                        return h0.Y(interfaceC3928t5C2, interfaceC3928t5C3, interfaceC3848i2, interfaceC3848i22);
                    }
                };
                interfaceC3901qJ.w(objE12);
            }
            C3833g1.h((z30.a) objE12, interfaceC3901qJ, 0);
            h4.f fVarE = h4.m.e(-754072129, true, new z30.p() { // from class: ta0.b0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return h0.a0(interfaceC3928t5C, onBack, interfaceC3928t5, onUpdatePersonalData, interfaceC3848i23, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901qJ, 54);
            aVar3 = aVar7;
            h4.f fVarE2 = h4.m.e(-194744776, true, new z30.q() { // from class: ta0.c0
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return h0.f0(editEmailFormStepUseCase, editPasswordFormStepUseCase, accountFormStepUseCase, onReloadPersonalData, babyClubState, aVar7, interfaceC3928t5C2, interfaceC3928t5C3, interfaceC3928t5C, (t2.x) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901qJ, 54);
            z30.a<j0> aVar8 = aVar6;
            pd.k(null, fVarE, null, null, null, 0, 0L, 0L, null, false, false, false, null, null, null, null, null, null, fVarE2, h4.m.e(515940998, true, new z30.r() { // from class: ta0.d0
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return h0.j0(accountFormStepUseCase, onBack, onUpdatePersonalData, babyClubState, a1Var, babyClubJoinState, onBabyClubBirthDateCheck, onBabyClubBirthDateSelect, onBabyClubAdded, onBabyClubReset, onNavigateToMyKVPage, onSuggestAddress, onBabyClubOptOut, credentialsProvider, editEmailFormStepUseCase, editPasswordFormStepUseCase, onDeleteAccount, interfaceC3928t5C, interfaceC3848i24, interfaceC3848i27, interfaceC3848i25, interfaceC3848i26, interfaceC3848i2, interfaceC3848i22, interfaceC3848i23, onUpdateEmail, onForgottenPassword, onUpdatePassword, babyClubEditChildFormStepUseCase, onBabyClubRemove, onEditChild, onUpdateChild, babyClubEditExpectedChildFormStepUseCase, babyClubEditBornChildFormUseCase, aVar6, onEditExpectedChild, onUpdateExpectedChild, onUpdateBornChild, (t2.x) obj, (z30.l) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901qJ, 48, 905969664, 262141);
            interfaceC3901q2 = interfaceC3901qJ;
            if (C3804c0.m()) {
                C3804c0.p();
            }
            aVar4 = aVar8;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            aVar3 = aVar;
            aVar4 = aVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            final z30.a<j0> aVar9 = aVar3;
            interfaceC3878m4M.a(new z30.p() { // from class: ta0.e0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return h0.C0(babyClubState, accountFormStepUseCase, editEmailFormStepUseCase, editPasswordFormStepUseCase, credentialsProvider, onBack, onUpdateEmail, onUpdatePassword, onUpdatePersonalData, onReloadPersonalData, onSuggestAddress, onDeleteAccount, babyClubJoinState, a1Var, onBabyClubBirthDateCheck, onBabyClubBirthDateSelect, onBabyClubReset, onBabyClubAdded, onBabyClubRemove, aVar9, aVar4, onNavigateToMyKVPage, babyClubEditChildFormStepUseCase, babyClubEditExpectedChildFormStepUseCase, babyClubEditBornChildFormUseCase, onEditChild, onEditExpectedChild, onUpdateChild, onUpdateExpectedChild, onUpdateBornChild, onBabyClubOptOut, onForgottenPassword, i11, i12, i13, i14, i15, i16, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 I() {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 J() {
        return j0.f45804a;
    }

    private static final boolean K(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void L(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    private static final boolean M(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void N(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    private static final boolean O(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void P(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    private static final boolean Q(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void R(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    private static final BabyClubState.Pregnancy S(InterfaceC3848i2<BabyClubState.Pregnancy> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void T(InterfaceC3848i2<BabyClubState.Pregnancy> interfaceC3848i2, BabyClubState.Pregnancy pregnancy) {
        interfaceC3848i2.setValue(pregnancy);
    }

    private static final Child U(InterfaceC3848i2<Child> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void V(InterfaceC3848i2<Child> interfaceC3848i2, Child child) {
        interfaceC3848i2.setValue(child);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean W(InterfaceC3928t5 interfaceC3928t5) {
        return Z(interfaceC3928t5).l() && Z(interfaceC3928t5).getIsStepValidated();
    }

    private static final boolean X(InterfaceC3928t5<Boolean> interfaceC3928t5) {
        return interfaceC3928t5.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 Y(InterfaceC3928t5 interfaceC3928t5, InterfaceC3928t5 interfaceC3928t52, InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22) {
        if (D0(interfaceC3928t5).getIsSubmitted() || E0(interfaceC3928t52).getIsSubmitted()) {
            G0(interfaceC3848i2, false);
            L(interfaceC3848i22, false);
        }
        return j0.f45804a;
    }

    private static final FormStepUIState Z(InterfaceC3928t5<FormStepUIState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 a0(final InterfaceC3928t5 interfaceC3928t5, final z30.a aVar, final InterfaceC3928t5 interfaceC3928t52, final z30.a aVar2, final InterfaceC3848i2 interfaceC3848i2, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-754072129, i11, -1, "nl.kruidvat.customer.app.ui.account.details.AccountPersonalDetailsScreen.<anonymous> (AccountDetailsScreen.kt:142)");
            }
            long jM = ce0.a.M();
            h4.f fVarE = h4.m.e(2081207601, true, new z30.p() { // from class: ta0.c
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return h0.b0(interfaceC3928t5, interfaceC3928t52, aVar2, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901q, 54);
            boolean zX = interfaceC3901q.X(interfaceC3928t5) | interfaceC3901q.X(aVar);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: ta0.d
                    @Override // z30.a
                    public final Object invoke() {
                        return h0.e0(aVar, interfaceC3928t52, interfaceC3928t5, interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            rg.h(null, jM, false, null, null, null, null, 0L, null, false, fVarE, (z30.a) objE, interfaceC3901q, 432, 6, 1017);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 b0(InterfaceC3928t5 interfaceC3928t5, InterfaceC3928t5 interfaceC3928t52, final z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        final InterfaceC3928t5 interfaceC3928t53;
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(2081207601, i11, -1, "nl.kruidvat.customer.app.ui.account.details.AccountPersonalDetailsScreen.<anonymous>.<anonymous> (AccountDetailsScreen.kt:153)");
            }
            if (Z(interfaceC3928t5).getIsLoading()) {
                interfaceC3901q.Y(-892182655);
                C3042h7.b(e3.p(x3.i(o4.m.INSTANCE, l6.i.j(20)), l6.i.j(16), 0.0f, 2, null), 0L, 0.0f, 0.0f, interfaceC3901q, 6, 14);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(-891874546);
                String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_personal_details_save_action, interfaceC3901q, 6);
                long jG = l6.x.g(16);
                long jG2 = l6.x.g(20);
                TextStyle textStyle = new TextStyle(X(interfaceC3928t52) ? ce0.a.s0() : ce0.a.V(), jG, new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null);
                interfaceC3901q.Y(-1414210882);
                o4.m mVarP = e3.p(o4.m.INSTANCE, l6.i.j(16), 0.0f, 2, null);
                Object objE = interfaceC3901q.E();
                InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
                if (objE == companion.a()) {
                    interfaceC3928t53 = interfaceC3928t52;
                    objE = new z30.l() { // from class: ta0.y
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return h0.c0(interfaceC3928t53, (i0) obj);
                        }
                    };
                    interfaceC3901q.w(objE);
                } else {
                    interfaceC3928t53 = interfaceC3928t52;
                }
                o4.m mVarD = u5.w.d(mVarP, false, (z30.l) objE, 1, null);
                if (X(interfaceC3928t53)) {
                    interfaceC3901q.Y(-244871964);
                    boolean zX = interfaceC3901q.X(aVar);
                    Object objE2 = interfaceC3901q.E();
                    if (zX || objE2 == companion.a()) {
                        objE2 = new z30.a() { // from class: ta0.z
                            @Override // z30.a
                            public final Object invoke() {
                                return h0.d0(aVar);
                            }
                        };
                        interfaceC3901q.w(objE2);
                    }
                    mVarD = l0.l(mVarD, (z30.a) objE2);
                    interfaceC3901q.R();
                } else {
                    interfaceC3901q.Y(-244659676);
                    interfaceC3901q.R();
                }
                interfaceC3901q.R();
                C3423nc.o(strB, mVarD, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, interfaceC3901q, 0, 0, 131068);
                interfaceC3901q.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 c0(InterfaceC3928t5 interfaceC3928t5, i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.p0(semantics, u5.l.INSTANCE.a());
        if (!X(interfaceC3928t5)) {
            u5.g0.i(semantics);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 d0(z30.a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e0(z30.a aVar, InterfaceC3928t5 interfaceC3928t5, InterfaceC3928t5 interfaceC3928t52, InterfaceC3848i2 interfaceC3848i2) {
        if (X(interfaceC3928t5)) {
            N(interfaceC3848i2, Z(interfaceC3928t52).l());
        } else {
            aVar.invoke();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f0(final a1 a1Var, final a1 a1Var2, final a1 a1Var3, final z30.a aVar, BabyClubState babyClubState, z30.a aVar2, InterfaceC3928t5 interfaceC3928t5, InterfaceC3928t5 interfaceC3928t52, InterfaceC3928t5 interfaceC3928t53, t2.x KVScaffold, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(KVScaffold, "$this$KVScaffold");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(KVScaffold) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-194744776, i12, -1, "nl.kruidvat.customer.app.ui.account.details.AccountPersonalDetailsScreen.<anonymous> (AccountDetailsScreen.kt:195)");
            }
            boolean isSubmitted = D0(interfaceC3928t5).getIsSubmitted();
            float f11 = 64;
            float fJ = l6.i.j(f11);
            m.Companion companion = o4.m.INSTANCE;
            e.Companion companion2 = o4.e.INSTANCE;
            o4.m mVarH = x3.h(KVScaffold.j(companion, companion2.m()), 0.0f, 1, null);
            boolean zG = interfaceC3901q.G(a1Var);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: ta0.f0
                    @Override // z30.a
                    public final Object invoke() {
                        return h0.g0(a1Var);
                    }
                };
                interfaceC3901q.w(objE);
            }
            eg.o(mVarH, isSubmitted, 0L, nl.kruidvat.voordeelkaart.R.string.account_personal_details_credentials_confirmation_email_title, null, false, 0.0f, 0.0f, fJ, 0.0f, 0.0f, (z30.a) objE, interfaceC3901q, 100666368, 0, 1780);
            boolean isSubmitted2 = E0(interfaceC3928t52).getIsSubmitted();
            List listE = kotlin.collections.u.e(Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_personal_details_credentials_confirmation_password_subtitle));
            float fJ2 = l6.i.j(f11);
            o4.m mVarH2 = x3.h(KVScaffold.j(companion, companion2.m()), 0.0f, 1, null);
            boolean zG2 = interfaceC3901q.G(a1Var2);
            Object objE2 = interfaceC3901q.E();
            if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: ta0.g0
                    @Override // z30.a
                    public final Object invoke() {
                        return h0.h0(a1Var2);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            eg.o(mVarH2, isSubmitted2, 0L, nl.kruidvat.voordeelkaart.R.string.account_personal_details_credentials_confirmation_password_title, listE, false, 0.0f, 0.0f, fJ2, 0.0f, 0.0f, (z30.a) objE2, interfaceC3901q, 100690944, 0, 1764);
            boolean isSubmitted3 = Z(interfaceC3928t53).getIsSubmitted();
            float fJ3 = l6.i.j(f11);
            o4.m mVarH3 = x3.h(KVScaffold.j(companion, companion2.m()), 0.0f, 1, null);
            boolean zG3 = interfaceC3901q.G(a1Var3) | interfaceC3901q.X(aVar);
            Object objE3 = interfaceC3901q.E();
            if (zG3 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                objE3 = new z30.a() { // from class: ta0.b
                    @Override // z30.a
                    public final Object invoke() {
                        return h0.i0(a1Var3, aVar);
                    }
                };
                interfaceC3901q.w(objE3);
            }
            eg.o(mVarH3, isSubmitted3, 0L, nl.kruidvat.voordeelkaart.R.string.account_personal_details_save_confirmation_title, null, false, 0.0f, 0.0f, fJ3, 0.0f, 0.0f, (z30.a) objE3, interfaceC3901q, 100666368, 0, 1780);
            Boolean isRemoveSuccessful = babyClubState.getIsRemoveSuccessful();
            Boolean bool = Boolean.TRUE;
            eg.o(x3.h(KVScaffold.j(companion, companion2.m()), 0.0f, 1, null), kotlin.jvm.internal.s.e(isRemoveSuccessful, bool), 0L, nl.kruidvat.voordeelkaart.R.string.account_personal_details_baby_club_delete_confirmation_title, null, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, aVar2, interfaceC3901q, 3072, 0, 2036);
            eg.o(x3.h(KVScaffold.j(companion, companion2.m()), 0.0f, 1, null), kotlin.jvm.internal.s.e(babyClubState.getIsUpdateSuccessful(), bool), 0L, nl.kruidvat.voordeelkaart.R.string.account_personal_details_baby_club_update_confirmation_title, null, false, 0.0f, 0.0f, l6.i.j(f11), 0.0f, 0.0f, aVar2, interfaceC3901q, 100666368, 0, 1780);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g0(a1 a1Var) {
        a1Var.h();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h0(a1 a1Var) {
        a1Var.h();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i0(a1 a1Var, z30.a aVar) {
        a1Var.d();
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j0(final a1 a1Var, final z30.a aVar, final z30.a aVar2, BabyClubState babyClubState, a1 a1Var2, BabyClubJoinState babyClubJoinState, z30.l lVar, z30.a aVar3, z30.a aVar4, final z30.a aVar5, z30.a aVar6, z30.a aVar7, z30.a aVar8, z30.a aVar9, final a1 a1Var3, final a1 a1Var4, z30.a aVar10, InterfaceC3928t5 interfaceC3928t5, final InterfaceC3848i2 interfaceC3848i2, final InterfaceC3848i2 interfaceC3848i22, final InterfaceC3848i2 interfaceC3848i23, final InterfaceC3848i2 interfaceC3848i24, final InterfaceC3848i2 interfaceC3848i25, final InterfaceC3848i2 interfaceC3848i26, InterfaceC3848i2 interfaceC3848i27, final z30.a aVar11, final z30.a aVar12, final z30.a aVar13, a1 a1Var5, z30.l lVar2, z30.l lVar3, z30.l lVar4, a1 a1Var6, d1 d1Var, z30.a aVar14, z30.l lVar5, z30.a aVar15, z30.a aVar16, t2.x KVScaffold, z30.l onTooltip, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        int i13;
        String strB;
        final InterfaceC3848i2 interfaceC3848i28;
        kotlin.jvm.internal.s.i(KVScaffold, "$this$KVScaffold");
        kotlin.jvm.internal.s.i(onTooltip, "onTooltip");
        if ((i11 & 48) == 0) {
            i12 = i11 | (interfaceC3901q.G(onTooltip) ? 32 : 16);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 145) != 144, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(515940998, i12, -1, "nl.kruidvat.customer.app.ui.account.details.AccountPersonalDetailsScreen.<anonymous> (AccountDetailsScreen.kt:250)");
            }
            float f11 = 16;
            j.f fVarR = t2.j.f70622a.r(l6.i.j(f11));
            m.Companion companion = o4.m.INSTANCE;
            int i14 = i12;
            o4.m mVarD = n2.j.d(v2.i(companion, v2.d(0, interfaceC3901q, 0, 1), false, null, false, 14, null), ce0.a.c(), null, 2, null);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(fVarR, o4.e.INSTANCE.k(), interfaceC3901q, 6);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarD);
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
            List<Field> listD = Z(interfaceC3928t5).d();
            Step stepC = Z(interfaceC3928t5).c();
            String title = stepC != null ? stepC.getTitle() : null;
            List<FormError> listF = Z(interfaceC3928t5).f();
            if (listF == null) {
                listF = kotlin.collections.u.n();
            }
            List<FormError> list = listF;
            Map mapK = Z(interfaceC3928t5).k();
            if (mapK == null) {
                mapK = new HashMap();
            }
            Map map = mapK;
            boolean zG = interfaceC3901q.G(a1Var);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.p() { // from class: ta0.e
                    @Override // z30.p
                    public final Object invoke(Object obj, Object obj2) {
                        return h0.k0(a1Var, (Field) obj, obj2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            C3611n.c(listD, title, list, map, (z30.p) objE, aVar7, onTooltip, interfaceC3901q, (i14 << 15) & 3670016);
            C3156t4.b(e3.p(companion, l6.i.j(f11), 0.0f, 2, null), 0L, 0.0f, false, interfaceC3901q, 6, 14);
            Object objE2 = interfaceC3901q.E();
            InterfaceC3901q.Companion companion3 = InterfaceC3901q.INSTANCE;
            if (objE2 == companion3.a()) {
                objE2 = new z30.a() { // from class: ta0.o
                    @Override // z30.a
                    public final Object invoke() {
                        return h0.l0(interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            z30.a aVar17 = (z30.a) objE2;
            Object objE3 = interfaceC3901q.E();
            if (objE3 == companion3.a()) {
                objE3 = new z30.l() { // from class: ta0.p
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return h0.m0(interfaceC3848i22, interfaceC3848i23, (Child) obj);
                    }
                };
                interfaceC3901q.w(objE3);
            }
            z30.l lVar6 = (z30.l) objE3;
            Object objE4 = interfaceC3901q.E();
            if (objE4 == companion3.a()) {
                objE4 = new z30.l() { // from class: ta0.q
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return h0.n0(interfaceC3848i24, interfaceC3848i23, (BabyClubState.Pregnancy) obj);
                    }
                };
                interfaceC3901q.w(objE4);
            }
            ua0.f.f(babyClubState, null, null, aVar17, lVar6, (z30.l) objE4, aVar8, interfaceC3901q, 224256, 6);
            C3156t4.b(e3.p(companion, l6.i.j(f11), 0.0f, 2, null), 0L, 0.0f, false, interfaceC3901q, 6, 14);
            boolean zG2 = interfaceC3901q.G(a1Var3);
            Object objE5 = interfaceC3901q.E();
            if (zG2 || objE5 == companion3.a()) {
                objE5 = new z30.a() { // from class: ta0.r
                    @Override // z30.a
                    public final Object invoke() {
                        return h0.o0(a1Var3, interfaceC3848i25);
                    }
                };
                interfaceC3901q.w(objE5);
            }
            z30.a aVar18 = (z30.a) objE5;
            boolean zG3 = interfaceC3901q.G(a1Var4);
            Object objE6 = interfaceC3901q.E();
            if (zG3 || objE6 == companion3.a()) {
                objE6 = new z30.a() { // from class: ta0.s
                    @Override // z30.a
                    public final Object invoke() {
                        return h0.p0(a1Var4, interfaceC3848i26);
                    }
                };
                interfaceC3901q.w(objE6);
            }
            C3608k.f(aVar9, null, aVar18, (z30.a) objE6, interfaceC3901q, 0, 2);
            C3156t4.b(e3.p(companion, l6.i.j(f11), 0.0f, 2, null), 0L, 0.0f, false, interfaceC3901q, 6, 14);
            InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
            va0.c.c(x3.h(companion, 0.0f, 1, null), aVar10, interfaceC3901q2, 6, 0);
            interfaceC3901q2.y();
            if (M(interfaceC3848i27)) {
                interfaceC3901q2.Y(-1287584930);
                String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_personal_details_save_warning_title, interfaceC3901q2, 6);
                String strB3 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_personal_details_save_warning_subtitle, interfaceC3901q2, 6);
                String strB4 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_personal_details_save_warning_action_positive, interfaceC3901q2, 6);
                String strB5 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_personal_details_save_warning_action_negative, interfaceC3901q2, 6);
                long jN0 = ce0.a.n0();
                long jN02 = ce0.a.n0();
                long jT = ce0.a.t();
                long jW = ce0.a.w();
                long jH0 = ce0.a.h0();
                boolean zG4 = interfaceC3901q2.G(a1Var) | interfaceC3901q2.X(aVar);
                Object objE7 = interfaceC3901q2.E();
                if (zG4 || objE7 == companion3.a()) {
                    interfaceC3848i28 = interfaceC3848i27;
                    objE7 = new z30.a() { // from class: ta0.t
                        @Override // z30.a
                        public final Object invoke() {
                            return h0.q0(a1Var, aVar, interfaceC3848i28);
                        }
                    };
                    interfaceC3901q2.w(objE7);
                } else {
                    interfaceC3848i28 = interfaceC3848i27;
                }
                z30.a aVar19 = (z30.a) objE7;
                boolean zX = interfaceC3901q2.X(aVar2);
                Object objE8 = interfaceC3901q2.E();
                if (zX || objE8 == companion3.a()) {
                    objE8 = new z30.a() { // from class: ta0.u
                        @Override // z30.a
                        public final Object invoke() {
                            return h0.u0(aVar2, interfaceC3848i28);
                        }
                    };
                    interfaceC3901q2.w(objE8);
                }
                i13 = 6;
                C3185w5.h(companion, strB2, strB3, strB4, strB5, jN0, jN02, jT, jW, jH0, aVar19, (z30.a) objE8, interfaceC3901q2, 920322054, 0, 0);
                interfaceC3901q2 = interfaceC3901q2;
            } else {
                i13 = 6;
                interfaceC3901q2.Y(-1300720932);
            }
            interfaceC3901q2.R();
            if (F0(interfaceC3848i25)) {
                interfaceC3901q2.Y(-1286478943);
                Object objE9 = interfaceC3901q2.E();
                if (objE9 == companion3.a()) {
                    objE9 = new z30.l() { // from class: ta0.v
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(h0.v0((EnumC3523u7) obj));
                        }
                    };
                    interfaceC3901q2.w(objE9);
                }
                C3493s7 c3493s7T = C3430o4.T(true, (z30.l) objE9, interfaceC3901q2, 54, 0);
                Object objE10 = interfaceC3901q2.E();
                if (objE10 == companion3.a()) {
                    objE10 = new z30.a() { // from class: ta0.x
                        @Override // z30.a
                        public final Object invoke() {
                            return h0.w0(interfaceC3848i25);
                        }
                    };
                    interfaceC3901q2.w(objE10);
                }
                a9.p(null, c3493s7T, null, null, 0L, 0L, null, null, 0L, 0.0f, false, 0.0f, false, null, null, (z30.a) objE10, null, null, null, null, h4.m.e(-521226032, true, new z30.r() { // from class: ta0.f
                    @Override // z30.r
                    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                        return h0.x0(a1Var3, aVar11, aVar12, (o4.m) obj, (z30.a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                    }
                }, interfaceC3901q2, 54), interfaceC3901q, 0, 196608, 6, 1015805);
                interfaceC3901q2 = interfaceC3901q;
            } else {
                interfaceC3901q2.Y(-1300720932);
            }
            interfaceC3901q2.R();
            if (K(interfaceC3848i26)) {
                interfaceC3901q2.Y(-1285753481);
                Object objE11 = interfaceC3901q2.E();
                if (objE11 == companion3.a()) {
                    objE11 = new z30.l() { // from class: ta0.g
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(h0.y0((EnumC3523u7) obj));
                        }
                    };
                    interfaceC3901q2.w(objE11);
                }
                C3493s7 c3493s7T2 = C3430o4.T(true, (z30.l) objE11, interfaceC3901q2, 54, 0);
                Object objE12 = interfaceC3901q2.E();
                if (objE12 == companion3.a()) {
                    objE12 = new z30.a() { // from class: ta0.h
                        @Override // z30.a
                        public final Object invoke() {
                            return h0.z0(interfaceC3848i26);
                        }
                    };
                    interfaceC3901q2.w(objE12);
                }
                a9.p(null, c3493s7T2, null, null, 0L, 0L, null, null, 0L, 0.0f, false, 0.0f, false, null, null, (z30.a) objE12, null, null, null, null, h4.m.e(-2035135407, true, new z30.r() { // from class: ta0.i
                    @Override // z30.r
                    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                        return h0.A0(a1Var4, aVar13, (o4.m) obj, (z30.a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                    }
                }, interfaceC3901q2, 54), interfaceC3901q, 0, 196608, 6, 1015805);
                interfaceC3901q2 = interfaceC3901q;
            } else {
                interfaceC3901q2.Y(-1300720932);
            }
            interfaceC3901q2.R();
            if (Q(interfaceC3848i23)) {
                interfaceC3901q2.Y(-1285060259);
                Child childU = U(interfaceC3848i22);
                if (childU == null) {
                    interfaceC3901q2.Y(-1285059702);
                } else {
                    interfaceC3901q2.Y(-1285059701);
                    Object objE13 = interfaceC3901q2.E();
                    if (objE13 == companion3.a()) {
                        objE13 = new z30.a() { // from class: ta0.j
                            @Override // z30.a
                            public final Object invoke() {
                                return h0.B0(interfaceC3848i23, interfaceC3848i22);
                            }
                        };
                        interfaceC3901q2.w(objE13);
                    }
                    InterfaceC3901q interfaceC3901q3 = interfaceC3901q2;
                    bb0.i.i(babyClubState, a1Var5, childU, lVar2, lVar3, lVar4, (z30.a) objE13, interfaceC3901q3, 1572864);
                    interfaceC3901q2 = interfaceC3901q3;
                    j0 j0Var2 = j0.f45804a;
                }
                interfaceC3901q2.R();
                BabyClubState.Pregnancy pregnancyS = S(interfaceC3848i24);
                if (pregnancyS == null) {
                    interfaceC3901q2.Y(-1284492619);
                } else {
                    interfaceC3901q2.Y(-1284492618);
                    Object objE14 = interfaceC3901q2.E();
                    if (objE14 == companion3.a()) {
                        objE14 = new z30.a() { // from class: ta0.k
                            @Override // z30.a
                            public final Object invoke() {
                                return h0.r0(interfaceC3848i23, interfaceC3848i24);
                            }
                        };
                        interfaceC3901q2.w(objE14);
                    }
                    bb0.x.o(pregnancyS, babyClubState, a1Var6, d1Var, aVar14, lVar5, aVar15, aVar16, (z30.a) objE14, interfaceC3901q2, 100663296);
                    j0 j0Var3 = j0.f45804a;
                }
                interfaceC3901q2.R();
            } else {
                interfaceC3901q2.Y(-1300720932);
            }
            interfaceC3901q2.R();
            boolean zO = O(interfaceC3848i2);
            if (babyClubState.getChildrenCount() == 0) {
                interfaceC3901q2.Y(-1283460659);
                strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_personal_detail_baby_club_add_first_title, interfaceC3901q2, i13);
                interfaceC3901q2.R();
            } else {
                interfaceC3901q2.Y(-1283344781);
                strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_personal_detail_baby_club_add_title, interfaceC3901q2, i13);
                interfaceC3901q2.R();
            }
            String strB6 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_personal_detail_baby_club_add_subtitle, interfaceC3901q2, i13);
            boolean zX2 = interfaceC3901q2.X(aVar5);
            Object objE15 = interfaceC3901q2.E();
            if (zX2 || objE15 == companion3.a()) {
                objE15 = new z30.a() { // from class: ta0.m
                    @Override // z30.a
                    public final Object invoke() {
                        return h0.s0(aVar5, interfaceC3848i2);
                    }
                };
                interfaceC3901q2.w(objE15);
            }
            z30.a aVar20 = (z30.a) objE15;
            boolean zX3 = interfaceC3901q2.X(aVar5);
            Object objE16 = interfaceC3901q2.E();
            if (zX3 || objE16 == companion3.a()) {
                objE16 = new z30.a() { // from class: ta0.n
                    @Override // z30.a
                    public final Object invoke() {
                        return h0.t0(aVar5, interfaceC3848i2);
                    }
                };
                interfaceC3901q2.w(objE16);
            }
            cb0.i0.n(zO, strB, strB6, a1Var2, false, babyClubJoinState, lVar, aVar3, aVar4, aVar20, (z30.a) objE16, aVar6, interfaceC3901q2, 24576, 0, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k0(a1 a1Var, Field key, Object value) {
        kotlin.jvm.internal.s.i(key, "key");
        kotlin.jvm.internal.s.i(value, "value");
        a1Var.y(key, value);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l0(InterfaceC3848i2 interfaceC3848i2) {
        P(interfaceC3848i2, true);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m0(InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22, Child it) {
        kotlin.jvm.internal.s.i(it, "it");
        V(interfaceC3848i2, it);
        R(interfaceC3848i22, true);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n0(InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22, BabyClubState.Pregnancy it) {
        kotlin.jvm.internal.s.i(it, "it");
        T(interfaceC3848i2, it);
        R(interfaceC3848i22, true);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o0(a1 a1Var, InterfaceC3848i2 interfaceC3848i2) {
        a1Var.h();
        G0(interfaceC3848i2, true);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p0(a1 a1Var, InterfaceC3848i2 interfaceC3848i2) {
        a1Var.h();
        L(interfaceC3848i2, true);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q0(a1 a1Var, z30.a aVar, InterfaceC3848i2 interfaceC3848i2) {
        N(interfaceC3848i2, false);
        a1Var.h();
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r0(InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22) {
        R(interfaceC3848i2, false);
        T(interfaceC3848i22, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s0(z30.a aVar, InterfaceC3848i2 interfaceC3848i2) {
        P(interfaceC3848i2, false);
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t0(z30.a aVar, InterfaceC3848i2 interfaceC3848i2) {
        P(interfaceC3848i2, false);
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u0(z30.a aVar, InterfaceC3848i2 interfaceC3848i2) {
        aVar.invoke();
        N(interfaceC3848i2, false);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean v0(EnumC3523u7 it) {
        kotlin.jvm.internal.s.i(it, "it");
        return it != EnumC3523u7.PartiallyExpanded;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 w0(InterfaceC3848i2 interfaceC3848i2) {
        G0(interfaceC3848i2, false);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 x0(a1 a1Var, z30.a aVar, z30.a aVar2, o4.m modifier, z30.a aVar3, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901q.X(modifier) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 131) != 130, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-521226032, i12, -1, "nl.kruidvat.customer.app.ui.account.details.AccountPersonalDetailsScreen.<anonymous>.<anonymous> (AccountDetailsScreen.kt:340)");
            }
            C3602e.e(a1Var, true, x3.f(modifier, 0.0f, 1, null), aVar, aVar2, interfaceC3901q, 48, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean y0(EnumC3523u7 it) {
        kotlin.jvm.internal.s.i(it, "it");
        return it != EnumC3523u7.PartiallyExpanded;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 z0(InterfaceC3848i2 interfaceC3848i2) {
        L(interfaceC3848i2, false);
        return j0.f45804a;
    }
}
