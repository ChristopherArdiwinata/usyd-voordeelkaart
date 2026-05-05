package ww;

import android.util.Log;
import androidx.datastore.core.DataStore;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SharedSessionRepository.kt */
/* JADX INFO: loaded from: classes4.dex */
@Singleton
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b-\b\u0001\u0018\u00002\u00020\u0001:\u0001 BI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\b\u0001\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0082@¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001f\u0010\u001dJ\u000f\u0010 \u001a\u00020\u0017H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\"\u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\"\u00105\u001a\u00020\u000b8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R$\u0010;\u001a\u00020\u001b2\u0006\u00106\u001a\u00020\u001b8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0016\u0010=\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00108R\"\u0010D\u001a\u00020\u00158\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u0016\u0010G\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006H"}, d2 = {"Lww/t0;", "Lww/s0;", "Lzw/j;", "sessionsSettings", "Lww/n0;", "sessionGenerator", "Lww/k0;", "sessionFirelogPublisher", "Lww/w0;", "timeProvider", "Landroidx/datastore/core/DataStore;", "Lww/e0;", "sessionDataStore", "Lww/w;", "processDataManager", "Lp30/h;", "backgroundDispatcher", "<init>", "(Lzw/j;Lww/n0;Lww/k0;Lww/w0;Landroidx/datastore/core/DataStore;Lww/w;Lp30/h;)V", "", "sessionId", "Lww/t0$b;", "type", "Ll30/j0;", "s", "(Ljava/lang/String;Lww/t0$b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sessionData", "", "r", "(Lww/e0;)Z", "p", "q", "b", "()V", "c", "Lzw/j;", "Lww/n0;", "d", "Lww/k0;", "e", "Lww/w0;", "f", "Landroidx/datastore/core/DataStore;", "g", "Lww/w;", "h", "Lp30/h;", "i", "Lww/e0;", "o", "()Lww/e0;", "t", "(Lww/e0;)V", "localSessionData", "value", "j", "Z", "a", "()Z", "isInForeground", "k", "pendingForegroundCheck", "l", "Lww/t0$b;", "getPreviousNotificationType$com_google_firebase_firebase_sessions", "()Lww/t0$b;", "setPreviousNotificationType$com_google_firebase_firebase_sessions", "(Lww/t0$b;)V", "previousNotificationType", "m", "Ljava/lang/String;", "previousSessionId", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class t0 implements s0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final zw.j sessionsSettings;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final n0 sessionGenerator;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final k0 sessionFirelogPublisher;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final w0 timeProvider;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final DataStore<SessionData> sessionDataStore;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final w processDataManager;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final p30.h backgroundDispatcher;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public SessionData localSessionData;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private boolean isInForeground;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean pendingForegroundCheck;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private b previousNotificationType;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private String previousSessionId;

    /* JADX INFO: compiled from: SharedSessionRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.google.firebase.sessions.SharedSessionRepositoryImpl$1", f = "SharedSessionRepository.kt", l = {R.styleable.AppCompatTheme_seekBarStyle}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f84873a;

        /* JADX INFO: renamed from: ww.t0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SharedSessionRepository.kt */
        @kotlin.coroutines.jvm.internal.f(c = "com.google.firebase.sessions.SharedSessionRepositoryImpl$1$1", f = "SharedSessionRepository.kt", l = {R.styleable.AppCompatTheme_ratingBarStyleSmall}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Li70/h;", "Lww/e0;", "", "it", "Ll30/j0;", "<anonymous>", "(Li70/h;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 0, 0})
        static final class C1260a extends kotlin.coroutines.jvm.internal.m implements z30.q<i70.h<? super SessionData>, Throwable, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f84875a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f84876b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ Object f84877c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ t0 f84878d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C1260a(t0 t0Var, Continuation<? super C1260a> continuation) {
                super(3, continuation);
                this.f84878d = t0Var;
            }

            @Override // z30.q
            public final Object invoke(i70.h<? super SessionData> hVar, Throwable th2, Continuation<? super l30.j0> continuation) {
                C1260a c1260a = new C1260a(this.f84878d, continuation);
                c1260a.f84876b = hVar;
                c1260a.f84877c = th2;
                return c1260a.invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f84875a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    i70.h hVar = (i70.h) this.f84876b;
                    Throwable th2 = (Throwable) this.f84877c;
                    SessionData sessionData = new SessionData(this.f84878d.sessionGenerator.a(null), (Time) null, (Map) null, 4, (DefaultConstructorMarker) null);
                    Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th2.getMessage() + ". Emit fallback session " + sessionData.getSessionDetails().getSessionId());
                    this.f84876b = null;
                    this.f84875a = 1;
                    if (hVar.emit(sessionData, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                return l30.j0.f45804a;
            }
        }

        /* JADX INFO: compiled from: SharedSessionRepository.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class b<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ t0 f84879a;

            b(t0 t0Var) {
                this.f84879a = t0Var;
            }

            @Override // i70.h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(SessionData sessionData, Continuation<? super l30.j0> continuation) {
                this.f84879a.t(sessionData);
                if (this.f84879a.pendingForegroundCheck) {
                    this.f84879a.pendingForegroundCheck = false;
                    this.f84879a.c();
                }
                Object objS = this.f84879a.s(sessionData.getSessionDetails().getSessionId(), b.GENERAL, continuation);
                return objS == q30.b.f() ? objS : l30.j0.f45804a;
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return t0.this.new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f84873a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.g gVarF = i70.i.f(t0.this.sessionDataStore.getData(), new C1260a(t0.this, null));
                b bVar = new b(t0.this);
                this.f84873a = 1;
                if (gVarF.collect(bVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: SharedSessionRepository.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lww/t0$b;", "", "<init>", "(Ljava/lang/String;I)V", "GENERAL", "FALLBACK", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b GENERAL = new b("GENERAL", 0);
        public static final b FALLBACK = new b("FALLBACK", 1);

        static {
            b[] bVarArrA = a();
            $VALUES = bVarArrA;
            $ENTRIES = r30.b.a(bVarArrA);
        }

        private b(String str, int i11) {
        }

        private static final /* synthetic */ b[] a() {
            return new b[]{GENERAL, FALLBACK};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: SharedSessionRepository.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f84880a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.GENERAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.FALLBACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f84880a = iArr;
        }
    }

    /* JADX INFO: compiled from: SharedSessionRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.google.firebase.sessions.SharedSessionRepositoryImpl$appBackground$1", f = "SharedSessionRepository.kt", l = {R.styleable.AppCompatTheme_windowActionBarOverlay}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f84881a;

        /* JADX INFO: compiled from: SharedSessionRepository.kt */
        @kotlin.coroutines.jvm.internal.f(c = "com.google.firebase.sessions.SharedSessionRepositoryImpl$appBackground$1$1", f = "SharedSessionRepository.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lww/e0;", "sessionData", "<anonymous>", "(Lww/e0;)Lww/e0;"}, k = 3, mv = {2, 0, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<SessionData, Continuation<? super SessionData>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f84883a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f84884b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ t0 f84885c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(t0 t0Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f84885c = t0Var;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(SessionData sessionData, Continuation<? super SessionData> continuation) {
                return ((a) create(sessionData, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f84885c, continuation);
                aVar.f84884b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f84883a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                return SessionData.c((SessionData) this.f84884b, null, this.f84885c.timeProvider.a(), null, 5, null);
            }
        }

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return t0.this.new d(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f84881a;
            try {
                if (i11 == 0) {
                    l30.v.b(obj);
                    DataStore dataStore = t0.this.sessionDataStore;
                    a aVar = new a(t0.this, null);
                    this.f84881a = 1;
                    if (dataStore.updateData(aVar, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
            } catch (Exception e11) {
                Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e11.getMessage());
                t0 t0Var = t0.this;
                t0Var.t(SessionData.c(t0Var.o(), null, t0.this.timeProvider.a(), null, 5, null));
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: SharedSessionRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.google.firebase.sessions.SharedSessionRepositoryImpl$appForeground$1", f = "SharedSessionRepository.kt", l = {142, 193}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f84886a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ SessionData f84888c;

        /* JADX INFO: compiled from: SharedSessionRepository.kt */
        @kotlin.coroutines.jvm.internal.f(c = "com.google.firebase.sessions.SharedSessionRepositoryImpl$appForeground$1$1", f = "SharedSessionRepository.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lww/e0;", "currentSessionData", "<anonymous>", "(Lww/e0;)Lww/e0;"}, k = 3, mv = {2, 0, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<SessionData, Continuation<? super SessionData>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f84889a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f84890b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ t0 f84891c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(t0 t0Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f84891c = t0Var;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(SessionData sessionData, Continuation<? super SessionData> continuation) {
                return ((a) create(sessionData, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f84891c, continuation);
                aVar.f84890b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f84889a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                SessionData sessionData = (SessionData) this.f84890b;
                boolean zR = this.f84891c.r(sessionData);
                boolean zP = this.f84891c.p(sessionData);
                boolean zQ = this.f84891c.q(sessionData);
                Map<String, ProcessData> mapF = zP ? this.f84891c.processDataManager.f() : zQ ? this.f84891c.processDataManager.c(sessionData.e()) : sessionData.e();
                SessionDetails sessionDetails = zP ? null : sessionData.getSessionDetails();
                if (!zR && !zP) {
                    return zQ ? SessionData.c(sessionData, null, null, this.f84891c.processDataManager.c(mapF), 3, null) : sessionData;
                }
                SessionDetails sessionDetailsA = this.f84891c.sessionGenerator.a(sessionDetails);
                this.f84891c.sessionFirelogPublisher.a(sessionDetailsA);
                this.f84891c.processDataManager.d();
                return sessionData.b(sessionDetailsA, null, mapF);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(SessionData sessionData, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f84888c = sessionData;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return t0.this.new e(this.f84888c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
        
            if (r10.updateData(r0, r9) == r1) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0097, code lost:
        
            if (r10.s(r0, r3, r9) == r1) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0099, code lost:
        
            return r1;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r1 = q30.b.f()
                int r0 = r9.f84886a
                r2 = 2
                r3 = 1
                if (r0 == 0) goto L23
                if (r0 == r3) goto L1b
                if (r0 != r2) goto L13
                l30.v.b(r10)
                goto L9a
            L13:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L1b:
                l30.v.b(r10)     // Catch: java.lang.Exception -> L20
                goto L9a
            L20:
                r0 = move-exception
                r10 = r0
                goto L3d
            L23:
                l30.v.b(r10)
                ww.t0 r10 = ww.t0.this     // Catch: java.lang.Exception -> L20
                androidx.datastore.core.DataStore r10 = ww.t0.f(r10)     // Catch: java.lang.Exception -> L20
                ww.t0$e$a r0 = new ww.t0$e$a     // Catch: java.lang.Exception -> L20
                ww.t0 r4 = ww.t0.this     // Catch: java.lang.Exception -> L20
                r5 = 0
                r0.<init>(r4, r5)     // Catch: java.lang.Exception -> L20
                r9.f84886a = r3     // Catch: java.lang.Exception -> L20
                java.lang.Object r10 = r10.updateData(r0, r9)     // Catch: java.lang.Exception -> L20
                if (r10 != r1) goto L9a
                goto L99
            L3d:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r3 = "App foregrounded, failed to update data. Message: "
                r0.append(r3)
                java.lang.String r10 = r10.getMessage()
                r0.append(r10)
                java.lang.String r10 = r0.toString()
                java.lang.String r0 = "FirebaseSessions"
                android.util.Log.d(r0, r10)
                ww.t0 r10 = ww.t0.this
                ww.e0 r0 = r9.f84888c
                boolean r10 = ww.t0.l(r10, r0)
                if (r10 == 0) goto L9a
                ww.t0 r10 = ww.t0.this
                ww.n0 r10 = ww.t0.h(r10)
                ww.e0 r0 = r9.f84888c
                ww.h0 r0 = r0.getSessionDetails()
                ww.h0 r4 = r10.a(r0)
                ww.t0 r10 = ww.t0.this
                ww.e0 r3 = r9.f84888c
                r7 = 4
                r8 = 0
                r5 = 0
                r6 = 0
                ww.e0 r0 = ww.SessionData.c(r3, r4, r5, r6, r7, r8)
                r10.t(r0)
                ww.t0 r10 = ww.t0.this
                ww.k0 r10 = ww.t0.g(r10)
                r10.a(r4)
                ww.t0 r10 = ww.t0.this
                java.lang.String r0 = r4.getSessionId()
                ww.t0$b r3 = ww.t0.b.FALLBACK
                r9.f84886a = r2
                java.lang.Object r10 = ww.t0.m(r10, r0, r3, r9)
                if (r10 != r1) goto L9a
            L99:
                return r1
            L9a:
                l30.j0 r10 = l30.j0.f45804a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: ww.t0.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: SharedSessionRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.google.firebase.sessions.SharedSessionRepositoryImpl", f = "SharedSessionRepository.kt", l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SERVICE_SPECIFIC_OFF}, m = "notifySubscribers")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f84892a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f84893b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f84894c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f84896e;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f84894c = obj;
            this.f84896e |= Integer.MIN_VALUE;
            return t0.this.s(null, null, this);
        }
    }

    @Inject
    public t0(zw.j sessionsSettings, n0 sessionGenerator, k0 sessionFirelogPublisher, w0 timeProvider, DataStore<SessionData> sessionDataStore, w processDataManager, @du.a p30.h backgroundDispatcher) {
        kotlin.jvm.internal.s.i(sessionsSettings, "sessionsSettings");
        kotlin.jvm.internal.s.i(sessionGenerator, "sessionGenerator");
        kotlin.jvm.internal.s.i(sessionFirelogPublisher, "sessionFirelogPublisher");
        kotlin.jvm.internal.s.i(timeProvider, "timeProvider");
        kotlin.jvm.internal.s.i(sessionDataStore, "sessionDataStore");
        kotlin.jvm.internal.s.i(processDataManager, "processDataManager");
        kotlin.jvm.internal.s.i(backgroundDispatcher, "backgroundDispatcher");
        this.sessionsSettings = sessionsSettings;
        this.sessionGenerator = sessionGenerator;
        this.sessionFirelogPublisher = sessionFirelogPublisher;
        this.timeProvider = timeProvider;
        this.sessionDataStore = sessionDataStore;
        this.processDataManager = processDataManager;
        this.backgroundDispatcher = backgroundDispatcher;
        this.previousNotificationType = b.GENERAL;
        this.previousSessionId = "";
        f70.k.d(f70.p0.a(backgroundDispatcher), null, null, new a(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean p(SessionData sessionData) {
        Map<String, ProcessData> mapE = sessionData.e();
        if (mapE == null) {
            Log.d("FirebaseSessions", "No process data map");
            return true;
        }
        boolean zE = this.processDataManager.e(mapE);
        if (zE) {
            Log.d("FirebaseSessions", "Cold app start detected");
        }
        return zE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean q(SessionData sessionData) {
        Map<String, ProcessData> mapE = sessionData.e();
        if (mapE == null) {
            Log.d("FirebaseSessions", "No process data for " + this.processDataManager.a());
            return true;
        }
        boolean zB = this.processDataManager.b(mapE);
        if (zB) {
            Log.d("FirebaseSessions", "Process " + this.processDataManager.a() + " is stale");
        }
        return zB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean r(SessionData sessionData) {
        Time backgroundTime = sessionData.getBackgroundTime();
        if (backgroundTime == null) {
            Log.d("FirebaseSessions", "Session " + sessionData.getSessionDetails().getSessionId() + " has not backgrounded yet");
            return false;
        }
        boolean z11 = y60.b.n(this.timeProvider.a().c(backgroundTime), this.sessionsSettings.b()) > 0;
        if (z11) {
            Log.d("FirebaseSessions", "Session " + sessionData.getSessionDetails().getSessionId() + " is expired");
        }
        return z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(java.lang.String r6, ww.t0.b r7, kotlin.coroutines.Continuation<? super l30.j0> r8) {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ww.t0.s(java.lang.String, ww.t0$b, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // ww.s0
    /* JADX INFO: renamed from: a, reason: from getter */
    public boolean getIsInForeground() {
        return this.isInForeground;
    }

    @Override // ww.s0
    public void b() {
        this.isInForeground = false;
        if (this.localSessionData == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.processDataManager.a());
        f70.k.d(f70.p0.a(this.backgroundDispatcher), null, null, new d(null), 3, null);
    }

    @Override // ww.s0
    public void c() {
        this.isInForeground = true;
        if (this.localSessionData == null) {
            this.pendingForegroundCheck = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
            return;
        }
        SessionData sessionDataO = o();
        Log.d("FirebaseSessions", "App foregrounded on " + this.processDataManager.a());
        if (r(sessionDataO) || q(sessionDataO)) {
            f70.k.d(f70.p0.a(this.backgroundDispatcher), null, null, new e(sessionDataO, null), 3, null);
        }
    }

    public final SessionData o() {
        SessionData sessionData = this.localSessionData;
        if (sessionData != null) {
            return sessionData;
        }
        kotlin.jvm.internal.s.y("localSessionData");
        return null;
    }

    public final void t(SessionData sessionData) {
        kotlin.jvm.internal.s.i(sessionData, "<set-?>");
        this.localSessionData = sessionData;
    }
}
