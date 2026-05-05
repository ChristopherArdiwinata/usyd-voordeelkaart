package com.ovolab.asw.consumer2.forms.ui;

import com.ovolab.asw.consumer2.forms.models.Field;
import com.ovolab.asw.consumer2.forms.models.Form;
import com.ovolab.asw.consumer2.forms.models.FormError;
import com.ovolab.asw.consumer2.forms.models.Step;
import f70.o0;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: FormAutocompleteEditText.kt */
/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.f(c = "com.ovolab.asw.consumer2.forms.ui.FormAutocompleteEditText$configure$1$2", f = "FormAutocompleteEditText.kt", l = {}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 1, 0})
final class FormAutocompleteEditText$configure$1$2 extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super l30.j0>, Object> {
    final /* synthetic */ Step $currentStep;
    final /* synthetic */ boolean $enableAlternateErrorsVisibility;
    final /* synthetic */ Form $form;
    final /* synthetic */ z30.a<l30.j0> $onConfigure;
    final /* synthetic */ z30.a<Map<String, Object>> $providedForm;
    final /* synthetic */ Field $this_with;
    final /* synthetic */ z30.p<Boolean, List<FormError>, l30.j0> $validForm;
    int label;
    final /* synthetic */ FormAutocompleteEditText this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    FormAutocompleteEditText$configure$1$2(FormAutocompleteEditText formAutocompleteEditText, Field field, z30.a<l30.j0> aVar, Form form, Step step, z30.a<? extends Map<String, ? extends Object>> aVar2, z30.p<? super Boolean, ? super List<FormError>, l30.j0> pVar, boolean z11, Continuation<? super FormAutocompleteEditText$configure$1$2> continuation) {
        super(2, continuation);
        this.this$0 = formAutocompleteEditText;
        this.$this_with = field;
        this.$onConfigure = aVar;
        this.$form = form;
        this.$currentStep = step;
        this.$providedForm = aVar2;
        this.$validForm = pVar;
        this.$enableAlternateErrorsVisibility = z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 invokeSuspend$lambda$0(FormAutocompleteEditText formAutocompleteEditText, Form form, Step step, z30.a aVar, z30.p pVar, boolean z11, boolean z12) {
        if (formAutocompleteEditText.getCheckEnabled()) {
            formAutocompleteEditText.validateItemInForm(form, step, z12, aVar, pVar, z11);
        }
        return l30.j0.f45804a;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
        return new FormAutocompleteEditText$configure$1$2(this.this$0, this.$this_with, this.$onConfigure, this.$form, this.$currentStep, this.$providedForm, this.$validForm, this.$enableAlternateErrorsVisibility, continuation);
    }

    @Override // z30.p
    public final Object invoke(o0 o0Var, Continuation<? super l30.j0> continuation) {
        return ((FormAutocompleteEditText$configure$1$2) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        q30.b.f();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        l30.v.b(obj);
        final FormAutocompleteEditText formAutocompleteEditText = this.this$0;
        Field field = this.$this_with;
        final Form form = this.$form;
        final Step step = this.$currentStep;
        final z30.a<Map<String, Object>> aVar = this.$providedForm;
        final z30.p<Boolean, List<FormError>, l30.j0> pVar = this.$validForm;
        final boolean z11 = this.$enableAlternateErrorsVisibility;
        formAutocompleteEditText.setFieldValidation(field, new z30.l() { // from class: com.ovolab.asw.consumer2.forms.ui.o
            @Override // z30.l
            public final Object invoke(Object obj2) {
                return FormAutocompleteEditText$configure$1$2.invokeSuspend$lambda$0(formAutocompleteEditText, form, step, aVar, pVar, z11, ((Boolean) obj2).booleanValue());
            }
        }, this.$onConfigure);
        return l30.j0.f45804a;
    }
}
