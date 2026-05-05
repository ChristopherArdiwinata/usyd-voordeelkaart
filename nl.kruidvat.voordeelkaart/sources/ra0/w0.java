package ra0;

import ab0.BabyClubJoinState;
import ab0.BabyClubState;
import android.content.Context;
import bz.GandalfUICMessage;
import com.adyen.threeds2.R;
import com.google.android.gms.maps.model.LatLng;
import d90.b;
import ed0.z4;
import java.util.List;
import kk0.CMessagesState;
import kotlin.C1815d0;
import kotlin.C1851m0;
import kotlin.C1864p1;
import kotlin.C1876s1;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC2205g;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import t2.x3;

/* JADX INFO: compiled from: AccountHostScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001aÍ\u0005\u0010E\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\r2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\r2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\r2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140\r2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00140\r2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\r2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00140\r2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00140\r2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00140\r2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00140\r2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00140\r2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00140\r2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u00140!2\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010&\u001a\u0004\u0018\u00010\b2\u0014\u0010'\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\u00140!2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00140\r2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00140\r2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00140\r2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u00140!2\u000e\b\u0002\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00140\r2\u000e\b\u0002\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00140\r2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00140\r2\u0006\u00100\u001a\u00020\b2\u0006\u00101\u001a\u00020\b2\u0006\u00103\u001a\u0002022\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u00140!2\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u00140!2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u00140!2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00140\r2\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00140\r2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00140\r2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00140\r2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00140\r2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00140\r2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00140\r2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00140\r2\u0012\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00140!2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00140\r2\u0012\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00140!2\b\u0010D\u001a\u0004\u0018\u00010CH\u0007¢\u0006\u0004\bE\u0010F¨\u0006M²\u0006\f\u0010H\u001a\u00020G8\nX\u008a\u0084\u0002²\u0006\u000e\u0010J\u001a\u00020I8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010K\u001a\u00020I8\n@\nX\u008a\u008e\u0002²\u0006\u0012\u0010L\u001a\b\u0012\u0004\u0012\u00020I0\r8\nX\u008a\u0084\u0002"}, d2 = {"Le9/m0;", "navController", "Lra0/e1;", "uiState", "Lra0/b1;", "preferencesState", "Lab0/k;", "babyClubState", "Lkc0/a1;", "accountFormStepUseCase", "pointsFormStepUseCase", "editEmailFormStepUseCase", "editPasswordFormStepUseCase", "Lkotlin/Function0;", "Lcom/ovolab/asw/consumer2/utils/Credentials;", "credentialsProvider", "Lra0/c;", "customAction", "", "orderDetailsCode", "Ll30/j0;", "onLogout", "onOpenStores", "onOpenLocationSettings", "onOpenOneTrust", "onOpenLanguageSettings", "onOpenNotificationsSettings", "onUpdateEmail", "onUpdatePassword", "onUpdatePersonalData", "onReloadPersonalData", "onSuggestAddress", "onDeleteAccount", "Lkotlin/Function1;", "Lcom/ovolab/asw/consumer2/network/model/consent/ConsentTemplate;", "onToggleConsent", "Lab0/i;", "babyClubJoinState", "babyClubJoinFormStepUseCase", "onBabyClubBirthDateCheck", "onBabyClubBirthDateSelected", "onBabyClubReset", "onBabyClubSubmitted", "Lcom/ovolab/asw/consumer2/network/model/user/Child;", "onBabyClubRemove", "onBabyClubReload", "onBabyClubRemovePregnancy", "onNavigateToMyKVPage", "babyClubEditChildFormStepUseCase", "babyClubEditExpectedChildFormStepUseCase", "Lkc0/d1;", "babyClubEditBornChildFormUseCase", "onEditChild", "Lab0/k$a;", "onEditExpectedChild", "onUpdateChild", "onUpdateExpectedChild", "onUpdateBornChild", "onBabyClubOptOut", "onForgottenPassword", "onSubmitLoyaltyPoints", "onMedGuideClick", "onOpenCustomerService", "onCheckLoyaltyPoints", "onOpenExternalBrowser", "onBackHome", "onOpenCard", "Lna0/h;", "cartState", "B", "(Le9/m0;Lra0/e1;Lra0/b1;Lab0/k;Lkc0/a1;Lkc0/a1;Lkc0/a1;Lkc0/a1;Lz30/a;Lra0/c;Ljava/lang/String;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/l;Lab0/i;Lkc0/a1;Lz30/l;Lz30/a;Lz30/a;Lz30/a;Lz30/l;Lz30/a;Lz30/a;Lz30/a;Lkc0/a1;Lkc0/a1;Lkc0/d1;Lz30/l;Lz30/l;Lz30/l;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/l;Lz30/a;Lz30/l;Lna0/h;Lz3/q;IIIIIIII)V", "Lkk0/a;", "messagesState", "", "showGenericDialog", "showDeleteAccountDialog", "checkUserGeolocation", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class w0 {

    /* JADX INFO: compiled from: AccountHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.account.AccountHostScreenKt$AccountHostScreen$3$1", f = "AccountHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f65287a;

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
            if (this.f65287a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            d80.a.f23479a.e(new b.AccountProfilePage(null, null, null, 7, null));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AccountHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.account.AccountHostScreenKt$AccountHostScreen$4$1", f = "AccountHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f65288a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AccountUiState f65289b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C1876s1 f65290c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(AccountUiState accountUiState, C1876s1 c1876s1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f65289b = accountUiState;
            this.f65290c = c1876s1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f65289b, this.f65290c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f65288a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (this.f65289b.getUserPosition() != null) {
                C1851m0.T(this.f65290c, "STORES", null, null, 6, null);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AccountHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class c extends kotlin.jvm.internal.a implements z30.a<l30.j0> {
        c(Object obj) {
            super(0, obj, C1876s1.class, "popBackStack", "popBackStack()Z", 8);
        }

        public final void a() {
            ((C1876s1) this.f45098a).V();
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AccountHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f65291a;

        static {
            int[] iArr = new int[ra0.c.values().length];
            try {
                iArr[ra0.c.ORDER_DETAILS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ra0.c.USER_PREFERENCES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f65291a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:262:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x047b  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x04f4  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x053c  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x055c  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x056e  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x057c  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0586  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x05b5  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x05be  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x0692  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x0695  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x06a5  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x06bb  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x06ce  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x06de  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x06ee  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x06ff  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x072a  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x074d  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x074f  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x075b  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x075d  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x0769  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x076b  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x0778  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x077a  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x0783  */
    /* JADX WARN: Removed duplicated region for block: B:482:0x0785  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x078b  */
    /* JADX WARN: Removed duplicated region for block: B:486:0x078d  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x07b3  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x07e7  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x0824  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x0830  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x0834  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x086c  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x086e  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x0878  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x0883  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x089d  */
    /* JADX WARN: Removed duplicated region for block: B:518:0x089f  */
    /* JADX WARN: Removed duplicated region for block: B:521:0x08a7  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x08a9  */
    /* JADX WARN: Removed duplicated region for block: B:525:0x08b3  */
    /* JADX WARN: Removed duplicated region for block: B:526:0x08b5  */
    /* JADX WARN: Removed duplicated region for block: B:529:0x08bd  */
    /* JADX WARN: Removed duplicated region for block: B:530:0x08bf  */
    /* JADX WARN: Removed duplicated region for block: B:533:0x08c7  */
    /* JADX WARN: Removed duplicated region for block: B:534:0x08c9  */
    /* JADX WARN: Removed duplicated region for block: B:537:0x08d1  */
    /* JADX WARN: Removed duplicated region for block: B:538:0x08d3  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x08f1  */
    /* JADX WARN: Removed duplicated region for block: B:542:0x08f3  */
    /* JADX WARN: Removed duplicated region for block: B:545:0x091c  */
    /* JADX WARN: Removed duplicated region for block: B:546:0x091e  */
    /* JADX WARN: Removed duplicated region for block: B:549:0x0928  */
    /* JADX WARN: Removed duplicated region for block: B:550:0x092a  */
    /* JADX WARN: Removed duplicated region for block: B:553:0x0932  */
    /* JADX WARN: Removed duplicated region for block: B:554:0x0934  */
    /* JADX WARN: Removed duplicated region for block: B:557:0x0940  */
    /* JADX WARN: Removed duplicated region for block: B:558:0x0942  */
    /* JADX WARN: Removed duplicated region for block: B:561:0x0949  */
    /* JADX WARN: Removed duplicated region for block: B:562:0x094b  */
    /* JADX WARN: Removed duplicated region for block: B:565:0x0953  */
    /* JADX WARN: Removed duplicated region for block: B:566:0x0955  */
    /* JADX WARN: Removed duplicated region for block: B:569:0x096e  */
    /* JADX WARN: Removed duplicated region for block: B:570:0x0970  */
    /* JADX WARN: Removed duplicated region for block: B:573:0x097b  */
    /* JADX WARN: Removed duplicated region for block: B:574:0x097d  */
    /* JADX WARN: Removed duplicated region for block: B:577:0x0988  */
    /* JADX WARN: Removed duplicated region for block: B:578:0x098a  */
    /* JADX WARN: Removed duplicated region for block: B:581:0x0995  */
    /* JADX WARN: Removed duplicated region for block: B:582:0x0997  */
    /* JADX WARN: Removed duplicated region for block: B:585:0x09a1  */
    /* JADX WARN: Removed duplicated region for block: B:586:0x09a3  */
    /* JADX WARN: Removed duplicated region for block: B:589:0x09ae  */
    /* JADX WARN: Removed duplicated region for block: B:590:0x09b0  */
    /* JADX WARN: Removed duplicated region for block: B:593:0x09bd  */
    /* JADX WARN: Removed duplicated region for block: B:594:0x09bf  */
    /* JADX WARN: Removed duplicated region for block: B:597:0x09ca  */
    /* JADX WARN: Removed duplicated region for block: B:598:0x09cc  */
    /* JADX WARN: Removed duplicated region for block: B:601:0x09f1  */
    /* JADX WARN: Removed duplicated region for block: B:602:0x09f3  */
    /* JADX WARN: Removed duplicated region for block: B:605:0x09fe  */
    /* JADX WARN: Removed duplicated region for block: B:606:0x0a00  */
    /* JADX WARN: Removed duplicated region for block: B:609:0x0a0b  */
    /* JADX WARN: Removed duplicated region for block: B:610:0x0a0d  */
    /* JADX WARN: Removed duplicated region for block: B:613:0x0a17  */
    /* JADX WARN: Removed duplicated region for block: B:614:0x0a19  */
    /* JADX WARN: Removed duplicated region for block: B:617:0x0a24  */
    /* JADX WARN: Removed duplicated region for block: B:618:0x0a26  */
    /* JADX WARN: Removed duplicated region for block: B:621:0x0a33  */
    /* JADX WARN: Removed duplicated region for block: B:622:0x0a35  */
    /* JADX WARN: Removed duplicated region for block: B:625:0x0a40  */
    /* JADX WARN: Removed duplicated region for block: B:626:0x0a42  */
    /* JADX WARN: Removed duplicated region for block: B:629:0x0a5a  */
    /* JADX WARN: Removed duplicated region for block: B:630:0x0a5c  */
    /* JADX WARN: Removed duplicated region for block: B:633:0x0a69  */
    /* JADX WARN: Removed duplicated region for block: B:634:0x0a6b  */
    /* JADX WARN: Removed duplicated region for block: B:637:0x0a73  */
    /* JADX WARN: Removed duplicated region for block: B:638:0x0a75  */
    /* JADX WARN: Removed duplicated region for block: B:641:0x0a7d  */
    /* JADX WARN: Removed duplicated region for block: B:642:0x0a7f  */
    /* JADX WARN: Removed duplicated region for block: B:645:0x0a86  */
    /* JADX WARN: Removed duplicated region for block: B:646:0x0a88  */
    /* JADX WARN: Removed duplicated region for block: B:649:0x0a90  */
    /* JADX WARN: Removed duplicated region for block: B:650:0x0a93  */
    /* JADX WARN: Removed duplicated region for block: B:657:0x0ab9  */
    /* JADX WARN: Removed duplicated region for block: B:667:0x0b81  */
    /* JADX WARN: Removed duplicated region for block: B:670:0x0ba8  */
    /* JADX WARN: Removed duplicated region for block: B:672:0x0bec  */
    /* JADX WARN: Removed duplicated region for block: B:675:0x0bfc  */
    /* JADX WARN: Removed duplicated region for block: B:677:0x0c08  */
    /* JADX WARN: Removed duplicated region for block: B:680:0x0c1a  */
    /* JADX WARN: Removed duplicated region for block: B:682:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void B(final kotlin.C1851m0 r66, final ra0.AccountUiState r67, final ra0.AccountPreferencesState r68, final ab0.BabyClubState r69, final kc0.a1 r70, final kc0.a1 r71, final kc0.a1 r72, final kc0.a1 r73, final z30.a<com.ovolab.asw.consumer2.utils.Credentials> r74, ra0.c r75, java.lang.String r76, final z30.a<l30.j0> r77, final z30.a<l30.j0> r78, final z30.a<l30.j0> r79, final z30.a<l30.j0> r80, final z30.a<l30.j0> r81, final z30.a<l30.j0> r82, final z30.a<l30.j0> r83, final z30.a<l30.j0> r84, final z30.a<l30.j0> r85, final z30.a<l30.j0> r86, final z30.a<l30.j0> r87, final z30.a<l30.j0> r88, final z30.l<? super com.ovolab.asw.consumer2.network.model.consent.ConsentTemplate, l30.j0> r89, final ab0.BabyClubJoinState r90, final kc0.a1 r91, final z30.l<? super java.lang.String, l30.j0> r92, final z30.a<l30.j0> r93, final z30.a<l30.j0> r94, final z30.a<l30.j0> r95, final z30.l<? super com.ovolab.asw.consumer2.network.model.user.Child, l30.j0> r96, z30.a<l30.j0> r97, z30.a<l30.j0> r98, final z30.a<l30.j0> r99, final kc0.a1 r100, final kc0.a1 r101, final kc0.d1 r102, final z30.l<? super com.ovolab.asw.consumer2.network.model.user.Child, l30.j0> r103, final z30.l<? super ab0.BabyClubState.Pregnancy, l30.j0> r104, final z30.l<? super com.ovolab.asw.consumer2.network.model.user.Child, l30.j0> r105, final z30.a<l30.j0> r106, final z30.a<l30.j0> r107, final z30.a<l30.j0> r108, final z30.a<l30.j0> r109, final z30.a<l30.j0> r110, final z30.a<l30.j0> r111, final z30.a<l30.j0> r112, final z30.a<l30.j0> r113, final z30.l<? super java.lang.String, l30.j0> r114, final z30.a<l30.j0> r115, final z30.l<? super java.lang.String, l30.j0> r116, final na0.h r117, kotlin.InterfaceC3901q r118, final int r119, final int r120, final int r121, final int r122, final int r123, final int r124, final int r125, final int r126) {
        /*
            Method dump skipped, instruction units count: 3224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ra0.w0.B(e9.m0, ra0.e1, ra0.b1, ab0.k, kc0.a1, kc0.a1, kc0.a1, kc0.a1, z30.a, ra0.c, java.lang.String, z30.a, z30.a, z30.a, z30.a, z30.a, z30.a, z30.a, z30.a, z30.a, z30.a, z30.a, z30.a, z30.l, ab0.i, kc0.a1, z30.l, z30.a, z30.a, z30.a, z30.l, z30.a, z30.a, z30.a, kc0.a1, kc0.a1, kc0.d1, z30.l, z30.l, z30.l, z30.a, z30.a, z30.a, z30.a, z30.a, z30.a, z30.a, z30.a, z30.l, z30.a, z30.l, na0.h, z3.q, int, int, int, int, int, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 C() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 D() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 E(AccountUiState accountUiState, C1851m0 c1851m0, C1876s1 c1876s1, z30.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4, z30.a aVar5, final z30.l lVar, ra0.a action) {
        kotlin.jvm.internal.s.i(action, "action");
        ra0.b.b(action, accountUiState, c1851m0, c1876s1, null, aVar, aVar2, aVar3, aVar4, null, aVar5, new z30.l() { // from class: ra0.d0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return w0.F(lVar, (String) obj);
            }
        }, 264, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 F(z30.l lVar, String url) {
        kotlin.jvm.internal.s.i(url, "url");
        lVar.invoke(url);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean G(Context context) {
        return b7.a.a(context, "android.permission.ACCESS_FINE_LOCATION") == 0;
    }

    private static final z30.a<Boolean> H(InterfaceC3848i2<z30.a<Boolean>> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 I(final AccountUiState accountUiState, final C1851m0 c1851m0, final C1876s1 c1876s1, final z30.a aVar, final z30.a aVar2, final z30.a aVar3, final z30.a aVar4, final z30.a aVar5, final z30.l lVar, final z30.l lVar2, final InterfaceC3928t5 interfaceC3928t5, final InterfaceC3848i2 interfaceC3848i2, final z30.l lVar3, final AccountPreferencesState accountPreferencesState, final z30.l lVar4, final BabyClubState babyClubState, final kc0.a1 a1Var, final kc0.a1 a1Var2, final kc0.a1 a1Var3, final z30.a aVar6, final z30.a aVar7, final z30.a aVar8, final z30.a aVar9, final z30.a aVar10, final z30.a aVar11, final BabyClubJoinState babyClubJoinState, final kc0.a1 a1Var4, final z30.l lVar5, final z30.a aVar12, final z30.a aVar13, final z30.a aVar14, final z30.l lVar6, final z30.a aVar15, final z30.a aVar16, final z30.a aVar17, final kc0.a1 a1Var5, final kc0.a1 a1Var6, final kc0.d1 d1Var, final z30.l lVar7, final z30.l lVar8, final z30.l lVar9, final z30.a aVar18, final z30.a aVar19, final z30.a aVar20, final InterfaceC3848i2 interfaceC3848i22, final z30.a aVar21, final kc0.a1 a1Var7, final z30.a aVar22, final z30.a aVar23, final String str, final z30.a aVar24, final z30.l lVar10, final z30.a aVar25, final na0.h hVar, C1864p1 KVNavHost) {
        kotlin.jvm.internal.s.i(KVNavHost, "$this$KVNavHost");
        g9.s.c(KVNavHost, "ACCOUNT_PAGE", null, null, null, null, null, null, null, h4.m.c(527802719, true, new z30.r() { // from class: ra0.u0
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return w0.J(accountUiState, c1851m0, c1876s1, aVar, aVar2, aVar3, aVar4, aVar5, lVar, lVar2, interfaceC3928t5, interfaceC3848i2, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        g9.s.c(KVNavHost, "ACCOUNT_PRIVACY", null, null, null, null, null, null, null, h4.m.c(-1116449962, true, new z30.r() { // from class: ra0.v0
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return w0.M(accountUiState, c1876s1, lVar3, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        g9.s.c(KVNavHost, "ACCOUNT_TERMS_CONDITIONS", null, null, null, null, null, null, null, h4.m.c(1917175511, true, new z30.r() { // from class: ra0.w
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return w0.N(accountUiState, c1876s1, lVar3, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        g9.s.c(KVNavHost, "USER_PREFERENCES", null, null, null, null, null, null, null, h4.m.c(655833688, true, new z30.r() { // from class: ra0.x
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return w0.O(accountPreferencesState, lVar4, c1876s1, c1851m0, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        g9.s.c(KVNavHost, "PERSONAL_DETAILS", null, null, null, null, null, null, null, h4.m.c(-605508135, true, new z30.r() { // from class: ra0.y
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return w0.Q(babyClubState, a1Var, a1Var2, a1Var3, aVar6, c1876s1, aVar7, aVar8, aVar9, aVar10, aVar11, babyClubJoinState, a1Var4, lVar5, aVar12, aVar13, aVar14, lVar6, aVar15, aVar16, aVar17, a1Var5, a1Var6, d1Var, lVar7, lVar8, lVar9, aVar18, aVar19, aVar20, interfaceC3848i22, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        g9.s.c(KVNavHost, "BABY_CLUB_OPT_OUT", null, null, null, null, null, null, null, h4.m.c(-1866849958, true, new z30.r() { // from class: ra0.z
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return w0.T(babyClubState, aVar21, c1876s1, aVar15, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        g9.s.c(KVNavHost, "ADD_POINTS", null, null, null, null, null, null, null, h4.m.c(1166775515, true, new z30.r() { // from class: ra0.a0
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return w0.V(a1Var7, c1876s1, aVar22, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        g9.s.c(KVNavHost, "STORES", null, null, null, null, null, null, null, h4.m.c(-94566308, true, new z30.r() { // from class: ra0.b0
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return w0.X(accountUiState, c1876s1, aVar23, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        g9.s.c(KVNavHost, "ORDERS", null, null, null, null, null, null, null, h4.m.c(-1355908131, true, new z30.r() { // from class: ra0.c0
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return w0.Z(c1876s1, str, aVar4, aVar24, lVar10, aVar25, hVar, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 J(final AccountUiState accountUiState, C1851m0 c1851m0, final C1876s1 c1876s1, z30.a aVar, z30.a aVar2, final z30.a aVar3, z30.a aVar4, z30.a aVar5, final z30.l lVar, z30.l lVar2, InterfaceC3928t5 interfaceC3928t5, final InterfaceC3848i2 interfaceC3848i2, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(composable, "$this$composable");
        kotlin.jvm.internal.s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(527802719, i11, -1, "nl.kruidvat.customer.app.ui.account.AccountHostScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AccountHostScreen.kt:183)");
        }
        a70.c<GandalfUICMessage> cVarB = d0(interfaceC3928t5).b();
        boolean zG = interfaceC3901q.G(accountUiState) | interfaceC3901q.G(c1876s1) | interfaceC3901q.X(aVar3);
        Object objE = interfaceC3901q.E();
        if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new z30.a() { // from class: ra0.f0
                @Override // z30.a
                public final Object invoke() {
                    return w0.K(accountUiState, c1876s1, aVar3, interfaceC3848i2);
                }
            };
            interfaceC3901q.w(objE);
        }
        z30.a aVar6 = (z30.a) objE;
        boolean zX = interfaceC3901q.X(lVar);
        Object objE2 = interfaceC3901q.E();
        if (zX || objE2 == InterfaceC3901q.INSTANCE.a()) {
            objE2 = new z30.l() { // from class: ra0.h0
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return w0.L(lVar, (String) obj);
                }
            };
            interfaceC3901q.w(objE2);
        }
        xa0.s.w(accountUiState, c1851m0, c1876s1, aVar, aVar2, aVar6, aVar4, aVar5, (z30.l) objE2, cVarB, lVar2, interfaceC3901q, GandalfUICMessage.f11447i << 27, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 K(AccountUiState accountUiState, C1876s1 c1876s1, z30.a aVar, InterfaceC3848i2 interfaceC3848i2) {
        if (H(interfaceC3848i2).invoke().booleanValue() && accountUiState.getUserPosition() == null) {
            aVar.invoke();
        } else {
            C1851m0.T(c1876s1, "STORES", null, null, 6, null);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 L(z30.l lVar, String url) {
        kotlin.jvm.internal.s.i(url, "url");
        lVar.invoke(url);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 M(AccountUiState accountUiState, C1876s1 c1876s1, z30.l lVar, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(composable, "$this$composable");
        kotlin.jvm.internal.s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(-1116449962, i11, -1, "nl.kruidvat.customer.app.ui.account.AccountHostScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AccountHostScreen.kt:215)");
        }
        o4.m mVarF = x3.f(o4.m.INSTANCE, 0.0f, 1, null);
        List<x0> listF = accountUiState.f();
        if (listF == null) {
            listF = kotlin.collections.u.n();
        }
        xa0.y.f(mVarF, c1876s1, listF, lVar, interfaceC3901q, 6, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 N(AccountUiState accountUiState, C1876s1 c1876s1, z30.l lVar, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(composable, "$this$composable");
        kotlin.jvm.internal.s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(1917175511, i11, -1, "nl.kruidvat.customer.app.ui.account.AccountHostScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AccountHostScreen.kt:224)");
        }
        o4.m mVarF = x3.f(o4.m.INSTANCE, 0.0f, 1, null);
        List<x0> listH = accountUiState.h();
        if (listH == null) {
            listH = kotlin.collections.u.n();
        }
        xa0.e0.f(mVarF, c1876s1, listH, lVar, interfaceC3901q, 6, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 O(AccountPreferencesState accountPreferencesState, z30.l lVar, final C1876s1 c1876s1, final C1851m0 c1851m0, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(composable, "$this$composable");
        kotlin.jvm.internal.s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(655833688, i11, -1, "nl.kruidvat.customer.app.ui.account.AccountHostScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AccountHostScreen.kt:233)");
        }
        boolean zG = interfaceC3901q.G(c1876s1) | interfaceC3901q.G(c1851m0);
        Object objE = interfaceC3901q.E();
        if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new z30.a() { // from class: ra0.e0
                @Override // z30.a
                public final Object invoke() {
                    return w0.P(c1876s1, c1851m0);
                }
            };
            interfaceC3901q.w(objE);
        }
        xa0.m0.h(accountPreferencesState, lVar, (z30.a) objE, interfaceC3901q, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 P(C1876s1 c1876s1, C1851m0 c1851m0) {
        if (c1876s1.A() != null) {
            c1876s1.V();
        } else {
            c1851m0.V();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Q(BabyClubState babyClubState, kc0.a1 a1Var, kc0.a1 a1Var2, kc0.a1 a1Var3, z30.a aVar, final C1876s1 c1876s1, z30.a aVar2, z30.a aVar3, z30.a aVar4, z30.a aVar5, z30.a aVar6, BabyClubJoinState babyClubJoinState, kc0.a1 a1Var4, z30.l lVar, z30.a aVar7, z30.a aVar8, z30.a aVar9, z30.l lVar2, z30.a aVar10, z30.a aVar11, z30.a aVar12, kc0.a1 a1Var5, kc0.a1 a1Var6, kc0.d1 d1Var, z30.l lVar3, z30.l lVar4, z30.l lVar5, z30.a aVar13, z30.a aVar14, z30.a aVar15, final InterfaceC3848i2 interfaceC3848i2, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(composable, "$this$composable");
        kotlin.jvm.internal.s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(-605508135, i11, -1, "nl.kruidvat.customer.app.ui.account.AccountHostScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AccountHostScreen.kt:247)");
        }
        boolean zG = interfaceC3901q.G(c1876s1);
        Object objE = interfaceC3901q.E();
        if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new c(c1876s1);
            interfaceC3901q.w(objE);
        }
        z30.a aVar16 = (z30.a) objE;
        Object objE2 = interfaceC3901q.E();
        InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
        if (objE2 == companion.a()) {
            objE2 = new z30.a() { // from class: ra0.k0
                @Override // z30.a
                public final Object invoke() {
                    return w0.R(interfaceC3848i2);
                }
            };
            interfaceC3901q.w(objE2);
        }
        z30.a aVar17 = (z30.a) objE2;
        boolean zG2 = interfaceC3901q.G(c1876s1);
        Object objE3 = interfaceC3901q.E();
        if (zG2 || objE3 == companion.a()) {
            objE3 = new z30.a() { // from class: ra0.l0
                @Override // z30.a
                public final Object invoke() {
                    return w0.S(c1876s1);
                }
            };
            interfaceC3901q.w(objE3);
        }
        ta0.h0.H(babyClubState, a1Var, a1Var2, a1Var3, aVar, aVar16, aVar2, aVar3, aVar4, aVar5, aVar6, aVar17, babyClubJoinState, a1Var4, lVar, aVar7, aVar8, aVar9, lVar2, aVar10, aVar11, aVar12, a1Var5, a1Var6, d1Var, lVar3, lVar4, lVar5, aVar13, aVar14, (z30.a) objE3, aVar15, interfaceC3901q, 0, 48, 0, 0, 0, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 R(InterfaceC3848i2 interfaceC3848i2) {
        g0(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 S(C1876s1 c1876s1) {
        C1851m0.T(c1876s1, "BABY_CLUB_OPT_OUT", null, null, 6, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 T(final BabyClubState babyClubState, z30.a aVar, final C1876s1 c1876s1, final z30.a aVar2, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(composable, "$this$composable");
        kotlin.jvm.internal.s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(-1866849958, i11, -1, "nl.kruidvat.customer.app.ui.account.AccountHostScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AccountHostScreen.kt:286)");
        }
        boolean zG = interfaceC3901q.G(c1876s1) | interfaceC3901q.G(babyClubState) | interfaceC3901q.X(aVar2);
        Object objE = interfaceC3901q.E();
        if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new z30.a() { // from class: ra0.j0
                @Override // z30.a
                public final Object invoke() {
                    return w0.U(c1876s1, babyClubState, aVar2);
                }
            };
            interfaceC3901q.w(objE);
        }
        db0.h.h(babyClubState, aVar, (z30.a) objE, interfaceC3901q, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 U(C1876s1 c1876s1, BabyClubState babyClubState, z30.a aVar) {
        c1876s1.V();
        if (kotlin.jvm.internal.s.e(babyClubState.getIsOptOut(), Boolean.TRUE)) {
            aVar.invoke();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 V(kc0.a1 a1Var, final C1876s1 c1876s1, z30.a aVar, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(composable, "$this$composable");
        kotlin.jvm.internal.s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(1166775515, i11, -1, "nl.kruidvat.customer.app.ui.account.AccountHostScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AccountHostScreen.kt:299)");
        }
        boolean zG = interfaceC3901q.G(c1876s1);
        Object objE = interfaceC3901q.E();
        if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new z30.a() { // from class: ra0.n0
                @Override // z30.a
                public final Object invoke() {
                    return w0.W(c1876s1);
                }
            };
            interfaceC3901q.w(objE);
        }
        xa0.y0.q(a1Var, (z30.a) objE, aVar, interfaceC3901q, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 W(C1876s1 c1876s1) {
        c1876s1.V();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 X(AccountUiState accountUiState, final C1876s1 c1876s1, z30.a aVar, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(composable, "$this$composable");
        kotlin.jvm.internal.s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(-94566308, i11, -1, "nl.kruidvat.customer.app.ui.account.AccountHostScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AccountHostScreen.kt:307)");
        }
        o4.m mVarF = x3.f(o4.m.INSTANCE, 0.0f, 1, null);
        LatLng userPosition = accountUiState.getUserPosition();
        boolean zG = interfaceC3901q.G(c1876s1);
        Object objE = interfaceC3901q.E();
        if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new z30.a() { // from class: ra0.m0
                @Override // z30.a
                public final Object invoke() {
                    return w0.Y(c1876s1);
                }
            };
            interfaceC3901q.w(objE);
        }
        zd0.v0.d0(mVarF, userPosition, false, (z30.a) objE, aVar, interfaceC3901q, 6, 4);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Y(C1876s1 c1876s1) {
        c1876s1.V();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Z(final C1876s1 c1876s1, String str, z30.a aVar, z30.a aVar2, z30.l lVar, z30.a aVar3, na0.h hVar, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(composable, "$this$composable");
        kotlin.jvm.internal.s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(-1355908131, i11, -1, "nl.kruidvat.customer.app.ui.account.AccountHostScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AccountHostScreen.kt:317)");
        }
        o4.m mVarF = x3.f(o4.m.INSTANCE, 0.0f, 1, null);
        boolean zG = interfaceC3901q.G(c1876s1);
        Object objE = interfaceC3901q.E();
        if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new z30.a() { // from class: ra0.i0
                @Override // z30.a
                public final Object invoke() {
                    return w0.a0(c1876s1);
                }
            };
            interfaceC3901q.w(objE);
        }
        z4.r(mVarF, (z30.a) objE, str, aVar, aVar2, lVar, aVar3, hVar, interfaceC3901q, 6, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 a0(C1876s1 c1876s1) {
        c1876s1.V();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 b0(InterfaceC3848i2 interfaceC3848i2) {
        g0(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 c0(C1851m0 c1851m0, AccountUiState accountUiState, AccountPreferencesState accountPreferencesState, BabyClubState babyClubState, kc0.a1 a1Var, kc0.a1 a1Var2, kc0.a1 a1Var3, kc0.a1 a1Var4, z30.a aVar, ra0.c cVar, String str, z30.a aVar2, z30.a aVar3, z30.a aVar4, z30.a aVar5, z30.a aVar6, z30.a aVar7, z30.a aVar8, z30.a aVar9, z30.a aVar10, z30.a aVar11, z30.a aVar12, z30.a aVar13, z30.l lVar, BabyClubJoinState babyClubJoinState, kc0.a1 a1Var5, z30.l lVar2, z30.a aVar14, z30.a aVar15, z30.a aVar16, z30.l lVar3, z30.a aVar17, z30.a aVar18, z30.a aVar19, kc0.a1 a1Var6, kc0.a1 a1Var7, kc0.d1 d1Var, z30.l lVar4, z30.l lVar5, z30.l lVar6, z30.a aVar20, z30.a aVar21, z30.a aVar22, z30.a aVar23, z30.a aVar24, z30.a aVar25, z30.a aVar26, z30.a aVar27, z30.l lVar7, z30.a aVar28, z30.l lVar8, na0.h hVar, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, InterfaceC3901q interfaceC3901q, int i19) {
        B(c1851m0, accountUiState, accountPreferencesState, babyClubState, a1Var, a1Var2, a1Var3, a1Var4, aVar, cVar, str, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10, aVar11, aVar12, aVar13, lVar, babyClubJoinState, a1Var5, lVar2, aVar14, aVar15, aVar16, lVar3, aVar17, aVar18, aVar19, a1Var6, a1Var7, d1Var, lVar4, lVar5, lVar6, aVar20, aVar21, aVar22, aVar23, aVar24, aVar25, aVar26, aVar27, lVar7, aVar28, lVar8, hVar, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), C3905q3.a(i13), C3905q3.a(i14), C3905q3.a(i15), C3905q3.a(i16), i17, i18);
        return l30.j0.f45804a;
    }

    private static final CMessagesState d0(InterfaceC3928t5<CMessagesState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e0(z30.l lVar, String url) {
        kotlin.jvm.internal.s.i(url, "url");
        lVar.invoke(url);
        return l30.j0.f45804a;
    }

    private static final boolean f0(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void g0(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }
}
