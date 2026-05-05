package sb0;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import yd0.DeliveryPromiseUiModel;

/* JADX INFO: compiled from: CheckoutViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0007\u0005\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lsb0/w7;", "", "<init>", "()V", "", "a", "()Z", "c", "b", "Lsb0/w7$a;", "Lsb0/w7$b;", "Lsb0/w7$c;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class w7 {

    /* JADX INFO: compiled from: CheckoutViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lsb0/w7$b;", "Lsb0/w7;", "<init>", "()V", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b extends w7 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f68718a = new b();

        private b() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: sb0.w7$c, reason: from toString */
    /* JADX INFO: compiled from: CheckoutViewModel.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\u0007\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lsb0/w7$c;", "Lsb0/w7;", "", "Lyd0/t;", "deliveryPromises", "<init>", "(Ljava/util/List;)V", "b", "(Ljava/util/List;)Lsb0/w7$c;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "c", "()Ljava/util/List;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class Promised extends w7 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final List<DeliveryPromiseUiModel> deliveryPromises;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Promised(List<DeliveryPromiseUiModel> deliveryPromises) {
            super(null);
            kotlin.jvm.internal.s.i(deliveryPromises, "deliveryPromises");
            this.deliveryPromises = deliveryPromises;
        }

        public final Promised b(List<DeliveryPromiseUiModel> deliveryPromises) {
            kotlin.jvm.internal.s.i(deliveryPromises, "deliveryPromises");
            return new Promised(deliveryPromises);
        }

        public final List<DeliveryPromiseUiModel> c() {
            return this.deliveryPromises;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Promised) && kotlin.jvm.internal.s.e(this.deliveryPromises, ((Promised) other).deliveryPromises);
        }

        public int hashCode() {
            return this.deliveryPromises.hashCode();
        }

        public String toString() {
            return "Promised(deliveryPromises=" + this.deliveryPromises + ")";
        }
    }

    public /* synthetic */ w7(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final boolean a() {
        return (this instanceof Promised) || (this instanceof Fallback);
    }

    private w7() {
    }

    /* JADX INFO: renamed from: sb0.w7$a, reason: from toString */
    /* JADX INFO: compiled from: CheckoutViewModel.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\n\"\u0004\b\u001a\u0010\u001bR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u0017\u0010\n\"\u0004\b\u001c\u0010\u001b¨\u0006\u001d"}, d2 = {"Lsb0/w7$a;", "Lsb0/w7;", "Lyd0/t;", "promise", "", "minDays", "maxDays", "<init>", "(Lyd0/t;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lyd0/t;", "d", "()Lyd0/t;", "b", "Ljava/lang/String;", "c", "f", "(Ljava/lang/String;)V", "e", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class Fallback extends w7 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final DeliveryPromiseUiModel promise;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private String minDays;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private String maxDays;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Fallback(DeliveryPromiseUiModel promise, String str, String str2) {
            super(null);
            kotlin.jvm.internal.s.i(promise, "promise");
            this.promise = promise;
            this.minDays = str;
            this.maxDays = str2;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getMaxDays() {
            return this.maxDays;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getMinDays() {
            return this.minDays;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final DeliveryPromiseUiModel getPromise() {
            return this.promise;
        }

        public final void e(String str) {
            this.maxDays = str;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Fallback)) {
                return false;
            }
            Fallback fallback = (Fallback) other;
            return kotlin.jvm.internal.s.e(this.promise, fallback.promise) && kotlin.jvm.internal.s.e(this.minDays, fallback.minDays) && kotlin.jvm.internal.s.e(this.maxDays, fallback.maxDays);
        }

        public final void f(String str) {
            this.minDays = str;
        }

        public int hashCode() {
            int iHashCode = this.promise.hashCode() * 31;
            String str = this.minDays;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.maxDays;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "Fallback(promise=" + this.promise + ", minDays=" + this.minDays + ", maxDays=" + this.maxDays + ")";
        }

        public /* synthetic */ Fallback(DeliveryPromiseUiModel deliveryPromiseUiModel, String str, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(deliveryPromiseUiModel, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : str2);
        }
    }
}
