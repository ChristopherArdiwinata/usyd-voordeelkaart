package ie0;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: ie0.k, reason: from toString */
/* JADX INFO: compiled from: CountdownUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0018\u0010\u0015¨\u0006\u0019"}, d2 = {"Lie0/k;", "", "Lie0/l;", "days", "hours", "minutes", "seconds", "<init>", "(Lie0/l;Lie0/l;Lie0/l;Lie0/l;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lie0/l;", "()Lie0/l;", "b", "c", "d", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class Countdown {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final CountdownPeriod days;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final CountdownPeriod hours;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final CountdownPeriod minutes;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final CountdownPeriod seconds;

    public Countdown() {
        this(null, null, null, null, 15, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final CountdownPeriod getDays() {
        return this.days;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final CountdownPeriod getHours() {
        return this.hours;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final CountdownPeriod getMinutes() {
        return this.minutes;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final CountdownPeriod getSeconds() {
        return this.seconds;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Countdown)) {
            return false;
        }
        Countdown countdown = (Countdown) other;
        return kotlin.jvm.internal.s.e(this.days, countdown.days) && kotlin.jvm.internal.s.e(this.hours, countdown.hours) && kotlin.jvm.internal.s.e(this.minutes, countdown.minutes) && kotlin.jvm.internal.s.e(this.seconds, countdown.seconds);
    }

    public int hashCode() {
        return (((((this.days.hashCode() * 31) + this.hours.hashCode()) * 31) + this.minutes.hashCode()) * 31) + this.seconds.hashCode();
    }

    public String toString() {
        return "Countdown(days=" + this.days + ", hours=" + this.hours + ", minutes=" + this.minutes + ", seconds=" + this.seconds + ")";
    }

    public Countdown(CountdownPeriod days, CountdownPeriod hours, CountdownPeriod minutes, CountdownPeriod seconds) {
        kotlin.jvm.internal.s.i(days, "days");
        kotlin.jvm.internal.s.i(hours, "hours");
        kotlin.jvm.internal.s.i(minutes, "minutes");
        kotlin.jvm.internal.s.i(seconds, "seconds");
        this.days = days;
        this.hours = hours;
        this.minutes = minutes;
        this.seconds = seconds;
    }

    public /* synthetic */ Countdown(CountdownPeriod countdownPeriod, CountdownPeriod countdownPeriod2, CountdownPeriod countdownPeriod3, CountdownPeriod countdownPeriod4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? new CountdownPeriod(0, 0, 3, null) : countdownPeriod, (i11 & 2) != 0 ? new CountdownPeriod(0, 0, 3, null) : countdownPeriod2, (i11 & 4) != 0 ? new CountdownPeriod(0, 0, 3, null) : countdownPeriod3, (i11 & 8) != 0 ? new CountdownPeriod(0, 0, 3, null) : countdownPeriod4);
    }
}
