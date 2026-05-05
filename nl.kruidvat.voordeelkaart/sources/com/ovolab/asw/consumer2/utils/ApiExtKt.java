package com.ovolab.asw.consumer2.utils;

import com.ovolab.asw.consumer2.forms.models.ConstraintValidation;
import com.ovolab.asw.consumer2.forms.models.Field;
import com.ovolab.asw.consumer2.forms.models.FormError;
import com.ovolab.asw.consumer2.forms.models.Step;
import com.ovolab.asw.consumer2.forms.models.constraint.Constraint;
import com.ovolab.asw.consumer2.network.model.error.ApiError;
import com.ovolab.asw.consumer2.network.model.error.Errors;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ApiExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001c\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"toFormErrors", "", "Lcom/ovolab/asw/consumer2/forms/models/FormError;", "Lcom/ovolab/asw/consumer2/network/model/error/ApiError;", "step", "Lcom/ovolab/asw/consumer2/forms/models/Step;", "consumer2_appRelease"}, k = 2, mv = {2, 1, 0}, xi = com.adyen.threeds2.R.styleable.AppCompatTheme_checkboxStyle)
public final class ApiExtKt {
    public static final List<FormError> toFormErrors(ApiError apiError, Step step) {
        List<Errors> errors;
        FormError formError;
        Field fieldByNameOrDtoField$default;
        String name;
        s.i(step, "step");
        if (apiError == null || (errors = apiError.getErrors()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Errors errors2 : errors) {
            String subject = errors2.getSubject();
            if (subject == null || (fieldByNameOrDtoField$default = Step.getFieldByNameOrDtoField$default(step, subject, null, 2, null)) == null || (name = fieldByNameOrDtoField$default.getName()) == null) {
                formError = null;
            } else {
                String message = errors2.getMessage();
                String type = errors2.getType();
                if (type == null) {
                    type = "";
                }
                formError = new FormError(new ConstraintValidation(new Constraint(message, null, type, false, 10, null), true), name);
            }
            if (formError != null) {
                arrayList.add(formError);
            }
        }
        return arrayList;
    }
}
