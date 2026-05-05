package com.ovolab.asw.consumer2.forms.ui;

import f70.o0;
import f70.y0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: FormAutocompleteEditText.kt */
/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.f(c = "com.ovolab.asw.consumer2.forms.ui.FormAutocompleteEditText$setFieldValidation$2$1$1", f = "FormAutocompleteEditText.kt", l = {711}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 1, 0})
final class FormAutocompleteEditText$setFieldValidation$2$1$1 extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super l30.j0>, Object> {
    int label;
    final /* synthetic */ FormAutocompleteEditText this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FormAutocompleteEditText$setFieldValidation$2$1$1(FormAutocompleteEditText formAutocompleteEditText, Continuation<? super FormAutocompleteEditText$setFieldValidation$2$1$1> continuation) {
        super(2, continuation);
        this.this$0 = formAutocompleteEditText;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
        return new FormAutocompleteEditText$setFieldValidation$2$1$1(this.this$0, continuation);
    }

    @Override // z30.p
    public final Object invoke(o0 o0Var, Continuation<? super l30.j0> continuation) {
        return ((FormAutocompleteEditText$setFieldValidation$2$1$1) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        Object objF = q30.b.f();
        int i11 = this.label;
        if (i11 == 0) {
            l30.v.b(obj);
            this.label = 1;
            if (y0.b(100L, this) == objF) {
                return objF;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
        }
        this.this$0.getEtField().setHint(this.this$0.getPlaceholder());
        return l30.j0.f45804a;
    }
}
