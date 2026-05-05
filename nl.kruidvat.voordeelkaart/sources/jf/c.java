package jf;

import com.adyen.checkout.components.core.internal.data.model.AnalyticsTrackError;
import com.adyen.checkout.components.core.internal.data.model.AnalyticsTrackInfo;
import com.adyen.checkout.components.core.internal.data.model.AnalyticsTrackLog;
import com.adyen.checkout.components.core.internal.data.model.AnalyticsTrackRequest;
import com.adyen.threeds2.R;
import ff.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: AnalyticsTrackRequestProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ:\u0010\u0015\u001a\u00020\u00142\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u0010H\u0086\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Ljf/c;", "", "<init>", "()V", "Lff/a$b;", "Lcom/adyen/checkout/components/core/internal/data/model/AnalyticsTrackInfo;", "c", "(Lff/a$b;)Lcom/adyen/checkout/components/core/internal/data/model/AnalyticsTrackInfo;", "Lff/a$c;", "Lcom/adyen/checkout/components/core/internal/data/model/AnalyticsTrackLog;", "d", "(Lff/a$c;)Lcom/adyen/checkout/components/core/internal/data/model/AnalyticsTrackLog;", "Lff/a$a;", "Lcom/adyen/checkout/components/core/internal/data/model/AnalyticsTrackError;", "b", "(Lff/a$a;)Lcom/adyen/checkout/components/core/internal/data/model/AnalyticsTrackError;", "", "infoList", "logList", "errorList", "Lcom/adyen/checkout/components/core/internal/data/model/AnalyticsTrackRequest;", "a", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)Lcom/adyen/checkout/components/core/internal/data/model/AnalyticsTrackRequest;", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {
    private final AnalyticsTrackError b(a.Error error) {
        String id2 = error.getId();
        Long lValueOf = Long.valueOf(error.getTimestamp());
        String component = error.getComponent();
        a.Error.EnumC0415a errorType = error.getErrorType();
        return new AnalyticsTrackError(id2, lValueOf, component, errorType != null ? errorType.getValue() : null, error.getCode(), error.getTarget(), error.getMessage());
    }

    private final AnalyticsTrackInfo c(a.Info info) {
        String id2 = info.getId();
        Long lValueOf = Long.valueOf(info.getTimestamp());
        String component = info.getComponent();
        a.Info.EnumC0416a type = info.getType();
        return new AnalyticsTrackInfo(id2, lValueOf, component, type != null ? type.getValue() : null, info.getTarget(), info.getIsStoredPaymentMethod(), info.getBrand(), info.getIssuer(), info.getValidationErrorCode(), info.getValidationErrorMessage(), info.d());
    }

    private final AnalyticsTrackLog d(a.Log log) {
        String id2 = log.getId();
        long timestamp = log.getTimestamp();
        String component = log.getComponent();
        a.Log.EnumC0417a type = log.getType();
        String value = type != null ? type.getValue() : null;
        String subType = log.getSubType();
        String target = log.getTarget();
        String message = log.getMessage();
        return new AnalyticsTrackLog(id2, Long.valueOf(timestamp), component, value, subType, log.getResult(), target, message);
    }

    public final AnalyticsTrackRequest a(List<a.Info> infoList, List<a.Log> logList, List<a.Error> errorList) {
        s.i(infoList, "infoList");
        s.i(logList, "logList");
        s.i(errorList, "errorList");
        String strA = ff.e.f30293a.a();
        ArrayList arrayList = new ArrayList(u.y(infoList, 10));
        Iterator<T> it = infoList.iterator();
        while (it.hasNext()) {
            arrayList.add(c((a.Info) it.next()));
        }
        ArrayList arrayList2 = new ArrayList(u.y(logList, 10));
        Iterator<T> it2 = logList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(d((a.Log) it2.next()));
        }
        ArrayList arrayList3 = new ArrayList(u.y(errorList, 10));
        Iterator<T> it3 = errorList.iterator();
        while (it3.hasNext()) {
            arrayList3.add(b((a.Error) it3.next()));
        }
        return new AnalyticsTrackRequest("android", strA, arrayList, arrayList2, arrayList3);
    }
}
