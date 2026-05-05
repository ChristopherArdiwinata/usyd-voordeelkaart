package zw;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import kotlinx.serialization.UnknownFieldException;
import w70.b0;
import w70.b2;
import w70.f2;
import w70.g1;
import w70.l0;
import w70.q2;
import w70.v0;

/* JADX INFO: renamed from: zw.h, reason: from toString */
/* JADX INFO: compiled from: SessionConfigs.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0081\b\u0018\u0000 .2\u00020\u0001:\u0002!%B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fBM\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000b\u0010\u0010J'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\u00022\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b*\u0010)\u001a\u0004\b!\u0010+R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b#\u0010,\u001a\u0004\b%\u0010-¨\u0006/"}, d2 = {"Lzw/h;", "", "", "sessionsEnabled", "", "sessionSamplingRate", "", "sessionTimeoutSeconds", "cacheDurationSeconds", "", "cacheUpdatedTimeSeconds", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;)V", "seen0", "Lw70/q2;", "serializationConstructorMarker", "(ILjava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Lw70/q2;)V", "self", "Lv70/d;", "output", "Lu70/f;", "serialDesc", "Ll30/j0;", "f", "(Lzw/h;Lv70/d;Lu70/f;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Boolean;", "e", "()Ljava/lang/Boolean;", "b", "Ljava/lang/Double;", "c", "()Ljava/lang/Double;", "Ljava/lang/Integer;", "d", "()Ljava/lang/Integer;", "Ljava/lang/Long;", "()Ljava/lang/Long;", "Companion", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
@s70.h
public final /* data */ class SessionConfigs {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Boolean sessionsEnabled;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final Double sessionSamplingRate;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final Integer sessionTimeoutSeconds;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final Integer cacheDurationSeconds;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final Long cacheUpdatedTimeSeconds;

    /* JADX INFO: renamed from: zw.h$a */
    /* JADX INFO: compiled from: SessionConfigs.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/google/firebase/sessions/settings/SessionConfigs.$serializer", "Lw70/l0;", "Lzw/h;", "<init>", "()V", "Lv70/f;", "encoder", "value", "Ll30/j0;", "h", "(Lv70/f;Lzw/h;)V", "Lv70/e;", "decoder", "g", "(Lv70/e;)Lzw/h;", "", "Ls70/b;", "f", "()[Ls70/b;", "Lu70/f;", "descriptor", "Lu70/f;", "a", "()Lu70/f;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    @l30.e
    public /* synthetic */ class a implements l0<SessionConfigs> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f93664a;
        private static final u70.f descriptor;

        static {
            a aVar = new a();
            f93664a = aVar;
            f2 f2Var = new f2("com.google.firebase.sessions.settings.SessionConfigs", aVar, 5);
            f2Var.o("sessionsEnabled", false);
            f2Var.o("sessionSamplingRate", false);
            f2Var.o("sessionTimeoutSeconds", false);
            f2Var.o("cacheDurationSeconds", false);
            f2Var.o("cacheUpdatedTimeSeconds", false);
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
            s70.b<?> bVarT = t70.a.t(w70.i.f83326a);
            s70.b<?> bVarT2 = t70.a.t(b0.f83265a);
            v0 v0Var = v0.f83416a;
            return new s70.b[]{bVarT, bVarT2, t70.a.t(v0Var), t70.a.t(v0Var), t70.a.t(g1.f83314a)};
        }

        @Override // s70.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final SessionConfigs d(v70.e decoder) {
            int i11;
            Boolean bool;
            Double d11;
            Integer num;
            Integer num2;
            Long l11;
            s.i(decoder, "decoder");
            u70.f fVar = descriptor;
            v70.c cVarD = decoder.d(fVar);
            Boolean bool2 = null;
            if (cVarD.k()) {
                Boolean bool3 = (Boolean) cVarD.n(fVar, 0, w70.i.f83326a, null);
                Double d12 = (Double) cVarD.n(fVar, 1, b0.f83265a, null);
                v0 v0Var = v0.f83416a;
                Integer num3 = (Integer) cVarD.n(fVar, 2, v0Var, null);
                bool = bool3;
                num2 = (Integer) cVarD.n(fVar, 3, v0Var, null);
                l11 = (Long) cVarD.n(fVar, 4, g1.f83314a, null);
                num = num3;
                d11 = d12;
                i11 = 31;
            } else {
                boolean z11 = true;
                int i12 = 0;
                Double d13 = null;
                Integer num4 = null;
                Integer num5 = null;
                Long l12 = null;
                while (z11) {
                    int iC = cVarD.C(fVar);
                    if (iC == -1) {
                        z11 = false;
                    } else if (iC == 0) {
                        bool2 = (Boolean) cVarD.n(fVar, 0, w70.i.f83326a, bool2);
                        i12 |= 1;
                    } else if (iC == 1) {
                        d13 = (Double) cVarD.n(fVar, 1, b0.f83265a, d13);
                        i12 |= 2;
                    } else if (iC == 2) {
                        num4 = (Integer) cVarD.n(fVar, 2, v0.f83416a, num4);
                        i12 |= 4;
                    } else if (iC == 3) {
                        num5 = (Integer) cVarD.n(fVar, 3, v0.f83416a, num5);
                        i12 |= 8;
                    } else {
                        if (iC != 4) {
                            throw new UnknownFieldException(iC);
                        }
                        l12 = (Long) cVarD.n(fVar, 4, g1.f83314a, l12);
                        i12 |= 16;
                    }
                }
                i11 = i12;
                bool = bool2;
                d11 = d13;
                num = num4;
                num2 = num5;
                l11 = l12;
            }
            cVarD.a(fVar);
            return new SessionConfigs(i11, bool, d11, num, num2, l11, null);
        }

        @Override // s70.i
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public final void e(v70.f encoder, SessionConfigs value) {
            s.i(encoder, "encoder");
            s.i(value, "value");
            u70.f fVar = descriptor;
            v70.d dVarD = encoder.d(fVar);
            SessionConfigs.f(value, dVarD, fVar);
            dVarD.a(fVar);
        }
    }

    /* JADX INFO: renamed from: zw.h$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SessionConfigs.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lzw/h$b;", "", "<init>", "()V", "Ls70/b;", "Lzw/h;", "serializer", "()Ls70/b;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        private Companion() {
        }

        public final s70.b<SessionConfigs> serializer() {
            return a.f93664a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SessionConfigs(int i11, Boolean bool, Double d11, Integer num, Integer num2, Long l11, q2 q2Var) {
        if (31 != (i11 & 31)) {
            b2.a(i11, 31, a.f93664a.getDescriptor());
        }
        this.sessionsEnabled = bool;
        this.sessionSamplingRate = d11;
        this.sessionTimeoutSeconds = num;
        this.cacheDurationSeconds = num2;
        this.cacheUpdatedTimeSeconds = l11;
    }

    public static final /* synthetic */ void f(SessionConfigs self, v70.d output, u70.f serialDesc) {
        output.g(serialDesc, 0, w70.i.f83326a, self.sessionsEnabled);
        output.g(serialDesc, 1, b0.f83265a, self.sessionSamplingRate);
        v0 v0Var = v0.f83416a;
        output.g(serialDesc, 2, v0Var, self.sessionTimeoutSeconds);
        output.g(serialDesc, 3, v0Var, self.cacheDurationSeconds);
        output.g(serialDesc, 4, g1.f83314a, self.cacheUpdatedTimeSeconds);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getCacheDurationSeconds() {
        return this.cacheDurationSeconds;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Long getCacheUpdatedTimeSeconds() {
        return this.cacheUpdatedTimeSeconds;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Double getSessionSamplingRate() {
        return this.sessionSamplingRate;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Integer getSessionTimeoutSeconds() {
        return this.sessionTimeoutSeconds;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Boolean getSessionsEnabled() {
        return this.sessionsEnabled;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SessionConfigs)) {
            return false;
        }
        SessionConfigs sessionConfigs = (SessionConfigs) other;
        return s.e(this.sessionsEnabled, sessionConfigs.sessionsEnabled) && s.e(this.sessionSamplingRate, sessionConfigs.sessionSamplingRate) && s.e(this.sessionTimeoutSeconds, sessionConfigs.sessionTimeoutSeconds) && s.e(this.cacheDurationSeconds, sessionConfigs.cacheDurationSeconds) && s.e(this.cacheUpdatedTimeSeconds, sessionConfigs.cacheUpdatedTimeSeconds);
    }

    public int hashCode() {
        Boolean bool = this.sessionsEnabled;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Double d11 = this.sessionSamplingRate;
        int iHashCode2 = (iHashCode + (d11 == null ? 0 : d11.hashCode())) * 31;
        Integer num = this.sessionTimeoutSeconds;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.cacheDurationSeconds;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l11 = this.cacheUpdatedTimeSeconds;
        return iHashCode4 + (l11 != null ? l11.hashCode() : 0);
    }

    public String toString() {
        return "SessionConfigs(sessionsEnabled=" + this.sessionsEnabled + ", sessionSamplingRate=" + this.sessionSamplingRate + ", sessionTimeoutSeconds=" + this.sessionTimeoutSeconds + ", cacheDurationSeconds=" + this.cacheDurationSeconds + ", cacheUpdatedTimeSeconds=" + this.cacheUpdatedTimeSeconds + ')';
    }

    public SessionConfigs(Boolean bool, Double d11, Integer num, Integer num2, Long l11) {
        this.sessionsEnabled = bool;
        this.sessionSamplingRate = d11;
        this.sessionTimeoutSeconds = num;
        this.cacheDurationSeconds = num2;
        this.cacheUpdatedTimeSeconds = l11;
    }
}
