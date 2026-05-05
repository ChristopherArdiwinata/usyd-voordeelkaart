package yb0;

import android.app.Application;
import androidx.view.C1387b;
import androidx.view.e1;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.forms.models.Field;
import com.ovolab.asw.consumer2.forms.models.Form;
import com.ovolab.asw.consumer2.forms.models.Step;
import com.ovolab.asw.consumer2.network.model.error.ApiError;
import java.util.HashMap;
import java.util.List;
import kc0.FormUIState;
import kc0.KVFormCustomProperties;
import kc0.a1;
import kc0.d1;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ChangePasswordViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001$B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0017\u0010#\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lyb0/n;", "Landroidx/lifecycle/b;", "Landroid/app/Application;", "app", "<init>", "(Landroid/app/Application;)V", "Lda0/g;", "formId", "Ll30/j0;", "A", "(Lda0/g;)V", "", "token", "B", "(Ljava/lang/String;)V", "c", "Landroid/app/Application;", "Li70/b0;", "Lyb0/n$a;", "d", "Li70/b0;", "_uiState", "Li70/p0;", "e", "Li70/p0;", "z", "()Li70/p0;", "uiState", "f", "Ljava/lang/String;", "Lkc0/d1;", "g", "Lkc0/d1;", "y", "()Lkc0/d1;", "formUseCase", "a", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n extends C1387b {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Application app;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<ChangePasswordUiState> _uiState;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final i70.p0<ChangePasswordUiState> uiState;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private String token;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final d1 formUseCase;

    /* JADX INFO: renamed from: yb0.n$a, reason: from toString */
    /* JADX INFO: compiled from: ChangePasswordViewModel.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001Bw\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012(\b\u0002\u0010\u000f\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r\u0018\u00010\fj\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r\u0018\u0001`\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0080\u0001\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062(\b\u0002\u0010\u000f\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r\u0018\u00010\fj\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r\u0018\u0001`\u000eHÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b!\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b$\u0010*\u001a\u0004\b&\u0010,R7\u0010\u000f\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r\u0018\u00010\fj\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r\u0018\u0001`\u000e8\u0006¢\u0006\f\n\u0004\b+\u0010-\u001a\u0004\b\"\u0010.¨\u0006/"}, d2 = {"Lyb0/n$a;", "", "Lcom/ovolab/asw/consumer2/forms/models/Form;", "form", "", OTUXParamsKeys.OT_UX_TITLE, "", "isLoading", "Lcom/ovolab/asw/consumer2/network/model/error/ApiError;", "error", "isTokenExpired", "passwordChanged", "Ljava/util/HashMap;", "Lkc0/l1;", "Lkotlin/collections/HashMap;", "customProperties", "<init>", "(Lcom/ovolab/asw/consumer2/forms/models/Form;Ljava/lang/String;ZLcom/ovolab/asw/consumer2/network/model/error/ApiError;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/HashMap;)V", "a", "(Lcom/ovolab/asw/consumer2/forms/models/Form;Ljava/lang/String;ZLcom/ovolab/asw/consumer2/network/model/error/ApiError;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/HashMap;)Lyb0/n$a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/forms/models/Form;", "getForm", "()Lcom/ovolab/asw/consumer2/forms/models/Form;", "b", "Ljava/lang/String;", "e", "c", "Z", "f", "()Z", "d", "Lcom/ovolab/asw/consumer2/network/model/error/ApiError;", "getError", "()Lcom/ovolab/asw/consumer2/network/model/error/ApiError;", "Ljava/lang/Boolean;", "g", "()Ljava/lang/Boolean;", "Ljava/util/HashMap;", "()Ljava/util/HashMap;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class ChangePasswordUiState {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final Form form;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final String title;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean isLoading;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final ApiError error;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        private final Boolean isTokenExpired;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
        private final Boolean passwordChanged;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
        private final HashMap<String, KVFormCustomProperties> customProperties;

        public ChangePasswordUiState() {
            this(null, null, false, null, null, null, null, 127, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ChangePasswordUiState b(ChangePasswordUiState changePasswordUiState, Form form, String str, boolean z11, ApiError apiError, Boolean bool, Boolean bool2, HashMap map, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                form = changePasswordUiState.form;
            }
            if ((i11 & 2) != 0) {
                str = changePasswordUiState.title;
            }
            if ((i11 & 4) != 0) {
                z11 = changePasswordUiState.isLoading;
            }
            if ((i11 & 8) != 0) {
                apiError = changePasswordUiState.error;
            }
            if ((i11 & 16) != 0) {
                bool = changePasswordUiState.isTokenExpired;
            }
            if ((i11 & 32) != 0) {
                bool2 = changePasswordUiState.passwordChanged;
            }
            if ((i11 & 64) != 0) {
                map = changePasswordUiState.customProperties;
            }
            Boolean bool3 = bool2;
            HashMap map2 = map;
            Boolean bool4 = bool;
            boolean z12 = z11;
            return changePasswordUiState.a(form, str, z12, apiError, bool4, bool3, map2);
        }

        public final ChangePasswordUiState a(Form form, String title, boolean isLoading, ApiError error, Boolean isTokenExpired, Boolean passwordChanged, HashMap<String, KVFormCustomProperties> customProperties) {
            return new ChangePasswordUiState(form, title, isLoading, error, isTokenExpired, passwordChanged, customProperties);
        }

        public final HashMap<String, KVFormCustomProperties> c() {
            return this.customProperties;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final Boolean getPasswordChanged() {
            return this.passwordChanged;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChangePasswordUiState)) {
                return false;
            }
            ChangePasswordUiState changePasswordUiState = (ChangePasswordUiState) other;
            return kotlin.jvm.internal.s.e(this.form, changePasswordUiState.form) && kotlin.jvm.internal.s.e(this.title, changePasswordUiState.title) && this.isLoading == changePasswordUiState.isLoading && kotlin.jvm.internal.s.e(this.error, changePasswordUiState.error) && kotlin.jvm.internal.s.e(this.isTokenExpired, changePasswordUiState.isTokenExpired) && kotlin.jvm.internal.s.e(this.passwordChanged, changePasswordUiState.passwordChanged) && kotlin.jvm.internal.s.e(this.customProperties, changePasswordUiState.customProperties);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getIsLoading() {
            return this.isLoading;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final Boolean getIsTokenExpired() {
            return this.isTokenExpired;
        }

        public int hashCode() {
            Form form = this.form;
            int iHashCode = (form == null ? 0 : form.hashCode()) * 31;
            String str = this.title;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isLoading)) * 31;
            ApiError apiError = this.error;
            int iHashCode3 = (iHashCode2 + (apiError == null ? 0 : apiError.hashCode())) * 31;
            Boolean bool = this.isTokenExpired;
            int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
            Boolean bool2 = this.passwordChanged;
            int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            HashMap<String, KVFormCustomProperties> map = this.customProperties;
            return iHashCode5 + (map != null ? map.hashCode() : 0);
        }

        public String toString() {
            return "ChangePasswordUiState(form=" + this.form + ", title=" + this.title + ", isLoading=" + this.isLoading + ", error=" + this.error + ", isTokenExpired=" + this.isTokenExpired + ", passwordChanged=" + this.passwordChanged + ", customProperties=" + this.customProperties + ")";
        }

        public ChangePasswordUiState(Form form, String str, boolean z11, ApiError apiError, Boolean bool, Boolean bool2, HashMap<String, KVFormCustomProperties> map) {
            this.form = form;
            this.title = str;
            this.isLoading = z11;
            this.error = apiError;
            this.isTokenExpired = bool;
            this.passwordChanged = bool2;
            this.customProperties = map;
        }

        public /* synthetic */ ChangePasswordUiState(Form form, String str, boolean z11, ApiError apiError, Boolean bool, Boolean bool2, HashMap map, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : form, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? false : z11, (i11 & 8) != 0 ? null : apiError, (i11 & 16) != 0 ? null : bool, (i11 & 32) != 0 ? null : bool2, (i11 & 64) != 0 ? null : map);
        }
    }

    /* JADX INFO: compiled from: ChangePasswordViewModel.kt */
    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JV\u0010\f\u001a$\u0012\u0006\b\u0001\u0012\u00020\t\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\t0\n0\bj\b\u0012\u0004\u0012\u00020\t`\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005H\u0094@¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"yb0/n$b", "Lkc0/d1;", "", "url", "method", "", "", "dto", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lve0/e0;", "Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/network/ApiResponse;", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b extends d1 {

        /* JADX INFO: compiled from: ChangePasswordViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.credentials.reset.ChangePasswordViewModel$formUseCase$1", f = "ChangePasswordViewModel.kt", l = {R.styleable.AppCompatTheme_colorControlNormal, R.styleable.AppCompatTheme_dialogCornerRadius, R.styleable.AppCompatTheme_dropDownListViewStyle}, m = "buildDataForSubmit", v = 1)
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a extends kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f90329a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f90330b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f90331c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f90332d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Object f90333e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            Object f90334f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            Object f90335g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            int f90336h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            /* synthetic */ Object f90337i;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            int f90339k;

            a(Continuation<? super a> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f90337i = obj;
                this.f90339k |= Integer.MIN_VALUE;
                return b.this.d(null, null, null, this);
            }
        }

        b() {
            super(null, false, 1, null);
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x00ca, code lost:
        
            if (r2 == r3) goto L54;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x0179, code lost:
        
            if (r2 == r3) goto L54;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x01bc, code lost:
        
            if (r2 == r3) goto L54;
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x01be, code lost:
        
            return r3;
         */
        /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
        @Override // kc0.d1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        protected java.lang.Object d(java.lang.String r24, java.lang.String r25, java.util.Map<java.lang.String, ? extends java.lang.Object> r26, kotlin.coroutines.Continuation<? super com.ovolab.asw.consumer2.network.network.ResponseApi<? extends ve0.e0, ? extends gk0.y<? extends ve0.e0>>> r27) {
            /*
                Method dump skipped, instruction units count: 516
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: yb0.n.b.d(java.lang.String, java.lang.String, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: ChangePasswordViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.credentials.reset.ChangePasswordViewModel$loadForm$1", f = "ChangePasswordViewModel.kt", l = {R.styleable.AppCompatTheme_radioButtonStyle, 108}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f90340a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ da0.g f90342c;

        /* JADX INFO: compiled from: ChangePasswordViewModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ n f90343a;

            a(n nVar) {
                this.f90343a = nVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // i70.h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(FormUIState formUIState, Continuation<? super l30.j0> continuation) {
                Object value;
                if (formUIState.getIsSubmitted()) {
                    e90.a.f25306a.a(new y80.b());
                }
                i70.b0 b0Var = this.f90343a._uiState;
                do {
                    value = b0Var.getValue();
                } while (!b0Var.d(value, ChangePasswordUiState.b((ChangePasswordUiState) value, null, null, formUIState.getIsLoading(), null, null, kotlin.coroutines.jvm.internal.b.a(formUIState.getIsSubmitted()), null, 91, null)));
                return l30.j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(da0.g gVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f90342c = gVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 l(n nVar, a1 a1Var) {
            Object value;
            Object value2;
            ChangePasswordUiState changePasswordUiState;
            HashMap map;
            i70.b0 b0Var = nVar._uiState;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, ChangePasswordUiState.b((ChangePasswordUiState) value, null, nVar.app.getString(nl.kruidvat.voordeelkaart.R.string.change_password_title), false, null, null, null, null, R.styleable.AppCompatTheme_windowMinWidthMinor, null)));
            i70.b0 b0Var2 = nVar._uiState;
            do {
                value2 = b0Var2.getValue();
                changePasswordUiState = (ChangePasswordUiState) value2;
                map = new HashMap();
                Step stepC = a1Var.o().getValue().c();
                List<Field> fields = stepC != null ? stepC.getFields() : null;
                if (fields == null) {
                    fields = kotlin.collections.u.n();
                }
                for (Field field : fields) {
                    map.put(field.getName(), new KVFormCustomProperties(kotlin.jvm.internal.s.e(field.getName(), "password")));
                }
            } while (!b0Var2.d(value2, ChangePasswordUiState.b(changePasswordUiState, null, null, false, null, null, null, map, 63, null)));
            return l30.j0.f45804a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return n.this.new c(this.f90342c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0063, code lost:
        
            if (r12.collect(r1, r11) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r11.f90340a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L20
                if (r1 == r3) goto L1b
                if (r1 == r2) goto L16
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L16:
                l30.v.b(r12)
                r8 = r11
                goto L66
            L1b:
                l30.v.b(r12)
                r8 = r11
                goto L4c
            L20:
                l30.v.b(r12)
                yb0.n r12 = yb0.n.this
                kc0.d1 r4 = r12.getFormUseCase()
                da0.g r5 = r11.f90342c
                r12 = 0
                java.lang.Integer r12 = kotlin.coroutines.jvm.internal.b.d(r12)
                yb0.n r1 = yb0.n.this
                yb0.o r6 = new yb0.o
                r6.<init>()
                l30.s r12 = l30.z.a(r12, r6)
                java.util.Map r7 = kotlin.collections.r0.f(r12)
                r11.f90340a = r3
                r6 = 0
                r9 = 2
                r10 = 0
                r8 = r11
                java.lang.Object r12 = kc0.d1.p(r4, r5, r6, r7, r8, r9, r10)
                if (r12 != r0) goto L4c
                goto L65
            L4c:
                yb0.n r12 = yb0.n.this
                kc0.d1 r12 = r12.getFormUseCase()
                i70.p0 r12 = r12.l()
                yb0.n$c$a r1 = new yb0.n$c$a
                yb0.n r3 = yb0.n.this
                r1.<init>(r3)
                r8.f90340a = r2
                java.lang.Object r12 = r12.collect(r1, r11)
                if (r12 != r0) goto L66
            L65:
                return r0
            L66:
                kotlin.KotlinNothingValueException r12 = new kotlin.KotlinNothingValueException
                r12.<init>()
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: yb0.n.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Application app2) {
        super(app2);
        kotlin.jvm.internal.s.i(app2, "app");
        this.app = app2;
        i70.b0<ChangePasswordUiState> b0VarA = i70.r0.a(new ChangePasswordUiState(null, null, false, null, null, null, null, 127, null));
        this._uiState = b0VarA;
        this.uiState = i70.i.b(b0VarA);
        this.formUseCase = new b();
        A(da0.g.RESET_PASSWORD_FORM);
    }

    private final void A(da0.g formId) {
        f70.k.d(e1.a(this), f70.e1.a(), null, new c(formId, null), 2, null);
    }

    public final void B(String token) {
        kotlin.jvm.internal.s.i(token, "token");
        this.token = token;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final d1 getFormUseCase() {
        return this.formUseCase;
    }

    public final i70.p0<ChangePasswordUiState> z() {
        return this.uiState;
    }
}
