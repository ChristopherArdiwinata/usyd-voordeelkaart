package kotlin;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.user.Child;
import com.ovolab.asw.consumer2.network.model.user.PersonalInformation;
import com.ovolab.asw.consumer2.network.model.user.User;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: ca0.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: UserExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/user/User;", "", "a", "(Lcom/ovolab/asw/consumer2/network/model/user/User;)Z", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1441v {
    public static final boolean a(User user) {
        PersonalInformation personalInformation;
        PersonalInformation personalInformation2;
        Child[] children = (user == null || (personalInformation2 = user.getPersonalInformation()) == null) ? null : personalInformation2.getChildren();
        if (children == null || children.length == 0) {
            return (user == null || (personalInformation = user.getPersonalInformation()) == null) ? false : s.e(personalInformation.getPregnant(), Boolean.TRUE);
        }
        return true;
    }
}
