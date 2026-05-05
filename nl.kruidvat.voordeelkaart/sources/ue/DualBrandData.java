package ue;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import sf.CardBrand;

/* JADX INFO: renamed from: ue.i, reason: from toString */
/* JADX INFO: compiled from: DualBrandData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u000e\u0010\u0004\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001f\u0010\u0004\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u00038\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u001bR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u0019\u0010\u001d¨\u0006\u001e"}, d2 = {"Lue/i;", "", "Lsf/c;", "Lcom/adyen/checkout/card/CardBrand;", "selectedBrand", "", "Lue/c;", "brandOptions", "", "selectable", "<init>", "(Lsf/c;Ljava/util/List;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lsf/c;", "c", "()Lsf/c;", "b", "Ljava/util/List;", "()Ljava/util/List;", "Z", "()Z", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class DualBrandData {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final CardBrand selectedBrand;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<CardBrandItem> brandOptions;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean selectable;

    public DualBrandData(CardBrand cardBrand, List<CardBrandItem> brandOptions, boolean z11) {
        s.i(brandOptions, "brandOptions");
        this.selectedBrand = cardBrand;
        this.brandOptions = brandOptions;
        this.selectable = z11;
    }

    public final List<CardBrandItem> a() {
        return this.brandOptions;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getSelectable() {
        return this.selectable;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final CardBrand getSelectedBrand() {
        return this.selectedBrand;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DualBrandData)) {
            return false;
        }
        DualBrandData dualBrandData = (DualBrandData) other;
        return s.e(this.selectedBrand, dualBrandData.selectedBrand) && s.e(this.brandOptions, dualBrandData.brandOptions) && this.selectable == dualBrandData.selectable;
    }

    public int hashCode() {
        CardBrand cardBrand = this.selectedBrand;
        return ((((cardBrand == null ? 0 : cardBrand.hashCode()) * 31) + this.brandOptions.hashCode()) * 31) + Boolean.hashCode(this.selectable);
    }

    public String toString() {
        return "DualBrandData(selectedBrand=" + this.selectedBrand + ", brandOptions=" + this.brandOptions + ", selectable=" + this.selectable + ")";
    }
}
