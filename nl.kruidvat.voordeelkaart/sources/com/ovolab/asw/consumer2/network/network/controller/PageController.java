package com.ovolab.asw.consumer2.network.network.controller;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.page.PageAdapted;
import com.ovolab.asw.consumer2.network.model.page.PageType;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt;
import com.ovolab.asw.consumer2.network.services.FieldsRequested;
import com.ovolab.asw.consumer2.network.services.PageService;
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

/* JADX INFO: compiled from: PageController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\n0\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u000b\u0010\fJ4\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\n0\b2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u000f\u0010\u0010JP\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\n0\b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u000f\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/controller/PageController;", "", "Lcom/ovolab/asw/consumer2/network/services/PageService;", "service", "<init>", "(Lcom/ovolab/asw/consumer2/network/services/PageService;)V", "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "fields", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/page/PageAdapted;", "Lgk0/y;", "getHomePage", "(Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "pageId", "getPage", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "code", "pageLabelOrId", "Lcom/ovolab/asw/consumer2/network/model/page/PageType;", "pageType", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/page/PageType;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/services/PageService;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class PageController {
    private final PageService service;

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.PageController$getHomePage$2, reason: invalid class name */
    /* JADX INFO: compiled from: PageController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.PageController$getHomePage$2", f = "PageController.kt", l = {18}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/page/PageAdapted;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass2 extends m implements l<Continuation<? super y<PageAdapted>>, Object> {
        final /* synthetic */ FieldsRequested $fields;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(FieldsRequested fieldsRequested, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$fields = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return PageController.this.new AnonymousClass2(this.$fields, continuation);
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
            PageService pageService = PageController.this.service;
            FieldsRequested fieldsRequested = this.$fields;
            this.label = 1;
            Object homePage = pageService.getHomePage(fieldsRequested, this);
            return homePage == objF ? objF : homePage;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<PageAdapted>> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.PageController$getPage$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.PageController$getPage$2", f = "PageController.kt", l = {27}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/page/PageAdapted;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16932 extends m implements l<Continuation<? super y<PageAdapted>>, Object> {
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ String $pageId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16932(String str, FieldsRequested fieldsRequested, Continuation<? super C16932> continuation) {
            super(1, continuation);
            this.$pageId = str;
            this.$fields = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return PageController.this.new C16932(this.$pageId, this.$fields, continuation);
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
            PageService pageService = PageController.this.service;
            String str = this.$pageId;
            FieldsRequested fieldsRequested = this.$fields;
            this.label = 1;
            Object page = pageService.getPage(str, fieldsRequested, this);
            return page == objF ? objF : page;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<PageAdapted>> continuation) {
            return ((C16932) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.PageController$getPage$4, reason: invalid class name */
    /* JADX INFO: compiled from: PageController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.PageController$getPage$4", f = "PageController.kt", l = {38}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/page/PageAdapted;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass4 extends m implements l<Continuation<? super y<PageAdapted>>, Object> {
        final /* synthetic */ String $code;
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ String $pageLabelOrId;
        final /* synthetic */ PageType $pageType;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(String str, String str2, PageType pageType, FieldsRequested fieldsRequested, Continuation<? super AnonymousClass4> continuation) {
            super(1, continuation);
            this.$code = str;
            this.$pageLabelOrId = str2;
            this.$pageType = pageType;
            this.$fields = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return PageController.this.new AnonymousClass4(this.$code, this.$pageLabelOrId, this.$pageType, this.$fields, continuation);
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
            PageService pageService = PageController.this.service;
            String str = this.$code;
            String str2 = this.$pageLabelOrId;
            PageType pageType = this.$pageType;
            String value = pageType != null ? pageType.getValue() : null;
            FieldsRequested fieldsRequested = this.$fields;
            this.label = 1;
            Object page = pageService.getPage(str, str2, value, fieldsRequested, this);
            return page == objF ? objF : page;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<PageAdapted>> continuation) {
            return ((AnonymousClass4) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    public PageController(PageService service) {
        s.i(service, "service");
        this.service = service;
    }

    public static /* synthetic */ Object getHomePage$default(PageController pageController, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        return pageController.getHomePage(fieldsRequested, continuation);
    }

    public static /* synthetic */ Object getPage$default(PageController pageController, String str, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        return pageController.getPage(str, fieldsRequested, continuation);
    }

    public final Object getHomePage(FieldsRequested fieldsRequested, Continuation<? super ResponseApi<PageAdapted, y<PageAdapted>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass2(fieldsRequested, null), continuation);
    }

    public final Object getPage(String str, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<PageAdapted, y<PageAdapted>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16932(str, fieldsRequested, null), continuation);
    }

    public final Object getPage(String str, String str2, PageType pageType, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<PageAdapted, y<PageAdapted>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass4(str, str2, pageType, fieldsRequested, null), continuation);
    }

    public static /* synthetic */ Object getPage$default(PageController pageController, String str, String str2, PageType pageType, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        if ((i11 & 4) != 0) {
            pageType = null;
        }
        if ((i11 & 8) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        return pageController.getPage(str, str2, pageType, fieldsRequested, continuation);
    }
}
