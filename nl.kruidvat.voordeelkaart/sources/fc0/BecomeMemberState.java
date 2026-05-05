package fc0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.forms.models.Field;
import com.ovolab.asw.consumer2.forms.models.Form;
import com.ovolab.asw.consumer2.forms.models.FormError;
import com.ovolab.asw.consumer2.forms.models.Step;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: fc0.e0, reason: from toString */
/* JADX INFO: compiled from: BecomeMemberState.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0001\u001bBi\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJr\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\u00022\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010%\u001a\u0004\b&\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010%\u001a\u0004\b(\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010%\u001a\u0004\b*\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010%\u001a\u0004\b+\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b0\u0010\u001eR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0019\u00101\u001a\u0004\b)\u0010\u001eR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b,\u00104R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b.\u00103\u001a\u0004\b5\u00104R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0019\u0010<\u001a\u0004\u0018\u0001098\u0006¢\u0006\f\n\u0004\b7\u0010:\u001a\u0004\b2\u0010;R\u0019\u0010>\u001a\u0004\u0018\u0001098\u0006¢\u0006\f\n\u0004\b=\u0010:\u001a\u0004\b=\u0010;¨\u0006?"}, d2 = {"Lfc0/e0;", "", "", "isTermsChecked", "isOffersChecked", "isSubmitEnabled", "isLoading", "Lfc0/y0;", "request", "", "errorMsg", "cardNumberInput", "Lcom/ovolab/asw/consumer2/forms/models/Form;", "digitalForm", "requestCardForm", "<init>", "(ZZZZLfc0/y0;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/forms/models/Form;Lcom/ovolab/asw/consumer2/forms/models/Form;)V", "q", "()Z", "", "d", "()Ljava/util/Map;", "Lcom/ovolab/asw/consumer2/forms/models/Step;", "step", "", "g", "(Lcom/ovolab/asw/consumer2/forms/models/Step;)Ljava/util/Map;", "a", "(ZZZZLfc0/y0;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/forms/models/Form;Lcom/ovolab/asw/consumer2/forms/models/Form;)Lfc0/e0;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "p", "b", "n", "c", "o", "m", "e", "Lfc0/y0;", "i", "()Lfc0/y0;", "f", "Ljava/lang/String;", "h", "Lcom/ovolab/asw/consumer2/forms/models/Form;", "()Lcom/ovolab/asw/consumer2/forms/models/Form;", "j", "Lcom/ovolab/asw/consumer2/forms/models/Step;", "k", "()Lcom/ovolab/asw/consumer2/forms/models/Step;", "Lcom/ovolab/asw/consumer2/forms/models/Field;", "Lcom/ovolab/asw/consumer2/forms/models/Field;", "()Lcom/ovolab/asw/consumer2/forms/models/Field;", "offersField", "l", "termsField", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class BecomeMemberState {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f29645n = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isTermsChecked;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isOffersChecked;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isSubmitEnabled;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isLoading;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final y0 request;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final String errorMsg;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final String cardNumberInput;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final Form digitalForm;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final Form requestCardForm;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final Step step;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final Field offersField;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final Field termsField;

    public BecomeMemberState() {
        this(false, false, false, false, null, null, null, null, null, 511, null);
    }

    public static /* synthetic */ BecomeMemberState b(BecomeMemberState becomeMemberState, boolean z11, boolean z12, boolean z13, boolean z14, y0 y0Var, String str, String str2, Form form, Form form2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = becomeMemberState.isTermsChecked;
        }
        if ((i11 & 2) != 0) {
            z12 = becomeMemberState.isOffersChecked;
        }
        if ((i11 & 4) != 0) {
            z13 = becomeMemberState.isSubmitEnabled;
        }
        if ((i11 & 8) != 0) {
            z14 = becomeMemberState.isLoading;
        }
        if ((i11 & 16) != 0) {
            y0Var = becomeMemberState.request;
        }
        if ((i11 & 32) != 0) {
            str = becomeMemberState.errorMsg;
        }
        if ((i11 & 64) != 0) {
            str2 = becomeMemberState.cardNumberInput;
        }
        if ((i11 & 128) != 0) {
            form = becomeMemberState.digitalForm;
        }
        if ((i11 & 256) != 0) {
            form2 = becomeMemberState.requestCardForm;
        }
        Form form3 = form;
        Form form4 = form2;
        String str3 = str;
        String str4 = str2;
        y0 y0Var2 = y0Var;
        boolean z15 = z13;
        return becomeMemberState.a(z11, z12, z15, z14, y0Var2, str3, str4, form3, form4);
    }

    public final BecomeMemberState a(boolean isTermsChecked, boolean isOffersChecked, boolean isSubmitEnabled, boolean isLoading, y0 request, String errorMsg, String cardNumberInput, Form digitalForm, Form requestCardForm) {
        kotlin.jvm.internal.s.i(request, "request");
        return new BecomeMemberState(isTermsChecked, isOffersChecked, isSubmitEnabled, isLoading, request, errorMsg, cardNumberInput, digitalForm, requestCardForm);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getCardNumberInput() {
        return this.cardNumberInput;
    }

    public final Map<String, Object> d() {
        Step step;
        Field fieldByName$default;
        String defaultValue;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("termsCheck", Boolean.valueOf(this.isTermsChecked));
        if (this.isOffersChecked && (step = this.step) != null && (fieldByName$default = Step.getFieldByName$default(step, "offersFrequency", null, 2, null)) != null && (defaultValue = fieldByName$default.getDefaultValue()) != null) {
            linkedHashMap.put("offers", defaultValue);
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Form getDigitalForm() {
        return this.digitalForm;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BecomeMemberState)) {
            return false;
        }
        BecomeMemberState becomeMemberState = (BecomeMemberState) other;
        return this.isTermsChecked == becomeMemberState.isTermsChecked && this.isOffersChecked == becomeMemberState.isOffersChecked && this.isSubmitEnabled == becomeMemberState.isSubmitEnabled && this.isLoading == becomeMemberState.isLoading && this.request == becomeMemberState.request && kotlin.jvm.internal.s.e(this.errorMsg, becomeMemberState.errorMsg) && kotlin.jvm.internal.s.e(this.cardNumberInput, becomeMemberState.cardNumberInput) && kotlin.jvm.internal.s.e(this.digitalForm, becomeMemberState.digitalForm) && kotlin.jvm.internal.s.e(this.requestCardForm, becomeMemberState.requestCardForm);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final Map<String, Object> g(Step step) {
        kotlin.jvm.internal.s.i(step, "step");
        Form form = this.requestCardForm;
        Map<String, Object> mapStepToDto = form != null ? form.stepToDto(step, kotlin.collections.r0.i()) : null;
        return mapStepToDto == null ? kotlin.collections.r0.i() : mapStepToDto;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Field getOffersField() {
        return this.offersField;
    }

    public int hashCode() {
        int iHashCode = ((((((((Boolean.hashCode(this.isTermsChecked) * 31) + Boolean.hashCode(this.isOffersChecked)) * 31) + Boolean.hashCode(this.isSubmitEnabled)) * 31) + Boolean.hashCode(this.isLoading)) * 31) + this.request.hashCode()) * 31;
        String str = this.errorMsg;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.cardNumberInput;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Form form = this.digitalForm;
        int iHashCode4 = (iHashCode3 + (form == null ? 0 : form.hashCode())) * 31;
        Form form2 = this.requestCardForm;
        return iHashCode4 + (form2 != null ? form2.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final y0 getRequest() {
        return this.request;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Form getRequestCardForm() {
        return this.requestCardForm;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Step getStep() {
        return this.step;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final Field getTermsField() {
        return this.termsField;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final boolean getIsOffersChecked() {
        return this.isOffersChecked;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final boolean getIsSubmitEnabled() {
        return this.isSubmitEnabled;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final boolean getIsTermsChecked() {
        return this.isTermsChecked;
    }

    public final boolean q() {
        Map<String, Object> mapD = d();
        Step step = this.step;
        List listValidate$default = step != null ? Step.validate$default(step, mapD, false, 2, null) : null;
        if (listValidate$default == null) {
            return false;
        }
        if (listValidate$default.isEmpty()) {
            return true;
        }
        Iterator it = listValidate$default.iterator();
        while (it.hasNext()) {
            if (((FormError) it.next()).getViolated()) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        return "BecomeMemberState(isTermsChecked=" + this.isTermsChecked + ", isOffersChecked=" + this.isOffersChecked + ", isSubmitEnabled=" + this.isSubmitEnabled + ", isLoading=" + this.isLoading + ", request=" + this.request + ", errorMsg=" + this.errorMsg + ", cardNumberInput=" + this.cardNumberInput + ", digitalForm=" + this.digitalForm + ", requestCardForm=" + this.requestCardForm + ")";
    }

    public BecomeMemberState(boolean z11, boolean z12, boolean z13, boolean z14, y0 request, String str, String str2, Form form, Form form2) {
        List<Step> steps;
        kotlin.jvm.internal.s.i(request, "request");
        this.isTermsChecked = z11;
        this.isOffersChecked = z12;
        this.isSubmitEnabled = z13;
        this.isLoading = z14;
        this.request = request;
        this.errorMsg = str;
        this.cardNumberInput = str2;
        this.digitalForm = form;
        this.requestCardForm = form2;
        Step step = (form == null || (steps = form.getSteps()) == null) ? null : steps.get(1);
        this.step = step;
        this.offersField = step != null ? Step.getFieldByName$default(step, "offers", null, 2, null) : null;
        this.termsField = step != null ? Step.getFieldByName$default(step, "termsCheck", null, 2, null) : null;
    }

    public /* synthetic */ BecomeMemberState(boolean z11, boolean z12, boolean z13, boolean z14, y0 y0Var, String str, String str2, Form form, Form form2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z11, (i11 & 2) != 0 ? false : z12, (i11 & 4) != 0 ? false : z13, (i11 & 8) != 0 ? false : z14, (i11 & 16) != 0 ? y0.OPT_IN : y0Var, (i11 & 32) != 0 ? null : str, (i11 & 64) != 0 ? null : str2, (i11 & 128) != 0 ? null : form, (i11 & 256) != 0 ? null : form2);
    }
}
