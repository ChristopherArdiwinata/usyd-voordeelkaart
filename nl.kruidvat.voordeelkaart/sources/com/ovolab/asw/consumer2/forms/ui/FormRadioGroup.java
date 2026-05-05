package com.ovolab.asw.consumer2.forms.ui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.s0;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.forms.ext.ListExtKt;
import com.ovolab.asw.consumer2.forms.models.Field;
import com.ovolab.asw.consumer2.forms.models.Form;
import com.ovolab.asw.consumer2.forms.models.FormError;
import com.ovolab.asw.consumer2.forms.models.Label;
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

/* JADX INFO: compiled from: FormRadioGroup.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b2\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ³\u0001\u0010(\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0018\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00150\u00142\u001e\u0010\u001d\u001a\u001a\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b\u0012\u0004\u0012\u00020\u000b0\u00192\u0006\u0010\u001e\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001a2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00142\b\u0010#\u001a\u0004\u0018\u00010\u00072\u0006\u0010$\u001a\u00020\u001a2\b\u0010%\u001a\u0004\u0018\u00010\u00162\f\u0010'\u001a\b\u0012\u0002\b\u0003\u0018\u00010&H\u0016¢\u0006\u0004\b(\u0010)Ji\u0010+\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u001a2\u0018\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00150\u00142\u001e\u0010\u001d\u001a\u001a\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b\u0012\u0004\u0012\u00020\u000b0\u00192\u0006\u0010!\u001a\u00020\u001aH\u0016¢\u0006\u0004\b+\u0010,J-\u0010/\u001a\u00020\u000b2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010.\u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u001aH\u0016¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u001aH\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\u000b2\b\u00106\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b7\u00108J)\u0010<\u001a\u00020\u000b2\u0006\u00109\u001a\u00020\u00072\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000b0:¢\u0006\u0004\b<\u0010=J\u0017\u0010?\u001a\u00020\u000b2\b\u0010>\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b?\u00108J\u0017\u0010A\u001a\u00020\u000b2\b\b\u0001\u0010@\u001a\u00020\u0007¢\u0006\u0004\bA\u0010BJ1\u0010F\u001a\u00020\u000b\"\b\b\u0000\u0010C*\u00020\u00172\f\u0010D\u001a\b\u0012\u0004\u0012\u00028\u00000&2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\bF\u0010GJ\u000f\u0010I\u001a\u0004\u0018\u00010H¢\u0006\u0004\bI\u0010JJ)\u0010N\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u001a2\b\u0010L\u001a\u0004\u0018\u00010K2\u0006\u0010M\u001a\u00020\u001aH\u0016¢\u0006\u0004\bN\u0010OR\u0016\u0010P\u001a\u0004\u0018\u00010H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010S\u001a\u0004\u0018\u00010R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010V\u001a\u0004\u0018\u00010U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0018\u0010Y\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010\\\u001a\u00020[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010^\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010`\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010c\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0018\u0010e\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010dR\u0016\u0010f\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010_R\u0016\u0010g\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010_R:\u0010i\u001a\u001a\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010b\u0012\u0006\u0012\u0004\u0018\u00010\u00160h\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR\"\u0010t\u001a\u00020\u001a8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bt\u0010a\u001a\u0004\bu\u0010v\"\u0004\bw\u00103R$\u0010x\u001a\u0004\u0018\u00010K8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R%\u0010~\u001a\u0004\u0018\u00010K8\u0016@\u0016X\u0096\u000e¢\u0006\u0013\n\u0004\b~\u0010y\u001a\u0004\b\u007f\u0010{\"\u0005\b\u0080\u0001\u0010}R&\u0010\u0081\u0001\u001a\u00020\u001a8\u0016@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0081\u0001\u0010a\u001a\u0005\b\u0082\u0001\u0010v\"\u0005\b\u0083\u0001\u00103R&\u0010\u0084\u0001\u001a\u00020\u001a8\u0016@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0084\u0001\u0010a\u001a\u0005\b\u0085\u0001\u0010v\"\u0005\b\u0086\u0001\u00103R&\u0010\u0087\u0001\u001a\u00020\u001a8\u0016@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0087\u0001\u0010a\u001a\u0005\b\u0088\u0001\u0010v\"\u0005\b\u0089\u0001\u00103R)\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u00168\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0005\b\u008c\u0001\u00105\"\u0005\b\u008d\u0001\u00108R-\u0010'\u001a\b\u0012\u0002\b\u0003\u0018\u00010&8\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0005\b'\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R&\u0010\u0093\u0001\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0093\u0001\u0010a\u001a\u0005\b\u0094\u0001\u0010v\"\u0005\b\u0095\u0001\u00103R&\u0010\u0096\u0001\u001a\u00020\u001a8\u0016@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0096\u0001\u0010a\u001a\u0005\b\u0096\u0001\u0010v\"\u0005\b\u0097\u0001\u00103R\u0018\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u00168VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0098\u0001\u00105¨\u0006\u009a\u0001"}, d2 = {"Lcom/ovolab/asw/consumer2/forms/ui/FormRadioGroup;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/ovolab/asw/consumer2/forms/ui/FormView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ll30/j0;", "updateAccessibilityDescription", "()V", "Lcom/ovolab/asw/consumer2/forms/models/Field;", "field", "Lcom/ovolab/asw/consumer2/forms/models/Form;", "form", "Lcom/ovolab/asw/consumer2/forms/models/Step;", "currentStep", "Lkotlin/Function0;", "", "", "", "providedForm", "Lkotlin/Function2;", "", "", "Lcom/ovolab/asw/consumer2/forms/models/FormError;", "validForm", "blockValidation", "Lf70/o0;", "scope", "enableAlternateErrorsVisibility", "onConfigure", "dpToAdd", "showAccessibilitySnackbar", "accessibilitySnackbarText", "Ljava/lang/Class;", "accessibilityRoleClass", "configure", "(Lcom/ovolab/asw/consumer2/forms/models/Field;Lcom/ovolab/asw/consumer2/forms/models/Form;Lcom/ovolab/asw/consumer2/forms/models/Step;Lz30/a;Lz30/p;ZLf70/o0;ZLz30/a;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/Class;)V", "checkDeferred", "validateItemInForm", "(Lcom/ovolab/asw/consumer2/forms/models/Form;Lcom/ovolab/asw/consumer2/forms/models/Step;ZLz30/a;Lz30/p;Z)V", "formErrors", "fieldName", "handleError", "(Ljava/util/List;Ljava/lang/String;Z)V", "toggle", "toggleEnabled", "(Z)V", "getSelectedRadioValue", "()Ljava/lang/String;", "radioValue", "setSelectedRadio", "(Ljava/lang/String;)V", "image", "Lkotlin/Function1;", "onClicked", "setExtraAction", "(ILz30/l;)V", OTUXParamsKeys.OT_UX_DESCRIPTION, "setExtraActionContentDescription", "color", "setExtraActionTint", "(I)V", "T", "accessibilityClass", "stateDescription", "setExtraActionAccessibilityInfo", "(Ljava/lang/Class;Ljava/lang/String;)V", "Landroid/widget/RadioGroup;", "getFormRadioGroup", "()Landroid/widget/RadioGroup;", "Landroid/text/SpannableStringBuilder;", "constraintsString", "hideConstraintMark", "toggleError", "(ZLandroid/text/SpannableStringBuilder;Z)V", "rgChoices", "Landroid/widget/RadioGroup;", "Landroidx/appcompat/widget/AppCompatCheckBox;", "ibExtraAction", "Landroidx/appcompat/widget/AppCompatCheckBox;", "Landroid/widget/TextView;", "tvFieldConstraint", "Landroid/widget/TextView;", "Landroid/graphics/Typeface;", "typeFace", "Landroid/graphics/Typeface;", "", "textSize", "F", "gravity", "I", "showDividers", "Z", "Landroid/graphics/drawable/Drawable;", "dividerHorizontal", "Landroid/graphics/drawable/Drawable;", "dividerVertical", "orientation", "radioLayoutDirection", "Ll30/s;", "radioDrawables", "Ljava/util/List;", "getRadioDrawables", "()Ljava/util/List;", "setRadioDrawables", "(Ljava/util/List;)V", "Lcom/ovolab/asw/consumer2/forms/models/Field;", "getField", "()Lcom/ovolab/asw/consumer2/forms/models/Field;", "setField", "(Lcom/ovolab/asw/consumer2/forms/models/Field;)V", "checkEnabled", "getCheckEnabled", "()Z", "setCheckEnabled", "errorsSpannable", "Landroid/text/SpannableStringBuilder;", "getErrorsSpannable", "()Landroid/text/SpannableStringBuilder;", "setErrorsSpannable", "(Landroid/text/SpannableStringBuilder;)V", "constraintsSpannable", "getConstraintsSpannable", "setConstraintsSpannable", "showValidConstraints", "getShowValidConstraints", "setShowValidConstraints", "showConstraintMarks", "getShowConstraintMarks", "setShowConstraintMarks", "showOnlyFailedConstraints", "getShowOnlyFailedConstraints", "setShowOnlyFailedConstraints", "accessibilityLabel", "Ljava/lang/String;", "getAccessibilityLabel", "setAccessibilityLabel", "Ljava/lang/Class;", "getAccessibilityRoleClass", "()Ljava/lang/Class;", "setAccessibilityRoleClass", "(Ljava/lang/Class;)V", "hasCustomLayout", "getHasCustomLayout", "setHasCustomLayout", "isValid", "setValid", "getViewTag", "viewTag", "forms_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class FormRadioGroup extends ConstraintLayout implements FormView {
    private String accessibilityLabel;
    private Class<?> accessibilityRoleClass;
    private boolean checkEnabled;
    private SpannableStringBuilder constraintsSpannable;
    private Drawable dividerHorizontal;
    private Drawable dividerVertical;
    private SpannableStringBuilder errorsSpannable;
    private Field field;
    private int gravity;
    private boolean hasCustomLayout;
    private final AppCompatCheckBox ibExtraAction;
    private boolean isValid;
    private int orientation;
    private List<? extends l30.s<? extends Drawable, String>> radioDrawables;
    private int radioLayoutDirection;
    private final RadioGroup rgChoices;
    private boolean showConstraintMarks;
    private boolean showDividers;
    private boolean showOnlyFailedConstraints;
    private boolean showValidConstraints;
    private float textSize;
    private final TextView tvFieldConstraint;
    private Typeface typeFace;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FormRadioGroup(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.s.i(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configure$lambda$8$lambda$7$lambda$6(FormRadioGroup formRadioGroup, Form form, Step step, z30.a aVar, z30.p pVar, boolean z11, RadioGroup group, int i11) {
        kotlin.jvm.internal.s.i(group, "group");
        if (formRadioGroup.getCheckEnabled()) {
            formRadioGroup.validateItemInForm(form, step, true, aVar, pVar, z11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 handleError$lambda$20(FormRadioGroup formRadioGroup, List errors) throws IOException {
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
        formRadioGroup.setValid(true ^ z11);
        Iterator it2 = errors.iterator();
        while (it2.hasNext()) {
            FormError formError = (FormError) it2.next();
            if (formError.getViolated()) {
                if (formRadioGroup.getShowConstraintMarks()) {
                    spannableString = new SpannableString("✗ " + formError.getMessage());
                } else {
                    spannableString = new SpannableString(formError.getMessage());
                    spannableString.setSpan(new ForegroundColorSpan(b7.a.d(formRadioGroup.getContext(), com.ovolab.asw.consumer2.forms.R.color.forms_text_error_color)), 0, spannableString.length(), 18);
                }
                spannableStringBuilder.append((CharSequence) spannableString).append('\n');
            }
        }
        formRadioGroup.setErrorsSpannable(spannableStringBuilder);
        if (x60.r.q0(spannableStringBuilder)) {
            FormView.DefaultImpls.toggleError$default(formRadioGroup, false, null, false, 6, null);
        } else {
            FormView.DefaultImpls.toggleError$default(formRadioGroup, true, spannableStringBuilder, false, 4, null);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 handleError$lambda$21(FormRadioGroup formRadioGroup) {
        formRadioGroup.setErrorsSpannable(null);
        formRadioGroup.setConstraintsSpannable(null);
        FormView.DefaultImpls.toggleError$default(formRadioGroup, false, null, false, 6, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setExtraAction$lambda$26(z30.l lVar, CompoundButton buttonView, boolean z11) {
        kotlin.jvm.internal.s.i(buttonView, "buttonView");
        lVar.invoke(Boolean.valueOf(z11));
    }

    public static /* synthetic */ void setExtraActionAccessibilityInfo$default(FormRadioGroup formRadioGroup, Class cls, String str, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        formRadioGroup.setExtraActionAccessibilityInfo(cls, str);
    }

    private final void updateAccessibilityDescription() {
        final String accessibilityLabel;
        String string;
        SpannableStringBuilder errorsSpannable = getErrorsSpannable();
        String string2 = (errorsSpannable == null || (string = errorsSpannable.toString()) == null) ? null : x60.r.m1(string).toString();
        if (string2 == null || x60.r.q0(string2)) {
            accessibilityLabel = getAccessibilityLabel();
        } else {
            accessibilityLabel = getAccessibilityLabel() + ". " + string2;
        }
        RadioGroup radioGroup = this.rgChoices;
        if (radioGroup != null) {
            ViewCompat.j0(radioGroup, new androidx.core.view.a() { // from class: com.ovolab.asw.consumer2.forms.ui.FormRadioGroup$updateAccessibilityDescription$1$1
                @Override // androidx.core.view.a
                public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    kotlin.jvm.internal.s.i(host, "host");
                    kotlin.jvm.internal.s.i(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.c1(accessibilityLabel);
                }
            });
            radioGroup.setImportantForAccessibility(1);
        }
        setImportantForAccessibility(2);
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public void configure(Field field, Form form, Step currentStep, z30.a<? extends Map<String, ? extends Object>> providedForm, z30.p<? super Boolean, ? super List<FormError>, l30.j0> validForm, boolean blockValidation, o0 scope, final boolean enableAlternateErrorsVisibility, z30.a<l30.j0> onConfigure, Integer dpToAdd, boolean showAccessibilitySnackbar, String accessibilitySnackbarText, Class<?> accessibilityRoleClass) {
        w60.h<View> hVarA;
        Object next;
        CharSequence label;
        RadioGroup radioGroup;
        RadioGroup radioGroup2;
        kotlin.jvm.internal.s.i(field, "field");
        final Form form2 = form;
        kotlin.jvm.internal.s.i(form2, "form");
        final Step currentStep2 = currentStep;
        kotlin.jvm.internal.s.i(currentStep2, "currentStep");
        final z30.a<? extends Map<String, ? extends Object>> providedForm2 = providedForm;
        kotlin.jvm.internal.s.i(providedForm2, "providedForm");
        final z30.p<? super Boolean, ? super List<FormError>, l30.j0> validForm2 = validForm;
        kotlin.jvm.internal.s.i(validForm2, "validForm");
        kotlin.jvm.internal.s.i(scope, "scope");
        setField(field);
        RadioGroup radioGroup3 = this.rgChoices;
        if (radioGroup3 != null) {
            radioGroup3.setOrientation(this.orientation);
        }
        if (!this.hasCustomLayout && (radioGroup2 = this.rgChoices) != null) {
            radioGroup2.removeAllViews();
        }
        field.setBlockValidation(blockValidation);
        List<Label> values = field.getValues();
        if (values != null) {
            int i11 = 0;
            for (Object obj : values) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    kotlin.collections.u.x();
                }
                Label label2 = (Label) obj;
                List<? extends l30.s<? extends Drawable, String>> list = this.radioDrawables;
                if (list != null) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (kotlin.jvm.internal.s.e(label2.getName(), ((l30.s) next).d())) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    l30.s sVar = (l30.s) next;
                    if (sVar != null) {
                        Drawable drawable = (Drawable) sVar.c();
                        if (drawable != null) {
                            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                            CenteredImageSpan centeredImageSpan = new CenteredImageSpan(drawable, 0);
                            SpannableString spannableString = new SpannableString(' ' + label2.getLabel());
                            spannableString.setSpan(centeredImageSpan, 0, 1, 18);
                            label = spannableString;
                        } else {
                            label = label2.getLabel();
                        }
                        androidx.appcompat.widget.q qVar = new androidx.appcompat.widget.q(getContext());
                        float f11 = this.textSize;
                        if (f11 != 0.0f) {
                            qVar.setTextSize(0, f11);
                        }
                        qVar.setText(label);
                        qVar.setTextColor(b7.a.d(getContext(), com.ovolab.asw.consumer2.forms.R.color.forms_compound_button_text_color));
                        Typeface typeface = this.typeFace;
                        if (typeface != null) {
                            qVar.setTypeface(typeface);
                        }
                        qVar.setTag(label2.getName());
                        qVar.setId(View.generateViewId());
                        qVar.setGravity(this.gravity);
                        RadioGroup radioGroup4 = this.rgChoices;
                        if (radioGroup4 != null) {
                            radioGroup4.addView(qVar);
                        }
                        if (this.showDividers && (radioGroup = this.rgChoices) != null) {
                            radioGroup.addView(new View(getContext()));
                        }
                    }
                }
                RadioGroup radioGroup5 = this.rgChoices;
                if (radioGroup5 != null && (hVarA = s0.a(radioGroup5)) != null) {
                    for (View view : hVarA) {
                        if (view instanceof RadioButton) {
                            RadioButton radioButton = (RadioButton) view;
                            radioButton.setLayoutDirection(this.radioLayoutDirection);
                            if (this.orientation == 0) {
                                radioButton.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 1.0f));
                            } else {
                                radioButton.setLayoutParams(new LinearLayout.LayoutParams(-1, -2, 1.0f));
                                ViewGroup.LayoutParams layoutParams = radioButton.getLayoutParams();
                                kotlin.jvm.internal.s.g(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                                marginLayoutParams.topMargin = 20;
                                radioButton.setLayoutParams(marginLayoutParams);
                            }
                            if (kotlin.jvm.internal.s.e(radioButton.getTag(), field.getDefaultValue())) {
                                this.rgChoices.check(radioButton.getId());
                            }
                        } else if (this.orientation == 0) {
                            view.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
                            view.setBackground(this.dividerHorizontal);
                        } else {
                            view.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                            kotlin.jvm.internal.s.g(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                            marginLayoutParams2.topMargin = 20;
                            view.setLayoutParams(marginLayoutParams2);
                            view.setBackground(this.dividerVertical);
                        }
                    }
                }
                RadioGroup radioGroup6 = this.rgChoices;
                if (radioGroup6 != null) {
                    radioGroup6.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.ovolab.asw.consumer2.forms.ui.i0
                        @Override // android.widget.RadioGroup.OnCheckedChangeListener
                        public final void onCheckedChanged(RadioGroup radioGroup7, int i13) {
                            FormRadioGroup.configure$lambda$8$lambda$7$lambda$6(this.f21372a, form2, currentStep2, providedForm2, validForm2, enableAlternateErrorsVisibility, radioGroup7, i13);
                        }
                    });
                }
                form2 = form;
                currentStep2 = currentStep;
                providedForm2 = providedForm;
                validForm2 = validForm;
                i11 = i12;
            }
        }
        AppCompatCheckBox appCompatCheckBox = this.ibExtraAction;
        if (appCompatCheckBox != null) {
            ViewCompat.j0(appCompatCheckBox, new androidx.core.view.a() { // from class: com.ovolab.asw.consumer2.forms.ui.FormRadioGroup$configure$2$1
                @Override // androidx.core.view.a
                public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    kotlin.jvm.internal.s.i(host, "host");
                    kotlin.jvm.internal.s.i(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.t0(Button.class.getName());
                }
            });
        }
        setAccessibilityLabel(field.getLabel());
        updateAccessibilityDescription();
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

    /* JADX INFO: renamed from: getFormRadioGroup, reason: from getter */
    public final RadioGroup getRgChoices() {
        return this.rgChoices;
    }

    public final boolean getHasCustomLayout() {
        return this.hasCustomLayout;
    }

    public final List<l30.s<Drawable, String>> getRadioDrawables() {
        return this.radioDrawables;
    }

    public final String getSelectedRadioValue() {
        RadioGroup radioGroup = this.rgChoices;
        if (radioGroup != null) {
            androidx.appcompat.widget.q qVar = (androidx.appcompat.widget.q) findViewById(radioGroup.getCheckedRadioButtonId());
            Object tag = qVar != null ? qVar.getTag() : null;
            if (tag instanceof String) {
                return (String) tag;
            }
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
        ArrayList arrayList = new ArrayList();
        for (Object obj : formErrors) {
            FormError formError = (FormError) obj;
            if (kotlin.jvm.internal.s.e(formError.getFieldName(), fieldName) && formError.getMessage() != null) {
                arrayList.add(obj);
            }
        }
        List listY0 = kotlin.collections.u.Y0(arrayList, new Comparator() { // from class: com.ovolab.asw.consumer2.forms.ui.FormRadioGroup$handleError$$inlined$sortedBy$1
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
        ListExtKt.sizeRun(arrayList2, new z30.l() { // from class: com.ovolab.asw.consumer2.forms.ui.g0
            @Override // z30.l
            public final Object invoke(Object obj3) {
                return FormRadioGroup.handleError$lambda$20(this.f21368a, (List) obj3);
            }
        }, new z30.a() { // from class: com.ovolab.asw.consumer2.forms.ui.h0
            @Override // z30.a
            public final Object invoke() {
                return FormRadioGroup.handleError$lambda$21(this.f21370a);
            }
        });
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

    public final void setExtraAction(int image, final z30.l<? super Boolean, l30.j0> onClicked) {
        kotlin.jvm.internal.s.i(onClicked, "onClicked");
        AppCompatCheckBox appCompatCheckBox = this.ibExtraAction;
        if (appCompatCheckBox != null) {
            appCompatCheckBox.setButtonDrawable(image);
        }
        AppCompatCheckBox appCompatCheckBox2 = this.ibExtraAction;
        if (appCompatCheckBox2 != null) {
            appCompatCheckBox2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ovolab.asw.consumer2.forms.ui.f0
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                    FormRadioGroup.setExtraAction$lambda$26(onClicked, compoundButton, z11);
                }
            });
        }
        AppCompatCheckBox appCompatCheckBox3 = this.ibExtraAction;
        if (appCompatCheckBox3 != null) {
            appCompatCheckBox3.setVisibility(0);
        }
    }

    public final <T> void setExtraActionAccessibilityInfo(final Class<T> accessibilityClass, final String stateDescription) {
        kotlin.jvm.internal.s.i(accessibilityClass, "accessibilityClass");
        AppCompatCheckBox appCompatCheckBox = this.ibExtraAction;
        if (appCompatCheckBox != null) {
            ViewCompat.j0(appCompatCheckBox, new androidx.core.view.a() { // from class: com.ovolab.asw.consumer2.forms.ui.FormRadioGroup$setExtraActionAccessibilityInfo$1$1
                @Override // androidx.core.view.a
                public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    kotlin.jvm.internal.s.i(host, "host");
                    kotlin.jvm.internal.s.i(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.t0(accessibilityClass.getName());
                    String str = stateDescription;
                    if (str == null || x60.r.q0(str)) {
                        return;
                    }
                    info.b1(stateDescription);
                }
            });
        }
    }

    public final void setExtraActionContentDescription(String description) {
        AppCompatCheckBox appCompatCheckBox = this.ibExtraAction;
        if (appCompatCheckBox != null) {
            appCompatCheckBox.setContentDescription(description);
        }
    }

    public final void setExtraActionTint(int color) {
        AppCompatCheckBox appCompatCheckBox = this.ibExtraAction;
        if (appCompatCheckBox != null) {
            appCompatCheckBox.setButtonTintList(ColorStateList.valueOf(color));
        }
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public void setField(Field field) {
        this.field = field;
    }

    public final void setHasCustomLayout(boolean z11) {
        this.hasCustomLayout = z11;
    }

    public final void setRadioDrawables(List<? extends l30.s<? extends Drawable, String>> list) {
        this.radioDrawables = list;
    }

    public final void setSelectedRadio(String radioValue) {
        w60.h<View> hVarA;
        View next;
        RadioGroup radioGroup = this.rgChoices;
        if (radioGroup == null || (hVarA = s0.a(radioGroup)) == null) {
            return;
        }
        Iterator<View> it = hVarA.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (kotlin.jvm.internal.s.e(next.getTag(), radioValue)) {
                    break;
                }
            }
        }
        View view = next;
        if (view != null) {
            this.rgChoices.check(view.getId());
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
    public void toggleEnabled(boolean toggle) {
        w60.h<View> hVarA;
        RadioGroup radioGroup = this.rgChoices;
        if (radioGroup == null || (hVarA = s0.a(radioGroup)) == null) {
            return;
        }
        for (View view : hVarA) {
            if (view instanceof RadioButton) {
                ((RadioButton) view).setEnabled(toggle);
            }
        }
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public void toggleError(boolean toggle, SpannableStringBuilder constraintsString, boolean hideConstraintMark) {
        SpannableStringBuilder errorsSpannable;
        SpannableStringBuilder errorsSpannable2;
        TextView textView = this.tvFieldConstraint;
        boolean z11 = textView != null && textView.getVisibility() == 0;
        if (!toggle || (errorsSpannable2 = getErrorsSpannable()) == null || x60.r.q0(errorsSpannable2)) {
            TextView textView2 = this.tvFieldConstraint;
            if (textView2 != null) {
                textView2.setText((CharSequence) null);
            }
            TextView textView3 = this.tvFieldConstraint;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
        } else {
            TextView textView4 = this.tvFieldConstraint;
            if (textView4 != null) {
                textView4.setText(constraintsString);
            }
            TextView textView5 = this.tvFieldConstraint;
            if (textView5 != null) {
                textView5.setVisibility(0);
            }
            TextView textView6 = this.tvFieldConstraint;
            if (textView6 != null) {
                textView6.setImportantForAccessibility(2);
            }
        }
        updateAccessibilityDescription();
        if (!toggle || z11 || (errorsSpannable = getErrorsSpannable()) == null || x60.r.q0(errorsSpannable)) {
            return;
        }
        announceForAccessibility(x60.r.m1(String.valueOf(getErrorsSpannable())).toString());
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
    public FormRadioGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.s.i(context, "context");
    }

    public /* synthetic */ FormRadioGroup(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormRadioGroup(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.s.i(context, "context");
        this.gravity = 16;
        this.radioLayoutDirection = 2;
        this.checkEnabled = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.ovolab.asw.consumer2.forms.R.styleable.FormRadioGroup);
        kotlin.jvm.internal.s.h(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int i12 = com.ovolab.asw.consumer2.forms.R.styleable.FormRadioGroup_radioCustomLayout;
        this.hasCustomLayout = typedArrayObtainStyledAttributes.hasValue(i12);
        if (typedArrayObtainStyledAttributes.hasValue(i12)) {
            View.inflate(context, typedArrayObtainStyledAttributes.getResourceId(i12, com.ovolab.asw.consumer2.forms.R.layout.custom_form_radio_group), this);
        } else {
            View.inflate(context, com.ovolab.asw.consumer2.forms.R.layout.custom_form_radio_group, this);
        }
        RadioGroup radioGroup = (RadioGroup) findViewById(com.ovolab.asw.consumer2.forms.R.id.rgChoices);
        this.rgChoices = radioGroup;
        this.ibExtraAction = (AppCompatCheckBox) findViewById(com.ovolab.asw.consumer2.forms.R.id.ibExtraAction);
        TextView textView = (TextView) findViewById(com.ovolab.asw.consumer2.forms.R.id.tvFieldConstraint);
        this.tvFieldConstraint = textView;
        radioGroup.setId(View.generateViewId());
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(com.ovolab.asw.consumer2.forms.R.styleable.FormRadioGroup_android_fontFamily, -1);
        this.typeFace = (isInEditMode() || resourceId == -1) ? null : d7.h.h(context, resourceId);
        this.textSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.ovolab.asw.consumer2.forms.R.styleable.FormRadioGroup_android_textSize, 0);
        if (typedArrayObtainStyledAttributes.hasValue(com.ovolab.asw.consumer2.forms.R.styleable.FormRadioGroup_constraintErrorTextSize) && textView != null) {
            textView.setTextSize(0, typedArrayObtainStyledAttributes.getDimensionPixelSize(r6, 0));
        }
        int i13 = com.ovolab.asw.consumer2.forms.R.styleable.FormRadioGroup_android_gravity;
        if (typedArrayObtainStyledAttributes.hasValue(i13)) {
            this.gravity = typedArrayObtainStyledAttributes.getInt(i13, 16);
        }
        int i14 = com.ovolab.asw.consumer2.forms.R.styleable.FormRadioGroup_radioDividers;
        if (typedArrayObtainStyledAttributes.hasValue(i14)) {
            this.showDividers = typedArrayObtainStyledAttributes.getBoolean(i14, false);
        }
        int i15 = com.ovolab.asw.consumer2.forms.R.styleable.FormRadioGroup_android_dividerHorizontal;
        if (typedArrayObtainStyledAttributes.hasValue(i15)) {
            this.dividerHorizontal = typedArrayObtainStyledAttributes.getDrawable(i15);
        }
        int i16 = com.ovolab.asw.consumer2.forms.R.styleable.FormRadioGroup_android_dividerVertical;
        if (typedArrayObtainStyledAttributes.hasValue(i16)) {
            this.dividerVertical = typedArrayObtainStyledAttributes.getDrawable(i16);
        }
        int i17 = com.ovolab.asw.consumer2.forms.R.styleable.FormRadioGroup_android_orientation;
        if (typedArrayObtainStyledAttributes.hasValue(i17)) {
            this.orientation = typedArrayObtainStyledAttributes.getInt(i17, 0);
        }
        int i18 = com.ovolab.asw.consumer2.forms.R.styleable.FormRadioGroup_radioDirection;
        if (typedArrayObtainStyledAttributes.hasValue(i18)) {
            this.radioLayoutDirection = typedArrayObtainStyledAttributes.getInt(i18, 2);
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
