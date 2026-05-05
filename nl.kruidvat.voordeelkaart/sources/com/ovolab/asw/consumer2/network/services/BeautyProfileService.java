package com.ovolab.asw.consumer2.network.services;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.beautyProfile.BeautyProfileInformation;
import gk0.y;
import jk0.a;
import jk0.f;
import jk0.k;
import jk0.n;
import jk0.s;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;

/* JADX INFO: compiled from: BeautyProfileService.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J*\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\b\u001a\u00020\u0005H§@¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/ovolab/asw/consumer2/network/services/BeautyProfileService;", "", "", "userId", "Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/BeautyProfileInformation;", "getBeautyProfileInformation", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fieldsBody", "Ll30/j0;", "updateBeautyProfileInformation", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/beautyProfile/BeautyProfileInformation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface BeautyProfileService {
    @f("users/{userId}/beautyinfo")
    @k({"Content-Type: application/json"})
    Object getBeautyProfileInformation(@s("userId") String str, Continuation<? super y<BeautyProfileInformation>> continuation);

    @n("users/{userId}/beautyinfo")
    @k({"Content-Type: application/json"})
    Object updateBeautyProfileInformation(@s("userId") String str, @a BeautyProfileInformation beautyProfileInformation, Continuation<? super y<j0>> continuation);
}
