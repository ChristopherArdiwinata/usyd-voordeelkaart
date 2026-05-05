package com.ovolab.asw.consumer2.forms.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.SpannableStringBuilder;
import android.text.style.URLSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.forms.models.Field;
import com.ovolab.asw.consumer2.forms.models.Form;
import com.ovolab.asw.consumer2.forms.models.FormError;
import com.ovolab.asw.consumer2.forms.models.Step;
import f70.o0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: FormToggler.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b3\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ³\u0001\u0010&\u001a\u00020\u001a2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0018\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00120\u00112\u001e\u0010\u001b\u001a\u001a\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0004\u0012\u00020\u001a0\u00162\u0006\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00172\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00112\b\u0010!\u001a\u0004\u0018\u00010\u00072\u0006\u0010\"\u001a\u00020\u00172\b\u0010#\u001a\u0004\u0018\u00010\u00132\f\u0010%\u001a\b\u0012\u0002\b\u0003\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010'J-\u0010*\u001a\u00020\u001a2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010)\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u0017H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020\u0017H\u0016¢\u0006\u0004\b-\u0010.J)\u00102\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020\u00172\b\u00100\u001a\u0004\u0018\u00010/2\u0006\u00101\u001a\u00020\u0017H\u0016¢\u0006\u0004\b2\u00103Ji\u00105\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u00104\u001a\u00020\u00172\u0018\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00120\u00112\u001e\u0010\u001b\u001a\u001a\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0004\u0012\u00020\u001a0\u00162\u0006\u0010\u001f\u001a\u00020\u0017H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b7\u00108J!\u0010;\u001a\u00020\u001a2\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u001709¢\u0006\u0004\b;\u0010<R\u0016\u0010>\u001a\u0004\u0018\u00010=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010A\u001a\u0004\u0018\u00010@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\"\u0010C\u001a\u00020\u00178\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010.R$\u0010H\u001a\u0004\u0018\u00010/8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR$\u0010N\u001a\u0004\u0018\u00010/8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bN\u0010I\u001a\u0004\bO\u0010K\"\u0004\bP\u0010MR\"\u0010Q\u001a\u00020\u00178\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bQ\u0010D\u001a\u0004\bR\u0010F\"\u0004\bS\u0010.R\"\u0010T\u001a\u00020\u00178\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bT\u0010D\u001a\u0004\bU\u0010F\"\u0004\bV\u0010.R\"\u0010W\u001a\u00020\u00178\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bW\u0010D\u001a\u0004\bX\u0010F\"\u0004\bY\u0010.R$\u0010Z\u001a\u0004\u0018\u00010\u00138\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R(\u0010%\u001a\b\u0012\u0002\b\u0003\u0018\u00010$8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b%\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\f\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR0\u0010j\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u001a\u0018\u0001098\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010<R\"\u0010o\u001a\u00020\u00178\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bo\u0010D\u001a\u0004\bo\u0010F\"\u0004\bp\u0010.R\u0016\u0010r\u001a\u0004\u0018\u00010\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bq\u0010]¨\u0006s"}, d2 = {"Lcom/ovolab/asw/consumer2/forms/ui/FormToggler;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/ovolab/asw/consumer2/forms/ui/FormView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/ovolab/asw/consumer2/forms/models/Field;", "field", "Lcom/ovolab/asw/consumer2/forms/models/Form;", "form", "Lcom/ovolab/asw/consumer2/forms/models/Step;", "currentStep", "Lkotlin/Function0;", "", "", "", "providedForm", "Lkotlin/Function2;", "", "", "Lcom/ovolab/asw/consumer2/forms/models/FormError;", "Ll30/j0;", "validForm", "blockValidation", "Lf70/o0;", "scope", "enableAlternateErrorsVisibility", "onConfigure", "dpToAdd", "showAccessibilitySnackbar", "accessibilitySnackbarText", "Ljava/lang/Class;", "accessibilityRoleClass", "configure", "(Lcom/ovolab/asw/consumer2/forms/models/Field;Lcom/ovolab/asw/consumer2/forms/models/Form;Lcom/ovolab/asw/consumer2/forms/models/Step;Lz30/a;Lz30/p;ZLf70/o0;ZLz30/a;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/Class;)V", "formErrors", "fieldName", "handleError", "(Ljava/util/List;Ljava/lang/String;Z)V", "toggle", "toggleEnabled", "(Z)V", "Landroid/text/SpannableStringBuilder;", "constraintsString", "hideConstraintMark", "toggleError", "(ZLandroid/text/SpannableStringBuilder;Z)V", "checkDeferred", "validateItemInForm", "(Lcom/ovolab/asw/consumer2/forms/models/Form;Lcom/ovolab/asw/consumer2/forms/models/Step;ZLz30/a;Lz30/p;Z)V", "isChecked", "()Ljava/lang/Boolean;", "Lkotlin/Function1;", "onLinkClicked", "setOnLinkClicked", "(Lz30/l;)V", "Landroidx/appcompat/widget/SwitchCompat;", "swToggle", "Landroidx/appcompat/widget/SwitchCompat;", "Landroid/widget/TextView;", "tvLable", "Landroid/widget/TextView;", "checkEnabled", "Z", "getCheckEnabled", "()Z", "setCheckEnabled", "errorsSpannable", "Landroid/text/SpannableStringBuilder;", "getErrorsSpannable", "()Landroid/text/SpannableStringBuilder;", "setErrorsSpannable", "(Landroid/text/SpannableStringBuilder;)V", "constraintsSpannable", "getConstraintsSpannable", "setConstraintsSpannable", "showValidConstraints", "getShowValidConstraints", "setShowValidConstraints", "showConstraintMarks", "getShowConstraintMarks", "setShowConstraintMarks", "showOnlyFailedConstraints", "getShowOnlyFailedConstraints", "setShowOnlyFailedConstraints", "accessibilityLabel", "Ljava/lang/String;", "getAccessibilityLabel", "()Ljava/lang/String;", "setAccessibilityLabel", "(Ljava/lang/String;)V", "Ljava/lang/Class;", "getAccessibilityRoleClass", "()Ljava/lang/Class;", "setAccessibilityRoleClass", "(Ljava/lang/Class;)V", "Lcom/ovolab/asw/consumer2/forms/models/Field;", "getField", "()Lcom/ovolab/asw/consumer2/forms/models/Field;", "setField", "(Lcom/ovolab/asw/consumer2/forms/models/Field;)V", "onChecked", "Lz30/l;", "getOnChecked", "()Lz30/l;", "setOnChecked", "isValid", "setValid", "getViewTag", "viewTag", "forms_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class FormToggler extends ConstraintLayout implements FormView {
    private String accessibilityLabel;
    private Class<?> accessibilityRoleClass;
    private boolean checkEnabled;
    private SpannableStringBuilder constraintsSpannable;
    private SpannableStringBuilder errorsSpannable;
    private Field field;
    private boolean isValid;
    private z30.l<? super Boolean, l30.j0> onChecked;
    private boolean showConstraintMarks;
    private boolean showOnlyFailedConstraints;
    private boolean showValidConstraints;
    private final SwitchCompat swToggle;
    private final TextView tvLable;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FormToggler(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.s.i(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configure$lambda$7$lambda$5(FormToggler formToggler, Form form, Step step, z30.a aVar, z30.p pVar, Field field, boolean z11, CompoundButton buttonView, boolean z12) {
        kotlin.jvm.internal.s.i(buttonView, "buttonView");
        z30.l<? super Boolean, l30.j0> lVar = formToggler.onChecked;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(z12));
        }
        if (formToggler.getCheckEnabled()) {
            List<FormError> listValidateStep$default = Form.validateStep$default(form, step, (Map) aVar.invoke(), false, false, 12, null);
            if (listValidateStep$default.isEmpty()) {
                pVar.invoke(Boolean.TRUE, kotlin.collections.u.n());
                return;
            }
            if (listValidateStep$default == null || !listValidateStep$default.isEmpty()) {
                Iterator<T> it = listValidateStep$default.iterator();
                while (it.hasNext()) {
                    if (((FormError) it.next()).getViolated()) {
                        List<Field> fields = step.getFields();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : fields) {
                            if (!((Field) obj).getBlockValidation()) {
                                arrayList.add(obj);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : listValidateStep$default) {
                            if (((FormError) obj2).getViolated()) {
                                arrayList2.add(obj2);
                            }
                        }
                        if (arrayList2.isEmpty()) {
                            pVar.invoke(Boolean.TRUE, listValidateStep$default);
                        } else {
                            Iterator it2 = arrayList2.iterator();
                            while (it2.hasNext()) {
                                if (!kotlin.collections.u.h0(arrayList, Step.getFieldByName$default(step, ((FormError) it2.next()).getFieldName(), null, 2, null))) {
                                    pVar.invoke(Boolean.FALSE, listValidateStep$default);
                                    break;
                                }
                            }
                            pVar.invoke(Boolean.TRUE, listValidateStep$default);
                        }
                    }
                }
                pVar.invoke(Boolean.TRUE, kotlin.collections.u.n());
            } else {
                pVar.invoke(Boolean.TRUE, kotlin.collections.u.n());
            }
            formToggler.handleError(listValidateStep$default, field.getName(), z11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configure$lambda$7$lambda$6(FormToggler formToggler, View view) {
        SwitchCompat switchCompat = formToggler.swToggle;
        if (switchCompat != null) {
            switchCompat.toggle();
        }
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public void configure(final Field field, final Form form, final Step currentStep, final z30.a<? extends Map<String, ? extends Object>> providedForm, final z30.p<? super Boolean, ? super List<FormError>, l30.j0> validForm, boolean blockValidation, o0 scope, final boolean enableAlternateErrorsVisibility, z30.a<l30.j0> onConfigure, Integer dpToAdd, boolean showAccessibilitySnackbar, String accessibilitySnackbarText, Class<?> accessibilityRoleClass) {
        kotlin.jvm.internal.s.i(field, "field");
        kotlin.jvm.internal.s.i(form, "form");
        kotlin.jvm.internal.s.i(currentStep, "currentStep");
        kotlin.jvm.internal.s.i(providedForm, "providedForm");
        kotlin.jvm.internal.s.i(validForm, "validForm");
        kotlin.jvm.internal.s.i(scope, "scope");
        setField(field);
        field.setBlockValidation(blockValidation);
        TextView textView = this.tvLable;
        if (textView != null) {
            String label = field.getLabel();
            textView.setText(label != null ? c10.a.a(label) : null);
        }
        TextView textView2 = this.tvLable;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(textView2 != null ? textView2.getText() : null);
        URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class);
        kotlin.jvm.internal.s.f(uRLSpanArr);
        for (URLSpan uRLSpan : uRLSpanArr) {
            int spanStart = spannableStringBuilder.getSpanStart(uRLSpan);
            int spanEnd = spannableStringBuilder.getSpanEnd(uRLSpan);
            spannableStringBuilder.removeSpan(uRLSpan);
            spannableStringBuilder.setSpan(new d10.d(uRLSpan.getURL(), true), spanStart, spanEnd, 0);
        }
        TextView textView3 = this.tvLable;
        if (textView3 != null) {
            textView3.setText(spannableStringBuilder);
        }
        SwitchCompat switchCompat = this.swToggle;
        if (switchCompat != null) {
            switchCompat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ovolab.asw.consumer2.forms.ui.j0
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                    FormToggler.configure$lambda$7$lambda$5(this.f21379a, form, currentStep, providedForm, validForm, field, enableAlternateErrorsVisibility, compoundButton, z11);
                }
            });
        }
        TextView textView4 = this.tvLable;
        if (textView4 != null) {
            textView4.setOnClickListener(new View.OnClickListener() { // from class: com.ovolab.asw.consumer2.forms.ui.k0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FormToggler.configure$lambda$7$lambda$6(this.f21387a, view);
                }
            });
        }
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public String getAccessibilityLabel() {
        return this.accessibilityLabel;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public Class<?> getAccessibilityRoleClass() {
        return this.accessibilityRoleClass;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public boolean getCheckEnabled() {
        return this.checkEnabled;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public SpannableStringBuilder getConstraintsSpannable() {
        return this.constraintsSpannable;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public SpannableStringBuilder getErrorsSpannable() {
        return this.errorsSpannable;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public Field getField() {
        return this.field;
    }

    public final z30.l<Boolean, l30.j0> getOnChecked() {
        return this.onChecked;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public boolean getShowConstraintMarks() {
        return this.showConstraintMarks;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public boolean getShowOnlyFailedConstraints() {
        return this.showOnlyFailedConstraints;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public boolean getShowValidConstraints() {
        return this.showValidConstraints;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public String getViewTag() {
        return (String) getTag();
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public void handleError(List<FormError> formErrors, String fieldName, boolean enableAlternateErrorsVisibility) {
        kotlin.jvm.internal.s.i(formErrors, "formErrors");
        kotlin.jvm.internal.s.i(fieldName, "fieldName");
    }

    public final Boolean isChecked() {
        SwitchCompat switchCompat = this.swToggle;
        if (switchCompat != null) {
            return Boolean.valueOf(switchCompat.isChecked());
        }
        return null;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    /* JADX INFO: renamed from: isValid, reason: from getter */
    public boolean getIsValid() {
        return this.isValid;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public void setAccessibilityLabel(String str) {
        this.accessibilityLabel = str;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public void setAccessibilityRoleClass(Class<?> cls) {
        this.accessibilityRoleClass = cls;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public void setCheckEnabled(boolean z11) {
        this.checkEnabled = z11;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public void setConstraintsSpannable(SpannableStringBuilder spannableStringBuilder) {
        this.constraintsSpannable = spannableStringBuilder;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public void setErrorsSpannable(SpannableStringBuilder spannableStringBuilder) {
        this.errorsSpannable = spannableStringBuilder;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public void setField(Field field) {
        this.field = field;
    }

    public final void setOnChecked(z30.l<? super Boolean, l30.j0> lVar) {
        this.onChecked = lVar;
    }

    public final void setOnLinkClicked(z30.l<? super String, Boolean> onLinkClicked) {
        kotlin.jvm.internal.s.i(onLinkClicked, "onLinkClicked");
        TextView textView = this.tvLable;
        if (textView != null) {
            textView.setMovementMethod(new d10.a(onLinkClicked));
        }
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public void setShowConstraintMarks(boolean z11) {
        this.showConstraintMarks = z11;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public void setShowOnlyFailedConstraints(boolean z11) {
        this.showOnlyFailedConstraints = z11;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public void setShowValidConstraints(boolean z11) {
        this.showValidConstraints = z11;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public void setValid(boolean z11) {
        this.isValid = z11;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public void validateItemInForm(Form form, Step currentStep, boolean checkDeferred, z30.a<? extends Map<String, ? extends Object>> providedForm, z30.p<? super Boolean, ? super List<FormError>, l30.j0> validForm, boolean enableAlternateErrorsVisibility) {
        kotlin.jvm.internal.s.i(form, "form");
        kotlin.jvm.internal.s.i(currentStep, "currentStep");
        kotlin.jvm.internal.s.i(providedForm, "providedForm");
        kotlin.jvm.internal.s.i(validForm, "validForm");
        throw new l30.r("An operation is not implemented: Not yet implemented");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FormToggler(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.s.i(context, "context");
    }

    public /* synthetic */ FormToggler(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormToggler(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.s.i(context, "context");
        this.checkEnabled = true;
        View.inflate(context, com.ovolab.asw.consumer2.forms.R.layout.custom_form_toggler, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.ovolab.asw.consumer2.forms.R.styleable.FormToggler);
        kotlin.jvm.internal.s.h(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.swToggle = (SwitchCompat) findViewById(com.ovolab.asw.consumer2.forms.R.id.swToggle);
        TextView textView = (TextView) findViewById(com.ovolab.asw.consumer2.forms.R.id.tvLabel);
        this.tvLable = textView;
        if (typedArrayObtainStyledAttributes.hasValue(com.ovolab.asw.consumer2.forms.R.styleable.FormToggler_android_textSize) && textView != null) {
            textView.setTextSize(0, typedArrayObtainStyledAttributes.getDimensionPixelSize(r0, 0));
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(com.ovolab.asw.consumer2.forms.R.styleable.FormToggler_android_fontFamily, -1);
        if (textView != null) {
            textView.setTypeface((isInEditMode() || resourceId == -1) ? null : d7.h.h(context, resourceId));
        }
        int i12 = com.ovolab.asw.consumer2.forms.R.styleable.FormToggler_android_gravity;
        if (typedArrayObtainStyledAttributes.hasValue(i12) && textView != null) {
            textView.setGravity(typedArrayObtainStyledAttributes.getInt(i12, 8388627));
        }
        int i13 = com.ovolab.asw.consumer2.forms.R.styleable.FormToggler_android_textColor;
        if (typedArrayObtainStyledAttributes.hasValue(i13) && textView != null) {
            textView.setTextColor(b7.a.d(context, typedArrayObtainStyledAttributes.getInt(i13, 0)));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public void toggleEnabled(boolean toggle) {
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public void toggleError(boolean toggle, SpannableStringBuilder constraintsString, boolean hideConstraintMark) {
    }
}
