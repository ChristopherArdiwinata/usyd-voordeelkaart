package sb0;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: CheckoutViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lsb0/b7;", "", "<init>", "()V", "a", "b", "Lsb0/b7$a;", "Lsb0/b7$b;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class b7 {

    /* JADX INFO: renamed from: sb0.b7$a, reason: from toString */
    /* JADX INFO: compiled from: CheckoutViewModel.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"Lsb0/b7$a;", "Lsb0/b7;", "", "Lsb0/z6;", "deliverySlots", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class Available extends b7 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final List<DeliverySlotUiModel> deliverySlots;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Available(List<DeliverySlotUiModel> deliverySlots) {
            super(null);
            kotlin.jvm.internal.s.i(deliverySlots, "deliverySlots");
            this.deliverySlots = deliverySlots;
        }

        public final List<DeliverySlotUiModel> a() {
            return this.deliverySlots;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Available) && kotlin.jvm.internal.s.e(this.deliverySlots, ((Available) other).deliverySlots);
        }

        public int hashCode() {
            return this.deliverySlots.hashCode();
        }

        public String toString() {
            return "Available(deliverySlots=" + this.deliverySlots + ")";
        }
    }

    public /* synthetic */ b7(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private b7() {
    }

    /* JADX INFO: renamed from: sb0.b7$b, reason: from toString */
    /* JADX INFO: compiled from: CheckoutViewModel.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\n\"\u0004\b\u0019\u0010\u001aR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0016\u0010\n\"\u0004\b\u001b\u0010\u001a¨\u0006\u001c"}, d2 = {"Lsb0/b7$b;", "Lsb0/b7;", "Lsb0/z6;", "deliverySlot", "", "minDays", "maxDays", "<init>", "(Lsb0/z6;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lsb0/z6;", "()Lsb0/z6;", "b", "Ljava/lang/String;", "c", "e", "(Ljava/lang/String;)V", "d", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class Fallback extends b7 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final DeliverySlotUiModel deliverySlot;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private String minDays;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private String maxDays;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Fallback(DeliverySlotUiModel deliverySlot, String str, String str2) {
            super(null);
            kotlin.jvm.internal.s.i(deliverySlot, "deliverySlot");
            this.deliverySlot = deliverySlot;
            this.minDays = str;
            this.maxDays = str2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final DeliverySlotUiModel getDeliverySlot() {
            return this.deliverySlot;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getMaxDays() {
            return this.maxDays;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getMinDays() {
            return this.minDays;
        }

        public final void d(String str) {
            this.maxDays = str;
        }

        public final void e(String str) {
            this.minDays = str;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Fallback)) {
                return false;
            }
            Fallback fallback = (Fallback) other;
            return kotlin.jvm.internal.s.e(this.deliverySlot, fallback.deliverySlot) && kotlin.jvm.internal.s.e(this.minDays, fallback.minDays) && kotlin.jvm.internal.s.e(this.maxDays, fallback.maxDays);
        }

        public int hashCode() {
            int iHashCode = this.deliverySlot.hashCode() * 31;
            String str = this.minDays;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.maxDays;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "Fallback(deliverySlot=" + this.deliverySlot + ", minDays=" + this.minDays + ", maxDays=" + this.maxDays + ")";
        }

        public /* synthetic */ Fallback(DeliverySlotUiModel deliverySlotUiModel, String str, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(deliverySlotUiModel, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : str2);
        }
    }
}
