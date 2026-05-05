package com.ovolab.asw.consumer2.network.network.controller;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.postOffice.PostOffices;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt;
import com.ovolab.asw.consumer2.network.services.FieldsRequested;
import com.ovolab.asw.consumer2.network.services.PostOfficeService;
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

/* JADX INFO: compiled from: PostOfficeController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005Jr\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00130\u00112\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/controller/PostOfficeController;", "", "Lcom/ovolab/asw/consumer2/network/services/PostOfficeService;", "service", "<init>", "(Lcom/ovolab/asw/consumer2/network/services/PostOfficeService;)V", "", "pageSize", "", "searchType", "postalCode", "", "latitude", "longitude", "city", "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "fields", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/postOffice/PostOffices;", "Lgk0/y;", "getPostOffices", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/services/PostOfficeService;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class PostOfficeController {
    private final PostOfficeService service;

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.PostOfficeController$getPostOffices$2, reason: invalid class name */
    /* JADX INFO: compiled from: PostOfficeController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.PostOfficeController$getPostOffices$2", f = "PostOfficeController.kt", l = {21}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/postOffice/PostOffices;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass2 extends m implements l<Continuation<? super y<PostOffices>>, Object> {
        final /* synthetic */ String $city;
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ Double $latitude;
        final /* synthetic */ Double $longitude;
        final /* synthetic */ int $pageSize;
        final /* synthetic */ String $postalCode;
        final /* synthetic */ String $searchType;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(int i11, String str, String str2, FieldsRequested fieldsRequested, Double d11, Double d12, String str3, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$pageSize = i11;
            this.$searchType = str;
            this.$postalCode = str2;
            this.$fields = fieldsRequested;
            this.$latitude = d11;
            this.$longitude = d12;
            this.$city = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return PostOfficeController.this.new AnonymousClass2(this.$pageSize, this.$searchType, this.$postalCode, this.$fields, this.$latitude, this.$longitude, this.$city, continuation);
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
            PostOfficeService postOfficeService = PostOfficeController.this.service;
            int i12 = this.$pageSize;
            String str = this.$searchType;
            String str2 = this.$postalCode;
            FieldsRequested fieldsRequested = this.$fields;
            Double d11 = this.$latitude;
            Double d12 = this.$longitude;
            String str3 = this.$city;
            this.label = 1;
            Object postOffices = postOfficeService.getPostOffices(i12, str, str2, fieldsRequested, d11, d12, str3, this);
            return postOffices == objF ? objF : postOffices;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<PostOffices>> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    public PostOfficeController(PostOfficeService service) {
        s.i(service, "service");
        this.service = service;
    }

    public static /* synthetic */ Object getPostOffices$default(PostOfficeController postOfficeController, int i11, String str, String str2, Double d11, Double d12, String str3, FieldsRequested fieldsRequested, Continuation continuation, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 100000;
        }
        if ((i12 & 2) != 0) {
            str = "post-office";
        }
        if ((i12 & 4) != 0) {
            str2 = null;
        }
        if ((i12 & 8) != 0) {
            d11 = null;
        }
        if ((i12 & 16) != 0) {
            d12 = null;
        }
        if ((i12 & 32) != 0) {
            str3 = null;
        }
        if ((i12 & 64) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        FieldsRequested fieldsRequested2 = fieldsRequested;
        return postOfficeController.getPostOffices(i11, str, str2, d11, d12, str3, fieldsRequested2, continuation);
    }

    public final Object getPostOffices(int i11, String str, String str2, Double d11, Double d12, String str3, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<PostOffices, y<PostOffices>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass2(i11, str, str2, fieldsRequested, d11, d12, str3, null), continuation);
    }
}
