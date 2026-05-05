package com.ovolab.asw.consumer2.network.network.controller;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.navigation.NavigationTab;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt;
import com.ovolab.asw.consumer2.network.services.GenericAuthenticatedService;
import gk0.y;
import java.util.List;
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
import ve0.e0;
import z30.l;

/* JADX INFO: compiled from: GenericAuthenticatedController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J6\u0010\f\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u000b0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\f\u0010\rJT\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u000b0\b2\u0006\u0010\u000e\u001a\u00020\u00062\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u000f2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000fH\u0086@¢\u0006\u0004\b\u0013\u0010\u0014JJ\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u000b0\b2\u0006\u0010\u000e\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000fH\u0086@¢\u0006\u0004\b\u0013\u0010\u0016JT\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u000b0\b2\u0006\u0010\u000e\u001a\u00020\u00062\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u000f2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000fH\u0086@¢\u0006\u0004\b\u0017\u0010\u0014JT\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u000b0\b2\u0006\u0010\u000e\u001a\u00020\u00062\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u000f2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000fH\u0086@¢\u0006\u0004\b\u0018\u0010\u0014JJ\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u000b0\b2\u0006\u0010\u000e\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000fH\u0086@¢\u0006\u0004\b\u0018\u0010\u0016JB\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u000b0\b2\u0006\u0010\u000e\u001a\u00020\u00062\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000fH\u0086@¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/controller/GenericAuthenticatedController;", "", "Lcom/ovolab/asw/consumer2/network/services/GenericAuthenticatedService;", "service", "<init>", "(Lcom/ovolab/asw/consumer2/network/services/GenericAuthenticatedService;)V", "", "navigationCatalogUrl", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "", "Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationTab;", "Lgk0/y;", "getNavigationCatalog", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "url", "", "body", "headers", "Lve0/e0;", "genericPost", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestBody", "(Ljava/lang/String;Ljava/lang/Object;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "genericPut", "genericPatch", "genericGet", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/services/GenericAuthenticatedService;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class GenericAuthenticatedController {
    private final GenericAuthenticatedService service;

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.GenericAuthenticatedController$genericGet$2, reason: invalid class name */
    /* JADX INFO: compiled from: GenericAuthenticatedController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.GenericAuthenticatedController$genericGet$2", f = "GenericAuthenticatedController.kt", l = {R.styleable.AppCompatTheme_radioButtonStyle}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lve0/e0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass2 extends m implements l<Continuation<? super y<e0>>, Object> {
        final /* synthetic */ Map<String, String> $headers;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Map<String, String> map, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$url = str;
            this.$headers = map;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return GenericAuthenticatedController.this.new AnonymousClass2(this.$url, this.$headers, continuation);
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
            GenericAuthenticatedService genericAuthenticatedService = GenericAuthenticatedController.this.service;
            String str = this.$url;
            Map<String, String> mapI = this.$headers;
            if (mapI == null) {
                mapI = r0.i();
            }
            this.label = 1;
            Object objGenericGet = genericAuthenticatedService.genericGet(str, mapI, this);
            return objGenericGet == objF ? objF : objGenericGet;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<e0>> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.GenericAuthenticatedController$genericPatch$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GenericAuthenticatedController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.GenericAuthenticatedController$genericPatch$2", f = "GenericAuthenticatedController.kt", l = {68}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lve0/e0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16512 extends m implements l<Continuation<? super y<e0>>, Object> {
        final /* synthetic */ Map<String, Object> $body;
        final /* synthetic */ Map<String, String> $headers;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16512(String str, Map<String, ? extends Object> map, Map<String, String> map2, Continuation<? super C16512> continuation) {
            super(1, continuation);
            this.$url = str;
            this.$body = map;
            this.$headers = map2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return GenericAuthenticatedController.this.new C16512(this.$url, this.$body, this.$headers, continuation);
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
            GenericAuthenticatedService genericAuthenticatedService = GenericAuthenticatedController.this.service;
            String str = this.$url;
            Map<String, Object> map = this.$body;
            Map<String, String> map2 = this.$headers;
            this.label = 1;
            Object objGenericPatch = genericAuthenticatedService.genericPatch(str, map, map2, (Continuation<y<e0>>) this);
            return objGenericPatch == objF ? objF : objGenericPatch;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<e0>> continuation) {
            return ((C16512) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.GenericAuthenticatedController$genericPatch$4, reason: invalid class name */
    /* JADX INFO: compiled from: GenericAuthenticatedController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.GenericAuthenticatedController$genericPatch$4", f = "GenericAuthenticatedController.kt", l = {R.styleable.AppCompatTheme_listPreferredItemHeightLarge}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lve0/e0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass4 extends m implements l<Continuation<? super y<e0>>, Object> {
        final /* synthetic */ Map<String, String> $headers;
        final /* synthetic */ Object $requestBody;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(String str, Object obj, Map<String, String> map, Continuation<? super AnonymousClass4> continuation) {
            super(1, continuation);
            this.$url = str;
            this.$requestBody = obj;
            this.$headers = map;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return GenericAuthenticatedController.this.new AnonymousClass4(this.$url, this.$requestBody, this.$headers, continuation);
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
            GenericAuthenticatedService genericAuthenticatedService = GenericAuthenticatedController.this.service;
            String str = this.$url;
            Object obj2 = this.$requestBody;
            Map<String, String> map = this.$headers;
            this.label = 1;
            Object objGenericPatch = genericAuthenticatedService.genericPatch(str, obj2, map, this);
            return objGenericPatch == objF ? objF : objGenericPatch;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<e0>> continuation) {
            return ((AnonymousClass4) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.GenericAuthenticatedController$genericPost$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GenericAuthenticatedController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.GenericAuthenticatedController$genericPost$2", f = "GenericAuthenticatedController.kt", l = {30}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lve0/e0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16522 extends m implements l<Continuation<? super y<e0>>, Object> {
        final /* synthetic */ Map<String, Object> $body;
        final /* synthetic */ Map<String, String> $headers;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16522(String str, Map<String, ? extends Object> map, Map<String, String> map2, Continuation<? super C16522> continuation) {
            super(1, continuation);
            this.$url = str;
            this.$body = map;
            this.$headers = map2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return GenericAuthenticatedController.this.new C16522(this.$url, this.$body, this.$headers, continuation);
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
            GenericAuthenticatedService genericAuthenticatedService = GenericAuthenticatedController.this.service;
            String str = this.$url;
            Map<String, Object> map = this.$body;
            Map<String, String> map2 = this.$headers;
            this.label = 1;
            Object objGenericPost = genericAuthenticatedService.genericPost(str, map, map2, (Continuation<y<e0>>) this);
            return objGenericPost == objF ? objF : objGenericPost;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<e0>> continuation) {
            return ((C16522) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.GenericAuthenticatedController$genericPost$4, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GenericAuthenticatedController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.GenericAuthenticatedController$genericPost$4", f = "GenericAuthenticatedController.kt", l = {R.styleable.AppCompatTheme_buttonBarNegativeButtonStyle}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lve0/e0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16534 extends m implements l<Continuation<? super y<e0>>, Object> {
        final /* synthetic */ Map<String, String> $headers;
        final /* synthetic */ Object $requestBody;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16534(String str, Object obj, Map<String, String> map, Continuation<? super C16534> continuation) {
            super(1, continuation);
            this.$url = str;
            this.$requestBody = obj;
            this.$headers = map;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return GenericAuthenticatedController.this.new C16534(this.$url, this.$requestBody, this.$headers, continuation);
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
            GenericAuthenticatedService genericAuthenticatedService = GenericAuthenticatedController.this.service;
            String str = this.$url;
            Object obj2 = this.$requestBody;
            Map<String, String> map = this.$headers;
            this.label = 1;
            Object objGenericPost = genericAuthenticatedService.genericPost(str, obj2, map, this);
            return objGenericPost == objF ? objF : objGenericPost;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<e0>> continuation) {
            return ((C16534) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.GenericAuthenticatedController$genericPut$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GenericAuthenticatedController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.GenericAuthenticatedController$genericPut$2", f = "GenericAuthenticatedController.kt", l = {R.styleable.AppCompatTheme_colorControlNormal}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lve0/e0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16542 extends m implements l<Continuation<? super y<e0>>, Object> {
        final /* synthetic */ Map<String, Object> $body;
        final /* synthetic */ Map<String, String> $headers;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16542(String str, Map<String, ? extends Object> map, Map<String, String> map2, Continuation<? super C16542> continuation) {
            super(1, continuation);
            this.$url = str;
            this.$body = map;
            this.$headers = map2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return GenericAuthenticatedController.this.new C16542(this.$url, this.$body, this.$headers, continuation);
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
            GenericAuthenticatedService genericAuthenticatedService = GenericAuthenticatedController.this.service;
            String str = this.$url;
            Map<String, Object> map = this.$body;
            Map<String, String> map2 = this.$headers;
            this.label = 1;
            Object objGenericPut = genericAuthenticatedService.genericPut(str, map, map2, this);
            return objGenericPut == objF ? objF : objGenericPut;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<e0>> continuation) {
            return ((C16542) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.GenericAuthenticatedController$getNavigationCatalog$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GenericAuthenticatedController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.GenericAuthenticatedController$getNavigationCatalog$2", f = "GenericAuthenticatedController.kt", l = {17}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lgk0/y;", "", "Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationTab;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16552 extends m implements l<Continuation<? super y<List<? extends NavigationTab>>>, Object> {
        final /* synthetic */ String $navigationCatalogUrl;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16552(String str, Continuation<? super C16552> continuation) {
            super(1, continuation);
            this.$navigationCatalogUrl = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return GenericAuthenticatedController.this.new C16552(this.$navigationCatalogUrl, continuation);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super y<List<? extends NavigationTab>>> continuation) {
            return invoke2((Continuation<? super y<List<NavigationTab>>>) continuation);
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
            GenericAuthenticatedService genericAuthenticatedService = GenericAuthenticatedController.this.service;
            String str = this.$navigationCatalogUrl;
            this.label = 1;
            Object navigationCatalog = genericAuthenticatedService.getNavigationCatalog(str, this);
            return navigationCatalog == objF ? objF : navigationCatalog;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super y<List<NavigationTab>>> continuation) {
            return ((C16552) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    public GenericAuthenticatedController(GenericAuthenticatedService service) {
        s.i(service, "service");
        this.service = service;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object genericGet$default(GenericAuthenticatedController genericAuthenticatedController, String str, Map map, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            map = null;
        }
        return genericAuthenticatedController.genericGet(str, map, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object genericPatch$default(GenericAuthenticatedController genericAuthenticatedController, String str, Map map, Map map2, Continuation continuation, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            map2 = r0.i();
        }
        return genericAuthenticatedController.genericPatch(str, (Map<String, ? extends Object>) map, (Map<String, String>) map2, (Continuation<? super ResponseApi<e0, y<e0>>>) continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object genericPost$default(GenericAuthenticatedController genericAuthenticatedController, String str, Map map, Map map2, Continuation continuation, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            map2 = r0.i();
        }
        return genericAuthenticatedController.genericPost(str, (Map<String, ? extends Object>) map, (Map<String, String>) map2, (Continuation<? super ResponseApi<e0, y<e0>>>) continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object genericPut$default(GenericAuthenticatedController genericAuthenticatedController, String str, Map map, Map map2, Continuation continuation, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            map2 = r0.i();
        }
        return genericAuthenticatedController.genericPut(str, map, map2, continuation);
    }

    public final Object genericGet(String str, Map<String, String> map, Continuation<? super ResponseApi<e0, y<e0>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass2(str, map, null), continuation);
    }

    public final Object genericPatch(String str, Map<String, ? extends Object> map, Map<String, String> map2, Continuation<? super ResponseApi<e0, y<e0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16512(str, map, map2, null), continuation);
    }

    public final Object genericPost(String str, Map<String, ? extends Object> map, Map<String, String> map2, Continuation<? super ResponseApi<e0, y<e0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16522(str, map, map2, null), continuation);
    }

    public final Object genericPut(String str, Map<String, ? extends Object> map, Map<String, String> map2, Continuation<? super ResponseApi<e0, y<e0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16542(str, map, map2, null), continuation);
    }

    public final Object getNavigationCatalog(String str, Continuation<? super ResponseApi<List<NavigationTab>, y<List<NavigationTab>>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16552(str, null), continuation);
    }

    public final Object genericPatch(String str, Object obj, Map<String, String> map, Continuation<? super ResponseApi<e0, y<e0>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass4(str, obj, map, null), continuation);
    }

    public final Object genericPost(String str, Object obj, Map<String, String> map, Continuation<? super ResponseApi<e0, y<e0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16534(str, obj, map, null), continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object genericPatch$default(GenericAuthenticatedController genericAuthenticatedController, String str, Object obj, Map map, Continuation continuation, int i11, Object obj2) {
        if ((i11 & 4) != 0) {
            map = r0.i();
        }
        return genericAuthenticatedController.genericPatch(str, obj, (Map<String, String>) map, (Continuation<? super ResponseApi<e0, y<e0>>>) continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object genericPost$default(GenericAuthenticatedController genericAuthenticatedController, String str, Object obj, Map map, Continuation continuation, int i11, Object obj2) {
        if ((i11 & 4) != 0) {
            map = r0.i();
        }
        return genericAuthenticatedController.genericPost(str, obj, (Map<String, String>) map, (Continuation<? super ResponseApi<e0, y<e0>>>) continuation);
    }
}
