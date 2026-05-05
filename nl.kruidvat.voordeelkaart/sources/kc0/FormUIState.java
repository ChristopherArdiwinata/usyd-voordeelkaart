package kc0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.forms.models.Form;
import com.ovolab.asw.consumer2.forms.models.FormError;
import fa0.UIError;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: kc0.b1, reason: from toString */
/* JADX INFO: compiled from: FormUIState.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u001a\b\u0002\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00050\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012Jv\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u001a\b\u0002\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00050\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR)\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\"\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b+\u0010)R\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b+\u0010!\u001a\u0004\b,\u0010#R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b(\u0010-\u001a\u0004\b*\u0010.¨\u0006/"}, d2 = {"Lkc0/b1;", "", "Lcom/ovolab/asw/consumer2/forms/models/Form;", "form", "", "", "", "stepsData", "", "timestamp", "", "isSubmitted", "isLoading", "Lcom/ovolab/asw/consumer2/forms/models/FormError;", "errors", "Lfa0/d;", "submitErrors", "<init>", "(Lcom/ovolab/asw/consumer2/forms/models/Form;Ljava/util/List;Ljava/lang/Long;ZZLjava/util/List;Lfa0/d;)V", "a", "(Lcom/ovolab/asw/consumer2/forms/models/Form;Ljava/util/List;Ljava/lang/Long;ZZLjava/util/List;Lfa0/d;)Lkc0/b1;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/forms/models/Form;", "c", "()Lcom/ovolab/asw/consumer2/forms/models/Form;", "b", "Ljava/util/List;", "d", "()Ljava/util/List;", "Ljava/lang/Long;", "getTimestamp", "()Ljava/lang/Long;", "Z", "g", "()Z", "e", "f", "getErrors", "Lfa0/d;", "()Lfa0/d;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class FormUIState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Form form;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<Map<String, Object>> stepsData;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final Long timestamp;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isSubmitted;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isLoading;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<FormError> errors;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final UIError submitErrors;

    public FormUIState() {
        this(null, null, null, false, false, null, null, 127, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FormUIState b(FormUIState formUIState, Form form, List list, Long l11, boolean z11, boolean z12, List list2, UIError uIError, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            form = formUIState.form;
        }
        if ((i11 & 2) != 0) {
            list = formUIState.stepsData;
        }
        if ((i11 & 4) != 0) {
            l11 = formUIState.timestamp;
        }
        if ((i11 & 8) != 0) {
            z11 = formUIState.isSubmitted;
        }
        if ((i11 & 16) != 0) {
            z12 = formUIState.isLoading;
        }
        if ((i11 & 32) != 0) {
            list2 = formUIState.errors;
        }
        if ((i11 & 64) != 0) {
            uIError = formUIState.submitErrors;
        }
        List list3 = list2;
        UIError uIError2 = uIError;
        boolean z13 = z12;
        Long l12 = l11;
        return formUIState.a(form, list, l12, z11, z13, list3, uIError2);
    }

    public final FormUIState a(Form form, List<? extends Map<String, ? extends Object>> stepsData, Long timestamp, boolean isSubmitted, boolean isLoading, List<FormError> errors, UIError submitErrors) {
        kotlin.jvm.internal.s.i(stepsData, "stepsData");
        return new FormUIState(form, stepsData, timestamp, isSubmitted, isLoading, errors, submitErrors);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Form getForm() {
        return this.form;
    }

    public final List<Map<String, Object>> d() {
        return this.stepsData;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final UIError getSubmitErrors() {
        return this.submitErrors;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FormUIState)) {
            return false;
        }
        FormUIState formUIState = (FormUIState) other;
        return kotlin.jvm.internal.s.e(this.form, formUIState.form) && kotlin.jvm.internal.s.e(this.stepsData, formUIState.stepsData) && kotlin.jvm.internal.s.e(this.timestamp, formUIState.timestamp) && this.isSubmitted == formUIState.isSubmitted && this.isLoading == formUIState.isLoading && kotlin.jvm.internal.s.e(this.errors, formUIState.errors) && kotlin.jvm.internal.s.e(this.submitErrors, formUIState.submitErrors);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getIsSubmitted() {
        return this.isSubmitted;
    }

    public int hashCode() {
        Form form = this.form;
        int iHashCode = (((form == null ? 0 : form.hashCode()) * 31) + this.stepsData.hashCode()) * 31;
        Long l11 = this.timestamp;
        int iHashCode2 = (((((iHashCode + (l11 == null ? 0 : l11.hashCode())) * 31) + Boolean.hashCode(this.isSubmitted)) * 31) + Boolean.hashCode(this.isLoading)) * 31;
        List<FormError> list = this.errors;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        UIError uIError = this.submitErrors;
        return iHashCode3 + (uIError != null ? uIError.hashCode() : 0);
    }

    public String toString() {
        return "FormUIState(form=" + this.form + ", stepsData=" + this.stepsData + ", timestamp=" + this.timestamp + ", isSubmitted=" + this.isSubmitted + ", isLoading=" + this.isLoading + ", errors=" + this.errors + ", submitErrors=" + this.submitErrors + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FormUIState(Form form, List<? extends Map<String, ? extends Object>> stepsData, Long l11, boolean z11, boolean z12, List<FormError> list, UIError uIError) {
        kotlin.jvm.internal.s.i(stepsData, "stepsData");
        this.form = form;
        this.stepsData = stepsData;
        this.timestamp = l11;
        this.isSubmitted = z11;
        this.isLoading = z12;
        this.errors = list;
        this.submitErrors = uIError;
    }

    public /* synthetic */ FormUIState(Form form, List list, Long l11, boolean z11, boolean z12, List list2, UIError uIError, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : form, (i11 & 2) != 0 ? kotlin.collections.u.n() : list, (i11 & 4) != 0 ? null : l11, (i11 & 8) != 0 ? false : z11, (i11 & 16) != 0 ? false : z12, (i11 & 32) != 0 ? null : list2, (i11 & 64) != 0 ? null : uIError);
    }
}
