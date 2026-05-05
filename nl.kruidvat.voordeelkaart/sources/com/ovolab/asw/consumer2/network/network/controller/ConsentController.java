package com.ovolab.asw.consumer2.network.network.controller;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.consent.ConsentGrouped;
import com.ovolab.asw.consumer2.network.model.consent.ConsentTemplate;
import com.ovolab.asw.consumer2.network.model.consent.ConsentTemplateGroup;
import com.ovolab.asw.consumer2.network.model.consent.ConsentTemplateGroupList;
import com.ovolab.asw.consumer2.network.model.consent.ConsentTemplatesWrapper;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt;
import com.ovolab.asw.consumer2.network.services.ConsentService;
import com.ovolab.asw.consumer2.network.services.FieldsRequested;
import gk0.y;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import q30.b;
import z30.l;

/* JADX INFO: compiled from: ConsentController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J6\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\f0\n2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\r\u0010\u000eJ6\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\f0\n2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u0010\u0010\u000eJ4\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\f0\n2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J4\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\f0\n2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00192\u0006\u0010\u0018\u001a\u00020\u000b2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001f¨\u0006 "}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/controller/ConsentController;", "", "Lcom/ovolab/asw/consumer2/network/services/ConsentService;", "service", "<init>", "(Lcom/ovolab/asw/consumer2/network/services/ConsentService;)V", "", "userId", "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "fields", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/consent/ConsentTemplateGroupList;", "Lgk0/y;", "getConsentTemplateGroups", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/consent/ConsentTemplatesWrapper;", "getConsentTemplates", "consents", "updateCustomerConsents", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/consent/ConsentTemplatesWrapper;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "consentCode", "Ll30/j0;", "withdrawCustomerConsent", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "groups", "", "Lcom/ovolab/asw/consumer2/network/model/consent/ConsentTemplate;", "templates", "Lcom/ovolab/asw/consumer2/network/model/consent/ConsentGrouped;", "getConsentTemplatesByGroup", "(Lcom/ovolab/asw/consumer2/network/model/consent/ConsentTemplateGroupList;Ljava/util/List;)Ljava/util/List;", "Lcom/ovolab/asw/consumer2/network/services/ConsentService;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ConsentController {
    private final ConsentService service;

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ConsentController$getConsentTemplateGroups$2, reason: invalid class name */
    /* JADX INFO: compiled from: ConsentController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ConsentController$getConsentTemplateGroups$2", f = "ConsentController.kt", l = {14}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/consent/ConsentTemplateGroupList;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass2 extends m implements l<Continuation<? super y<ConsentTemplateGroupList>>, Object> {
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, FieldsRequested fieldsRequested, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$fields = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ConsentController.this.new AnonymousClass2(this.$userId, this.$fields, continuation);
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
            ConsentService consentService = ConsentController.this.service;
            String str = this.$userId;
            FieldsRequested fieldsRequested = this.$fields;
            this.label = 1;
            Object consentGroups = consentService.getConsentGroups(str, fieldsRequested, this);
            return consentGroups == objF ? objF : consentGroups;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<ConsentTemplateGroupList>> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ConsentController$getConsentTemplates$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ConsentController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ConsentController$getConsentTemplates$2", f = "ConsentController.kt", l = {19}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/consent/ConsentTemplatesWrapper;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16392 extends m implements l<Continuation<? super y<ConsentTemplatesWrapper>>, Object> {
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16392(String str, FieldsRequested fieldsRequested, Continuation<? super C16392> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$fields = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ConsentController.this.new C16392(this.$userId, this.$fields, continuation);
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
            ConsentService consentService = ConsentController.this.service;
            String str = this.$userId;
            FieldsRequested fieldsRequested = this.$fields;
            this.label = 1;
            Object consentTemplates = consentService.getConsentTemplates(str, fieldsRequested, this);
            return consentTemplates == objF ? objF : consentTemplates;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<ConsentTemplatesWrapper>> continuation) {
            return ((C16392) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ConsentController$updateCustomerConsents$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ConsentController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ConsentController$updateCustomerConsents$2", f = "ConsentController.kt", l = {25}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/consent/ConsentTemplatesWrapper;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16402 extends m implements l<Continuation<? super y<ConsentTemplatesWrapper>>, Object> {
        final /* synthetic */ ConsentTemplatesWrapper $consents;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16402(String str, ConsentTemplatesWrapper consentTemplatesWrapper, Continuation<? super C16402> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$consents = consentTemplatesWrapper;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ConsentController.this.new C16402(this.$userId, this.$consents, continuation);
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
            ConsentService consentService = ConsentController.this.service;
            String str = this.$userId;
            ConsentTemplatesWrapper consentTemplatesWrapper = this.$consents;
            this.label = 1;
            Object objUpdateCustomerConsents = consentService.updateCustomerConsents(str, consentTemplatesWrapper, this);
            return objUpdateCustomerConsents == objF ? objF : objUpdateCustomerConsents;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<ConsentTemplatesWrapper>> continuation) {
            return ((C16402) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ConsentController$withdrawCustomerConsent$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ConsentController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ConsentController$withdrawCustomerConsent$2", f = "ConsentController.kt", l = {31}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16412 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ String $consentCode;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16412(String str, String str2, Continuation<? super C16412> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$consentCode = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ConsentController.this.new C16412(this.$userId, this.$consentCode, continuation);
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
            ConsentService consentService = ConsentController.this.service;
            String str = this.$userId;
            String str2 = this.$consentCode;
            this.label = 1;
            Object objWithdrawCustomerConsent = consentService.withdrawCustomerConsent(str, str2, this);
            return objWithdrawCustomerConsent == objF ? objF : objWithdrawCustomerConsent;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((C16412) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    public ConsentController(ConsentService service) {
        s.i(service, "service");
        this.service = service;
    }

    public static /* synthetic */ Object getConsentTemplateGroups$default(ConsentController consentController, String str, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        if ((i11 & 2) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        return consentController.getConsentTemplateGroups(str, fieldsRequested, continuation);
    }

    public static /* synthetic */ Object getConsentTemplates$default(ConsentController consentController, String str, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        if ((i11 & 2) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        return consentController.getConsentTemplates(str, fieldsRequested, continuation);
    }

    public static /* synthetic */ Object updateCustomerConsents$default(ConsentController consentController, String str, ConsentTemplatesWrapper consentTemplatesWrapper, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        return consentController.updateCustomerConsents(str, consentTemplatesWrapper, continuation);
    }

    public static /* synthetic */ Object withdrawCustomerConsent$default(ConsentController consentController, String str, String str2, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        return consentController.withdrawCustomerConsent(str, str2, continuation);
    }

    public final Object getConsentTemplateGroups(String str, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<ConsentTemplateGroupList, y<ConsentTemplateGroupList>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass2(str, fieldsRequested, null), continuation);
    }

    public final Object getConsentTemplates(String str, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<ConsentTemplatesWrapper, y<ConsentTemplatesWrapper>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16392(str, fieldsRequested, null), continuation);
    }

    public final List<ConsentGrouped> getConsentTemplatesByGroup(ConsentTemplateGroupList groups, List<ConsentTemplate> templates) {
        s.i(groups, "groups");
        s.i(templates, "templates");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : templates) {
            if (((ConsentTemplate) obj).getGroupId() == null) {
                arrayList2.add(obj);
            }
        }
        if (!arrayList2.isEmpty()) {
            arrayList.add(new ConsentGrouped(null, arrayList2));
        }
        List<ConsentTemplateGroup> consentTemplateGroups = groups.getConsentTemplateGroups();
        if (consentTemplateGroups != null) {
            for (ConsentTemplateGroup consentTemplateGroup : consentTemplateGroups) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : templates) {
                    if (s.e(((ConsentTemplate) obj2).getGroupId(), consentTemplateGroup.getId())) {
                        arrayList3.add(obj2);
                    }
                }
                arrayList.add(new ConsentGrouped(consentTemplateGroup, arrayList3));
            }
        }
        final Comparator comparatorI = o30.a.i(o30.a.h());
        return u.Y0(arrayList, new Comparator() { // from class: com.ovolab.asw.consumer2.network.network.controller.ConsentController$getConsentTemplatesByGroup$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t11, T t12) {
                Comparator comparator = comparatorI;
                ConsentTemplateGroup consentTemplateGroup2 = ((ConsentGrouped) t11).getConsentTemplateGroup();
                Integer order = consentTemplateGroup2 != null ? consentTemplateGroup2.getOrder() : null;
                ConsentTemplateGroup consentTemplateGroup3 = ((ConsentGrouped) t12).getConsentTemplateGroup();
                return comparator.compare(order, consentTemplateGroup3 != null ? consentTemplateGroup3.getOrder() : null);
            }
        });
    }

    public final Object updateCustomerConsents(String str, ConsentTemplatesWrapper consentTemplatesWrapper, Continuation<? super ResponseApi<ConsentTemplatesWrapper, y<ConsentTemplatesWrapper>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16402(str, consentTemplatesWrapper, null), continuation);
    }

    public final Object withdrawCustomerConsent(String str, String str2, Continuation<? super ResponseApi<j0, y<j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16412(str, str2, null), continuation);
    }
}
