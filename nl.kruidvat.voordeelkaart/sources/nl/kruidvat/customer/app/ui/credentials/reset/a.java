package nl.kruidvat.customer.app.ui.credentials.reset;

import androidx.view.d1;
import androidx.view.e1;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.forms.models.Form;
import com.ovolab.asw.consumer2.forms.models.Step;
import com.ovolab.asw.consumer2.network.model.error.ApiError;
import da0.g;
import f70.k;
import f70.o0;
import f70.y0;
import fa0.UIError;
import i70.b0;
import i70.h;
import i70.i;
import i70.p0;
import java.util.Map;
import kc0.FormUIState;
import kc0.a1;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import l30.z;
import nl.kruidvat.customer.app.ui.credentials.reset.a;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: ResetPasswordViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u001b\u0010\t\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0003R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u001c\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lnl/kruidvat/customer/app/ui/credentials/reset/a;", "Landroidx/lifecycle/d1;", "<init>", "()V", "Ll30/j0;", "z", "B", "Lfa0/d;", "apiError", "C", "(Lfa0/d;)V", "A", "Li70/b0;", "Lnl/kruidvat/customer/app/ui/credentials/reset/a$a;", "b", "Li70/b0;", "_uiState", "Li70/p0;", "c", "Li70/p0;", "y", "()Li70/p0;", "uiState", "Lkc0/d1;", "d", "Lkc0/d1;", "w", "()Lkc0/d1;", "formUseCase", "a", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a extends d1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final b0<ResetPasswordUiState> _uiState;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final p0<ResetPasswordUiState> uiState;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final kc0.d1 formUseCase;

    /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.credentials.reset.a$a, reason: collision with other inner class name and from toString */
    /* JADX INFO: compiled from: ResetPasswordViewModel.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012Jv\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u000fHÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b#\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b(\u0010.R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\"\u0010/\u001a\u0004\b,\u00100R\u0017\u0010\u000e\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b&\u0010%\u001a\u0004\b$\u0010'R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104¨\u00065"}, d2 = {"Lnl/kruidvat/customer/app/ui/credentials/reset/a$a;", "", "Lcom/ovolab/asw/consumer2/forms/models/Form;", "form", "", OTUXParamsKeys.OT_UX_TITLE, OTUXParamsKeys.OT_UX_DESCRIPTION, "", "isLoading", "Lcom/ovolab/asw/consumer2/network/model/error/ApiError;", "error", "showConfirmation", "Lfa0/d;", "submitErrors", "navigateBack", "", "timestamp", "<init>", "(Lcom/ovolab/asw/consumer2/forms/models/Form;Ljava/lang/String;Ljava/lang/String;ZLcom/ovolab/asw/consumer2/network/model/error/ApiError;Ljava/lang/Boolean;Lfa0/d;ZJ)V", "a", "(Lcom/ovolab/asw/consumer2/forms/models/Form;Ljava/lang/String;Ljava/lang/String;ZLcom/ovolab/asw/consumer2/network/model/error/ApiError;Ljava/lang/Boolean;Lfa0/d;ZJ)Lnl/kruidvat/customer/app/ui/credentials/reset/a$a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/forms/models/Form;", "getForm", "()Lcom/ovolab/asw/consumer2/forms/models/Form;", "b", "Ljava/lang/String;", "g", "c", "d", "Z", "h", "()Z", "e", "Lcom/ovolab/asw/consumer2/network/model/error/ApiError;", "getError", "()Lcom/ovolab/asw/consumer2/network/model/error/ApiError;", "f", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "Lfa0/d;", "()Lfa0/d;", "i", "J", "getTimestamp", "()J", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class ResetPasswordUiState {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final Form form;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final String title;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final String description;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean isLoading;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        private final ApiError error;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
        private final Boolean showConfirmation;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
        private final UIError submitErrors;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean navigateBack;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
        private final long timestamp;

        public ResetPasswordUiState() {
            this(null, null, null, false, null, null, null, false, 0L, 511, null);
        }

        public static /* synthetic */ ResetPasswordUiState b(ResetPasswordUiState resetPasswordUiState, Form form, String str, String str2, boolean z11, ApiError apiError, Boolean bool, UIError uIError, boolean z12, long j11, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                form = resetPasswordUiState.form;
            }
            if ((i11 & 2) != 0) {
                str = resetPasswordUiState.title;
            }
            if ((i11 & 4) != 0) {
                str2 = resetPasswordUiState.description;
            }
            if ((i11 & 8) != 0) {
                z11 = resetPasswordUiState.isLoading;
            }
            if ((i11 & 16) != 0) {
                apiError = resetPasswordUiState.error;
            }
            if ((i11 & 32) != 0) {
                bool = resetPasswordUiState.showConfirmation;
            }
            if ((i11 & 64) != 0) {
                uIError = resetPasswordUiState.submitErrors;
            }
            if ((i11 & 128) != 0) {
                z12 = resetPasswordUiState.navigateBack;
            }
            if ((i11 & 256) != 0) {
                j11 = resetPasswordUiState.timestamp;
            }
            long j12 = j11;
            UIError uIError2 = uIError;
            boolean z13 = z12;
            ApiError apiError2 = apiError;
            Boolean bool2 = bool;
            return resetPasswordUiState.a(form, str, str2, z11, apiError2, bool2, uIError2, z13, j12);
        }

        public final ResetPasswordUiState a(Form form, String title, String description, boolean isLoading, ApiError error, Boolean showConfirmation, UIError submitErrors, boolean navigateBack, long timestamp) {
            return new ResetPasswordUiState(form, title, description, isLoading, error, showConfirmation, submitErrors, navigateBack, timestamp);
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getNavigateBack() {
            return this.navigateBack;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final Boolean getShowConfirmation() {
            return this.showConfirmation;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ResetPasswordUiState)) {
                return false;
            }
            ResetPasswordUiState resetPasswordUiState = (ResetPasswordUiState) other;
            return s.e(this.form, resetPasswordUiState.form) && s.e(this.title, resetPasswordUiState.title) && s.e(this.description, resetPasswordUiState.description) && this.isLoading == resetPasswordUiState.isLoading && s.e(this.error, resetPasswordUiState.error) && s.e(this.showConfirmation, resetPasswordUiState.showConfirmation) && s.e(this.submitErrors, resetPasswordUiState.submitErrors) && this.navigateBack == resetPasswordUiState.navigateBack && this.timestamp == resetPasswordUiState.timestamp;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final UIError getSubmitErrors() {
            return this.submitErrors;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final boolean getIsLoading() {
            return this.isLoading;
        }

        public int hashCode() {
            Form form = this.form;
            int iHashCode = (form == null ? 0 : form.hashCode()) * 31;
            String str = this.title;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.description;
            int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.isLoading)) * 31;
            ApiError apiError = this.error;
            int iHashCode4 = (iHashCode3 + (apiError == null ? 0 : apiError.hashCode())) * 31;
            Boolean bool = this.showConfirmation;
            int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
            UIError uIError = this.submitErrors;
            return ((((iHashCode5 + (uIError != null ? uIError.hashCode() : 0)) * 31) + Boolean.hashCode(this.navigateBack)) * 31) + Long.hashCode(this.timestamp);
        }

        public String toString() {
            return "ResetPasswordUiState(form=" + this.form + ", title=" + this.title + ", description=" + this.description + ", isLoading=" + this.isLoading + ", error=" + this.error + ", showConfirmation=" + this.showConfirmation + ", submitErrors=" + this.submitErrors + ", navigateBack=" + this.navigateBack + ", timestamp=" + this.timestamp + ")";
        }

        public ResetPasswordUiState(Form form, String str, String str2, boolean z11, ApiError apiError, Boolean bool, UIError uIError, boolean z12, long j11) {
            this.form = form;
            this.title = str;
            this.description = str2;
            this.isLoading = z11;
            this.error = apiError;
            this.showConfirmation = bool;
            this.submitErrors = uIError;
            this.navigateBack = z12;
            this.timestamp = j11;
        }

        public /* synthetic */ ResetPasswordUiState(Form form, String str, String str2, boolean z11, ApiError apiError, Boolean bool, UIError uIError, boolean z12, long j11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : form, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? false : z11, (i11 & 16) != 0 ? null : apiError, (i11 & 32) != 0 ? null : bool, (i11 & 64) != 0 ? null : uIError, (i11 & 128) != 0 ? false : z12, (i11 & 256) != 0 ? System.currentTimeMillis() : j11);
        }
    }

    /* JADX INFO: compiled from: ResetPasswordViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.credentials.reset.ResetPasswordViewModel$loadForm$1", f = "ResetPasswordViewModel.kt", l = {32}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f53167a;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 l(a aVar, a1 a1Var) {
            Object value;
            ResetPasswordUiState resetPasswordUiState;
            String title;
            Step stepJ;
            b0 b0Var = aVar._uiState;
            do {
                value = b0Var.getValue();
                resetPasswordUiState = (ResetPasswordUiState) value;
                Step stepJ2 = a1Var.j();
                title = stepJ2 != null ? stepJ2.getTitle() : null;
                stepJ = a1Var.j();
            } while (!b0Var.d(value, ResetPasswordUiState.b(resetPasswordUiState, null, title, stepJ != null ? stepJ.getDescription1() : null, false, null, null, null, false, 0L, 505, null)));
            return j0.f45804a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return a.this.new b(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f53167a;
            if (i11 == 0) {
                v.b(obj);
                kc0.d1 formUseCase = a.this.getFormUseCase();
                g gVar = g.FORGOTTEN_PASSWORD_FORM;
                Integer numD = kotlin.coroutines.jvm.internal.b.d(0);
                final a aVar = a.this;
                Map mapF = r0.f(z.a(numD, new l() { // from class: nl.kruidvat.customer.app.ui.credentials.reset.b
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return a.b.l(aVar, (a1) obj2);
                    }
                }));
                this.f53167a = 1;
                if (kc0.d1.p(formUseCase, gVar, null, mapF, this, 2, null) == objF) {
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
    }

    /* JADX INFO: compiled from: ResetPasswordViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.credentials.reset.ResetPasswordViewModel$loadForm$2", f = "ResetPasswordViewModel.kt", l = {46}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f53169a;

        /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.credentials.reset.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ResetPasswordViewModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C0829a<T> implements h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ a f53171a;

            C0829a(a aVar) {
                this.f53171a = aVar;
            }

            @Override // i70.h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(FormUIState formUIState, Continuation<? super j0> continuation) {
                if (formUIState.getIsSubmitted()) {
                    e90.a.f25306a.a(new y80.a());
                    this.f53171a.B();
                } else if (formUIState.getSubmitErrors() != null) {
                    e90.a.f25306a.a(new y80.a());
                    this.f53171a.C(formUIState.getSubmitErrors());
                }
                return j0.f45804a;
            }
        }

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return a.this.new c(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f53169a;
            if (i11 == 0) {
                v.b(obj);
                p0<FormUIState> p0VarL = a.this.getFormUseCase().l();
                C0829a c0829a = new C0829a(a.this);
                this.f53169a = 1;
                if (p0VarL.collect(c0829a, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: compiled from: ResetPasswordViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.credentials.reset.ResetPasswordViewModel$resetError$1", f = "ResetPasswordViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class d extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f53172a;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return a.this.new d(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            q30.b.f();
            if (this.f53172a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            b0 b0Var = a.this._uiState;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, ResetPasswordUiState.b((ResetPasswordUiState) value, null, null, null, false, null, null, null, false, System.currentTimeMillis(), 191, null)));
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ResetPasswordViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.credentials.reset.ResetPasswordViewModel$toggleConfirmationVisibility$1", f = "ResetPasswordViewModel.kt", l = {68}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class e extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f53174a;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return a.this.new e(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            Object value2;
            Object objF = q30.b.f();
            int i11 = this.f53174a;
            if (i11 == 0) {
                v.b(obj);
                b0 b0Var = a.this._uiState;
                do {
                    value = b0Var.getValue();
                } while (!b0Var.d(value, ResetPasswordUiState.b((ResetPasswordUiState) value, null, null, null, false, null, kotlin.coroutines.jvm.internal.b.a(true), null, false, 0L, 479, null)));
                this.f53174a = 1;
                if (y0.b(5000L, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            b0 b0Var2 = a.this._uiState;
            do {
                value2 = b0Var2.getValue();
            } while (!b0Var2.d(value2, ResetPasswordUiState.b((ResetPasswordUiState) value2, null, null, null, false, null, kotlin.coroutines.jvm.internal.b.a(false), null, true, 0L, 351, null)));
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ResetPasswordViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.credentials.reset.ResetPasswordViewModel$toggleErrorVisibility$1", f = "ResetPasswordViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class f extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f53176a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ UIError f53178c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(UIError uIError, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f53178c = uIError;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return a.this.new f(this.f53178c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            q30.b.f();
            if (this.f53176a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            b0 b0Var = a.this._uiState;
            UIError uIError = this.f53178c;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, ResetPasswordUiState.b((ResetPasswordUiState) value, null, null, null, false, null, null, uIError, false, 0L, 447, null)));
            return j0.f45804a;
        }
    }

    public a() {
        b0<ResetPasswordUiState> b0VarA = i70.r0.a(new ResetPasswordUiState(null, null, null, false, null, null, null, false, 0L, 511, null));
        this._uiState = b0VarA;
        this.uiState = i.b(b0VarA);
        this.formUseCase = new kc0.d1(null, false, 1, null);
        z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B() {
        k.d(e1.a(this), f70.e1.a(), null, new e(null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C(UIError apiError) {
        k.d(e1.a(this), f70.e1.a(), null, new f(apiError, null), 2, null);
    }

    private final void z() {
        k.d(e1.a(this), f70.e1.a(), null, new b(null), 2, null);
        k.d(e1.a(this), f70.e1.a(), null, new c(null), 2, null);
    }

    public final void A() {
        k.d(e1.a(this), f70.e1.a(), null, new d(null), 2, null);
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final kc0.d1 getFormUseCase() {
        return this.formUseCase;
    }

    public final p0<ResetPasswordUiState> y() {
        return this.uiState;
    }
}
