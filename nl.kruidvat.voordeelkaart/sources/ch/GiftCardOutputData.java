package ch;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import of.FieldState;
import of.o;

/* JADX INFO: renamed from: ch.d, reason: from toString */
/* JADX INFO: compiled from: GiftCardOutputData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lch/d;", "Lof/o;", "Lof/l;", "", "numberFieldState", "pinFieldState", "expiryDateFieldState", "<init>", "(Lof/l;Lof/l;Lof/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lof/l;", "b", "()Lof/l;", "c", "d", "()Z", "isValid", "giftcard_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GiftCardOutputData implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final FieldState<String> numberFieldState;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final FieldState<String> pinFieldState;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final FieldState<String> expiryDateFieldState;

    public GiftCardOutputData(FieldState<String> numberFieldState, FieldState<String> pinFieldState, FieldState<String> expiryDateFieldState) {
        s.i(numberFieldState, "numberFieldState");
        s.i(pinFieldState, "pinFieldState");
        s.i(expiryDateFieldState, "expiryDateFieldState");
        this.numberFieldState = numberFieldState;
        this.pinFieldState = pinFieldState;
        this.expiryDateFieldState = expiryDateFieldState;
    }

    public final FieldState<String> a() {
        return this.expiryDateFieldState;
    }

    public final FieldState<String> b() {
        return this.numberFieldState;
    }

    public final FieldState<String> c() {
        return this.pinFieldState;
    }

    public boolean d() {
        return this.numberFieldState.getValidation().a() && this.pinFieldState.getValidation().a() && this.expiryDateFieldState.getValidation().a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GiftCardOutputData)) {
            return false;
        }
        GiftCardOutputData giftCardOutputData = (GiftCardOutputData) other;
        return s.e(this.numberFieldState, giftCardOutputData.numberFieldState) && s.e(this.pinFieldState, giftCardOutputData.pinFieldState) && s.e(this.expiryDateFieldState, giftCardOutputData.expiryDateFieldState);
    }

    public int hashCode() {
        return (((this.numberFieldState.hashCode() * 31) + this.pinFieldState.hashCode()) * 31) + this.expiryDateFieldState.hashCode();
    }

    public String toString() {
        return "GiftCardOutputData(numberFieldState=" + this.numberFieldState + ", pinFieldState=" + this.pinFieldState + ", expiryDateFieldState=" + this.expiryDateFieldState + ")";
    }
}
