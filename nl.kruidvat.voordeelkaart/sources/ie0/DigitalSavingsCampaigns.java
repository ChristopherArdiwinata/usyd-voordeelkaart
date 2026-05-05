package ie0;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: ie0.r, reason: from toString */
/* JADX INFO: compiled from: DigitalSavingsUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0082\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\"\u0010\u0007\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lie0/r;", "", "", "Lie0/q;", "campaigns", "<init>", "(Ljava/util/List;)V", "a", "(Ljava/util/List;)Lie0/r;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "b", "()Ljava/util/List;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final /* data */ class DigitalSavingsCampaigns {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<DigitalSavingsCampaign> campaigns;

    /* JADX WARN: Multi-variable type inference failed */
    public DigitalSavingsCampaigns() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final DigitalSavingsCampaigns a(List<DigitalSavingsCampaign> campaigns) {
        return new DigitalSavingsCampaigns(campaigns);
    }

    public final List<DigitalSavingsCampaign> b() {
        return this.campaigns;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DigitalSavingsCampaigns) && kotlin.jvm.internal.s.e(this.campaigns, ((DigitalSavingsCampaigns) other).campaigns);
    }

    public int hashCode() {
        List<DigitalSavingsCampaign> list = this.campaigns;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "DigitalSavingsCampaigns(campaigns=" + this.campaigns + ")";
    }

    public DigitalSavingsCampaigns(List<DigitalSavingsCampaign> list) {
        this.campaigns = list;
    }

    public /* synthetic */ DigitalSavingsCampaigns(List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : list);
    }
}
