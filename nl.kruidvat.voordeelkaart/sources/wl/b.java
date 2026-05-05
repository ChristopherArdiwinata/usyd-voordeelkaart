package wl;

import com.adyen.checkout.core.Environment;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: UPIIntentItem.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\b\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0000H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0000H&¢\u0006\u0004\b\b\u0010\u0007J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0000H&¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\u0082\u0001\u0002\u000e\u000f¨\u0006\u0010"}, d2 = {"Lwl/b;", "", "<init>", "()V", "newItem", "", "b", "(Lwl/b;)Z", "a", "c", "(Lwl/b;)Ljava/lang/Object;", "d", "()Z", "isSelected", "Lwl/b$a;", "Lwl/b$b;", "upi_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class b {

    /* JADX INFO: renamed from: wl.b$a, reason: from toString */
    /* JADX INFO: compiled from: UPIIntentItem.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0006\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lwl/b$a;", "Lwl/b;", "", "isSelected", "<init>", "(Z)V", "newItem", "b", "(Lwl/b;)Z", "a", "", "e", "(Lwl/b;)Ljava/lang/Void;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "d", "()Z", "upi_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class GenericApp extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean isSelected;

        public GenericApp(boolean z11) {
            super(null);
            this.isSelected = z11;
        }

        @Override // wl.b
        public boolean a(b newItem) {
            s.i(newItem, "newItem");
            return (newItem instanceof GenericApp) && s.e(this, newItem);
        }

        @Override // wl.b
        public boolean b(b newItem) {
            s.i(newItem, "newItem");
            return newItem instanceof GenericApp;
        }

        @Override // wl.b
        /* JADX INFO: renamed from: d, reason: from getter */
        public boolean getIsSelected() {
            return this.isSelected;
        }

        @Override // wl.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Void c(b newItem) {
            s.i(newItem, "newItem");
            return null;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GenericApp) && this.isSelected == ((GenericApp) other).isSelected;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isSelected);
        }

        public String toString() {
            return "GenericApp(isSelected=" + this.isSelected + ")";
        }
    }

    /* JADX INFO: renamed from: wl.b$b, reason: collision with other inner class name and from toString */
    /* JADX INFO: compiled from: UPIIntentItem.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000b\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001b\u001a\u0004\b\u001c\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u001b\u001a\u0004\b\u001d\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$¨\u0006%"}, d2 = {"Lwl/b$b;", "Lwl/b;", "", "id", "name", "Lcom/adyen/checkout/core/Environment;", "environment", "", "isSelected", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/adyen/checkout/core/Environment;Z)V", "newItem", "b", "(Lwl/b;)Z", "a", "", "e", "(Lwl/b;)Ljava/lang/Void;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "g", "h", "c", "Lcom/adyen/checkout/core/Environment;", "f", "()Lcom/adyen/checkout/core/Environment;", "d", "Z", "()Z", "upi_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class PaymentApp extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String id;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final String name;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final Environment environment;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean isSelected;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PaymentApp(String id2, String name, Environment environment, boolean z11) {
            super(null);
            s.i(id2, "id");
            s.i(name, "name");
            s.i(environment, "environment");
            this.id = id2;
            this.name = name;
            this.environment = environment;
            this.isSelected = z11;
        }

        @Override // wl.b
        public boolean a(b newItem) {
            s.i(newItem, "newItem");
            return (newItem instanceof PaymentApp) && s.e(this, newItem);
        }

        @Override // wl.b
        public boolean b(b newItem) {
            s.i(newItem, "newItem");
            return (newItem instanceof PaymentApp) && s.e(this.id, ((PaymentApp) newItem).id);
        }

        @Override // wl.b
        /* JADX INFO: renamed from: d, reason: from getter */
        public boolean getIsSelected() {
            return this.isSelected;
        }

        @Override // wl.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Void c(b newItem) {
            s.i(newItem, "newItem");
            return null;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PaymentApp)) {
                return false;
            }
            PaymentApp paymentApp = (PaymentApp) other;
            return s.e(this.id, paymentApp.id) && s.e(this.name, paymentApp.name) && s.e(this.environment, paymentApp.environment) && this.isSelected == paymentApp.isSelected;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final Environment getEnvironment() {
            return this.environment;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getName() {
            return this.name;
        }

        public int hashCode() {
            return (((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.environment.hashCode()) * 31) + Boolean.hashCode(this.isSelected);
        }

        public String toString() {
            return "PaymentApp(id=" + this.id + ", name=" + this.name + ", environment=" + this.environment + ", isSelected=" + this.isSelected + ")";
        }
    }

    public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract boolean a(b newItem);

    public abstract boolean b(b newItem);

    public abstract Object c(b newItem);

    /* JADX INFO: renamed from: d */
    public abstract boolean getIsSelected();

    private b() {
    }
}
