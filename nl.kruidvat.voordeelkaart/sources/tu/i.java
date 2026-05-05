package tu;

import android.os.Looper;
import com.adyen.threeds2.R;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.s;
import tu.i;
import x60.r;

/* JADX INFO: compiled from: CrashlyticsWorkers.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u00112\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\tR\u0014\u0010\u0010\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\t¨\u0006\u0012"}, d2 = {"Ltu/i;", "", "Ljava/util/concurrent/ExecutorService;", "backgroundExecutorService", "blockingExecutorService", "<init>", "(Ljava/util/concurrent/ExecutorService;Ljava/util/concurrent/ExecutorService;)V", "Ltu/e;", "a", "Ltu/e;", "common", "b", "diskWrite", "c", "dataCollect", "d", "network", "e", "com.google.firebase-firebase-crashlytics"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f74200f;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final e common;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final e diskWrite;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final e dataCollect;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final e network;

    /* JADX INFO: renamed from: tu.i$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CrashlyticsWorkers.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0006J+\u0010\u000e\u001a\u00020\r2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0012\u0010\u0003R\u001c\u0010\u0016\u001a\n \u0013*\u0004\u0018\u00010\u000b0\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R(\u0010\u0017\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0017\u0010\u0018\u0012\u0004\b\u001c\u0010\u0003\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Ltu/i$a;", "", "<init>", "()V", "", "r", "()Z", "q", "p", "Lkotlin/Function0;", "isCorrectThread", "", "failureMessage", "Ll30/j0;", "m", "(Lz30/a;Lz30/a;)V", "k", "i", "g", "kotlin.jvm.PlatformType", "o", "()Ljava/lang/String;", "threadName", "enforcement", "Z", "n", "s", "(Z)V", "getEnforcement$annotations", "com.google.firebase-firebase-crashlytics"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {

        /* JADX INFO: renamed from: tu.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CrashlyticsWorkers.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        /* synthetic */ class C1116a extends p implements z30.a<Boolean> {
            C1116a(Object obj) {
                super(0, obj, Companion.class, "isBackgroundThread", "isBackgroundThread()Z", 0);
            }

            @Override // z30.a
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                return Boolean.valueOf(((Companion) this.receiver).p());
            }
        }

        /* JADX INFO: renamed from: tu.i$a$b */
        /* JADX INFO: compiled from: CrashlyticsWorkers.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        /* synthetic */ class b extends p implements z30.a<Boolean> {
            b(Object obj) {
                super(0, obj, Companion.class, "isBlockingThread", "isBlockingThread()Z", 0);
            }

            @Override // z30.a
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                return Boolean.valueOf(((Companion) this.receiver).q());
            }
        }

        /* JADX INFO: renamed from: tu.i$a$c */
        /* JADX INFO: compiled from: CrashlyticsWorkers.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        /* synthetic */ class c extends p implements z30.a<Boolean> {
            c(Object obj) {
                super(0, obj, Companion.class, "isNotMainThread", "isNotMainThread()Z", 0);
            }

            @Override // z30.a
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                return Boolean.valueOf(((Companion) this.receiver).r());
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String h() {
            return "Must be called on a background thread, was called on " + i.INSTANCE.o() + com.modiface.mfecommon.utils.h.f20778d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String j() {
            return "Must be called on a blocking thread, was called on " + i.INSTANCE.o() + com.modiface.mfecommon.utils.h.f20778d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String l() {
            return "Must not be called on a main thread, was called on " + i.INSTANCE.o() + com.modiface.mfecommon.utils.h.f20778d;
        }

        private final void m(z30.a<Boolean> isCorrectThread, z30.a<String> failureMessage) {
            if (isCorrectThread.invoke().booleanValue()) {
                return;
            }
            pu.g.f().b(failureMessage.invoke());
            n();
        }

        private final String o() {
            return Thread.currentThread().getName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean p() {
            String strO = o();
            s.h(strO, "<get-threadName>(...)");
            return r.b0(strO, "Firebase Background Thread #", false, 2, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean q() {
            String strO = o();
            s.h(strO, "<get-threadName>(...)");
            return r.b0(strO, "Firebase Blocking Thread #", false, 2, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean r() {
            return !Looper.getMainLooper().isCurrentThread();
        }

        public final void g() {
            m(new C1116a(this), new z30.a() { // from class: tu.f
                @Override // z30.a
                public final Object invoke() {
                    return i.Companion.h();
                }
            });
        }

        public final void i() {
            m(new b(this), new z30.a() { // from class: tu.h
                @Override // z30.a
                public final Object invoke() {
                    return i.Companion.j();
                }
            });
        }

        public final void k() {
            m(new c(this), new z30.a() { // from class: tu.g
                @Override // z30.a
                public final Object invoke() {
                    return i.Companion.l();
                }
            });
        }

        public final boolean n() {
            return i.f74200f;
        }

        public final void s(boolean z11) {
            i.f74200f = z11;
        }

        private Companion() {
        }
    }

    public i(ExecutorService backgroundExecutorService, ExecutorService blockingExecutorService) {
        s.i(backgroundExecutorService, "backgroundExecutorService");
        s.i(blockingExecutorService, "blockingExecutorService");
        this.common = new e(backgroundExecutorService);
        this.diskWrite = new e(backgroundExecutorService);
        this.dataCollect = new e(backgroundExecutorService);
        this.network = new e(blockingExecutorService);
    }

    public static final void c() {
        INSTANCE.g();
    }

    public static final void d() {
        INSTANCE.i();
    }

    public static final void e() {
        INSTANCE.k();
    }

    public static final void f(boolean z11) {
        INSTANCE.s(z11);
    }
}
