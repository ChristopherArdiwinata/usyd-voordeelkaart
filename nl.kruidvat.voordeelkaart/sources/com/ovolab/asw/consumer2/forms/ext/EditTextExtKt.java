package com.ovolab.asw.consumer2.forms.ext;

import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.forms.models.Field;
import com.ovolab.asw.consumer2.forms.models.constraint.Constraint;
import d10.c;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import z30.l;

/* JADX INFO: compiled from: EditTextExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001ag\u0010\u0010\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u00012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00030\u000b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00030\u000b2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroid/widget/EditText;", "", "isChecked", "Ll30/j0;", "visibilityToggle", "(Landroid/widget/EditText;Z)V", "Lcom/ovolab/asw/consumer2/forms/models/Field;", "field", "Ld10/c;", "textWatcher", "enableAlternateErrorsVisibility", "Lkotlin/Function1;", "onCheckValidation", "onFocusChanged", "Lkotlin/Function0;", "onConfigure", "setFieldValidation", "(Landroid/widget/EditText;Lcom/ovolab/asw/consumer2/forms/models/Field;Ld10/c;ZLz30/l;Lz30/l;Lz30/a;)V", "forms_appRelease"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class EditTextExtKt {
    public static final void setFieldValidation(EditText editText, Field field, c cVar, final boolean z11, final l<? super Boolean, j0> onCheckValidation, final l<? super Boolean, j0> onFocusChanged, z30.a<j0> aVar) {
        s.i(editText, "<this>");
        s.i(field, "field");
        s.i(onCheckValidation, "onCheckValidation");
        s.i(onFocusChanged, "onFocusChanged");
        List<Constraint> constraints = field.getConstraints();
        if (constraints != null && !constraints.isEmpty()) {
            Iterator<T> it = constraints.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (!((Constraint) it.next()).getDeferred()) {
                    editText.addTextChangedListener(cVar);
                    break;
                }
            }
        }
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ovolab.asw.consumer2.forms.ext.a
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z12) {
                EditTextExtKt.setFieldValidation$lambda$1(onFocusChanged, z11, onCheckValidation, view, z12);
            }
        });
        if (aVar != null) {
            aVar.invoke();
        }
    }

    public static /* synthetic */ void setFieldValidation$default(EditText editText, Field field, c cVar, boolean z11, l lVar, l lVar2, z30.a aVar, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        boolean z12 = z11;
        if ((i11 & 32) != 0) {
            aVar = null;
        }
        setFieldValidation(editText, field, cVar, z12, lVar, lVar2, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setFieldValidation$lambda$1(l lVar, boolean z11, l lVar2, View view, boolean z12) {
        lVar.invoke(Boolean.valueOf(z12));
        if (!z12 || z11) {
            lVar2.invoke(Boolean.TRUE);
        }
    }

    public static final void visibilityToggle(EditText editText, boolean z11) {
        s.i(editText, "<this>");
        int selectionStart = editText.getSelectionStart();
        int selectionEnd = editText.getSelectionEnd();
        editText.setTransformationMethod(z11 ? HideReturnsTransformationMethod.getInstance() : PasswordTransformationMethod.getInstance());
        editText.setSelection(selectionStart, selectionEnd);
    }
}
