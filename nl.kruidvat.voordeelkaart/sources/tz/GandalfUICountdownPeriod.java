package tz;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: renamed from: tz.b, reason: from toString */
/* JADX INFO: compiled from: GandalfUICountdown.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0011\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u0015"}, d2 = {"Ltz/b;", "", "", "digit1", "digit2", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getDigit1", "b", "getDigit2", "core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfUICountdownPeriod {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final int digit1;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final int digit2;

    public GandalfUICountdownPeriod(int i11, int i12) {
        this.digit1 = i11;
        this.digit2 = i12;
        if (i11 < 0 || i11 >= 10) {
            throw new IllegalArgumentException("digit1 must be between 0 and 9");
        }
        if (i12 < 0 || i12 >= 10) {
            throw new IllegalArgumentException("digit2 must be between 0 and 9");
        }
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfUICountdownPeriod)) {
            return false;
        }
        GandalfUICountdownPeriod gandalfUICountdownPeriod = (GandalfUICountdownPeriod) other;
        return this.digit1 == gandalfUICountdownPeriod.digit1 && this.digit2 == gandalfUICountdownPeriod.digit2;
    }

    public int hashCode() {
        return (Integer.hashCode(this.digit1) * 31) + Integer.hashCode(this.digit2);
    }

    public String toString() {
        return "GandalfUICountdownPeriod(digit1=" + this.digit1 + ", digit2=" + this.digit2 + ')';
    }
}
