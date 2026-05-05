package com.ovolab.asw.consumer2.network.network.controller;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt;
import com.ovolab.asw.consumer2.network.services.FormService;
import gk0.y;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import q30.b;
import ve0.c0;
import ve0.e0;
import x60.r;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: FormController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0086@¢\u0006\u0004\b\f\u0010\rJ4\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\n0\u00112\u0006\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J>\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\n0\u00112\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b\u0017\u0010\u0018J>\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\n0\u00112\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b\u0019\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR(\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/controller/FormController;", "", "Lcom/ovolab/asw/consumer2/network/services/FormService;", "service", "Lkotlin/Function2;", "", "Ll30/j0;", "onFormFetched", "<init>", "(Lcom/ovolab/asw/consumer2/network/services/FormService;Lz30/p;)V", "Lgk0/y;", "Lve0/e0;", "getForms", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "formId", "", "force", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "getFormById", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "fields", "url", "validateStep", "(Ljava/util/Map;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "multiPartValidateStep", "Lcom/ovolab/asw/consumer2/network/services/FormService;", "Lz30/p;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class FormController {
    private final p<String, String, j0> onFormFetched;
    private final FormService service;

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.FormController$getFormById$2, reason: invalid class name */
    /* JADX INFO: compiled from: FormController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.FormController$getFormById$2", f = "FormController.kt", l = {24}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass2 extends m implements l<Continuation<? super y<String>>, Object> {
        final /* synthetic */ String $formId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$formId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return FormController.this.new AnonymousClass2(this.$formId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            AnonymousClass2 anonymousClass2;
            Object objF = b.f();
            int i11 = this.label;
            if (i11 == 0) {
                v.b(obj);
                FormService formService = FormController.this.service;
                String str = this.$formId;
                this.label = 1;
                anonymousClass2 = this;
                obj = FormService.DefaultImpls.getFormById$default(formService, str, null, anonymousClass2, 2, null);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                anonymousClass2 = this;
            }
            y yVar = (y) obj;
            if (!yVar.g()) {
                y yVarD = y.d(yVar.e(), yVar.i());
                s.h(yVarD, "error(...)");
                return yVarD;
            }
            e0 e0Var = (e0) yVar.a();
            String strA = e0Var != null ? e0Var.A() : null;
            if (strA == null) {
                y yVarK = y.k(null);
                s.h(yVarK, "success(...)");
                return yVarK;
            }
            FormController formController = FormController.this;
            String str2 = anonymousClass2.$formId;
            y yVarK2 = y.k(strA);
            p pVar = formController.onFormFetched;
            if (pVar != null) {
                pVar.invoke(str2, strA);
            }
            s.f(yVarK2);
            return yVarK2;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<String>> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.FormController$multiPartValidateStep$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FormController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.FormController$multiPartValidateStep$2", f = "FormController.kt", l = {R.styleable.AppCompatTheme_colorControlNormal}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16472 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ Map<String, Object> $fields;
        final /* synthetic */ String $url;
        int label;
        final /* synthetic */ FormController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16472(Map<String, ? extends Object> map, FormController formController, String str, Continuation<? super C16472> continuation) {
            super(1, continuation);
            this.$fields = map;
            this.this$0 = formController;
            this.$url = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return new C16472(this.$fields, this.this$0, this.$url, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            HashMap map = new HashMap();
            for (Map.Entry<String, Object> entry : this.$fields.entrySet()) {
                map.put(entry.getKey(), c0.Companion.n(c0.INSTANCE, entry.getValue().toString(), null, 1, null));
            }
            FormService formService = this.this$0.service;
            String strH0 = r.H0(this.$url, "/");
            this.label = 1;
            Object objMultipartValidate = formService.multipartValidate(map, strH0, this);
            return objMultipartValidate == objF ? objF : objMultipartValidate;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((C16472) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.FormController$validateStep$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FormController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.FormController$validateStep$2", f = "FormController.kt", l = {44}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16482 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ Map<String, Object> $fields;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16482(Map<String, ? extends Object> map, String str, Continuation<? super C16482> continuation) {
            super(1, continuation);
            this.$fields = map;
            this.$url = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return FormController.this.new C16482(this.$fields, this.$url, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            FormService formService = FormController.this.service;
            Map<String, Object> map = this.$fields;
            String strH0 = r.H0(this.$url, "/");
            this.label = 1;
            Object objValidateStep = formService.validateStep(map, strH0, this);
            return objValidateStep == objF ? objF : objValidateStep;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((C16482) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FormController(FormService service, p<? super String, ? super String, j0> pVar) {
        s.i(service, "service");
        this.service = service;
        this.onFormFetched = pVar;
    }

    public static /* synthetic */ Object getFormById$default(FormController formController, String str, boolean z11, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return formController.getFormById(str, z11, continuation);
    }

    public final Object getFormById(String str, boolean z11, Continuation<? super ResponseApi<String, y<String>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass2(str, null), continuation);
    }

    public final Object getForms(Continuation<? super y<e0>> continuation) {
        return FormService.DefaultImpls.getForms$default(this.service, null, continuation, 1, null);
    }

    public final Object multiPartValidateStep(Map<String, ? extends Object> map, String str, Continuation<? super ResponseApi<j0, y<j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16472(map, this, str, null), continuation);
    }

    public final Object validateStep(Map<String, ? extends Object> map, String str, Continuation<? super ResponseApi<j0, y<j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16482(map, str, null), continuation);
    }

    public /* synthetic */ FormController(FormService formService, p pVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(formService, (i11 & 2) != 0 ? null : pVar);
    }
}
