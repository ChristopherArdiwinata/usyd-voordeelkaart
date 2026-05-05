package nl.kruidvat.customer.app.ui.account.mycard;

import android.app.Activity;
import android.app.Application;
import androidx.view.C1408o;
import androidx.view.e1;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.error.ApiError;
import com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyInformation;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import i70.b0;
import i70.g;
import i70.h;
import i70.p0;
import i70.r0;
import ie0.z;
import java.util.List;
import kotlin.C1427h;
import kotlin.C2180d;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import nl.kruidvat.customer.app.core.KVApp;
import uc0.MyKvAdvantage;
import z30.l;

/* JADX INFO: compiled from: MyCardViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001\"B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00180\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lnl/kruidvat/customer/app/ui/account/mycard/a;", "Lpa0/c;", "Landroid/app/Application;", "app", "Lfe0/d;", "googleWalletRepository", "Lie0/z;", "loyaltyUseCase", "<init>", "(Landroid/app/Application;Lfe0/d;Lie0/z;)V", "Ll30/j0;", "M", "()V", "K", "Landroid/app/Activity;", "activity", i.f21753n, "(Landroid/app/Activity;)V", "N", "g", "Lfe0/d;", "h", "Lie0/z;", "Li70/b0;", "Lnl/kruidvat/customer/app/ui/account/mycard/a$a;", "i", "Li70/b0;", "_uiState", "Li70/p0;", "j", "Li70/p0;", i.f21760u, "()Li70/p0;", "uiState", "a", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a extends pa0.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final C2180d googleWalletRepository;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final z loyaltyUseCase;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final b0<MyCardUiState> _uiState;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final p0<MyCardUiState> uiState;

    /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.account.mycard.a$a, reason: collision with other inner class name and from toString */
    /* JADX INFO: compiled from: MyCardViewModel.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJP\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010\u0012R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\"\u0010&\u001a\u0004\b \u0010'¨\u0006("}, d2 = {"Lnl/kruidvat/customer/app/ui/account/mycard/a$a;", "", "", "isLoading", "Lcom/ovolab/asw/consumer2/network/model/error/ApiError;", "error", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "", "cardNumber", "", "Luc0/i1;", "advantages", "<init>", "(ZLcom/ovolab/asw/consumer2/network/model/error/ApiError;Lcom/ovolab/asw/consumer2/network/model/user/User;Ljava/lang/String;Ljava/util/List;)V", "a", "(ZLcom/ovolab/asw/consumer2/network/model/error/ApiError;Lcom/ovolab/asw/consumer2/network/model/user/User;Ljava/lang/String;Ljava/util/List;)Lnl/kruidvat/customer/app/ui/account/mycard/a$a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "f", "()Z", "b", "Lcom/ovolab/asw/consumer2/network/model/error/ApiError;", "getError", "()Lcom/ovolab/asw/consumer2/network/model/error/ApiError;", "c", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "e", "()Lcom/ovolab/asw/consumer2/network/model/user/User;", "d", "Ljava/lang/String;", "Ljava/util/List;", "()Ljava/util/List;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class MyCardUiState {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean isLoading;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final ApiError error;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final User user;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String cardNumber;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        private final List<MyKvAdvantage> advantages;

        public MyCardUiState() {
            this(false, null, null, null, null, 31, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MyCardUiState b(MyCardUiState myCardUiState, boolean z11, ApiError apiError, User user, String str, List list, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                z11 = myCardUiState.isLoading;
            }
            if ((i11 & 2) != 0) {
                apiError = myCardUiState.error;
            }
            if ((i11 & 4) != 0) {
                user = myCardUiState.user;
            }
            if ((i11 & 8) != 0) {
                str = myCardUiState.cardNumber;
            }
            if ((i11 & 16) != 0) {
                list = myCardUiState.advantages;
            }
            List list2 = list;
            User user2 = user;
            return myCardUiState.a(z11, apiError, user2, str, list2);
        }

        public final MyCardUiState a(boolean isLoading, ApiError error, User user, String cardNumber, List<MyKvAdvantage> advantages) {
            return new MyCardUiState(isLoading, error, user, cardNumber, advantages);
        }

        public final List<MyKvAdvantage> c() {
            return this.advantages;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getCardNumber() {
            return this.cardNumber;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final User getUser() {
            return this.user;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MyCardUiState)) {
                return false;
            }
            MyCardUiState myCardUiState = (MyCardUiState) other;
            return this.isLoading == myCardUiState.isLoading && s.e(this.error, myCardUiState.error) && s.e(this.user, myCardUiState.user) && s.e(this.cardNumber, myCardUiState.cardNumber) && s.e(this.advantages, myCardUiState.advantages);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getIsLoading() {
            return this.isLoading;
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.isLoading) * 31;
            ApiError apiError = this.error;
            int iHashCode2 = (iHashCode + (apiError == null ? 0 : apiError.hashCode())) * 31;
            User user = this.user;
            int iHashCode3 = (iHashCode2 + (user == null ? 0 : user.hashCode())) * 31;
            String str = this.cardNumber;
            int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
            List<MyKvAdvantage> list = this.advantages;
            return iHashCode4 + (list != null ? list.hashCode() : 0);
        }

        public String toString() {
            return "MyCardUiState(isLoading=" + this.isLoading + ", error=" + this.error + ", user=" + this.user + ", cardNumber=" + this.cardNumber + ", advantages=" + this.advantages + ")";
        }

        public MyCardUiState(boolean z11, ApiError apiError, User user, String str, List<MyKvAdvantage> list) {
            this.isLoading = z11;
            this.error = apiError;
            this.user = user;
            this.cardNumber = str;
            this.advantages = list;
        }

        /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
            java.lang.NullPointerException
            */
        public /* synthetic */ MyCardUiState(boolean r2, com.ovolab.asw.consumer2.network.model.error.ApiError r3, com.ovolab.asw.consumer2.network.model.user.User r4, java.lang.String r5, java.util.List r6, int r7, kotlin.jvm.internal.DefaultConstructorMarker r8) {
            /*
                r1 = this;
                r8 = r7 & 1
                if (r8 == 0) goto L5
                r2 = 1
            L5:
                r8 = r7 & 2
                r0 = 0
                if (r8 == 0) goto Lb
                r3 = r0
            Lb:
                r8 = r7 & 4
                if (r8 == 0) goto L10
                r4 = r0
            L10:
                r8 = r7 & 8
                if (r8 == 0) goto L15
                r5 = r0
            L15:
                r7 = r7 & 16
                if (r7 == 0) goto L20
                r8 = r0
                r6 = r4
                r7 = r5
                r4 = r2
                r5 = r3
                r3 = r1
                goto L26
            L20:
                r8 = r6
                r7 = r5
                r5 = r3
                r6 = r4
                r3 = r1
                r4 = r2
            L26:
                r3.<init>(r4, r5, r6, r7, r8)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.account.mycard.a.MyCardUiState.<init>(boolean, com.ovolab.asw.consumer2.network.model.error.ApiError, com.ovolab.asw.consumer2.network.model.user.User, java.lang.String, java.util.List, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }
    }

    /* JADX INFO: compiled from: MyCardViewModel.kt */
    @f(c = "nl.kruidvat.customer.app.ui.account.mycard.MyCardViewModel$subscribeToUserChanges$1", f = "MyCardViewModel.kt", l = {37}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {2, 2, 0})
    static final class b extends m implements l<Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f53029a;

        /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.account.mycard.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MyCardViewModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C0827a<T> implements h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ a f53031a;

            C0827a(a aVar) {
                this.f53031a = aVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // i70.h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(User user, Continuation<? super j0> continuation) {
                if (user != null) {
                    b0 b0Var = this.f53031a._uiState;
                    while (true) {
                        Object value = b0Var.getValue();
                        MyCardUiState myCardUiState = (MyCardUiState) value;
                        LoyaltyInformation loyaltyInformation = user.getLoyaltyInformation();
                        User user2 = user;
                        if (b0Var.d(value, MyCardUiState.b(myCardUiState, false, null, user2, loyaltyInformation != null ? loyaltyInformation.getCardNumber() : null, null, 18, null))) {
                            break;
                        }
                        user = user2;
                    }
                }
                return j0.f45804a;
            }
        }

        b(Continuation<? super b> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return a.this.new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f53029a;
            if (i11 == 0) {
                v.b(obj);
                g gVarA = C1408o.a(KVApp.INSTANCE.get().getUser());
                C0827a c0827a = new C0827a(a.this);
                this.f53029a = 1;
                if (gVarA.collect(c0827a, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super j0> continuation) {
            return ((b) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: compiled from: MyCardViewModel.kt */
    @f(c = "nl.kruidvat.customer.app.ui.account.mycard.MyCardViewModel$updateUser$1", f = "MyCardViewModel.kt", l = {R.styleable.AppCompatTheme_windowFixedHeightMinor, R.styleable.AppCompatTheme_windowFixedWidthMajor}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {2, 2, 0})
    static final class c extends m implements l<Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f53032a;

        c(Continuation<? super c> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return a.this.new c(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0069, code lost:
        
            if (ie0.z.b(r13, false, r12, 1, null) == r0) goto L18;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r12.f53032a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L20
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                l30.v.b(r13)
                r8 = r12
                goto L6c
            L13:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r0)
                throw r13
            L1b:
                l30.v.b(r13)
                r8 = r12
                goto L5b
            L20:
                l30.v.b(r13)
                nl.kruidvat.customer.app.ui.account.mycard.a r13 = nl.kruidvat.customer.app.ui.account.mycard.a.this
                i70.b0 r13 = nl.kruidvat.customer.app.ui.account.mycard.a.G(r13)
            L29:
                java.lang.Object r1 = r13.getValue()
                r4 = r1
                nl.kruidvat.customer.app.ui.account.mycard.a$a r4 = (nl.kruidvat.customer.app.ui.account.mycard.a.MyCardUiState) r4
                r10 = 30
                r11 = 0
                r5 = 1
                r6 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                nl.kruidvat.customer.app.ui.account.mycard.a$a r4 = nl.kruidvat.customer.app.ui.account.mycard.a.MyCardUiState.b(r4, r5, r6, r7, r8, r9, r10, r11)
                boolean r1 = r13.d(r1, r4)
                if (r1 == 0) goto L6f
                nl.kruidvat.customer.app.core.KVApp$a r13 = nl.kruidvat.customer.app.core.KVApp.INSTANCE
                com.ovolab.asw.consumer2.network.network.ApiManager r13 = r13.getApis()
                com.ovolab.asw.consumer2.network.network.controller.UserController r4 = r13.getUserController()
                r12.f53032a = r3
                r5 = 0
                r6 = 0
                r7 = 0
                r9 = 7
                r10 = 0
                r8 = r12
                java.lang.Object r13 = com.ovolab.asw.consumer2.network.network.controller.UserController.getUser$default(r4, r5, r6, r7, r8, r9, r10)
                if (r13 != r0) goto L5b
                goto L6b
            L5b:
                nl.kruidvat.customer.app.ui.account.mycard.a r13 = nl.kruidvat.customer.app.ui.account.mycard.a.this
                ie0.z r13 = nl.kruidvat.customer.app.ui.account.mycard.a.F(r13)
                r8.f53032a = r2
                r1 = 0
                r2 = 0
                java.lang.Object r13 = ie0.z.b(r13, r1, r12, r3, r2)
                if (r13 != r0) goto L6c
            L6b:
                return r0
            L6c:
                l30.j0 r13 = l30.j0.f45804a
                return r13
            L6f:
                r8 = r12
                goto L29
            */
            throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.account.mycard.a.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super j0> continuation) {
            return ((c) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Application app2, C2180d googleWalletRepository, z loyaltyUseCase) {
        super(app2);
        s.i(app2, "app");
        s.i(googleWalletRepository, "googleWalletRepository");
        s.i(loyaltyUseCase, "loyaltyUseCase");
        this.googleWalletRepository = googleWalletRepository;
        this.loyaltyUseCase = loyaltyUseCase;
        b0<MyCardUiState> b0VarA = r0.a(new MyCardUiState(false, null, null, null, null, 31, null));
        this._uiState = b0VarA;
        this.uiState = i70.i.b(b0VarA);
        K();
        M();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 I() {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 J(a aVar, Exception error) {
        MyCardUiState value;
        MyCardUiState myCardUiState;
        String message;
        String message2;
        s.i(error, "error");
        b0<MyCardUiState> b0Var = aVar._uiState;
        do {
            value = b0Var.getValue();
            myCardUiState = value;
            message = error.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            message2 = error.getMessage();
        } while (!b0Var.d(value, MyCardUiState.b(myCardUiState, false, new ApiError(message, message2 != null ? message2 : "Unknown error", u.n()), null, null, null, 29, null)));
        return j0.f45804a;
    }

    private final void K() {
        MyCardUiState value;
        b0<MyCardUiState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, MyCardUiState.b(value, false, null, null, null, u.q(new MyKvAdvantage(Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.kruidvat_first_advantage_title), Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.kruidvat_first_advantage_hint), 2131165465), new MyKvAdvantage(Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.kruidvat_second_advantage_title), Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.kruidvat_second_advantage_hint), 2131165500), new MyKvAdvantage(Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.kruidvat_third_advantage_title), Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.kruidvat_third_advantage_hint), 2131165522), new MyKvAdvantage(Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.kruidvat_fourth_advantage_title), Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.kruidvat_fourth_advantage_hint), 2131165466), new MyKvAdvantage(Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.kruidvat_fifth_advantage_title), Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.kruidvat_fifth_advantage_hint), 2131165545)), 15, null)));
    }

    private final void M() {
        C1427h.b(e1.a(this), null, new b(null), 1, null);
    }

    public final void H(Activity activity) {
        MyCardUiState value;
        s.i(activity, "activity");
        User user = this._uiState.getValue().getUser();
        String cardNumber = this._uiState.getValue().getCardNumber();
        if (user != null && cardNumber != null && cardNumber.length() != 0) {
            this.googleWalletRepository.a(activity, user, cardNumber, new z30.a() { // from class: ya0.f
                @Override // z30.a
                public final Object invoke() {
                    return nl.kruidvat.customer.app.ui.account.mycard.a.I();
                }
            }, new l() { // from class: ya0.g
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return nl.kruidvat.customer.app.ui.account.mycard.a.J(this.f90217a, (Exception) obj);
                }
            });
            return;
        }
        b0<MyCardUiState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, MyCardUiState.b(value, false, new ApiError("User or card number is null", "User or card number is null", u.n()), null, null, null, 29, null)));
    }

    public final p0<MyCardUiState> L() {
        return this.uiState;
    }

    public final void N() {
        if (this._uiState.getValue().getIsLoading()) {
            return;
        }
        C1427h.b(e1.a(this), null, new c(null), 1, null);
    }
}
