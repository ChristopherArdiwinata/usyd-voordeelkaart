package wl;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: wl.a, reason: from toString */
/* JADX INFO: compiled from: UPIInputData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0080\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u000b\"\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lwl/a;", "", "Lwl/e;", "selectedMode", "Lwl/b;", "selectedUPIIntentItem", "", "vpaVirtualPaymentAddress", "<init>", "(Lwl/e;Lwl/b;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lwl/e;", "()Lwl/e;", "d", "(Lwl/e;)V", "b", "Lwl/b;", "()Lwl/b;", "e", "(Lwl/b;)V", "c", "Ljava/lang/String;", "f", "(Ljava/lang/String;)V", "upi_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class UPIInputData {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private e selectedMode;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private b selectedUPIIntentItem;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private String vpaVirtualPaymentAddress;

    public UPIInputData() {
        this(null, null, null, 7, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final e getSelectedMode() {
        return this.selectedMode;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final b getSelectedUPIIntentItem() {
        return this.selectedUPIIntentItem;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getVpaVirtualPaymentAddress() {
        return this.vpaVirtualPaymentAddress;
    }

    public final void d(e eVar) {
        this.selectedMode = eVar;
    }

    public final void e(b bVar) {
        this.selectedUPIIntentItem = bVar;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UPIInputData)) {
            return false;
        }
        UPIInputData uPIInputData = (UPIInputData) other;
        return this.selectedMode == uPIInputData.selectedMode && s.e(this.selectedUPIIntentItem, uPIInputData.selectedUPIIntentItem) && s.e(this.vpaVirtualPaymentAddress, uPIInputData.vpaVirtualPaymentAddress);
    }

    public final void f(String str) {
        s.i(str, "<set-?>");
        this.vpaVirtualPaymentAddress = str;
    }

    public int hashCode() {
        e eVar = this.selectedMode;
        int iHashCode = (eVar == null ? 0 : eVar.hashCode()) * 31;
        b bVar = this.selectedUPIIntentItem;
        return ((iHashCode + (bVar != null ? bVar.hashCode() : 0)) * 31) + this.vpaVirtualPaymentAddress.hashCode();
    }

    public String toString() {
        return "UPIInputData(selectedMode=" + this.selectedMode + ", selectedUPIIntentItem=" + this.selectedUPIIntentItem + ", vpaVirtualPaymentAddress=" + this.vpaVirtualPaymentAddress + ")";
    }

    public UPIInputData(e eVar, b bVar, String vpaVirtualPaymentAddress) {
        s.i(vpaVirtualPaymentAddress, "vpaVirtualPaymentAddress");
        this.selectedMode = eVar;
        this.selectedUPIIntentItem = bVar;
        this.vpaVirtualPaymentAddress = vpaVirtualPaymentAddress;
    }

    public /* synthetic */ UPIInputData(e eVar, b bVar, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : eVar, (i11 & 2) != 0 ? null : bVar, (i11 & 4) != 0 ? "" : str);
    }
}
