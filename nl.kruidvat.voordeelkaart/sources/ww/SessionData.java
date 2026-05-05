package ww;

import com.adyen.threeds2.R;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.UnknownFieldException;
import w70.a1;
import w70.b2;
import w70.f2;
import w70.l0;
import w70.q2;
import w70.v2;
import ww.ProcessData;
import ww.SessionDetails;
import ww.Time;

/* JADX INFO: renamed from: ww.e0, reason: from toString */
/* JADX INFO: compiled from: SessionData.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0081\b\u0018\u0000 .2\u00020\u0001:\u0002#\u0019B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bBE\b\u0010\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J>\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010'\u001a\u0004\b(\u0010)R%\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lww/e0;", "", "Lww/h0;", "sessionDetails", "Lww/v0;", "backgroundTime", "", "", "Lww/v;", "processDataMap", "<init>", "(Lww/h0;Lww/v0;Ljava/util/Map;)V", "", "seen0", "Lw70/q2;", "serializationConstructorMarker", "(ILww/h0;Lww/v0;Ljava/util/Map;Lw70/q2;)V", "self", "Lv70/d;", "output", "Lu70/f;", "serialDesc", "Ll30/j0;", "g", "(Lww/e0;Lv70/d;Lu70/f;)V", "b", "(Lww/h0;Lww/v0;Ljava/util/Map;)Lww/e0;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lww/h0;", "f", "()Lww/h0;", "Lww/v0;", "d", "()Lww/v0;", "c", "Ljava/util/Map;", "e", "()Ljava/util/Map;", "Companion", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
@s70.h
public final /* data */ class SessionData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final s70.b<Object>[] f84778d = {null, null, new a1(v2.f83420a, ProcessData.a.f84906a)};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final SessionDetails sessionDetails;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final Time backgroundTime;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final Map<String, ProcessData> processDataMap;

    /* JADX INFO: renamed from: ww.e0$a */
    /* JADX INFO: compiled from: SessionData.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/google/firebase/sessions/SessionData.$serializer", "Lw70/l0;", "Lww/e0;", "<init>", "()V", "Lv70/f;", "encoder", "value", "Ll30/j0;", "h", "(Lv70/f;Lww/e0;)V", "Lv70/e;", "decoder", "g", "(Lv70/e;)Lww/e0;", "", "Ls70/b;", "f", "()[Ls70/b;", "Lu70/f;", "descriptor", "Lu70/f;", "a", "()Lu70/f;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    @l30.e
    public /* synthetic */ class a implements w70.l0<SessionData> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f84782a;
        private static final u70.f descriptor;

        static {
            a aVar = new a();
            f84782a = aVar;
            f2 f2Var = new f2("com.google.firebase.sessions.SessionData", aVar, 3);
            f2Var.o("sessionDetails", false);
            f2Var.o("backgroundTime", true);
            f2Var.o("processDataMap", true);
            descriptor = f2Var;
        }

        private a() {
        }

        @Override // s70.b, s70.i, s70.a
        /* JADX INFO: renamed from: a */
        public final u70.f getDescriptor() {
            return descriptor;
        }

        @Override // w70.l0
        public s70.b<?>[] c() {
            return l0.a.a(this);
        }

        @Override // w70.l0
        public final s70.b<?>[] f() {
            return new s70.b[]{SessionDetails.a.f84792a, t70.a.t(Time.a.f84910a), t70.a.t(SessionData.f84778d[2])};
        }

        @Override // s70.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final SessionData d(v70.e decoder) {
            int i11;
            SessionDetails sessionDetails;
            Time time;
            Map map;
            kotlin.jvm.internal.s.i(decoder, "decoder");
            u70.f fVar = descriptor;
            v70.c cVarD = decoder.d(fVar);
            s70.b[] bVarArr = SessionData.f84778d;
            SessionDetails sessionDetails2 = null;
            if (cVarD.k()) {
                SessionDetails sessionDetails3 = (SessionDetails) cVarD.l(fVar, 0, SessionDetails.a.f84792a, null);
                Time time2 = (Time) cVarD.n(fVar, 1, Time.a.f84910a, null);
                map = (Map) cVarD.n(fVar, 2, bVarArr[2], null);
                sessionDetails = sessionDetails3;
                i11 = 7;
                time = time2;
            } else {
                boolean z11 = true;
                int i12 = 0;
                Time time3 = null;
                Map map2 = null;
                while (z11) {
                    int iC = cVarD.C(fVar);
                    if (iC == -1) {
                        z11 = false;
                    } else if (iC == 0) {
                        sessionDetails2 = (SessionDetails) cVarD.l(fVar, 0, SessionDetails.a.f84792a, sessionDetails2);
                        i12 |= 1;
                    } else if (iC == 1) {
                        time3 = (Time) cVarD.n(fVar, 1, Time.a.f84910a, time3);
                        i12 |= 2;
                    } else {
                        if (iC != 2) {
                            throw new UnknownFieldException(iC);
                        }
                        map2 = (Map) cVarD.n(fVar, 2, bVarArr[2], map2);
                        i12 |= 4;
                    }
                }
                i11 = i12;
                sessionDetails = sessionDetails2;
                time = time3;
                map = map2;
            }
            cVarD.a(fVar);
            return new SessionData(i11, sessionDetails, time, map, (q2) null);
        }

        @Override // s70.i
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public final void e(v70.f encoder, SessionData value) {
            kotlin.jvm.internal.s.i(encoder, "encoder");
            kotlin.jvm.internal.s.i(value, "value");
            u70.f fVar = descriptor;
            v70.d dVarD = encoder.d(fVar);
            SessionData.g(value, dVarD, fVar);
            dVarD.a(fVar);
        }
    }

    /* JADX INFO: renamed from: ww.e0$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SessionData.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lww/e0$b;", "", "<init>", "()V", "Ls70/b;", "Lww/e0;", "serializer", "()Ls70/b;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        private Companion() {
        }

        public final s70.b<SessionData> serializer() {
            return a.f84782a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SessionData(int i11, SessionDetails sessionDetails, Time time, Map map, q2 q2Var) {
        if (1 != (i11 & 1)) {
            b2.a(i11, 1, a.f84782a.getDescriptor());
        }
        this.sessionDetails = sessionDetails;
        if ((i11 & 2) == 0) {
            this.backgroundTime = null;
        } else {
            this.backgroundTime = time;
        }
        if ((i11 & 4) == 0) {
            this.processDataMap = null;
        } else {
            this.processDataMap = map;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SessionData c(SessionData sessionData, SessionDetails sessionDetails, Time time, Map map, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            sessionDetails = sessionData.sessionDetails;
        }
        if ((i11 & 2) != 0) {
            time = sessionData.backgroundTime;
        }
        if ((i11 & 4) != 0) {
            map = sessionData.processDataMap;
        }
        return sessionData.b(sessionDetails, time, map);
    }

    public static final /* synthetic */ void g(SessionData self, v70.d output, u70.f serialDesc) {
        s70.b<Object>[] bVarArr = f84778d;
        output.e(serialDesc, 0, SessionDetails.a.f84792a, self.sessionDetails);
        if (output.r(serialDesc, 1) || self.backgroundTime != null) {
            output.g(serialDesc, 1, Time.a.f84910a, self.backgroundTime);
        }
        if (!output.r(serialDesc, 2) && self.processDataMap == null) {
            return;
        }
        output.g(serialDesc, 2, bVarArr[2], self.processDataMap);
    }

    public final SessionData b(SessionDetails sessionDetails, Time backgroundTime, Map<String, ProcessData> processDataMap) {
        kotlin.jvm.internal.s.i(sessionDetails, "sessionDetails");
        return new SessionData(sessionDetails, backgroundTime, processDataMap);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Time getBackgroundTime() {
        return this.backgroundTime;
    }

    public final Map<String, ProcessData> e() {
        return this.processDataMap;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SessionData)) {
            return false;
        }
        SessionData sessionData = (SessionData) other;
        return kotlin.jvm.internal.s.e(this.sessionDetails, sessionData.sessionDetails) && kotlin.jvm.internal.s.e(this.backgroundTime, sessionData.backgroundTime) && kotlin.jvm.internal.s.e(this.processDataMap, sessionData.processDataMap);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final SessionDetails getSessionDetails() {
        return this.sessionDetails;
    }

    public int hashCode() {
        int iHashCode = this.sessionDetails.hashCode() * 31;
        Time time = this.backgroundTime;
        int iHashCode2 = (iHashCode + (time == null ? 0 : time.hashCode())) * 31;
        Map<String, ProcessData> map = this.processDataMap;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "SessionData(sessionDetails=" + this.sessionDetails + ", backgroundTime=" + this.backgroundTime + ", processDataMap=" + this.processDataMap + ')';
    }

    public SessionData(SessionDetails sessionDetails, Time time, Map<String, ProcessData> map) {
        kotlin.jvm.internal.s.i(sessionDetails, "sessionDetails");
        this.sessionDetails = sessionDetails;
        this.backgroundTime = time;
        this.processDataMap = map;
    }

    public /* synthetic */ SessionData(SessionDetails sessionDetails, Time time, Map map, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(sessionDetails, (i11 & 2) != 0 ? null : time, (i11 & 4) != 0 ? null : map);
    }
}
