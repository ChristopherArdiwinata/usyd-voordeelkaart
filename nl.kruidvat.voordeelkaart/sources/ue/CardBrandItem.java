package ue;

import com.adyen.checkout.core.Environment;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import sf.CardBrand;

/* JADX INFO: renamed from: ue.c, reason: from toString */
/* JADX INFO: compiled from: CardBrandItem.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u0017\u0010\u001e¨\u0006\u001f"}, d2 = {"Lue/c;", "", "", "name", "Lsf/c;", "brand", "", "isSelected", "Lcom/adyen/checkout/core/Environment;", "environment", "<init>", "(Ljava/lang/String;Lsf/c;ZLcom/adyen/checkout/core/Environment;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", "Lsf/c;", "()Lsf/c;", "Z", "d", "()Z", "Lcom/adyen/checkout/core/Environment;", "()Lcom/adyen/checkout/core/Environment;", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CardBrandItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String name;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final CardBrand brand;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isSelected;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final Environment environment;

    public CardBrandItem(String name, CardBrand brand, boolean z11, Environment environment) {
        s.i(name, "name");
        s.i(brand, "brand");
        s.i(environment, "environment");
        this.name = name;
        this.brand = brand;
        this.isSelected = z11;
        this.environment = environment;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final CardBrand getBrand() {
        return this.brand;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Environment getEnvironment() {
        return this.environment;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardBrandItem)) {
            return false;
        }
        CardBrandItem cardBrandItem = (CardBrandItem) other;
        return s.e(this.name, cardBrandItem.name) && s.e(this.brand, cardBrandItem.brand) && this.isSelected == cardBrandItem.isSelected && s.e(this.environment, cardBrandItem.environment);
    }

    public int hashCode() {
        return (((((this.name.hashCode() * 31) + this.brand.hashCode()) * 31) + Boolean.hashCode(this.isSelected)) * 31) + this.environment.hashCode();
    }

    public String toString() {
        return "CardBrandItem(name=" + this.name + ", brand=" + this.brand + ", isSelected=" + this.isSelected + ", environment=" + this.environment + ")";
    }
}
