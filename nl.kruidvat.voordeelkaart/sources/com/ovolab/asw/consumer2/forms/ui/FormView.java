package com.ovolab.asw.consumer2.forms.ui;

import android.text.SpannableStringBuilder;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.forms.models.Field;
import com.ovolab.asw.consumer2.forms.models.Form;
import com.ovolab.asw.consumer2.forms.models.FormError;
import com.ovolab.asw.consumer2.forms.models.Step;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import f70.o0;
import f70.u1;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: FormView.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b0\bf\u0018\u00002\u00020\u0001JÃ\u0001\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0018\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t0\b2\u001e\u0010\u0011\u001a\u001a\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0004\u0012\u00020\u00100\f2\b\b\u0002\u0010\u0012\u001a\u00020\r2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\r2\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\b2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0019\u001a\u00020\r2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\n2\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001bH&¢\u0006\u0004\b\u001d\u0010\u001eJ/\u0010!\u001a\u00020\u00102\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010 \u001a\u00020\n2\b\b\u0002\u0010\u0015\u001a\u00020\rH&¢\u0006\u0004\b!\u0010\"J-\u0010'\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\r2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$2\b\b\u0002\u0010&\u001a\u00020\rH&¢\u0006\u0004\b'\u0010(Jk\u0010*\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\r2\u0018\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t0\b2\u001e\u0010\u0011\u001a\u001a\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0004\u0012\u00020\u00100\f2\b\b\u0002\u0010\u0015\u001a\u00020\rH&¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\rH&¢\u0006\u0004\b,\u0010-R\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001c\u00105\u001a\u00020\r8&@&X¦\u000e¢\u0006\f\u001a\u0004\b2\u00103\"\u0004\b4\u0010-R\u001e\u0010:\u001a\u0004\u0018\u00010$8&@&X¦\u000e¢\u0006\f\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001e\u0010=\u001a\u0004\u0018\u00010$8&@&X¦\u000e¢\u0006\f\u001a\u0004\b;\u00107\"\u0004\b<\u00109R\u0016\u0010@\u001a\u0004\u0018\u00010\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?R\u001c\u0010A\u001a\u00020\r8&@&X¦\u000e¢\u0006\f\u001a\u0004\bA\u00103\"\u0004\bB\u0010-R\u001c\u0010E\u001a\u00020\r8&@&X¦\u000e¢\u0006\f\u001a\u0004\bC\u00103\"\u0004\bD\u0010-R\u001c\u0010H\u001a\u00020\r8&@&X¦\u000e¢\u0006\f\u001a\u0004\bF\u00103\"\u0004\bG\u0010-R\u001c\u0010K\u001a\u00020\r8&@&X¦\u000e¢\u0006\f\u001a\u0004\bI\u00103\"\u0004\bJ\u0010-R\u001e\u0010O\u001a\u0004\u0018\u00010\n8&@&X¦\u000e¢\u0006\f\u001a\u0004\bL\u0010?\"\u0004\bM\u0010NR\"\u0010\u001c\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001b8&@&X¦\u000e¢\u0006\f\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010S¨\u0006T"}, d2 = {"Lcom/ovolab/asw/consumer2/forms/ui/FormView;", "", "Lcom/ovolab/asw/consumer2/forms/models/Field;", "field", "Lcom/ovolab/asw/consumer2/forms/models/Form;", "form", "Lcom/ovolab/asw/consumer2/forms/models/Step;", "currentStep", "Lkotlin/Function0;", "", "", "providedForm", "Lkotlin/Function2;", "", "", "Lcom/ovolab/asw/consumer2/forms/models/FormError;", "Ll30/j0;", "validForm", "blockValidation", "Lf70/o0;", "scope", "enableAlternateErrorsVisibility", "onConfigure", "", "dpToAdd", "showAccessibilitySnackbar", "accessibilitySnackbarText", "Ljava/lang/Class;", "accessibilityRoleClass", "configure", "(Lcom/ovolab/asw/consumer2/forms/models/Field;Lcom/ovolab/asw/consumer2/forms/models/Form;Lcom/ovolab/asw/consumer2/forms/models/Step;Lz30/a;Lz30/p;ZLf70/o0;ZLz30/a;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/Class;)V", "formErrors", "fieldName", "handleError", "(Ljava/util/List;Ljava/lang/String;Z)V", "toggle", "Landroid/text/SpannableStringBuilder;", "constraintsString", "hideConstraintMark", "toggleError", "(ZLandroid/text/SpannableStringBuilder;Z)V", "checkDeferred", "validateItemInForm", "(Lcom/ovolab/asw/consumer2/forms/models/Form;Lcom/ovolab/asw/consumer2/forms/models/Step;ZLz30/a;Lz30/p;Z)V", "toggleEnabled", "(Z)V", "getField", "()Lcom/ovolab/asw/consumer2/forms/models/Field;", "setField", "(Lcom/ovolab/asw/consumer2/forms/models/Field;)V", "getCheckEnabled", "()Z", "setCheckEnabled", "checkEnabled", "getErrorsSpannable", "()Landroid/text/SpannableStringBuilder;", "setErrorsSpannable", "(Landroid/text/SpannableStringBuilder;)V", "errorsSpannable", "getConstraintsSpannable", "setConstraintsSpannable", "constraintsSpannable", "getViewTag", "()Ljava/lang/String;", "viewTag", "isValid", "setValid", "getShowValidConstraints", "setShowValidConstraints", "showValidConstraints", "getShowOnlyFailedConstraints", "setShowOnlyFailedConstraints", "showOnlyFailedConstraints", "getShowConstraintMarks", "setShowConstraintMarks", "showConstraintMarks", "getAccessibilityLabel", "setAccessibilityLabel", "(Ljava/lang/String;)V", "accessibilityLabel", "getAccessibilityRoleClass", "()Ljava/lang/Class;", "setAccessibilityRoleClass", "(Ljava/lang/Class;)V", "forms_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface FormView {

    /* JADX INFO: compiled from: FormView.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void configure$default(FormView formView, Field field, Form form, Step step, z30.a aVar, z30.p pVar, boolean z11, o0 o0Var, boolean z12, z30.a aVar2, Integer num, boolean z13, String str, Class cls, int i11, Object obj) {
            Class cls2;
            FormView formView2;
            Field field2;
            Form form2;
            Step step2;
            z30.a aVar3;
            z30.p pVar2;
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: configure");
            }
            boolean z14 = (i11 & 32) != 0 ? true : z11;
            o0 o0Var2 = (i11 & 64) != 0 ? u1.f27567a : o0Var;
            boolean z15 = (i11 & 128) != 0 ? false : z12;
            z30.a aVar4 = (i11 & 256) != 0 ? null : aVar2;
            Integer num2 = (i11 & 512) != 0 ? null : num;
            boolean z16 = (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? true : z13;
            String str2 = (i11 & 2048) != 0 ? null : str;
            if ((i11 & 4096) != 0) {
                cls2 = null;
                field2 = field;
                form2 = form;
                step2 = step;
                aVar3 = aVar;
                pVar2 = pVar;
                formView2 = formView;
            } else {
                cls2 = cls;
                formView2 = formView;
                field2 = field;
                form2 = form;
                step2 = step;
                aVar3 = aVar;
                pVar2 = pVar;
            }
            formView2.configure(field2, form2, step2, aVar3, pVar2, z14, o0Var2, z15, aVar4, num2, z16, str2, cls2);
        }

        public static /* synthetic */ void handleError$default(FormView formView, List list, String str, boolean z11, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleError");
            }
            if ((i11 & 4) != 0) {
                z11 = false;
            }
            formView.handleError(list, str, z11);
        }

        public static /* synthetic */ void toggleError$default(FormView formView, boolean z11, SpannableStringBuilder spannableStringBuilder, boolean z12, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toggleError");
            }
            if ((i11 & 2) != 0) {
                spannableStringBuilder = null;
            }
            if ((i11 & 4) != 0) {
                z12 = false;
            }
            formView.toggleError(z11, spannableStringBuilder, z12);
        }

        public static /* synthetic */ void validateItemInForm$default(FormView formView, Form form, Step step, boolean z11, z30.a aVar, z30.p pVar, boolean z12, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: validateItemInForm");
            }
            if ((i11 & 32) != 0) {
                z12 = false;
            }
            formView.validateItemInForm(form, step, z11, aVar, pVar, z12);
        }
    }

    void configure(Field field, Form form, Step currentStep, z30.a<? extends Map<String, ? extends Object>> providedForm, z30.p<? super Boolean, ? super List<FormError>, l30.j0> validForm, boolean blockValidation, o0 scope, boolean enableAlternateErrorsVisibility, z30.a<l30.j0> onConfigure, Integer dpToAdd, boolean showAccessibilitySnackbar, String accessibilitySnackbarText, Class<?> accessibilityRoleClass);

    String getAccessibilityLabel();

    Class<?> getAccessibilityRoleClass();

    boolean getCheckEnabled();

    SpannableStringBuilder getConstraintsSpannable();

    SpannableStringBuilder getErrorsSpannable();

    Field getField();

    boolean getShowConstraintMarks();

    boolean getShowOnlyFailedConstraints();

    boolean getShowValidConstraints();

    String getViewTag();

    void handleError(List<FormError> formErrors, String fieldName, boolean enableAlternateErrorsVisibility);

    boolean isValid();

    void setAccessibilityLabel(String str);

    void setAccessibilityRoleClass(Class<?> cls);

    void setCheckEnabled(boolean z11);

    void setConstraintsSpannable(SpannableStringBuilder spannableStringBuilder);

    void setErrorsSpannable(SpannableStringBuilder spannableStringBuilder);

    void setField(Field field);

    void setShowConstraintMarks(boolean z11);

    void setShowOnlyFailedConstraints(boolean z11);

    void setShowValidConstraints(boolean z11);

    void setValid(boolean z11);

    void toggleEnabled(boolean toggle);

    void toggleError(boolean toggle, SpannableStringBuilder constraintsString, boolean hideConstraintMark);

    void validateItemInForm(Form form, Step currentStep, boolean checkDeferred, z30.a<? extends Map<String, ? extends Object>> providedForm, z30.p<? super Boolean, ? super List<FormError>, l30.j0> validForm, boolean enableAlternateErrorsVisibility);
}
