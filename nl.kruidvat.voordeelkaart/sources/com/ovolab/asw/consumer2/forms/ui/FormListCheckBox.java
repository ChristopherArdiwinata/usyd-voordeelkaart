package com.ovolab.asw.consumer2.forms.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.forms.models.Field;
import com.ovolab.asw.consumer2.forms.models.Form;
import com.ovolab.asw.consumer2.forms.models.FormError;
import com.ovolab.asw.consumer2.forms.models.Step;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: FormListCheckBox.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJi\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0018\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00110\u00102\u0006\u0010\u0016\u001a\u00020\u00152\u001e\u0010\u001b\u001a\u001a\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0004\u0012\u00020\u001a0\u0017H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010\u001f\u001a\u00020\u00158\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!\"\u0004\b\"\u0010#R(\u0010%\u001a\b\u0012\u0002\b\u0003\u0018\u00010$8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lcom/ovolab/asw/consumer2/forms/ui/FormListCheckBox;", "Lcom/ovolab/asw/consumer2/forms/ui/CheckBox;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/ovolab/asw/consumer2/forms/models/Field;", "field", "Lcom/ovolab/asw/consumer2/forms/models/Form;", "form", "Lcom/ovolab/asw/consumer2/forms/models/Step;", "currentStep", "Lkotlin/Function0;", "", "", "", "providedForm", "", "enableAlternateErrorsVisibility", "Lkotlin/Function2;", "", "Lcom/ovolab/asw/consumer2/forms/models/FormError;", "Ll30/j0;", "validForm", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "getOnCheckedChangeListener", "(Lcom/ovolab/asw/consumer2/forms/models/Field;Lcom/ovolab/asw/consumer2/forms/models/Form;Lcom/ovolab/asw/consumer2/forms/models/Step;Lz30/a;ZLz30/p;)Landroid/widget/CompoundButton$OnCheckedChangeListener;", "isChecked", "Z", "()Z", "setChecked", "(Z)V", "Ljava/lang/Class;", "accessibilityRoleClass", "Ljava/lang/Class;", "getAccessibilityRoleClass", "()Ljava/lang/Class;", "setAccessibilityRoleClass", "(Ljava/lang/Class;)V", "forms_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class FormListCheckBox extends CheckBox {
    private Class<?> accessibilityRoleClass;
    private boolean isChecked;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FormListCheckBox(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.s.i(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getOnCheckedChangeListener$lambda$0(FormListCheckBox formListCheckBox, Form form, Step step, z30.a aVar, z30.p pVar, boolean z11, CompoundButton compoundButton, boolean z12) {
        kotlin.jvm.internal.s.i(compoundButton, "<unused var>");
        if (z12 != formListCheckBox.getIsChecked()) {
            formListCheckBox.setChecked(z12);
            z30.l<Boolean, l30.j0> valueChangeCallback = formListCheckBox.getValueChangeCallback();
            if (valueChangeCallback != null) {
                valueChangeCallback.invoke(Boolean.valueOf(formListCheckBox.getIsChecked()));
            }
        }
        if (formListCheckBox.getCheckEnabled()) {
            formListCheckBox.validateItemInForm(form, step, true, aVar, pVar, z11);
        }
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public Class<?> getAccessibilityRoleClass() {
        return this.accessibilityRoleClass;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.CheckBox
    public CompoundButton.OnCheckedChangeListener getOnCheckedChangeListener(Field field, final Form form, final Step currentStep, final z30.a<? extends Map<String, ? extends Object>> providedForm, final boolean enableAlternateErrorsVisibility, final z30.p<? super Boolean, ? super List<FormError>, l30.j0> validForm) {
        kotlin.jvm.internal.s.i(field, "field");
        kotlin.jvm.internal.s.i(form, "form");
        kotlin.jvm.internal.s.i(currentStep, "currentStep");
        kotlin.jvm.internal.s.i(providedForm, "providedForm");
        kotlin.jvm.internal.s.i(validForm, "validForm");
        return new CompoundButton.OnCheckedChangeListener() { // from class: com.ovolab.asw.consumer2.forms.ui.e0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                FormListCheckBox.getOnCheckedChangeListener$lambda$0(this.f21360a, form, currentStep, providedForm, validForm, enableAlternateErrorsVisibility, compoundButton, z11);
            }
        };
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.CheckBox
    /* JADX INFO: renamed from: isChecked, reason: from getter */
    public boolean getIsChecked() {
        return this.isChecked;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public void setAccessibilityRoleClass(Class<?> cls) {
        this.accessibilityRoleClass = cls;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.CheckBox
    public void setChecked(boolean z11) {
        this.isChecked = z11;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FormListCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.s.i(context, "context");
    }

    public /* synthetic */ FormListCheckBox(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormListCheckBox(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.s.i(context, "context");
    }
}
