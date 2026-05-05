package com.ovolab.asw.consumer2.network.network.controller;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.engraving.EngravingConfiguration;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt;
import com.ovolab.asw.consumer2.network.services.EngravingService;
import com.ovolab.asw.consumer2.network.services.FieldsRequested;
import gk0.y;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import q30.b;
import z30.l;

/* JADX INFO: compiled from: EngravingController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\n0\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/controller/EngravingController;", "", "Lcom/ovolab/asw/consumer2/network/services/EngravingService;", "service", "<init>", "(Lcom/ovolab/asw/consumer2/network/services/EngravingService;)V", "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "fields", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/engraving/EngravingConfiguration;", "Lgk0/y;", "getEngravingConfiguration", "(Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/services/EngravingService;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class EngravingController {
    private final EngravingService service;

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.EngravingController$getEngravingConfiguration$2, reason: invalid class name */
    /* JADX INFO: compiled from: EngravingController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.EngravingController$getEngravingConfiguration$2", f = "EngravingController.kt", l = {20}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/engraving/EngravingConfiguration;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass2 extends m implements l<Continuation<? super y<EngravingConfiguration>>, Object> {
        final /* synthetic */ FieldsRequested $fields;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(FieldsRequested fieldsRequested, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$fields = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return EngravingController.this.new AnonymousClass2(this.$fields, continuation);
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
            EngravingService engravingService = EngravingController.this.service;
            FieldsRequested fieldsRequested = this.$fields;
            this.label = 1;
            Object engravingConfiguration = engravingService.getEngravingConfiguration(fieldsRequested, this);
            return engravingConfiguration == objF ? objF : engravingConfiguration;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<EngravingConfiguration>> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    public EngravingController(EngravingService service) {
        s.i(service, "service");
        this.service = service;
    }

    public static /* synthetic */ Object getEngravingConfiguration$default(EngravingController engravingController, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        return engravingController.getEngravingConfiguration(fieldsRequested, continuation);
    }

    public final Object getEngravingConfiguration(FieldsRequested fieldsRequested, Continuation<? super ResponseApi<EngravingConfiguration, y<EngravingConfiguration>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass2(fieldsRequested, null), continuation);
    }
}
