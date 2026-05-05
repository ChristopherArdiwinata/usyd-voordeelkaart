package com.ovolab.asw.consumer2.network.network.controller;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.beautyProfile.BeautyProfile;
import com.ovolab.asw.consumer2.network.model.beautyProfile.BeautyProfileInformation;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt;
import com.ovolab.asw.consumer2.network.services.BeautyProfileService;
import gk0.y;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import q30.b;
import z30.l;

/* JADX INFO: compiled from: BeautyProfileController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\n0\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u000b\u0010\fJ:\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\n0\b2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/controller/BeautyProfileController;", "", "Lcom/ovolab/asw/consumer2/network/services/BeautyProfileService;", "service", "<init>", "(Lcom/ovolab/asw/consumer2/network/services/BeautyProfileService;)V", "", "userId", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/BeautyProfileInformation;", "Lgk0/y;", "getBeautyProfileInformation", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/BeautyProfile;", "beautyProfiles", "Ll30/j0;", "updateBeautyProfileInformation", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/services/BeautyProfileService;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class BeautyProfileController {
    private final BeautyProfileService service;

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.BeautyProfileController$getBeautyProfileInformation$2, reason: invalid class name */
    /* JADX INFO: compiled from: BeautyProfileController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.BeautyProfileController$getBeautyProfileInformation$2", f = "BeautyProfileController.kt", l = {16}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/BeautyProfileInformation;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass2 extends m implements l<Continuation<? super y<BeautyProfileInformation>>, Object> {
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$userId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return BeautyProfileController.this.new AnonymousClass2(this.$userId, continuation);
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
            BeautyProfileService beautyProfileService = BeautyProfileController.this.service;
            String str = this.$userId;
            this.label = 1;
            Object beautyProfileInformation = beautyProfileService.getBeautyProfileInformation(str, this);
            return beautyProfileInformation == objF ? objF : beautyProfileInformation;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<BeautyProfileInformation>> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.BeautyProfileController$updateBeautyProfileInformation$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BeautyProfileController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.BeautyProfileController$updateBeautyProfileInformation$2", f = "BeautyProfileController.kt", l = {27}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C14602 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ List<BeautyProfile> $beautyProfiles;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14602(String str, List<BeautyProfile> list, Continuation<? super C14602> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$beautyProfiles = list;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return BeautyProfileController.this.new C14602(this.$userId, this.$beautyProfiles, continuation);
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
            BeautyProfileService beautyProfileService = BeautyProfileController.this.service;
            String str = this.$userId;
            BeautyProfileInformation beautyProfileInformation = new BeautyProfileInformation(this.$beautyProfiles);
            this.label = 1;
            Object objUpdateBeautyProfileInformation = beautyProfileService.updateBeautyProfileInformation(str, beautyProfileInformation, this);
            return objUpdateBeautyProfileInformation == objF ? objF : objUpdateBeautyProfileInformation;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((C14602) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    public BeautyProfileController(BeautyProfileService service) {
        s.i(service, "service");
        this.service = service;
    }

    public static /* synthetic */ Object getBeautyProfileInformation$default(BeautyProfileController beautyProfileController, String str, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        return beautyProfileController.getBeautyProfileInformation(str, continuation);
    }

    public static /* synthetic */ Object updateBeautyProfileInformation$default(BeautyProfileController beautyProfileController, String str, List list, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        return beautyProfileController.updateBeautyProfileInformation(str, list, continuation);
    }

    public final Object getBeautyProfileInformation(String str, Continuation<? super ResponseApi<BeautyProfileInformation, y<BeautyProfileInformation>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass2(str, null), continuation);
    }

    public final Object updateBeautyProfileInformation(String str, List<BeautyProfile> list, Continuation<? super ResponseApi<j0, y<j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C14602(str, list, null), continuation);
    }
}
