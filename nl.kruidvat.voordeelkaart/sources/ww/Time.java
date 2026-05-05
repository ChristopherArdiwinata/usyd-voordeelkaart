package ww;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.OTCCPAGeolocationConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.UnknownFieldException;
import w70.b2;
import w70.f2;
import w70.g1;
import w70.l0;
import w70.q2;
import y60.b;

/* JADX INFO: renamed from: ww.v0, reason: from toString */
/* JADX INFO: compiled from: TimeProvider.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u0000 '2\u00020\u0001:\u0002\"&B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B3\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0004\u0010\fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010#\u001a\u0004\b&\u0010%R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010#\u001a\u0004\b\"\u0010%¨\u0006("}, d2 = {"Lww/v0;", "", "", "ms", "<init>", "(J)V", "", "seen0", OTCCPAGeolocationConstants.US, "seconds", "Lw70/q2;", "serializationConstructorMarker", "(IJJJLw70/q2;)V", "self", "Lv70/d;", "output", "Lu70/f;", "serialDesc", "Ll30/j0;", "d", "(Lww/v0;Lv70/d;Lu70/f;)V", "time", "Ly60/b;", "c", "(Lww/v0;)J", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getMs", "()J", "b", "Companion", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
@s70.h
public final /* data */ class Time {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final long ms;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long us;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final long seconds;

    /* JADX INFO: renamed from: ww.v0$a */
    /* JADX INFO: compiled from: TimeProvider.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/google/firebase/sessions/Time.$serializer", "Lw70/l0;", "Lww/v0;", "<init>", "()V", "Lv70/f;", "encoder", "value", "Ll30/j0;", "h", "(Lv70/f;Lww/v0;)V", "Lv70/e;", "decoder", "g", "(Lv70/e;)Lww/v0;", "", "Ls70/b;", "f", "()[Ls70/b;", "Lu70/f;", "descriptor", "Lu70/f;", "a", "()Lu70/f;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    @l30.e
    public /* synthetic */ class a implements w70.l0<Time> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f84910a;
        private static final u70.f descriptor;

        static {
            a aVar = new a();
            f84910a = aVar;
            f2 f2Var = new f2("com.google.firebase.sessions.Time", aVar, 3);
            f2Var.o("ms", false);
            f2Var.o(OTCCPAGeolocationConstants.US, true);
            f2Var.o("seconds", true);
            descriptor = f2Var;
        }

        private a() {
        }

        @Override // s70.b, s70.i, s70.a
        public final u70.f a() {
            return descriptor;
        }

        @Override // w70.l0
        public s70.b<?>[] c() {
            return l0.a.a(this);
        }

        @Override // w70.l0
        public final s70.b<?>[] f() {
            g1 g1Var = g1.f83314a;
            return new s70.b[]{g1Var, g1Var, g1Var};
        }

        @Override // s70.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Time d(v70.e decoder) {
            int i11;
            long jH;
            long j11;
            long j12;
            kotlin.jvm.internal.s.i(decoder, "decoder");
            u70.f fVar = descriptor;
            v70.c cVarD = decoder.d(fVar);
            if (cVarD.k()) {
                long jH2 = cVarD.H(fVar, 0);
                long jH3 = cVarD.H(fVar, 1);
                jH = cVarD.H(fVar, 2);
                i11 = 7;
                j11 = jH2;
                j12 = jH3;
            } else {
                long jH4 = 0;
                boolean z11 = true;
                int i12 = 0;
                long jH5 = 0;
                long jH6 = 0;
                while (z11) {
                    int iC = cVarD.C(fVar);
                    if (iC == -1) {
                        z11 = false;
                    } else if (iC == 0) {
                        jH5 = cVarD.H(fVar, 0);
                        i12 |= 1;
                    } else if (iC == 1) {
                        jH6 = cVarD.H(fVar, 1);
                        i12 |= 2;
                    } else {
                        if (iC != 2) {
                            throw new UnknownFieldException(iC);
                        }
                        jH4 = cVarD.H(fVar, 2);
                        i12 |= 4;
                    }
                }
                i11 = i12;
                jH = jH4;
                j11 = jH5;
                j12 = jH6;
            }
            cVarD.a(fVar);
            return new Time(i11, j11, j12, jH, null);
        }

        @Override // s70.i
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public final void e(v70.f encoder, Time value) {
            kotlin.jvm.internal.s.i(encoder, "encoder");
            kotlin.jvm.internal.s.i(value, "value");
            u70.f fVar = descriptor;
            v70.d dVarD = encoder.d(fVar);
            Time.d(value, dVarD, fVar);
            dVarD.a(fVar);
        }
    }

    /* JADX INFO: renamed from: ww.v0$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TimeProvider.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lww/v0$b;", "", "<init>", "()V", "Ls70/b;", "Lww/v0;", "serializer", "()Ls70/b;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        private Companion() {
        }

        public final s70.b<Time> serializer() {
            return a.f84910a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ Time(int i11, long j11, long j12, long j13, q2 q2Var) {
        if (1 != (i11 & 1)) {
            b2.a(i11, 1, a.f84910a.a());
        }
        this.ms = j11;
        this.us = (i11 & 2) == 0 ? ((long) 1000) * j11 : j12;
        if ((i11 & 4) == 0) {
            this.seconds = j11 / ((long) 1000);
        } else {
            this.seconds = j13;
        }
    }

    public static final /* synthetic */ void d(Time self, v70.d output, u70.f serialDesc) {
        output.A(serialDesc, 0, self.ms);
        if (output.r(serialDesc, 1) || self.us != self.ms * ((long) 1000)) {
            output.A(serialDesc, 1, self.us);
        }
        if (!output.r(serialDesc, 2) && self.seconds == self.ms / ((long) 1000)) {
            return;
        }
        output.A(serialDesc, 2, self.seconds);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getSeconds() {
        return this.seconds;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getUs() {
        return this.us;
    }

    public final long c(Time time) {
        kotlin.jvm.internal.s.i(time, "time");
        b.Companion companion = y60.b.INSTANCE;
        return y60.d.D(this.ms - time.ms, y60.e.MILLISECONDS);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Time) && this.ms == ((Time) other).ms;
    }

    public int hashCode() {
        return Long.hashCode(this.ms);
    }

    public String toString() {
        return "Time(ms=" + this.ms + ')';
    }

    public Time(long j11) {
        this.ms = j11;
        long j12 = 1000;
        this.us = j11 * j12;
        this.seconds = j11 / j12;
    }
}
