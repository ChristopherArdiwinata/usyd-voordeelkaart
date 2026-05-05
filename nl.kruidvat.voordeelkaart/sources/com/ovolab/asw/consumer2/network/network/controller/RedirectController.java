package com.ovolab.asw.consumer2.network.network.controller;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.Redirect;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt;
import com.ovolab.asw.consumer2.network.services.RedirectService;
import gk0.y;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import q30.b;
import z30.l;

/* JADX INFO: compiled from: RedirectController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J@\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\f0\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\bH\u0086@¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/controller/RedirectController;", "", "Lcom/ovolab/asw/consumer2/network/services/RedirectService;", "service", "<init>", "(Lcom/ovolab/asw/consumer2/network/services/RedirectService;)V", "", "url", "", "queryParameters", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/Redirect;", "Lgk0/y;", "getCompleteUrl", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/services/RedirectService;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class RedirectController {
    private final RedirectService service;

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.RedirectController$getCompleteUrl$2, reason: invalid class name */
    /* JADX INFO: compiled from: RedirectController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.RedirectController$getCompleteUrl$2", f = "RedirectController.kt", l = {18}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/Redirect;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass2 extends m implements l<Continuation<? super y<Redirect>>, Object> {
        final /* synthetic */ Map<String, String> $queryParameters;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Map<String, String> map, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$url = str;
            this.$queryParameters = map;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return RedirectController.this.new AnonymousClass2(this.$url, this.$queryParameters, continuation);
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
            RedirectService redirectService = RedirectController.this.service;
            String str = this.$url;
            Map<String, String> map = this.$queryParameters;
            this.label = 1;
            Object completeUrl = redirectService.getCompleteUrl(str, map, this);
            return completeUrl == objF ? objF : completeUrl;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<Redirect>> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    public RedirectController(RedirectService service) {
        s.i(service, "service");
        this.service = service;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object getCompleteUrl$default(RedirectController redirectController, String str, Map map, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            map = r0.i();
        }
        return redirectController.getCompleteUrl(str, map, continuation);
    }

    public final Object getCompleteUrl(String str, Map<String, String> map, Continuation<? super ResponseApi<Redirect, y<Redirect>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass2(str, map, null), continuation);
    }
}
