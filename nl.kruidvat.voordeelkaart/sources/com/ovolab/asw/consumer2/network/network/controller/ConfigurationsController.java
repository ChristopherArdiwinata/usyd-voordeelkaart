package com.ovolab.asw.consumer2.network.network.controller;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.configuration.ConfigurationValue;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt;
import com.ovolab.asw.consumer2.network.services.ConfigurationsService;
import gk0.y;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import q30.b;
import z30.l;

/* JADX INFO: compiled from: ConfigurationsController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J.\u0010\n\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\t0\u0006H\u0086@¢\u0006\u0004\b\n\u0010\u000bJ*\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\t0\u00062\u0006\u0010\r\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ6\u0010\u0013\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00102\u0006\u0010\r\u001a\u00020\f2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0011H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\r\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u0016\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/controller/ConfigurationsController;", "", "Lcom/ovolab/asw/consumer2/network/services/ConfigurationsService;", "service", "<init>", "(Lcom/ovolab/asw/consumer2/network/services/ConfigurationsService;)V", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "", "Lcom/ovolab/asw/consumer2/network/model/configuration/ConfigurationValue;", "Lgk0/y;", "getConfigurations", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "key", "getConfigurationsValue", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "Lkotlin/Function1;", "converter", "getGenericValue", "(Ljava/lang/String;Lz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "getBooleanValue", "Lcom/ovolab/asw/consumer2/network/services/ConfigurationsService;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ConfigurationsController {
    private final ConfigurationsService service;

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ConfigurationsController$getConfigurations$2, reason: invalid class name */
    /* JADX INFO: compiled from: ConfigurationsController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ConfigurationsController$getConfigurations$2", f = "ConfigurationsController.kt", l = {15}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lgk0/y;", "", "Lcom/ovolab/asw/consumer2/network/model/configuration/ConfigurationValue;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass2 extends m implements l<Continuation<? super y<List<? extends ConfigurationValue>>>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ConfigurationsController.this.new AnonymousClass2(continuation);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super y<List<? extends ConfigurationValue>>> continuation) {
            return invoke2((Continuation<? super y<List<ConfigurationValue>>>) continuation);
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
            ConfigurationsService configurationsService = ConfigurationsController.this.service;
            this.label = 1;
            Object configurations = configurationsService.getConfigurations(this);
            return configurations == objF ? objF : configurations;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super y<List<ConfigurationValue>>> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ConfigurationsController$getConfigurationsValue$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ConfigurationsController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ConfigurationsController$getConfigurationsValue$2", f = "ConfigurationsController.kt", l = {23}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/configuration/ConfigurationValue;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16382 extends m implements l<Continuation<? super y<ConfigurationValue>>, Object> {
        final /* synthetic */ String $key;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16382(String str, Continuation<? super C16382> continuation) {
            super(1, continuation);
            this.$key = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ConfigurationsController.this.new C16382(this.$key, continuation);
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
            ConfigurationsService configurationsService = ConfigurationsController.this.service;
            String str = this.$key;
            this.label = 1;
            Object configurationValue = configurationsService.getConfigurationValue(str, this);
            return configurationValue == objF ? objF : configurationValue;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<ConfigurationValue>> continuation) {
            return ((C16382) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ConfigurationsController$getGenericValue$1, reason: invalid class name */
    /* JADX INFO: compiled from: ConfigurationsController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ConfigurationsController", f = "ConfigurationsController.kt", l = {32}, m = "getGenericValue")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class AnonymousClass1<T> extends d {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ConfigurationsController.this.getGenericValue(null, null, this);
        }
    }

    public ConfigurationsController(ConfigurationsService service) {
        s.i(service, "service");
        this.service = service;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean getBooleanValue$lambda$0(ConfigurationValue configurationValue) {
        s.i(configurationValue, "configurationValue");
        return Boolean.valueOf(Boolean.parseBoolean(configurationValue.getValue()));
    }

    public final Object getBooleanValue(String str, Continuation<? super Boolean> continuation) {
        return getGenericValue(str, new l() { // from class: com.ovolab.asw.consumer2.network.network.controller.a
            @Override // z30.l
            public final Object invoke(Object obj) {
                return ConfigurationsController.getBooleanValue$lambda$0((ConfigurationValue) obj);
            }
        }, continuation);
    }

    public final Object getConfigurations(Continuation<? super ResponseApi<List<ConfigurationValue>, y<List<ConfigurationValue>>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass2(null), continuation);
    }

    public final Object getConfigurationsValue(String str, Continuation<? super ResponseApi<ConfigurationValue, y<ConfigurationValue>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16382(str, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> java.lang.Object getGenericValue(java.lang.String r5, z30.l<? super com.ovolab.asw.consumer2.network.model.configuration.ConfigurationValue, ? extends T> r6, kotlin.coroutines.Continuation<? super T> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.ovolab.asw.consumer2.network.network.controller.ConfigurationsController.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.ovolab.asw.consumer2.network.network.controller.ConfigurationsController$getGenericValue$1 r0 = (com.ovolab.asw.consumer2.network.network.controller.ConfigurationsController.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.ovolab.asw.consumer2.network.network.controller.ConfigurationsController$getGenericValue$1 r0 = new com.ovolab.asw.consumer2.network.network.controller.ConfigurationsController$getGenericValue$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r5 = r0.L$0
            r6 = r5
            z30.l r6 = (z30.l) r6
            l30.v.b(r7)
            goto L44
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L36:
            l30.v.b(r7)
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r7 = r4.getConfigurationsValue(r5, r0)
            if (r7 != r1) goto L44
            return r1
        L44:
            com.ovolab.asw.consumer2.network.network.ResponseApi r7 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r7
            boolean r5 = r7.isSuccessful()
            r0 = 0
            if (r5 == 0) goto L5a
            java.lang.Object r5 = r7.getBody()
            com.ovolab.asw.consumer2.network.model.configuration.ConfigurationValue r5 = (com.ovolab.asw.consumer2.network.model.configuration.ConfigurationValue) r5
            if (r5 == 0) goto L5a
            java.lang.Object r5 = r6.invoke(r5)
            return r5
        L5a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ovolab.asw.consumer2.network.network.controller.ConfigurationsController.getGenericValue(java.lang.String, z30.l, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
