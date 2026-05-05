package lb0;

import android.content.Context;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.store.Time;
import com.ovolab.asw.consumer2.network.model.store.WeekdayOpening;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: lb0.k, reason: from toString */
/* JADX INFO: compiled from: KVOrderDetailUiModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001c\u001a\u0004\b\u001f\u0010\u001e¨\u0006 "}, d2 = {"Llb0/k;", "", "Lcom/ovolab/asw/consumer2/network/model/store/WeekdayOpening;", "openingHours", "", "isCurrent", "isPast", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/store/WeekdayOpening;ZZ)V", "Landroid/content/Context;", "context", "", "d", "(Landroid/content/Context;)Ljava/lang/String;", "a", "(Lcom/ovolab/asw/consumer2/network/model/store/WeekdayOpening;ZZ)Llb0/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/store/WeekdayOpening;", "c", "()Lcom/ovolab/asw/consumer2/network/model/store/WeekdayOpening;", "b", "Z", "e", "()Z", "f", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class KVWeekdayOpeningUiModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final WeekdayOpening openingHours;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isCurrent;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isPast;

    public KVWeekdayOpeningUiModel(WeekdayOpening openingHours, boolean z11, boolean z12) {
        s.i(openingHours, "openingHours");
        this.openingHours = openingHours;
        this.isCurrent = z11;
        this.isPast = z12;
    }

    public static /* synthetic */ KVWeekdayOpeningUiModel b(KVWeekdayOpeningUiModel kVWeekdayOpeningUiModel, WeekdayOpening weekdayOpening, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            weekdayOpening = kVWeekdayOpeningUiModel.openingHours;
        }
        if ((i11 & 2) != 0) {
            z11 = kVWeekdayOpeningUiModel.isCurrent;
        }
        if ((i11 & 4) != 0) {
            z12 = kVWeekdayOpeningUiModel.isPast;
        }
        return kVWeekdayOpeningUiModel.a(weekdayOpening, z11, z12);
    }

    public final KVWeekdayOpeningUiModel a(WeekdayOpening openingHours, boolean isCurrent, boolean isPast) {
        s.i(openingHours, "openingHours");
        return new KVWeekdayOpeningUiModel(openingHours, isCurrent, isPast);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final WeekdayOpening getOpeningHours() {
        return this.openingHours;
    }

    public final String d(Context context) {
        s.i(context, "context");
        Time openingTime = this.openingHours.getOpeningTime();
        String formattedHour = openingTime != null ? openingTime.getFormattedHour() : null;
        Time closingTime = this.openingHours.getClosingTime();
        String formattedHour2 = closingTime != null ? closingTime.getFormattedHour() : null;
        if (formattedHour == null && formattedHour2 == null) {
            String string = context.getString(nl.kruidvat.voordeelkaart.R.string.store_closed);
            s.h(string, "getString(...)");
            return string;
        }
        return formattedHour + " - " + formattedHour2;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getIsCurrent() {
        return this.isCurrent;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KVWeekdayOpeningUiModel)) {
            return false;
        }
        KVWeekdayOpeningUiModel kVWeekdayOpeningUiModel = (KVWeekdayOpeningUiModel) other;
        return s.e(this.openingHours, kVWeekdayOpeningUiModel.openingHours) && this.isCurrent == kVWeekdayOpeningUiModel.isCurrent && this.isPast == kVWeekdayOpeningUiModel.isPast;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getIsPast() {
        return this.isPast;
    }

    public int hashCode() {
        return (((this.openingHours.hashCode() * 31) + Boolean.hashCode(this.isCurrent)) * 31) + Boolean.hashCode(this.isPast);
    }

    public String toString() {
        return "KVWeekdayOpeningUiModel(openingHours=" + this.openingHours + ", isCurrent=" + this.isCurrent + ", isPast=" + this.isPast + ")";
    }

    public /* synthetic */ KVWeekdayOpeningUiModel(WeekdayOpening weekdayOpening, boolean z11, boolean z12, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(weekdayOpening, (i11 & 2) != 0 ? false : z11, (i11 & 4) != 0 ? false : z12);
    }
}
