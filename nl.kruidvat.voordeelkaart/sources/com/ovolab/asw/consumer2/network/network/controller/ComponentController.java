package com.ovolab.asw.consumer2.network.network.controller;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.Configuration;
import com.ovolab.asw.consumer2.network.model.ConfigurationEngraving;
import com.ovolab.asw.consumer2.network.model.page.Component;
import com.ovolab.asw.consumer2.network.model.page.ComponentList;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt;
import com.ovolab.asw.consumer2.network.services.ComponentService;
import com.ovolab.asw.consumer2.network.services.FieldsRequested;
import gk0.y;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import q30.b;
import z30.l;

/* JADX INFO: compiled from: ComponentController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JX\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u000f0\r2\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011J\u008c\u0001\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u000f0\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u00122\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u001b\u0010\u001cJ:\u0010\u001f\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u0012\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u00120\u000f0\r2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0004\b\u001f\u0010 J\"\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020!\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u000f0\rH\u0086@¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$¨\u0006%"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/controller/ComponentController;", "", "Lcom/ovolab/asw/consumer2/network/services/ComponentService;", "service", "<init>", "(Lcom/ovolab/asw/consumer2/network/services/ComponentService;)V", "", "componentId", "catalogCode", "categoryCode", "productCode", "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "fields", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/page/Component;", "Lgk0/y;", "getComponent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "componentIds", "", "currentPage", "pageSize", "sort", "", "keepComponentsSorted", "Lcom/ovolab/asw/consumer2/network/model/page/ComponentList;", "getComponents", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ZLcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lang", "Lcom/ovolab/asw/consumer2/network/model/Configuration;", "getConfigurationGroup", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/ConfigurationEngraving;", "getEngravingConfiguration", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/services/ComponentService;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ComponentController {
    private final ComponentService service;

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ComponentController$getComponent$2, reason: invalid class name */
    /* JADX INFO: compiled from: ComponentController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ComponentController$getComponent$2", f = "ComponentController.kt", l = {25}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/page/Component;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass2 extends m implements l<Continuation<? super y<Component>>, Object> {
        final /* synthetic */ String $catalogCode;
        final /* synthetic */ String $categoryCode;
        final /* synthetic */ String $componentId;
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ String $productCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, String str3, String str4, FieldsRequested fieldsRequested, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$componentId = str;
            this.$catalogCode = str2;
            this.$categoryCode = str3;
            this.$productCode = str4;
            this.$fields = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ComponentController.this.new AnonymousClass2(this.$componentId, this.$catalogCode, this.$categoryCode, this.$productCode, this.$fields, continuation);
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
            ComponentService componentService = ComponentController.this.service;
            String str = this.$componentId;
            String str2 = this.$catalogCode;
            String str3 = this.$categoryCode;
            String str4 = this.$productCode;
            FieldsRequested fieldsRequested = this.$fields;
            this.label = 1;
            Object component = componentService.getComponent(str, str2, str3, str4, fieldsRequested, this);
            return component == objF ? objF : component;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<Component>> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ComponentController$getComponents$1, reason: invalid class name */
    /* JADX INFO: compiled from: ComponentController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ComponentController", f = "ComponentController.kt", l = {R.styleable.AppCompatTheme_buttonStyleSmall}, m = "getComponents")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class AnonymousClass1 extends d {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ComponentController.this.getComponents(null, null, null, null, null, null, null, false, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ComponentController$getComponents$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ComponentController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ComponentController$getComponents$2", f = "ComponentController.kt", l = {R.styleable.AppCompatTheme_checkboxStyle}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/page/ComponentList;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16352 extends m implements l<Continuation<? super y<ComponentList>>, Object> {
        final /* synthetic */ String $catalogCode;
        final /* synthetic */ String $categoryCode;
        final /* synthetic */ List<String> $componentIds;
        final /* synthetic */ Integer $currentPage;
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ Integer $pageSize;
        final /* synthetic */ String $productCode;
        final /* synthetic */ String $sort;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16352(List<String> list, String str, String str2, Integer num, Integer num2, String str3, String str4, FieldsRequested fieldsRequested, Continuation<? super C16352> continuation) {
            super(1, continuation);
            this.$componentIds = list;
            this.$catalogCode = str;
            this.$categoryCode = str2;
            this.$currentPage = num;
            this.$pageSize = num2;
            this.$productCode = str3;
            this.$sort = str4;
            this.$fields = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ComponentController.this.new C16352(this.$componentIds, this.$catalogCode, this.$categoryCode, this.$currentPage, this.$pageSize, this.$productCode, this.$sort, this.$fields, continuation);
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
            ComponentService componentService = ComponentController.this.service;
            String strC0 = u.C0(this.$componentIds, ",", null, null, 0, null, null, 62, null);
            String str = this.$catalogCode;
            String str2 = this.$categoryCode;
            Integer num = this.$currentPage;
            Integer num2 = this.$pageSize;
            String str3 = this.$productCode;
            String str4 = this.$sort;
            FieldsRequested fieldsRequested = this.$fields;
            this.label = 1;
            Object components = componentService.getComponents(str, str2, strC0, num, num2, str3, str4, fieldsRequested, this);
            return components == objF ? objF : components;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<ComponentList>> continuation) {
            return ((C16352) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ComponentController$getConfigurationGroup$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ComponentController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ComponentController$getConfigurationGroup$2", f = "ComponentController.kt", l = {R.styleable.AppCompatTheme_listMenuViewStyle}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lgk0/y;", "", "Lcom/ovolab/asw/consumer2/network/model/Configuration;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16362 extends m implements l<Continuation<? super y<List<? extends Configuration>>>, Object> {
        final /* synthetic */ String $lang;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16362(String str, Continuation<? super C16362> continuation) {
            super(1, continuation);
            this.$lang = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ComponentController.this.new C16362(this.$lang, continuation);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super y<List<? extends Configuration>>> continuation) {
            return invoke2((Continuation<? super y<List<Configuration>>>) continuation);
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
            ComponentService componentService = ComponentController.this.service;
            String str = this.$lang;
            this.label = 1;
            Object configurationGroup = componentService.getConfigurationGroup(str, this);
            return configurationGroup == objF ? objF : configurationGroup;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super y<List<Configuration>>> continuation) {
            return ((C16362) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ComponentController$getEngravingConfiguration$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ComponentController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ComponentController$getEngravingConfiguration$2", f = "ComponentController.kt", l = {R.styleable.AppCompatTheme_listPreferredItemPaddingRight}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/ConfigurationEngraving;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16372 extends m implements l<Continuation<? super y<ConfigurationEngraving>>, Object> {
        int label;

        C16372(Continuation<? super C16372> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ComponentController.this.new C16372(continuation);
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
            ComponentService componentService = ComponentController.this.service;
            this.label = 1;
            Object engravingConfiguration = componentService.getEngravingConfiguration(this);
            return engravingConfiguration == objF ? objF : engravingConfiguration;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<ConfigurationEngraving>> continuation) {
            return ((C16372) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    public ComponentController(ComponentService service) {
        s.i(service, "service");
        this.service = service;
    }

    public static /* synthetic */ Object getComponent$default(ComponentController componentController, String str, String str2, String str3, String str4, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        if ((i11 & 4) != 0) {
            str3 = null;
        }
        if ((i11 & 8) != 0) {
            str4 = null;
        }
        if ((i11 & 16) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        return componentController.getComponent(str, str2, str3, str4, fieldsRequested, continuation);
    }

    public static /* synthetic */ Object getComponents$default(ComponentController componentController, List list, String str, String str2, Integer num, Integer num2, String str3, String str4, boolean z11, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        if ((i11 & 4) != 0) {
            str2 = null;
        }
        if ((i11 & 8) != 0) {
            num = 0;
        }
        if ((i11 & 16) != 0) {
            num2 = 10;
        }
        if ((i11 & 32) != 0) {
            str3 = null;
        }
        if ((i11 & 64) != 0) {
            str4 = null;
        }
        if ((i11 & 128) != 0) {
            z11 = true;
        }
        if ((i11 & 256) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        return componentController.getComponents(list, str, str2, num, num2, str3, str4, z11, fieldsRequested, continuation);
    }

    public static /* synthetic */ Object getConfigurationGroup$default(ComponentController componentController, String str, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        return componentController.getConfigurationGroup(str, continuation);
    }

    public final Object getComponent(String str, String str2, String str3, String str4, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<Component, y<Component>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass2(str, str2, str3, str4, fieldsRequested, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getComponents(java.util.List<java.lang.String> r17, java.lang.String r18, java.lang.String r19, java.lang.Integer r20, java.lang.Integer r21, java.lang.String r22, java.lang.String r23, boolean r24, com.ovolab.asw.consumer2.network.services.FieldsRequested r25, kotlin.coroutines.Continuation<? super com.ovolab.asw.consumer2.network.network.ResponseApi<com.ovolab.asw.consumer2.network.model.page.ComponentList, gk0.y<com.ovolab.asw.consumer2.network.model.page.ComponentList>>> r26) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ovolab.asw.consumer2.network.network.controller.ComponentController.getComponents(java.util.List, java.lang.String, java.lang.String, java.lang.Integer, java.lang.Integer, java.lang.String, java.lang.String, boolean, com.ovolab.asw.consumer2.network.services.FieldsRequested, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object getConfigurationGroup(String str, Continuation<? super ResponseApi<List<Configuration>, y<List<Configuration>>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16362(str, null), continuation);
    }

    public final Object getEngravingConfiguration(Continuation<? super ResponseApi<ConfigurationEngraving, y<ConfigurationEngraving>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16372(null), continuation);
    }
}
