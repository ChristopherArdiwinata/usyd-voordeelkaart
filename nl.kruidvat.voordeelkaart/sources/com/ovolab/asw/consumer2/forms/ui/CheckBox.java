package com.ovolab.asw.consumer2.forms.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.URLSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.forms.ext.ListExtKt;
import com.ovolab.asw.consumer2.forms.models.Field;
import com.ovolab.asw.consumer2.forms.models.Form;
import com.ovolab.asw.consumer2.forms.models.FormError;
import com.ovolab.asw.consumer2.forms.models.Step;
import com.ovolab.asw.consumer2.forms.ui.FormView;
import f70.o0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: CheckBox.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b+\b&\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ³\u0001\u0010&\u001a\u00020\u001a2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0018\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00120\u00112\u001e\u0010\u001b\u001a\u001a\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0004\u0012\u00020\u001a0\u00162\u0006\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00172\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00112\b\u0010!\u001a\u0004\u0018\u00010\u00072\u0006\u0010\"\u001a\u00020\u00172\b\u0010#\u001a\u0004\u0018\u00010\u00132\f\u0010%\u001a\b\u0012\u0002\b\u0003\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010'Ji\u0010)\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u00172\u0018\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00120\u00112\u001e\u0010\u001b\u001a\u001a\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0004\u0012\u00020\u001a0\u00162\u0006\u0010\u001f\u001a\u00020\u0017H\u0016¢\u0006\u0004\b)\u0010*J-\u0010-\u001a\u00020\u001a2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010,\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u0017H\u0016¢\u0006\u0004\b-\u0010.J)\u00103\u001a\u00020\u001a2\u0006\u0010/\u001a\u00020\u00172\b\u00101\u001a\u0004\u0018\u0001002\u0006\u00102\u001a\u00020\u0017H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\u001a2\u0006\u0010/\u001a\u00020\u0017H\u0016¢\u0006\u0004\b5\u00106Jk\u00108\u001a\u0002072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0018\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00120\u00112\b\b\u0002\u0010\u001f\u001a\u00020\u00172\u001e\u0010\u001b\u001a\u001a\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0004\u0012\u00020\u001a0\u0016H&¢\u0006\u0004\b8\u00109J!\u0010<\u001a\u00020\u001a2\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00170:¢\u0006\u0004\b<\u0010=R\u0019\u0010?\u001a\u0004\u0018\u00010>8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR0\u0010C\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u001a\u0018\u00010:8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010=R\u0016\u0010I\u001a\u0004\u0018\u00010H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010O\u001a\u00020N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\f\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR$\u0010V\u001a\u0004\u0018\u0001008\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R$\u0010\\\u001a\u0004\u0018\u0001008\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\\\u0010W\u001a\u0004\b]\u0010Y\"\u0004\b^\u0010[R\"\u0010_\u001a\u00020\u00178\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u00106R\"\u0010d\u001a\u00020\u00178\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bd\u0010`\u001a\u0004\be\u0010b\"\u0004\bf\u00106R\"\u0010g\u001a\u00020\u00178\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bg\u0010`\u001a\u0004\bh\u0010b\"\u0004\bi\u00106R\"\u0010j\u001a\u00020\u00178\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bj\u0010`\u001a\u0004\bk\u0010b\"\u0004\bl\u00106R$\u0010m\u001a\u0004\u0018\u00010\u00138\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR\"\u0010s\u001a\u00020\u00178\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bs\u0010`\u001a\u0004\bs\u0010b\"\u0004\bt\u00106R\u001c\u0010u\u001a\u00020\u00178&@&X¦\u000e¢\u0006\f\u001a\u0004\bu\u0010b\"\u0004\bv\u00106R\u0016\u0010x\u001a\u0004\u0018\u00010\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bw\u0010p¨\u0006y"}, d2 = {"Lcom/ovolab/asw/consumer2/forms/ui/CheckBox;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/ovolab/asw/consumer2/forms/ui/FormView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/ovolab/asw/consumer2/forms/models/Field;", "field", "Lcom/ovolab/asw/consumer2/forms/models/Form;", "form", "Lcom/ovolab/asw/consumer2/forms/models/Step;", "currentStep", "Lkotlin/Function0;", "", "", "", "providedForm", "Lkotlin/Function2;", "", "", "Lcom/ovolab/asw/consumer2/forms/models/FormError;", "Ll30/j0;", "validForm", "blockValidation", "Lf70/o0;", "scope", "enableAlternateErrorsVisibility", "onConfigure", "dpToAdd", "showAccessibilitySnackbar", "accessibilitySnackbarText", "Ljava/lang/Class;", "accessibilityRoleClass", "configure", "(Lcom/ovolab/asw/consumer2/forms/models/Field;Lcom/ovolab/asw/consumer2/forms/models/Form;Lcom/ovolab/asw/consumer2/forms/models/Step;Lz30/a;Lz30/p;ZLf70/o0;ZLz30/a;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/Class;)V", "checkDeferred", "validateItemInForm", "(Lcom/ovolab/asw/consumer2/forms/models/Form;Lcom/ovolab/asw/consumer2/forms/models/Step;ZLz30/a;Lz30/p;Z)V", "formErrors", "fieldName", "handleError", "(Ljava/util/List;Ljava/lang/String;Z)V", "toggle", "Landroid/text/SpannableStringBuilder;", "constraintsString", "hideConstraintMark", "toggleError", "(ZLandroid/text/SpannableStringBuilder;Z)V", "toggleEnabled", "(Z)V", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "getOnCheckedChangeListener", "(Lcom/ovolab/asw/consumer2/forms/models/Field;Lcom/ovolab/asw/consumer2/forms/models/Form;Lcom/ovolab/asw/consumer2/forms/models/Step;Lz30/a;ZLz30/p;)Landroid/widget/CompoundButton$OnCheckedChangeListener;", "Lkotlin/Function1;", "onLinkClicked", "setOnLinkClicked", "(Lz30/l;)V", "Landroidx/appcompat/widget/AppCompatCheckBox;", "cbField", "Landroidx/appcompat/widget/AppCompatCheckBox;", "getCbField", "()Landroidx/appcompat/widget/AppCompatCheckBox;", "valueChangeCallback", "Lz30/l;", "getValueChangeCallback", "()Lz30/l;", "setValueChangeCallback", "Landroid/widget/TextView;", "tvFieldConstraint", "Landroid/widget/TextView;", "Landroid/graphics/Typeface;", "typeFace", "Landroid/graphics/Typeface;", "", "textSize", "F", "Lcom/ovolab/asw/consumer2/forms/models/Field;", "getField", "()Lcom/ovolab/asw/consumer2/forms/models/Field;", "setField", "(Lcom/ovolab/asw/consumer2/forms/models/Field;)V", "errorsSpannable", "Landroid/text/SpannableStringBuilder;", "getErrorsSpannable", "()Landroid/text/SpannableStringBuilder;", "setErrorsSpannable", "(Landroid/text/SpannableStringBuilder;)V", "constraintsSpannable", "getConstraintsSpannable", "setConstraintsSpannable", "checkEnabled", "Z", "getCheckEnabled", "()Z", "setCheckEnabled", "showValidConstraints", "getShowValidConstraints", "setShowValidConstraints", "showConstraintMarks", "getShowConstraintMarks", "setShowConstraintMarks", "showOnlyFailedConstraints", "getShowOnlyFailedConstraints", "setShowOnlyFailedConstraints", "accessibilityLabel", "Ljava/lang/String;", "getAccessibilityLabel", "()Ljava/lang/String;", "setAccessibilityLabel", "(Ljava/lang/String;)V", "isValid", "setValid", "isChecked", "setChecked", "getViewTag", "viewTag", "forms_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class CheckBox extends ConstraintLayout implements FormView {
    private String accessibilityLabel;
    private final AppCompatCheckBox cbField;
    private boolean checkEnabled;
    private SpannableStringBuilder constraintsSpannable;
    private SpannableStringBuilder errorsSpannable;
    private Field field;
    private boolean isValid;
    private boolean showConstraintMarks;
    private boolean showOnlyFailedConstraints;
    private boolean showValidConstraints;
    private float textSize;
    private final TextView tvFieldConstraint;
    private Typeface typeFace;
    private z30.l<? super Boolean, l30.j0> valueChangeCallback;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CheckBox(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.s.i(context, "context");
    }

    public static /* synthetic */ CompoundButton.OnCheckedChangeListener getOnCheckedChangeListener$default(CheckBox checkBox, Field field, Form form, Step step, z30.a aVar, boolean z11, z30.p pVar, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getOnCheckedChangeListener");
        }
        if ((i11 & 16) != 0) {
            z11 = false;
        }
        return checkBox.getOnCheckedChangeListener(field, form, step, aVar, z11, pVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 handleError$lambda$12(CheckBox checkBox, List errors) throws IOException {
        boolean z11;
        SpannableString spannableString;
        kotlin.jvm.internal.s.i(errors, "errors");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (errors == null || !errors.isEmpty()) {
            Iterator it = errors.iterator();
            while (it.hasNext()) {
                if (((FormError) it.next()).getViolated()) {
                    z11 = true;
                    break;
                }
            }
            z11 = false;
        } else {
            z11 = false;
        }
        checkBox.setValid(true ^ z11);
        Iterator it2 = errors.iterator();
        while (it2.hasNext()) {
            FormError formError = (FormError) it2.next();
            if (formError.getViolated()) {
                if (checkBox.getShowConstraintMarks()) {
                    spannableString = new SpannableString("✗ " + formError.getMessage());
                } else {
                    spannableString = new SpannableString(formError.getMessage());
                    spannableString.setSpan(new ForegroundColorSpan(b7.a.d(checkBox.getContext(), com.ovolab.asw.consumer2.forms.R.color.forms_text_error_color)), 0, spannableString.length(), 18);
                }
                spannableStringBuilder.append((CharSequence) spannableString).append('\n');
            }
        }
        checkBox.setErrorsSpannable(spannableStringBuilder);
        if (x60.r.q0(spannableStringBuilder)) {
            FormView.DefaultImpls.toggleError$default(checkBox, false, null, false, 6, null);
        } else {
            FormView.DefaultImpls.toggleError$default(checkBox, true, spannableStringBuilder, false, 4, null);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 handleError$lambda$13(CheckBox checkBox) {
        checkBox.setErrorsSpannable(null);
        checkBox.setConstraintsSpannable(null);
        FormView.DefaultImpls.toggleError$default(checkBox, false, null, false, 6, null);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public void configure(Field field, Form form, Step currentStep, z30.a<? extends Map<String, ? extends Object>> providedForm, z30.p<? super Boolean, ? super List<FormError>, l30.j0> validForm, boolean blockValidation, o0 scope, boolean enableAlternateErrorsVisibility, z30.a<l30.j0> onConfigure, Integer dpToAdd, boolean showAccessibilitySnackbar, String accessibilitySnackbarText, Class<?> accessibilityRoleClass) {
        AppCompatCheckBox appCompatCheckBox;
        kotlin.jvm.internal.s.i(field, "field");
        kotlin.jvm.internal.s.i(form, "form");
        kotlin.jvm.internal.s.i(currentStep, "currentStep");
        kotlin.jvm.internal.s.i(providedForm, "providedForm");
        kotlin.jvm.internal.s.i(validForm, "validForm");
        kotlin.jvm.internal.s.i(scope, "scope");
        setField(field);
        field.setBlockValidation(blockValidation);
        AppCompatCheckBox appCompatCheckBox2 = this.cbField;
        if (appCompatCheckBox2 != null) {
            String label = field.getLabel();
            appCompatCheckBox2.setText(label != null ? c10.a.a(label) : null);
        }
        AppCompatCheckBox appCompatCheckBox3 = this.cbField;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(appCompatCheckBox3 != null ? appCompatCheckBox3.getText() : null);
        URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class);
        kotlin.jvm.internal.s.f(uRLSpanArr);
        for (URLSpan uRLSpan : uRLSpanArr) {
            int spanStart = spannableStringBuilder.getSpanStart(uRLSpan);
            int spanEnd = spannableStringBuilder.getSpanEnd(uRLSpan);
            spannableStringBuilder.removeSpan(uRLSpan);
            spannableStringBuilder.setSpan(new d10.d(uRLSpan.getURL(), true), spanStart, spanEnd, 0);
        }
        AppCompatCheckBox appCompatCheckBox4 = this.cbField;
        if (appCompatCheckBox4 != null) {
            appCompatCheckBox4.setText(spannableStringBuilder);
        }
        AppCompatCheckBox appCompatCheckBox5 = this.cbField;
        if (appCompatCheckBox5 != null) {
            appCompatCheckBox5.setTextSize(0, this.textSize);
        }
        Typeface typeface = this.typeFace;
        if (typeface != null && (appCompatCheckBox = this.cbField) != null) {
            appCompatCheckBox.setTypeface(typeface);
        }
        if (dpToAdd != null && dpToAdd.intValue() != 0) {
            int iIntValue = (int) (dpToAdd.intValue() * getContext().getResources().getDisplayMetrics().density);
            AppCompatCheckBox appCompatCheckBox6 = this.cbField;
            if (appCompatCheckBox6 != null) {
                appCompatCheckBox6.setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight() + iIntValue, getPaddingBottom());
            }
        }
        AppCompatCheckBox appCompatCheckBox7 = this.cbField;
        if (appCompatCheckBox7 != null) {
            appCompatCheckBox7.setOnCheckedChangeListener(getOnCheckedChangeListener$default(this, field, form, currentStep, providedForm, false, validForm, 16, null));
        }
        if (onConfigure != null) {
            onConfigure.invoke();
        }
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public String getAccessibilityLabel() {
        return this.accessibilityLabel;
    }

    public final AppCompatCheckBox getCbField() {
        return this.cbField;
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

    public abstract CompoundButton.OnCheckedChangeListener getOnCheckedChangeListener(Field field, Form form, Step currentStep, z30.a<? extends Map<String, ? extends Object>> providedForm, boolean enableAlternateErrorsVisibility, z30.p<? super Boolean, ? super List<FormError>, l30.j0> validForm);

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

    public final z30.l<Boolean, l30.j0> getValueChangeCallback() {
        return this.valueChangeCallback;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public String getViewTag() {
        return (String) getTag();
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public void handleError(List<FormError> formErrors, String fieldName, boolean enableAlternateErrorsVisibility) {
        kotlin.jvm.internal.s.i(formErrors, "formErrors");
        kotlin.jvm.internal.s.i(fieldName, "fieldName");
        ArrayList arrayList = new ArrayList();
        for (Object obj : formErrors) {
            FormError formError = (FormError) obj;
            if (kotlin.jvm.internal.s.e(formError.getFieldName(), fieldName) && formError.getMessage() != null) {
                arrayList.add(obj);
            }
        }
        List listY0 = kotlin.collections.u.Y0(arrayList, new Comparator() { // from class: com.ovolab.asw.consumer2.forms.ui.CheckBox$handleError$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t11, T t12) {
                return o30.a.e(Boolean.valueOf(!((FormError) t11).getViolated()), Boolean.valueOf(!((FormError) t12).getViolated()));
            }
        });
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listY0) {
            if (hashSet.add(((FormError) obj2).getMessage())) {
                arrayList2.add(obj2);
            }
        }
        ListExtKt.sizeRun(arrayList2, new z30.l() { // from class: com.ovolab.asw.consumer2.forms.ui.a
            @Override // z30.l
            public final Object invoke(Object obj3) {
                return CheckBox.handleError$lambda$12(this.f21345a, (List) obj3);
            }
        }, new z30.a() { // from class: com.ovolab.asw.consumer2.forms.ui.b
            @Override // z30.a
            public final Object invoke() {
                return CheckBox.handleError$lambda$13(this.f21347a);
            }
        });
    }

    public abstract boolean isChecked();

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
    public void setCheckEnabled(boolean z11) {
        this.checkEnabled = z11;
    }

    public abstract void setChecked(boolean z11);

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

    public final void setOnLinkClicked(z30.l<? super String, Boolean> onLinkClicked) {
        kotlin.jvm.internal.s.i(onLinkClicked, "onLinkClicked");
        AppCompatCheckBox appCompatCheckBox = this.cbField;
        if (appCompatCheckBox != null) {
            appCompatCheckBox.setMovementMethod(new d10.a(onLinkClicked));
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

    public final void setValueChangeCallback(z30.l<? super Boolean, l30.j0> lVar) {
        this.valueChangeCallback = lVar;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public void toggleEnabled(boolean toggle) {
        AppCompatCheckBox appCompatCheckBox = this.cbField;
        if (appCompatCheckBox != null) {
            appCompatCheckBox.setEnabled(toggle);
        }
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public void toggleError(boolean toggle, SpannableStringBuilder constraintsString, boolean hideConstraintMark) {
        SpannableStringBuilder errorsSpannable;
        if (!toggle || (errorsSpannable = getErrorsSpannable()) == null || x60.r.q0(errorsSpannable)) {
            TextView textView = this.tvFieldConstraint;
            if (textView != null) {
                textView.setText((CharSequence) null);
            }
            TextView textView2 = this.tvFieldConstraint;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        TextView textView3 = this.tvFieldConstraint;
        if (textView3 != null) {
            textView3.setText(constraintsString);
        }
        TextView textView4 = this.tvFieldConstraint;
        if (textView4 != null) {
            textView4.setVisibility(0);
        }
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public void validateItemInForm(Form form, Step currentStep, boolean checkDeferred, z30.a<? extends Map<String, ? extends Object>> providedForm, z30.p<? super Boolean, ? super List<FormError>, l30.j0> validForm, boolean enableAlternateErrorsVisibility) {
        kotlin.jvm.internal.s.i(form, "form");
        kotlin.jvm.internal.s.i(currentStep, "currentStep");
        kotlin.jvm.internal.s.i(providedForm, "providedForm");
        kotlin.jvm.internal.s.i(validForm, "validForm");
        Field field = getField();
        if (field == null) {
            return;
        }
        List<FormError> listValidateStep$default = Form.validateStep$default(form, currentStep, providedForm.invoke(), false, false, 12, null);
        if (listValidateStep$default.isEmpty()) {
            validForm.invoke(Boolean.TRUE, kotlin.collections.u.n());
            return;
        }
        if (listValidateStep$default == null || !listValidateStep$default.isEmpty()) {
            Iterator<T> it = listValidateStep$default.iterator();
            while (it.hasNext()) {
                if (((FormError) it.next()).getViolated()) {
                    List<Field> fields = currentStep.getFields();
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
                        validForm.invoke(Boolean.TRUE, listValidateStep$default);
                    } else {
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            if (!kotlin.collections.u.h0(arrayList, Step.getFieldByName$default(currentStep, ((FormError) it2.next()).getFieldName(), null, 2, null))) {
                                validForm.invoke(Boolean.FALSE, listValidateStep$default);
                                break;
                            }
                        }
                        validForm.invoke(Boolean.TRUE, listValidateStep$default);
                    }
                }
            }
            validForm.invoke(Boolean.TRUE, kotlin.collections.u.n());
        } else {
            validForm.invoke(Boolean.TRUE, kotlin.collections.u.n());
        }
        handleError(listValidateStep$default, field.getName(), enableAlternateErrorsVisibility);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.s.i(context, "context");
    }

    public /* synthetic */ CheckBox(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckBox(Context context, AttributeSet attributeSet, int i11) {
        int resourceId;
        super(context, attributeSet, i11);
        kotlin.jvm.internal.s.i(context, "context");
        this.checkEnabled = true;
        View.inflate(context, com.ovolab.asw.consumer2.forms.R.layout.custom_form_checkbox, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.ovolab.asw.consumer2.forms.R.styleable.FormCheckBox);
        kotlin.jvm.internal.s.h(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        AppCompatCheckBox appCompatCheckBox = (AppCompatCheckBox) findViewById(com.ovolab.asw.consumer2.forms.R.id.cbField);
        this.cbField = appCompatCheckBox;
        TextView textView = (TextView) findViewById(com.ovolab.asw.consumer2.forms.R.id.tvFieldConstraint);
        this.tvFieldConstraint = textView;
        appCompatCheckBox.setId(View.generateViewId());
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(com.ovolab.asw.consumer2.forms.R.styleable.FormCheckBox_android_fontFamily, -1);
        this.typeFace = (isInEditMode() || resourceId2 == -1) ? null : d7.h.h(context, resourceId2);
        this.textSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.ovolab.asw.consumer2.forms.R.styleable.FormCheckBox_android_textSize, 32);
        if (typedArrayObtainStyledAttributes.hasValue(com.ovolab.asw.consumer2.forms.R.styleable.FormCheckBox_constraintErrorTextSize) && textView != null) {
            textView.setTextSize(0, typedArrayObtainStyledAttributes.getDimensionPixelSize(r1, 0));
        }
        int i12 = com.ovolab.asw.consumer2.forms.R.styleable.FormCheckBox_customCheckDrawable;
        if (typedArrayObtainStyledAttributes.hasValue(i12) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(i12, 0)) != 0) {
            if (appCompatCheckBox != null) {
                appCompatCheckBox.setButtonDrawable((Drawable) null);
            }
            Drawable drawableF = b7.a.f(context, resourceId);
            if (appCompatCheckBox != null) {
                appCompatCheckBox.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawableF, (Drawable) null);
            }
            if (appCompatCheckBox != null) {
                appCompatCheckBox.setCompoundDrawablePadding((int) (8 * Resources.getSystem().getDisplayMetrics().density));
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
