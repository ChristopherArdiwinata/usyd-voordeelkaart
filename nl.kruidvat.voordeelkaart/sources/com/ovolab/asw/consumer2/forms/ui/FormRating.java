package com.ovolab.asw.consumer2.forms.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.SpannableStringBuilder;
import android.text.style.URLSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.forms.models.Field;
import com.ovolab.asw.consumer2.forms.models.Form;
import com.ovolab.asw.consumer2.forms.models.FormError;
import com.ovolab.asw.consumer2.forms.models.Step;
import f70.o0;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: FormRating.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0010\u0007\n\u0002\b\f\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ³\u0001\u0010&\u001a\u00020\u001a2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0018\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00120\u00112\u001e\u0010\u001b\u001a\u001a\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0004\u0012\u00020\u001a0\u00162\u0006\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00172\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00112\b\u0010!\u001a\u0004\u0018\u00010\u00072\u0006\u0010\"\u001a\u00020\u00172\b\u0010#\u001a\u0004\u0018\u00010\u00132\f\u0010%\u001a\b\u0012\u0002\b\u0003\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010'J-\u0010*\u001a\u00020\u001a2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010)\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u0017H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020\u0017H\u0016¢\u0006\u0004\b-\u0010.J)\u00102\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020\u00172\b\u00100\u001a\u0004\u0018\u00010/2\u0006\u00101\u001a\u00020\u0017H\u0016¢\u0006\u0004\b2\u00103Ji\u00105\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u00104\u001a\u00020\u00172\u0018\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00120\u00112\u001e\u0010\u001b\u001a\u001a\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0004\u0012\u00020\u001a0\u00162\u0006\u0010\u001f\u001a\u00020\u0017H\u0016¢\u0006\u0004\b5\u00106J!\u00109\u001a\u00020\u001a2\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u001707¢\u0006\u0004\b9\u0010:R\u0016\u0010<\u001a\u0004\u0018\u00010;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010?\u001a\u0004\u0018\u00010>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\"\u0010A\u001a\u00020\u00178\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010.R$\u0010F\u001a\u0004\u0018\u00010/8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR$\u0010L\u001a\u0004\u0018\u00010/8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bL\u0010G\u001a\u0004\bM\u0010I\"\u0004\bN\u0010KR\"\u0010O\u001a\u00020\u00178\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bO\u0010B\u001a\u0004\bP\u0010D\"\u0004\bQ\u0010.R\"\u0010R\u001a\u00020\u00178\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bR\u0010B\u001a\u0004\bS\u0010D\"\u0004\bT\u0010.R\"\u0010U\u001a\u00020\u00178\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bU\u0010B\u001a\u0004\bV\u0010D\"\u0004\bW\u0010.R$\u0010X\u001a\u0004\u0018\u00010\u00138\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R(\u0010%\u001a\b\u0012\u0002\b\u0003\u0018\u00010$8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b%\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\f\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\"\u0010h\u001a\u00020\u00178\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bh\u0010B\u001a\u0004\bh\u0010D\"\u0004\bi\u0010.R(\u0010p\u001a\u0004\u0018\u00010j2\b\u0010k\u001a\u0004\u0018\u00010j8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR(\u0010s\u001a\u0004\u0018\u00010\u00132\b\u0010k\u001a\u0004\u0018\u00010\u00138F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bq\u0010[\"\u0004\br\u0010]R\u0016\u0010u\u001a\u0004\u0018\u00010\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bt\u0010[¨\u0006v"}, d2 = {"Lcom/ovolab/asw/consumer2/forms/ui/FormRating;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/ovolab/asw/consumer2/forms/ui/FormView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/ovolab/asw/consumer2/forms/models/Field;", "field", "Lcom/ovolab/asw/consumer2/forms/models/Form;", "form", "Lcom/ovolab/asw/consumer2/forms/models/Step;", "currentStep", "Lkotlin/Function0;", "", "", "", "providedForm", "Lkotlin/Function2;", "", "", "Lcom/ovolab/asw/consumer2/forms/models/FormError;", "Ll30/j0;", "validForm", "blockValidation", "Lf70/o0;", "scope", "enableAlternateErrorsVisibility", "onConfigure", "dpToAdd", "showAccessibilitySnackbar", "accessibilitySnackbarText", "Ljava/lang/Class;", "accessibilityRoleClass", "configure", "(Lcom/ovolab/asw/consumer2/forms/models/Field;Lcom/ovolab/asw/consumer2/forms/models/Form;Lcom/ovolab/asw/consumer2/forms/models/Step;Lz30/a;Lz30/p;ZLf70/o0;ZLz30/a;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/Class;)V", "formErrors", "fieldName", "handleError", "(Ljava/util/List;Ljava/lang/String;Z)V", "toggle", "toggleEnabled", "(Z)V", "Landroid/text/SpannableStringBuilder;", "constraintsString", "hideConstraintMark", "toggleError", "(ZLandroid/text/SpannableStringBuilder;Z)V", "checkDeferred", "validateItemInForm", "(Lcom/ovolab/asw/consumer2/forms/models/Form;Lcom/ovolab/asw/consumer2/forms/models/Step;ZLz30/a;Lz30/p;Z)V", "Lkotlin/Function1;", "onLinkClicked", "setOnLinkClicked", "(Lz30/l;)V", "Landroid/widget/RatingBar;", "ratingBar", "Landroid/widget/RatingBar;", "Landroid/widget/TextView;", "tvLabel", "Landroid/widget/TextView;", "checkEnabled", "Z", "getCheckEnabled", "()Z", "setCheckEnabled", "errorsSpannable", "Landroid/text/SpannableStringBuilder;", "getErrorsSpannable", "()Landroid/text/SpannableStringBuilder;", "setErrorsSpannable", "(Landroid/text/SpannableStringBuilder;)V", "constraintsSpannable", "getConstraintsSpannable", "setConstraintsSpannable", "showValidConstraints", "getShowValidConstraints", "setShowValidConstraints", "showConstraintMarks", "getShowConstraintMarks", "setShowConstraintMarks", "showOnlyFailedConstraints", "getShowOnlyFailedConstraints", "setShowOnlyFailedConstraints", "accessibilityLabel", "Ljava/lang/String;", "getAccessibilityLabel", "()Ljava/lang/String;", "setAccessibilityLabel", "(Ljava/lang/String;)V", "Ljava/lang/Class;", "getAccessibilityRoleClass", "()Ljava/lang/Class;", "setAccessibilityRoleClass", "(Ljava/lang/Class;)V", "Lcom/ovolab/asw/consumer2/forms/models/Field;", "getField", "()Lcom/ovolab/asw/consumer2/forms/models/Field;", "setField", "(Lcom/ovolab/asw/consumer2/forms/models/Field;)V", "isValid", "setValid", "", "value", "getRating", "()Ljava/lang/Float;", "setRating", "(Ljava/lang/Float;)V", "rating", "getLabel", "setLabel", "label", "getViewTag", "viewTag", "forms_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class FormRating extends ConstraintLayout implements FormView {
    private String accessibilityLabel;
    private Class<?> accessibilityRoleClass;
    private boolean checkEnabled;
    private SpannableStringBuilder constraintsSpannable;
    private SpannableStringBuilder errorsSpannable;
    private Field field;
    private boolean isValid;
    private final RatingBar ratingBar;
    private boolean showConstraintMarks;
    private boolean showOnlyFailedConstraints;
    private boolean showValidConstraints;
    private final TextView tvLabel;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FormRating(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.s.i(context, "context");
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public void configure(Field field, Form form, Step currentStep, z30.a<? extends Map<String, ? extends Object>> providedForm, z30.p<? super Boolean, ? super List<FormError>, l30.j0> validForm, boolean blockValidation, o0 scope, boolean enableAlternateErrorsVisibility, z30.a<l30.j0> onConfigure, Integer dpToAdd, boolean showAccessibilitySnackbar, String accessibilitySnackbarText, Class<?> accessibilityRoleClass) {
        kotlin.jvm.internal.s.i(field, "field");
        kotlin.jvm.internal.s.i(form, "form");
        kotlin.jvm.internal.s.i(currentStep, "currentStep");
        kotlin.jvm.internal.s.i(providedForm, "providedForm");
        kotlin.jvm.internal.s.i(validForm, "validForm");
        kotlin.jvm.internal.s.i(scope, "scope");
        setField(field);
        TextView textView = this.tvLabel;
        if (textView != null) {
            String label = field.getLabel();
            textView.setText(label != null ? c10.a.a(label) : null);
        }
        TextView textView2 = this.tvLabel;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(textView2 != null ? textView2.getText() : null);
        URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class);
        kotlin.jvm.internal.s.f(uRLSpanArr);
        for (URLSpan uRLSpan : uRLSpanArr) {
            int spanStart = spannableStringBuilder.getSpanStart(uRLSpan);
            int spanEnd = spannableStringBuilder.getSpanEnd(uRLSpan);
            spannableStringBuilder.removeSpan(uRLSpan);
            spannableStringBuilder.setSpan(new d10.d(uRLSpan.getURL(), true), spanStart, spanEnd, 0);
        }
        TextView textView3 = this.tvLabel;
        if (textView3 != null) {
            textView3.setText(spannableStringBuilder);
        }
        String defaultValue = field.getDefaultValue();
        setRating(defaultValue != null ? x60.r.t(defaultValue) : null);
        if (onConfigure != null) {
            onConfigure.invoke();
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

    public final String getLabel() {
        TextView textView = this.tvLabel;
        return (String) (textView != null ? textView.getText() : null);
    }

    public final Float getRating() {
        RatingBar ratingBar = this.ratingBar;
        if (ratingBar != null) {
            return Float.valueOf(ratingBar.getRating());
        }
        return null;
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

    public final void setLabel(String str) {
        TextView textView = this.tvLabel;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public final void setOnLinkClicked(z30.l<? super String, Boolean> onLinkClicked) {
        kotlin.jvm.internal.s.i(onLinkClicked, "onLinkClicked");
        TextView textView = this.tvLabel;
        if (textView != null) {
            textView.setMovementMethod(new d10.a(onLinkClicked));
        }
    }

    public final void setRating(Float f11) {
        RatingBar ratingBar;
        if (f11 == null || (ratingBar = this.ratingBar) == null) {
            return;
        }
        ratingBar.setRating(f11.floatValue());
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
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FormRating(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.s.i(context, "context");
    }

    public /* synthetic */ FormRating(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormRating(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.s.i(context, "context");
        this.checkEnabled = true;
        View.inflate(context, com.ovolab.asw.consumer2.forms.R.layout.custom_form_rating, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.ovolab.asw.consumer2.forms.R.styleable.FormRating);
        kotlin.jvm.internal.s.h(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        RatingBar ratingBar = (RatingBar) findViewById(com.ovolab.asw.consumer2.forms.R.id.ratingBar);
        this.ratingBar = ratingBar;
        TextView textView = (TextView) findViewById(com.ovolab.asw.consumer2.forms.R.id.tvLabel);
        this.tvLabel = textView;
        if (typedArrayObtainStyledAttributes.hasValue(com.ovolab.asw.consumer2.forms.R.styleable.FormRating_android_textSize) && textView != null) {
            textView.setTextSize(0, typedArrayObtainStyledAttributes.getDimensionPixelSize(r1, 0));
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(com.ovolab.asw.consumer2.forms.R.styleable.FormRating_android_fontFamily, -1);
        if (!isInEditMode() && resourceId != -1 && textView != null) {
            textView.setTypeface(d7.h.h(context, resourceId));
        }
        int i12 = com.ovolab.asw.consumer2.forms.R.styleable.FormRating_android_gravity;
        if (typedArrayObtainStyledAttributes.hasValue(i12) && textView != null) {
            textView.setGravity(typedArrayObtainStyledAttributes.getInt(i12, 8388627));
        }
        int i13 = com.ovolab.asw.consumer2.forms.R.styleable.FormRating_android_textColor;
        if (typedArrayObtainStyledAttributes.hasValue(i13) && textView != null) {
            textView.setTextColor(typedArrayObtainStyledAttributes.getColorStateList(i13));
        }
        int i14 = com.ovolab.asw.consumer2.forms.R.styleable.FormRating_android_rating;
        if (typedArrayObtainStyledAttributes.hasValue(i14)) {
            setRating(Float.valueOf(typedArrayObtainStyledAttributes.getFloat(i14, 0.0f)));
        }
        int i15 = com.ovolab.asw.consumer2.forms.R.styleable.FormRating_android_numStars;
        if (typedArrayObtainStyledAttributes.hasValue(i15) && ratingBar != null) {
            ratingBar.setNumStars(typedArrayObtainStyledAttributes.getInt(i15, 5));
        }
        int i16 = com.ovolab.asw.consumer2.forms.R.styleable.FormRating_android_stepSize;
        if (typedArrayObtainStyledAttributes.hasValue(i16) && ratingBar != null) {
            ratingBar.setStepSize(typedArrayObtainStyledAttributes.getFloat(i16, 1.0f));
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
