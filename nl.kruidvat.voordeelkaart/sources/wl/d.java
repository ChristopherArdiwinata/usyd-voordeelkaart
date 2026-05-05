package wl;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.s;
import of.FieldState;
import of.o;
import wl.b;

/* JADX INFO: compiled from: UPIOutputData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0000\u0018\u00002\u00020\u0001B?\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u0014\u0010\"\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u001d¨\u0006#"}, d2 = {"Lwl/d;", "Lof/o;", "", "Lwl/c;", "availableModes", "Lwl/e;", "selectedMode", "Lwl/b;", "selectedUPIIntentItem", "", "showNoSelectedUPIIntentItemError", "Lof/l;", "", "virtualPaymentAddressFieldState", "<init>", "(Ljava/util/List;Lwl/e;Lwl/b;ZLof/l;)V", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "Lwl/e;", "()Lwl/e;", "c", "Lwl/b;", "()Lwl/b;", "setSelectedUPIIntentItem", "(Lwl/b;)V", "d", "Z", "()Z", "e", "Lof/l;", "()Lof/l;", "f", "isValid", "upi_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<c> availableModes;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final e selectedMode;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private b selectedUPIIntentItem;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final boolean showNoSelectedUPIIntentItemError;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final FieldState<String> virtualPaymentAddressFieldState;

    /* JADX INFO: compiled from: UPIOutputData.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f84317a;

        static {
            int[] iArr = new int[e.values().length];
            try {
                iArr[e.INTENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[e.VPA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f84317a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d(List<? extends c> availableModes, e selectedMode, b bVar, boolean z11, FieldState<String> virtualPaymentAddressFieldState) {
        s.i(availableModes, "availableModes");
        s.i(selectedMode, "selectedMode");
        s.i(virtualPaymentAddressFieldState, "virtualPaymentAddressFieldState");
        this.availableModes = availableModes;
        this.selectedMode = selectedMode;
        this.selectedUPIIntentItem = bVar;
        this.showNoSelectedUPIIntentItemError = z11;
        this.virtualPaymentAddressFieldState = virtualPaymentAddressFieldState;
    }

    public final List<c> a() {
        return this.availableModes;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final e getSelectedMode() {
        return this.selectedMode;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final b getSelectedUPIIntentItem() {
        return this.selectedUPIIntentItem;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getShowNoSelectedUPIIntentItemError() {
        return this.showNoSelectedUPIIntentItemError;
    }

    public final FieldState<String> e() {
        return this.virtualPaymentAddressFieldState;
    }

    public boolean f() {
        int i11 = a.f84317a[this.selectedMode.ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                return this.virtualPaymentAddressFieldState.getValidation().a();
            }
            throw new NoWhenBranchMatchedException();
        }
        b bVar = this.selectedUPIIntentItem;
        if (bVar instanceof b.PaymentApp ? true : bVar instanceof b.GenericApp) {
            return true;
        }
        if (bVar == null) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }
}
