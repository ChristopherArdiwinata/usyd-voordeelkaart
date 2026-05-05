package com.ovolab.asw.consumer2.network.network.controller;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt;
import com.ovolab.asw.consumer2.network.services.ForgottenPasswordService;
import gk0.y;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import q30.b;
import z30.l;

/* JADX INFO: compiled from: ForgottenPasswordController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J6\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000b0\t2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0006H\u0086@¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/controller/ForgottenPasswordController;", "", "Lcom/ovolab/asw/consumer2/network/services/ForgottenPasswordService;", "service", "<init>", "(Lcom/ovolab/asw/consumer2/network/services/ForgottenPasswordService;)V", "", "", "fields", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Ll30/j0;", "Lgk0/y;", "forgotPasswordTokens", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/services/ForgottenPasswordService;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ForgottenPasswordController {
    private final ForgottenPasswordService service;

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ForgottenPasswordController$forgotPasswordTokens$2, reason: invalid class name */
    /* JADX INFO: compiled from: ForgottenPasswordController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ForgottenPasswordController$forgotPasswordTokens$2", f = "ForgottenPasswordController.kt", l = {13}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass2 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ Map<String, Object> $fields;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Map<String, ? extends Object> map, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$fields = map;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ForgottenPasswordController.this.new AnonymousClass2(this.$fields, continuation);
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
            ForgottenPasswordService forgottenPasswordService = ForgottenPasswordController.this.service;
            Map<String, Object> map = this.$fields;
            this.label = 1;
            Object objForgotPasswordTokens = forgottenPasswordService.forgotPasswordTokens(map, this);
            return objForgotPasswordTokens == objF ? objF : objForgotPasswordTokens;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    public ForgottenPasswordController(ForgottenPasswordService service) {
        s.i(service, "service");
        this.service = service;
    }

    public final Object forgotPasswordTokens(Map<String, ? extends Object> map, Continuation<? super ResponseApi<j0, y<j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass2(map, null), continuation);
    }
}
