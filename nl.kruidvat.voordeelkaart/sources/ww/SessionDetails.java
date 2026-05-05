package ww;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.UnknownFieldException;
import w70.b2;
import w70.f2;
import w70.g1;
import w70.l0;
import w70.q2;
import w70.v2;

/* JADX INFO: renamed from: ww.h0, reason: from toString */
/* JADX INFO: compiled from: SessionDetails.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\f\b\u0081\b\u0018\u0000 '2\u00020\u0001:\u0002\u001f!B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB?\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\t\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010 \u001a\u0004\b\u001f\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&¨\u0006("}, d2 = {"Lww/h0;", "", "", "sessionId", "firstSessionId", "", "sessionIndex", "", "sessionStartTimestampUs", "<init>", "(Ljava/lang/String;Ljava/lang/String;IJ)V", "seen0", "Lw70/q2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;IJLw70/q2;)V", "self", "Lv70/d;", "output", "Lu70/f;", "serialDesc", "Ll30/j0;", "e", "(Lww/h0;Lv70/d;Lu70/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "c", "I", "d", "J", "()J", "Companion", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
@s70.h
public final /* data */ class SessionDetails {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String sessionId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String firstSessionId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final int sessionIndex;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final long sessionStartTimestampUs;

    /* JADX INFO: renamed from: ww.h0$a */
    /* JADX INFO: compiled from: SessionDetails.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/google/firebase/sessions/SessionDetails.$serializer", "Lw70/l0;", "Lww/h0;", "<init>", "()V", "Lv70/f;", "encoder", "value", "Ll30/j0;", "h", "(Lv70/f;Lww/h0;)V", "Lv70/e;", "decoder", "g", "(Lv70/e;)Lww/h0;", "", "Ls70/b;", "f", "()[Ls70/b;", "Lu70/f;", "descriptor", "Lu70/f;", "a", "()Lu70/f;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    @l30.e
    public /* synthetic */ class a implements w70.l0<SessionDetails> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f84792a;
        private static final u70.f descriptor;

        static {
            a aVar = new a();
            f84792a = aVar;
            f2 f2Var = new f2("com.google.firebase.sessions.SessionDetails", aVar, 4);
            f2Var.o("sessionId", false);
            f2Var.o("firstSessionId", false);
            f2Var.o("sessionIndex", false);
            f2Var.o("sessionStartTimestampUs", false);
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
            v2 v2Var = v2.f83420a;
            return new s70.b[]{v2Var, v2Var, w70.v0.f83416a, g1.f83314a};
        }

        @Override // s70.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final SessionDetails d(v70.e decoder) {
            String strG;
            int i11;
            int iZ;
            String str;
            long jH;
            kotlin.jvm.internal.s.i(decoder, "decoder");
            u70.f fVar = descriptor;
            v70.c cVarD = decoder.d(fVar);
            if (cVarD.k()) {
                strG = cVarD.g(fVar, 0);
                String strG2 = cVarD.g(fVar, 1);
                i11 = 15;
                iZ = cVarD.z(fVar, 2);
                str = strG2;
                jH = cVarD.H(fVar, 3);
            } else {
                strG = null;
                String strG3 = null;
                boolean z11 = true;
                long jH2 = 0;
                int i12 = 0;
                int iZ2 = 0;
                while (z11) {
                    int iC = cVarD.C(fVar);
                    if (iC == -1) {
                        z11 = false;
                    } else if (iC == 0) {
                        strG = cVarD.g(fVar, 0);
                        i12 |= 1;
                    } else if (iC == 1) {
                        strG3 = cVarD.g(fVar, 1);
                        i12 |= 2;
                    } else if (iC == 2) {
                        iZ2 = cVarD.z(fVar, 2);
                        i12 |= 4;
                    } else {
                        if (iC != 3) {
                            throw new UnknownFieldException(iC);
                        }
                        jH2 = cVarD.H(fVar, 3);
                        i12 |= 8;
                    }
                }
                i11 = i12;
                iZ = iZ2;
                str = strG3;
                jH = jH2;
            }
            String str2 = strG;
            cVarD.a(fVar);
            return new SessionDetails(i11, str2, str, iZ, jH, null);
        }

        @Override // s70.i
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public final void e(v70.f encoder, SessionDetails value) {
            kotlin.jvm.internal.s.i(encoder, "encoder");
            kotlin.jvm.internal.s.i(value, "value");
            u70.f fVar = descriptor;
            v70.d dVarD = encoder.d(fVar);
            SessionDetails.e(value, dVarD, fVar);
            dVarD.a(fVar);
        }
    }

    /* JADX INFO: renamed from: ww.h0$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SessionDetails.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lww/h0$b;", "", "<init>", "()V", "Ls70/b;", "Lww/h0;", "serializer", "()Ls70/b;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        private Companion() {
        }

        public final s70.b<SessionDetails> serializer() {
            return a.f84792a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SessionDetails(int i11, String str, String str2, int i12, long j11, q2 q2Var) {
        if (15 != (i11 & 15)) {
            b2.a(i11, 15, a.f84792a.a());
        }
        this.sessionId = str;
        this.firstSessionId = str2;
        this.sessionIndex = i12;
        this.sessionStartTimestampUs = j11;
    }

    public static final /* synthetic */ void e(SessionDetails self, v70.d output, u70.f serialDesc) {
        output.G(serialDesc, 0, self.sessionId);
        output.G(serialDesc, 1, self.firstSessionId);
        output.q(serialDesc, 2, self.sessionIndex);
        output.A(serialDesc, 3, self.sessionStartTimestampUs);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getFirstSessionId() {
        return this.firstSessionId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getSessionIndex() {
        return this.sessionIndex;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getSessionStartTimestampUs() {
        return this.sessionStartTimestampUs;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SessionDetails)) {
            return false;
        }
        SessionDetails sessionDetails = (SessionDetails) other;
        return kotlin.jvm.internal.s.e(this.sessionId, sessionDetails.sessionId) && kotlin.jvm.internal.s.e(this.firstSessionId, sessionDetails.firstSessionId) && this.sessionIndex == sessionDetails.sessionIndex && this.sessionStartTimestampUs == sessionDetails.sessionStartTimestampUs;
    }

    public int hashCode() {
        return (((((this.sessionId.hashCode() * 31) + this.firstSessionId.hashCode()) * 31) + Integer.hashCode(this.sessionIndex)) * 31) + Long.hashCode(this.sessionStartTimestampUs);
    }

    public String toString() {
        return "SessionDetails(sessionId=" + this.sessionId + ", firstSessionId=" + this.firstSessionId + ", sessionIndex=" + this.sessionIndex + ", sessionStartTimestampUs=" + this.sessionStartTimestampUs + ')';
    }

    public SessionDetails(String sessionId, String firstSessionId, int i11, long j11) {
        kotlin.jvm.internal.s.i(sessionId, "sessionId");
        kotlin.jvm.internal.s.i(firstSessionId, "firstSessionId");
        this.sessionId = sessionId;
        this.firstSessionId = firstSessionId;
        this.sessionIndex = i11;
        this.sessionStartTimestampUs = j11;
    }
}
