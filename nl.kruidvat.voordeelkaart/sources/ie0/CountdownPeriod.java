package ie0;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: ie0.l, reason: from toString */
/* JADX INFO: compiled from: CountdownUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0015\u0010\u000e¨\u0006\u0016"}, d2 = {"Lie0/l;", "", "", "digit1", "digit2", "<init>", "(II)V", "", "period", "(J)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CountdownPeriod {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final int digit1;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final int digit2;

    public CountdownPeriod(int i11, int i12) {
        this.digit1 = i11;
        this.digit2 = i12;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getDigit1() {
        return this.digit1;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getDigit2() {
        return this.digit2;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CountdownPeriod)) {
            return false;
        }
        CountdownPeriod countdownPeriod = (CountdownPeriod) other;
        return this.digit1 == countdownPeriod.digit1 && this.digit2 == countdownPeriod.digit2;
    }

    public int hashCode() {
        return (Integer.hashCode(this.digit1) * 31) + Integer.hashCode(this.digit2);
    }

    public String toString() {
        return "CountdownPeriod(digit1=" + this.digit1 + ", digit2=" + this.digit2 + ")";
    }

    public /* synthetic */ CountdownPeriod(int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? 0 : i11, (i13 & 2) != 0 ? 0 : i12);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CountdownPeriod(long j11) {
        long j12 = 10;
        this((int) (j11 / j12), (int) (j11 % j12));
    }
}
