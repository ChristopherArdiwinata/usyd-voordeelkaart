package kh;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import tr.i;

/* JADX INFO: renamed from: kh.c, reason: from toString */
/* JADX INFO: compiled from: GooglePayOutputData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0080\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0012\u0010\u0018¨\u0006\u0019"}, d2 = {"Lkh/c;", "", "", "isButtonVisible", "isLoading", "Ltr/i;", "paymentData", "<init>", "(ZZLtr/i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "b", "()Z", "c", "Ltr/i;", "()Ltr/i;", "googlepay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GooglePayOutputData {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isButtonVisible;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isLoading;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final i paymentData;

    public GooglePayOutputData(boolean z11, boolean z12, i iVar) {
        this.isButtonVisible = z11;
        this.isLoading = z12;
        this.paymentData = iVar;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final i getPaymentData() {
        return this.paymentData;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsButtonVisible() {
        return this.isButtonVisible;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GooglePayOutputData)) {
            return false;
        }
        GooglePayOutputData googlePayOutputData = (GooglePayOutputData) other;
        return this.isButtonVisible == googlePayOutputData.isButtonVisible && this.isLoading == googlePayOutputData.isLoading && s.e(this.paymentData, googlePayOutputData.paymentData);
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.isButtonVisible) * 31) + Boolean.hashCode(this.isLoading)) * 31;
        i iVar = this.paymentData;
        return iHashCode + (iVar == null ? 0 : iVar.hashCode());
    }

    public String toString() {
        return "GooglePayOutputData(isButtonVisible=" + this.isButtonVisible + ", isLoading=" + this.isLoading + ", paymentData=" + this.paymentData + ")";
    }
}
