package bd0;

import android.os.Bundle;
import android.os.Parcelable;
import com.adyen.threeds2.R;
import java.io.Serializable;
import kotlin.InterfaceC1887w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import nl.kruidvat.customer.app.model.Shop4NopType;

/* JADX INFO: renamed from: bd0.p, reason: from toString */
/* JADX INFO: compiled from: Shop4NopFragmentArgs.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0015"}, d2 = {"Lbd0/p;", "Le9/w;", "Lnl/kruidvat/customer/app/model/Shop4NopType;", "initialShop4NopType", "<init>", "(Lnl/kruidvat/customer/app/model/Shop4NopType;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lnl/kruidvat/customer/app/model/Shop4NopType;", "()Lnl/kruidvat/customer/app/model/Shop4NopType;", "b", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class Shop4NopFragmentArgs implements InterfaceC1887w {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Shop4NopType initialShop4NopType;

    /* JADX INFO: renamed from: bd0.p$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Shop4NopFragmentArgs.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lbd0/p$a;", "", "<init>", "()V", "Landroid/os/Bundle;", "bundle", "Lbd0/p;", "a", "(Landroid/os/Bundle;)Lbd0/p;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Shop4NopFragmentArgs a(Bundle bundle) {
            kotlin.jvm.internal.s.i(bundle, "bundle");
            bundle.setClassLoader(Shop4NopFragmentArgs.class.getClassLoader());
            if (!bundle.containsKey("initialShop4NopType")) {
                throw new IllegalArgumentException("Required argument \"initialShop4NopType\" is missing and does not have an android:defaultValue");
            }
            if (Parcelable.class.isAssignableFrom(Shop4NopType.class) || Serializable.class.isAssignableFrom(Shop4NopType.class)) {
                Shop4NopType shop4NopType = (Shop4NopType) bundle.get("initialShop4NopType");
                if (shop4NopType != null) {
                    return new Shop4NopFragmentArgs(shop4NopType);
                }
                throw new IllegalArgumentException("Argument \"initialShop4NopType\" is marked as non-null but was passed a null value.");
            }
            throw new UnsupportedOperationException(Shop4NopType.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
        }

        private Companion() {
        }
    }

    public Shop4NopFragmentArgs(Shop4NopType initialShop4NopType) {
        kotlin.jvm.internal.s.i(initialShop4NopType, "initialShop4NopType");
        this.initialShop4NopType = initialShop4NopType;
    }

    public static final Shop4NopFragmentArgs fromBundle(Bundle bundle) {
        return INSTANCE.a(bundle);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Shop4NopType getInitialShop4NopType() {
        return this.initialShop4NopType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Shop4NopFragmentArgs) && this.initialShop4NopType == ((Shop4NopFragmentArgs) other).initialShop4NopType;
    }

    public int hashCode() {
        return this.initialShop4NopType.hashCode();
    }

    public String toString() {
        return "Shop4NopFragmentArgs(initialShop4NopType=" + this.initialShop4NopType + ")";
    }
}
