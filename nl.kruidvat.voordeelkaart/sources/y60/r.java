package y60;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import y60.i;

/* JADX INFO: compiled from: Instant.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0002\u0005\u0006J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Ly60/r;", "", "Ly60/i;", "toInstant", "()Ly60/i;", "b", "a", "Ly60/r$a;", "Ly60/r$b;", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
interface r {

    /* JADX INFO: compiled from: Instant.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Ly60/r$a;", "Ly60/r;", "", "error", "", "input", "<init>", "(Ljava/lang/String;Ljava/lang/CharSequence;)V", "Ly60/i;", "toInstant", "()Ly60/i;", "a", "Ljava/lang/String;", "getError", "()Ljava/lang/String;", "b", "Ljava/lang/CharSequence;", "getInput", "()Ljava/lang/CharSequence;", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final String error;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final CharSequence input;

        public a(String error, CharSequence input) {
            kotlin.jvm.internal.s.i(error, "error");
            kotlin.jvm.internal.s.i(input, "input");
            this.error = error;
            this.input = input;
        }

        @Override // y60.r
        public i toInstant() {
            throw new j(this.error + " when parsing an Instant from \"" + q.x(this.input, 64) + '\"');
        }
    }

    /* JADX INFO: compiled from: Instant.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Ly60/r$b;", "Ly60/r;", "", "epochSeconds", "", "nanosecondsOfSecond", "<init>", "(JI)V", "Ly60/i;", "toInstant", "()Ly60/i;", "a", "J", "getEpochSeconds", "()J", "b", "I", "getNanosecondsOfSecond", "()I", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final long epochSeconds;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final int nanosecondsOfSecond;

        public b(long j11, int i11) {
            this.epochSeconds = j11;
            this.nanosecondsOfSecond = i11;
        }

        @Override // y60.r
        public i toInstant() {
            long j11 = this.epochSeconds;
            i.Companion companion = i.INSTANCE;
            if (j11 >= companion.d().getEpochSeconds() && this.epochSeconds <= companion.c().getEpochSeconds()) {
                return companion.a(this.epochSeconds, this.nanosecondsOfSecond);
            }
            throw new j("The parsed date is outside the range representable by Instant (Unix epoch second " + this.epochSeconds + ')');
        }
    }

    i toInstant();
}
