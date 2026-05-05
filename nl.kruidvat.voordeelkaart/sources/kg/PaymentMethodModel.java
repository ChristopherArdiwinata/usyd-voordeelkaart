package kg;

import com.adyen.checkout.core.Environment;
import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: renamed from: kg.n, reason: from toString */
/* JADX INFO: compiled from: PaymentMethodModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0080\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0012J\u001a\u0010\u0018\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001a\u001a\u0004\b\u001b\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u0014R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u001f\u0010$R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001b\u0010%\u001a\u0004\b!\u0010&R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b \u0010'\u001a\u0004\b\u001c\u0010(¨\u0006)"}, d2 = {"Lkg/n;", "Lkg/m;", "", "index", "", "type", "name", "icon", "", "drawIconBorder", "Lcom/adyen/checkout/core/Environment;", "environment", "", "Lpl/i;", "brandList", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/adyen/checkout/core/Environment;Ljava/util/List;)V", "a", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "I", "f", "b", "Ljava/lang/String;", "h", "c", "g", "d", "e", "Z", "()Z", "Lcom/adyen/checkout/core/Environment;", "()Lcom/adyen/checkout/core/Environment;", "Ljava/util/List;", "()Ljava/util/List;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class PaymentMethodModel implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final int index;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String type;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final String name;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final String icon;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean drawIconBorder;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final Environment environment;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<pl.i> brandList;

    /* JADX WARN: Multi-variable type inference failed */
    public PaymentMethodModel(int i11, String type, String name, String icon, boolean z11, Environment environment, List<? extends pl.i> brandList) {
        kotlin.jvm.internal.s.i(type, "type");
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(icon, "icon");
        kotlin.jvm.internal.s.i(environment, "environment");
        kotlin.jvm.internal.s.i(brandList, "brandList");
        this.index = i11;
        this.type = type;
        this.name = name;
        this.icon = icon;
        this.drawIconBorder = z11;
        this.environment = environment;
        this.brandList = brandList;
    }

    @Override // kg.m
    public int a() {
        return 3;
    }

    public final List<pl.i> b() {
        return this.brandList;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getDrawIconBorder() {
        return this.drawIconBorder;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Environment getEnvironment() {
        return this.environment;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentMethodModel)) {
            return false;
        }
        PaymentMethodModel paymentMethodModel = (PaymentMethodModel) other;
        return this.index == paymentMethodModel.index && kotlin.jvm.internal.s.e(this.type, paymentMethodModel.type) && kotlin.jvm.internal.s.e(this.name, paymentMethodModel.name) && kotlin.jvm.internal.s.e(this.icon, paymentMethodModel.icon) && this.drawIconBorder == paymentMethodModel.drawIconBorder && kotlin.jvm.internal.s.e(this.environment, paymentMethodModel.environment) && kotlin.jvm.internal.s.e(this.brandList, paymentMethodModel.brandList);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.index) * 31) + this.type.hashCode()) * 31) + this.name.hashCode()) * 31) + this.icon.hashCode()) * 31) + Boolean.hashCode(this.drawIconBorder)) * 31) + this.environment.hashCode()) * 31) + this.brandList.hashCode();
    }

    public String toString() {
        return "PaymentMethodModel(index=" + this.index + ", type=" + this.type + ", name=" + this.name + ", icon=" + this.icon + ", drawIconBorder=" + this.drawIconBorder + ", environment=" + this.environment + ", brandList=" + this.brandList + ")";
    }
}
