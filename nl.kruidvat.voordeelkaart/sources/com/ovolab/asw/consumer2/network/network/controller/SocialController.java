package com.ovolab.asw.consumer2.network.network.controller;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.social.SocialActions;
import com.ovolab.asw.consumer2.network.model.social.SocialNonce;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt;
import com.ovolab.asw.consumer2.network.services.SocialService;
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

/* JADX INFO: compiled from: SocialController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J*\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\n0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u000b\u0010\fJ2\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\n0\b2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/controller/SocialController;", "", "Lcom/ovolab/asw/consumer2/network/services/SocialService;", "service", "<init>", "(Lcom/ovolab/asw/consumer2/network/services/SocialService;)V", "", "providerName", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/social/SocialNonce;", "Lgk0/y;", "getSocialNonce", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "socialToken", "Lcom/ovolab/asw/consumer2/network/model/social/SocialActions;", "getSocialActions", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/services/SocialService;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class SocialController {
    private final SocialService service;

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.SocialController$getSocialActions$2, reason: invalid class name */
    /* JADX INFO: compiled from: SocialController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.SocialController$getSocialActions$2", f = "SocialController.kt", l = {30}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/social/SocialActions;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass2 extends m implements l<Continuation<? super y<SocialActions>>, Object> {
        final /* synthetic */ String $providerName;
        final /* synthetic */ String $socialToken;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$providerName = str;
            this.$socialToken = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return SocialController.this.new AnonymousClass2(this.$providerName, this.$socialToken, continuation);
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
            SocialService socialService = SocialController.this.service;
            String str = this.$providerName;
            String str2 = this.$socialToken;
            this.label = 1;
            Object socialActions = socialService.getSocialActions(str, str2, this);
            return socialActions == objF ? objF : socialActions;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<SocialActions>> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.SocialController$getSocialNonce$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SocialController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.SocialController$getSocialNonce$2", f = "SocialController.kt", l = {19}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/social/SocialNonce;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17372 extends m implements l<Continuation<? super y<SocialNonce>>, Object> {
        final /* synthetic */ String $providerName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17372(String str, Continuation<? super C17372> continuation) {
            super(1, continuation);
            this.$providerName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return SocialController.this.new C17372(this.$providerName, continuation);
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
            SocialService socialService = SocialController.this.service;
            String str = this.$providerName;
            this.label = 1;
            Object socialNonce = socialService.getSocialNonce(str, this);
            return socialNonce == objF ? objF : socialNonce;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<SocialNonce>> continuation) {
            return ((C17372) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    public SocialController(SocialService service) {
        s.i(service, "service");
        this.service = service;
    }

    public final Object getSocialActions(String str, String str2, Continuation<? super ResponseApi<SocialActions, y<SocialActions>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass2(str2, str, null), continuation);
    }

    public final Object getSocialNonce(String str, Continuation<? super ResponseApi<SocialNonce, y<SocialNonce>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17372(str, null), continuation);
    }
}
