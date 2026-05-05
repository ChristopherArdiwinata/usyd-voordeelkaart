package ie0;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfDigitalSavings;
import com.ovolab.aswgandalf.model.GandalfProductsAdditionalInformation;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: renamed from: ie0.q, reason: from toString */
/* JADX INFO: compiled from: DigitalSavingsUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001c"}, d2 = {"Lie0/q;", "", "", "collectedStamps", "Lcom/ovolab/aswgandalf/model/GandalfDigitalSavings;", "page", "", "Lcom/ovolab/aswgandalf/model/GandalfProductsAdditionalInformation;", "productsInfo", "<init>", "(ILcom/ovolab/aswgandalf/model/GandalfDigitalSavings;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "Lcom/ovolab/aswgandalf/model/GandalfDigitalSavings;", "()Lcom/ovolab/aswgandalf/model/GandalfDigitalSavings;", "c", "Ljava/util/List;", "()Ljava/util/List;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final /* data */ class DigitalSavingsCampaign {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final int collectedStamps;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final GandalfDigitalSavings page;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<GandalfProductsAdditionalInformation> productsInfo;

    public DigitalSavingsCampaign(int i11, GandalfDigitalSavings page, List<GandalfProductsAdditionalInformation> productsInfo) {
        kotlin.jvm.internal.s.i(page, "page");
        kotlin.jvm.internal.s.i(productsInfo, "productsInfo");
        this.collectedStamps = i11;
        this.page = page;
        this.productsInfo = productsInfo;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getCollectedStamps() {
        return this.collectedStamps;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final GandalfDigitalSavings getPage() {
        return this.page;
    }

    public final List<GandalfProductsAdditionalInformation> c() {
        return this.productsInfo;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DigitalSavingsCampaign)) {
            return false;
        }
        DigitalSavingsCampaign digitalSavingsCampaign = (DigitalSavingsCampaign) other;
        return this.collectedStamps == digitalSavingsCampaign.collectedStamps && kotlin.jvm.internal.s.e(this.page, digitalSavingsCampaign.page) && kotlin.jvm.internal.s.e(this.productsInfo, digitalSavingsCampaign.productsInfo);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.collectedStamps) * 31) + this.page.hashCode()) * 31) + this.productsInfo.hashCode();
    }

    public String toString() {
        return "DigitalSavingsCampaign(collectedStamps=" + this.collectedStamps + ", page=" + this.page + ", productsInfo=" + this.productsInfo + ")";
    }
}
