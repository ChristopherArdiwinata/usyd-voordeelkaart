package com.ovolab.asw.consumer2.network.network.controller;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.navigation.NavigationTab;
import com.ovolab.asw.consumer2.network.model.navigation.NavigationTabIPXL;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt;
import com.ovolab.asw.consumer2.network.services.GenericService;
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
import l30.z;
import q30.b;
import ve0.e0;
import z30.l;

/* JADX INFO: compiled from: GenericController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JL\u0010\u000f\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000e0\u000b2\u0006\u0010\b\u001a\u00020\u00042\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\tH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010JL\u0010\u0012\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\f\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\f0\u000e0\u000b2\u0006\u0010\b\u001a\u00020\u00042\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\tH\u0086@¢\u0006\u0004\b\u0012\u0010\u0010JT\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u000e0\u000b2\u0006\u0010\u0013\u001a\u00020\u00042\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\t2\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\tH\u0086@¢\u0006\u0004\b\u0016\u0010\u0017JJ\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u000e0\u000b2\u0006\u0010\u0013\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u00012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\tH\u0086@¢\u0006\u0004\b\u0016\u0010\u0019JT\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u000e0\u000b2\u0006\u0010\u0013\u001a\u00020\u00042\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\t2\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\tH\u0086@¢\u0006\u0004\b\u001a\u0010\u0017J@\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u000e0\u000b2\u0006\u0010\u0013\u001a\u00020\u00042\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\tH\u0086@¢\u0006\u0004\b\u001b\u0010\u0010JV\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u000e0\u000b2\u0006\u0010\u0013\u001a\u00020\u00042\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\t2\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\tH\u0086@¢\u0006\u0004\b\u001b\u0010\u0017JT\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u000e0\u000b2\u0006\u0010\u0013\u001a\u00020\u00042\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\t2\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\tH\u0086@¢\u0006\u0004\b\u001d\u0010\u0017JJ\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u000e0\u000b2\u0006\u0010\u0013\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u00012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\tH\u0086@¢\u0006\u0004\b\u001d\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001f¨\u0006 "}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/controller/GenericController;", "", "Lcom/ovolab/asw/consumer2/network/services/GenericService;", "service", "", "userAgent", "<init>", "(Lcom/ovolab/asw/consumer2/network/services/GenericService;Ljava/lang/String;)V", "navigationCatalogUrl", "", "headers", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "", "Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationTab;", "Lgk0/y;", "getNavigationCatalog", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationTabIPXL;", "getNavigationCatalogIPXL", "url", "body", "Lve0/e0;", "genericPost", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestBody", "(Ljava/lang/String;Ljava/lang/Object;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "genericPut", "genericGet", "parameters", "genericPatch", "Lcom/ovolab/asw/consumer2/network/services/GenericService;", "Ljava/lang/String;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class GenericController {
    private final GenericService service;
    private final String userAgent;

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.GenericController$genericGet$2, reason: invalid class name */
    /* JADX INFO: compiled from: GenericController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.GenericController$genericGet$2", f = "GenericController.kt", l = {R.styleable.AppCompatTheme_listPreferredItemPaddingEnd}, m = "invokeSuspend")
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
            return GenericController.this.new AnonymousClass2(this.$url, this.$headers, continuation);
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
            GenericService genericService = GenericController.this.service;
            String str = this.$url;
            Map<String, String> mapO = r0.o(r0.f(z.a("User-Agent", GenericController.this.userAgent)), this.$headers);
            this.label = 1;
            Object objGenericGet = genericService.genericGet(str, mapO, this);
            return objGenericGet == objF ? objF : objGenericGet;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<e0>> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.GenericController$genericGet$4, reason: invalid class name */
    /* JADX INFO: compiled from: GenericController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.GenericController$genericGet$4", f = "GenericController.kt", l = {R.styleable.AppCompatTheme_searchViewStyle}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lve0/e0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass4 extends m implements l<Continuation<? super y<e0>>, Object> {
        final /* synthetic */ Map<String, String> $headers;
        final /* synthetic */ Map<String, String> $parameters;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(String str, Map<String, String> map, Map<String, String> map2, Continuation<? super AnonymousClass4> continuation) {
            super(1, continuation);
            this.$url = str;
            this.$headers = map;
            this.$parameters = map2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return GenericController.this.new AnonymousClass4(this.$url, this.$headers, this.$parameters, continuation);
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
            GenericService genericService = GenericController.this.service;
            String str = this.$url;
            Map<String, String> mapO = r0.o(r0.f(z.a("User-Agent", GenericController.this.userAgent)), this.$headers);
            Map<String, String> map = this.$parameters;
            this.label = 1;
            Object objGenericGet = genericService.genericGet(str, mapO, map, this);
            return objGenericGet == objF ? objF : objGenericGet;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<e0>> continuation) {
            return ((AnonymousClass4) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.GenericController$genericPatch$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GenericController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.GenericController$genericPatch$2", f = "GenericController.kt", l = {109}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lve0/e0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16562 extends m implements l<Continuation<? super y<e0>>, Object> {
        final /* synthetic */ Map<String, Object> $body;
        final /* synthetic */ Map<String, String> $headers;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16562(String str, Map<String, ? extends Object> map, Map<String, String> map2, Continuation<? super C16562> continuation) {
            super(1, continuation);
            this.$url = str;
            this.$body = map;
            this.$headers = map2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return GenericController.this.new C16562(this.$url, this.$body, this.$headers, continuation);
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
            GenericService genericService = GenericController.this.service;
            String str = this.$url;
            Map<String, Object> map = this.$body;
            Map<String, String> mapO = r0.o(r0.f(z.a("User-Agent", GenericController.this.userAgent)), this.$headers);
            this.label = 1;
            Object objGenericPatch = genericService.genericPatch(str, map, mapO, (Continuation<y<e0>>) this);
            return objGenericPatch == objF ? objF : objGenericPatch;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<e0>> continuation) {
            return ((C16562) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.GenericController$genericPatch$4, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GenericController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.GenericController$genericPatch$4", f = "GenericController.kt", l = {R.styleable.AppCompatTheme_windowFixedHeightMinor}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lve0/e0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16574 extends m implements l<Continuation<? super y<e0>>, Object> {
        final /* synthetic */ Map<String, String> $headers;
        final /* synthetic */ Object $requestBody;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16574(String str, Object obj, Map<String, String> map, Continuation<? super C16574> continuation) {
            super(1, continuation);
            this.$url = str;
            this.$requestBody = obj;
            this.$headers = map;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return GenericController.this.new C16574(this.$url, this.$requestBody, this.$headers, continuation);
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
            GenericService genericService = GenericController.this.service;
            String str = this.$url;
            Object obj2 = this.$requestBody;
            Map<String, String> mapO = r0.o(r0.f(z.a("User-Agent", GenericController.this.userAgent)), this.$headers);
            this.label = 1;
            Object objGenericPatch = genericService.genericPatch(str, obj2, mapO, this);
            return objGenericPatch == objF ? objF : objGenericPatch;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<e0>> continuation) {
            return ((C16574) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.GenericController$genericPost$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GenericController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.GenericController$genericPost$2", f = "GenericController.kt", l = {R.styleable.AppCompatTheme_buttonStyleSmall}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lve0/e0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16582 extends m implements l<Continuation<? super y<e0>>, Object> {
        final /* synthetic */ Map<String, Object> $body;
        final /* synthetic */ Map<String, String> $headers;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16582(String str, Map<String, ? extends Object> map, Map<String, String> map2, Continuation<? super C16582> continuation) {
            super(1, continuation);
            this.$url = str;
            this.$body = map;
            this.$headers = map2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return GenericController.this.new C16582(this.$url, this.$body, this.$headers, continuation);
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
            GenericService genericService = GenericController.this.service;
            String str = this.$url;
            Map<String, Object> map = this.$body;
            Map<String, String> mapO = r0.o(r0.f(z.a("User-Agent", GenericController.this.userAgent)), this.$headers);
            this.label = 1;
            Object objGenericPost = genericService.genericPost(str, map, mapO, (Continuation<y<e0>>) this);
            return objGenericPost == objF ? objF : objGenericPost;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<e0>> continuation) {
            return ((C16582) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.GenericController$genericPost$4, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GenericController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.GenericController$genericPost$4", f = "GenericController.kt", l = {R.styleable.AppCompatTheme_colorSwitchThumbNormal}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lve0/e0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16594 extends m implements l<Continuation<? super y<e0>>, Object> {
        final /* synthetic */ Map<String, String> $headers;
        final /* synthetic */ Object $requestBody;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16594(String str, Object obj, Map<String, String> map, Continuation<? super C16594> continuation) {
            super(1, continuation);
            this.$url = str;
            this.$requestBody = obj;
            this.$headers = map;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return GenericController.this.new C16594(this.$url, this.$requestBody, this.$headers, continuation);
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
            GenericService genericService = GenericController.this.service;
            String str = this.$url;
            Object obj2 = this.$requestBody;
            Map<String, String> mapO = r0.o(r0.f(z.a("User-Agent", GenericController.this.userAgent)), this.$headers);
            this.label = 1;
            Object objGenericPost = genericService.genericPost(str, obj2, mapO, this);
            return objGenericPost == objF ? objF : objGenericPost;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<e0>> continuation) {
            return ((C16594) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.GenericController$genericPut$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GenericController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.GenericController$genericPut$2", f = "GenericController.kt", l = {R.styleable.AppCompatTheme_homeAsUpIndicator}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lve0/e0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16602 extends m implements l<Continuation<? super y<e0>>, Object> {
        final /* synthetic */ Map<String, Object> $body;
        final /* synthetic */ Map<String, String> $headers;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16602(String str, Map<String, ? extends Object> map, Map<String, String> map2, Continuation<? super C16602> continuation) {
            super(1, continuation);
            this.$url = str;
            this.$body = map;
            this.$headers = map2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return GenericController.this.new C16602(this.$url, this.$body, this.$headers, continuation);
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
            GenericService genericService = GenericController.this.service;
            String str = this.$url;
            Map<String, Object> map = this.$body;
            Map<String, String> mapO = r0.o(r0.f(z.a("User-Agent", GenericController.this.userAgent)), this.$headers);
            this.label = 1;
            Object objGenericPut = genericService.genericPut(str, map, mapO, this);
            return objGenericPut == objF ? objF : objGenericPut;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<e0>> continuation) {
            return ((C16602) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.GenericController$getNavigationCatalog$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GenericController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.GenericController$getNavigationCatalog$2", f = "GenericController.kt", l = {22}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lgk0/y;", "", "Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationTab;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16612 extends m implements l<Continuation<? super y<List<? extends NavigationTab>>>, Object> {
        final /* synthetic */ Map<String, String> $headers;
        final /* synthetic */ String $navigationCatalogUrl;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16612(String str, Map<String, String> map, Continuation<? super C16612> continuation) {
            super(1, continuation);
            this.$navigationCatalogUrl = str;
            this.$headers = map;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return GenericController.this.new C16612(this.$navigationCatalogUrl, this.$headers, continuation);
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
            GenericService genericService = GenericController.this.service;
            String str = this.$navigationCatalogUrl;
            Map<String, String> mapP = r0.p(this.$headers, z.a("User-Agent", GenericController.this.userAgent));
            this.label = 1;
            Object navigationCatalog = genericService.getNavigationCatalog(str, mapP, this);
            return navigationCatalog == objF ? objF : navigationCatalog;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super y<List<NavigationTab>>> continuation) {
            return ((C16612) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.GenericController$getNavigationCatalogIPXL$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GenericController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.GenericController$getNavigationCatalogIPXL$2", f = "GenericController.kt", l = {34}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lgk0/y;", "", "Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationTabIPXL;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16622 extends m implements l<Continuation<? super y<List<? extends NavigationTabIPXL>>>, Object> {
        final /* synthetic */ Map<String, String> $headers;
        final /* synthetic */ String $navigationCatalogUrl;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16622(String str, Map<String, String> map, Continuation<? super C16622> continuation) {
            super(1, continuation);
            this.$navigationCatalogUrl = str;
            this.$headers = map;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return GenericController.this.new C16622(this.$navigationCatalogUrl, this.$headers, continuation);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super y<List<? extends NavigationTabIPXL>>> continuation) {
            return invoke2((Continuation<? super y<List<NavigationTabIPXL>>>) continuation);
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
            GenericService genericService = GenericController.this.service;
            String str = this.$navigationCatalogUrl;
            Map<String, String> mapP = r0.p(this.$headers, z.a("User-Agent", GenericController.this.userAgent));
            this.label = 1;
            Object navigationCatalogIPXL = genericService.getNavigationCatalogIPXL(str, mapP, this);
            return navigationCatalogIPXL == objF ? objF : navigationCatalogIPXL;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super y<List<NavigationTabIPXL>>> continuation) {
            return ((C16622) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    public GenericController(GenericService service, String userAgent) {
        s.i(service, "service");
        s.i(userAgent, "userAgent");
        this.service = service;
        this.userAgent = userAgent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object genericGet$default(GenericController genericController, String str, Map map, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            map = r0.i();
        }
        return genericController.genericGet(str, map, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object genericPatch$default(GenericController genericController, String str, Map map, Map map2, Continuation continuation, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            map2 = r0.i();
        }
        return genericController.genericPatch(str, (Map<String, ? extends Object>) map, (Map<String, String>) map2, (Continuation<? super ResponseApi<e0, y<e0>>>) continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object genericPost$default(GenericController genericController, String str, Map map, Map map2, Continuation continuation, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            map2 = r0.i();
        }
        return genericController.genericPost(str, (Map<String, ? extends Object>) map, (Map<String, String>) map2, (Continuation<? super ResponseApi<e0, y<e0>>>) continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object genericPut$default(GenericController genericController, String str, Map map, Map map2, Continuation continuation, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            map2 = r0.i();
        }
        return genericController.genericPut(str, map, map2, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object getNavigationCatalog$default(GenericController genericController, String str, Map map, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            map = r0.i();
        }
        return genericController.getNavigationCatalog(str, map, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object getNavigationCatalogIPXL$default(GenericController genericController, String str, Map map, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            map = r0.i();
        }
        return genericController.getNavigationCatalogIPXL(str, map, continuation);
    }

    public final Object genericGet(String str, Map<String, String> map, Continuation<? super ResponseApi<e0, y<e0>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass2(str, map, null), continuation);
    }

    public final Object genericPatch(String str, Map<String, ? extends Object> map, Map<String, String> map2, Continuation<? super ResponseApi<e0, y<e0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16562(str, map, map2, null), continuation);
    }

    public final Object genericPost(String str, Map<String, ? extends Object> map, Map<String, String> map2, Continuation<? super ResponseApi<e0, y<e0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16582(str, map, map2, null), continuation);
    }

    public final Object genericPut(String str, Map<String, ? extends Object> map, Map<String, String> map2, Continuation<? super ResponseApi<e0, y<e0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16602(str, map, map2, null), continuation);
    }

    public final Object getNavigationCatalog(String str, Map<String, String> map, Continuation<? super ResponseApi<List<NavigationTab>, y<List<NavigationTab>>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16612(str, map, null), continuation);
    }

    public final Object getNavigationCatalogIPXL(String str, Map<String, String> map, Continuation<? super ResponseApi<List<NavigationTabIPXL>, y<List<NavigationTabIPXL>>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16622(str, map, null), continuation);
    }

    public final Object genericGet(String str, Map<String, String> map, Map<String, String> map2, Continuation<? super ResponseApi<e0, y<e0>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass4(str, map, map2, null), continuation);
    }

    public final Object genericPatch(String str, Object obj, Map<String, String> map, Continuation<? super ResponseApi<e0, y<e0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16574(str, obj, map, null), continuation);
    }

    public final Object genericPost(String str, Object obj, Map<String, String> map, Continuation<? super ResponseApi<e0, y<e0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16594(str, obj, map, null), continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object genericGet$default(GenericController genericController, String str, Map map, Map map2, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            map = r0.i();
        }
        if ((i11 & 4) != 0) {
            map2 = r0.i();
        }
        return genericController.genericGet(str, map, map2, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object genericPatch$default(GenericController genericController, String str, Object obj, Map map, Continuation continuation, int i11, Object obj2) {
        if ((i11 & 4) != 0) {
            map = r0.i();
        }
        return genericController.genericPatch(str, obj, (Map<String, String>) map, (Continuation<? super ResponseApi<e0, y<e0>>>) continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object genericPost$default(GenericController genericController, String str, Object obj, Map map, Continuation continuation, int i11, Object obj2) {
        if ((i11 & 4) != 0) {
            map = r0.i();
        }
        return genericController.genericPost(str, obj, (Map<String, String>) map, (Continuation<? super ResponseApi<e0, y<e0>>>) continuation);
    }
}
