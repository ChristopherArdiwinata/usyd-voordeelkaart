package ne;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import ne.h;

/* JADX INFO: renamed from: ne.g, reason: from toString */
/* JADX INFO: compiled from: InstallmentConfiguration.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0010J \u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001c\u0010\"R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lne/g;", "Landroid/os/Parcelable;", "Lne/h$c;", "defaultOptions", "", "Lne/h$a;", "cardBasedOptions", "", "showInstallmentAmount", "<init>", "(Lne/h$c;Ljava/util/List;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "a", "Lne/h$c;", "e", "()Lne/h$c;", "b", "Ljava/util/List;", "()Ljava/util/List;", "c", "Z", "f", "()Z", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class InstallmentConfiguration implements Parcelable {
    public static final Parcelable.Creator<InstallmentConfiguration> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final h.DefaultInstallmentOptions defaultOptions;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<h.CardBasedInstallmentOptions> cardBasedOptions;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean showInstallmentAmount;

    /* JADX INFO: renamed from: ne.g$a */
    /* JADX INFO: compiled from: InstallmentConfiguration.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements Parcelable.Creator<InstallmentConfiguration> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InstallmentConfiguration createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            h.DefaultInstallmentOptions defaultInstallmentOptionsCreateFromParcel = parcel.readInt() == 0 ? null : h.DefaultInstallmentOptions.CREATOR.createFromParcel(parcel);
            int i11 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i11);
            for (int i12 = 0; i12 != i11; i12++) {
                arrayList.add(h.CardBasedInstallmentOptions.CREATOR.createFromParcel(parcel));
            }
            return new InstallmentConfiguration(defaultInstallmentOptionsCreateFromParcel, arrayList, parcel.readInt() != 0);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InstallmentConfiguration[] newArray(int i11) {
            return new InstallmentConfiguration[i11];
        }
    }

    public InstallmentConfiguration() {
        this(null, null, false, 7, null);
    }

    public final List<h.CardBasedInstallmentOptions> a() {
        return this.cardBasedOptions;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final h.DefaultInstallmentOptions getDefaultOptions() {
        return this.defaultOptions;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstallmentConfiguration)) {
            return false;
        }
        InstallmentConfiguration installmentConfiguration = (InstallmentConfiguration) other;
        return s.e(this.defaultOptions, installmentConfiguration.defaultOptions) && s.e(this.cardBasedOptions, installmentConfiguration.cardBasedOptions) && this.showInstallmentAmount == installmentConfiguration.showInstallmentAmount;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getShowInstallmentAmount() {
        return this.showInstallmentAmount;
    }

    public int hashCode() {
        h.DefaultInstallmentOptions defaultInstallmentOptions = this.defaultOptions;
        return ((((defaultInstallmentOptions == null ? 0 : defaultInstallmentOptions.hashCode()) * 31) + this.cardBasedOptions.hashCode()) * 31) + Boolean.hashCode(this.showInstallmentAmount);
    }

    public String toString() {
        return "InstallmentConfiguration(defaultOptions=" + this.defaultOptions + ", cardBasedOptions=" + this.cardBasedOptions + ", showInstallmentAmount=" + this.showInstallmentAmount + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        s.i(parcel, "out");
        h.DefaultInstallmentOptions defaultInstallmentOptions = this.defaultOptions;
        if (defaultInstallmentOptions == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            defaultInstallmentOptions.writeToParcel(parcel, flags);
        }
        List<h.CardBasedInstallmentOptions> list = this.cardBasedOptions;
        parcel.writeInt(list.size());
        Iterator<h.CardBasedInstallmentOptions> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(parcel, flags);
        }
        parcel.writeInt(this.showInstallmentAmount ? 1 : 0);
    }

    public InstallmentConfiguration(h.DefaultInstallmentOptions defaultInstallmentOptions, List<h.CardBasedInstallmentOptions> cardBasedOptions, boolean z11) {
        s.i(cardBasedOptions, "cardBasedOptions");
        this.defaultOptions = defaultInstallmentOptions;
        this.cardBasedOptions = cardBasedOptions;
        this.showInstallmentAmount = z11;
        we.j jVar = we.j.f84102a;
        if (!jVar.c(cardBasedOptions)) {
            throw new CheckoutException("Installment Configuration has multiple rules for same card type.", null, 2, null);
        }
        if (!jVar.a(this)) {
            throw new CheckoutException("Installment Configuration contains invalid values for options. Values must be greater than 1.", null, 2, null);
        }
    }

    public /* synthetic */ InstallmentConfiguration(h.DefaultInstallmentOptions defaultInstallmentOptions, List list, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : defaultInstallmentOptions, (i11 & 2) != 0 ? u.n() : list, (i11 & 4) != 0 ? false : z11);
    }
}
