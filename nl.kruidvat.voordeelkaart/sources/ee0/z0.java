package ee0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.user.UserOffer;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import uc0.MyKvUserPersonalOffer;

/* JADX INFO: compiled from: UserOfferUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001d\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"", "Lcom/ovolab/asw/consumer2/network/model/user/UserOffer$Category;", "a", "(Ljava/util/List;)Ljava/util/List;", "Luc0/k1;", "", "b", "(Luc0/k1;)Z", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class z0 {
    public static final List<UserOffer.Category> a(List<UserOffer.Category> list) {
        Date date;
        kotlin.jvm.internal.s.i(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-d'T'HH:mm:ss+SSSS", Locale.getDefault());
            String validTo = ((UserOffer.Category) obj).getValidTo();
            if (validTo == null || (date = simpleDateFormat.parse(validTo)) == null) {
                date = new Date();
            }
            if (date.getTime() > new Date(System.currentTimeMillis()).getTime()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final boolean b(MyKvUserPersonalOffer myKvUserPersonalOffer) {
        kotlin.jvm.internal.s.i(myKvUserPersonalOffer, "<this>");
        List<UserOffer.Category> listF = myKvUserPersonalOffer.f();
        return !(listF == null || listF.isEmpty());
    }
}
