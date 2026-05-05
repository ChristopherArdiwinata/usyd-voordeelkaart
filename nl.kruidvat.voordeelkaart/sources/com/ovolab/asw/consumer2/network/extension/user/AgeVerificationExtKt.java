package com.ovolab.asw.consumer2.network.extension.user;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.user.AgeVerificationDetail;
import com.ovolab.asw.consumer2.network.model.user.User;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: AgeVerificationExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002\u001a\f\u0010\u0003\u001a\u00020\u0001*\u0004\u0018\u00010\u0002\u001a\n\u0010\u0004\u001a\u00020\u0001*\u00020\u0005\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0005¨\u0006\u0006"}, d2 = {"isAgeVerified", "", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "isAgeVerificationBlocked", "isBlocked", "Lcom/ovolab/asw/consumer2/network/model/user/AgeVerificationDetail;", "network_appRelease"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class AgeVerificationExtKt {
    public static final boolean isAgeVerificationBlocked(User user) {
        AgeVerificationDetail ageVerificationDetails;
        return (user == null || (ageVerificationDetails = user.getAgeVerificationDetails()) == null || !isBlocked(ageVerificationDetails)) ? false : true;
    }

    public static final boolean isAgeVerified(User user) {
        AgeVerificationDetail ageVerificationDetails;
        return (user == null || (ageVerificationDetails = user.getAgeVerificationDetails()) == null || !isAgeVerified(ageVerificationDetails)) ? false : true;
    }

    public static final boolean isBlocked(AgeVerificationDetail ageVerificationDetail) {
        s.i(ageVerificationDetail, "<this>");
        return s.e(ageVerificationDetail.getBlocked(), Boolean.TRUE);
    }

    public static final boolean isAgeVerified(AgeVerificationDetail ageVerificationDetail) {
        s.i(ageVerificationDetail, "<this>");
        return s.e(ageVerificationDetail.getAgeVerified(), Boolean.TRUE);
    }
}
