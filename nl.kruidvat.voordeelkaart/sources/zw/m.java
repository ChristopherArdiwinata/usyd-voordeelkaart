package zw;

import androidx.datastore.core.DataStore;
import com.adyen.threeds2.R;
import f70.o0;
import f70.p0;
import java.util.concurrent.atomic.AtomicReference;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import ww.w0;
import z30.p;

/* JADX INFO: compiled from: SettingsCache.kt */
/* JADX INFO: loaded from: classes4.dex */
@Singleton
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B)\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0007H\u0096@¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001bR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001cR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001eR\u0014\u0010\u0016\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lzw/m;", "Lzw/l;", "Lp30/h;", "backgroundDispatcher", "Lww/w0;", "timeProvider", "Landroidx/datastore/core/DataStore;", "Lzw/h;", "sessionConfigsDataStore", "<init>", "(Lp30/h;Lww/w0;Landroidx/datastore/core/DataStore;)V", "", "b", "()Z", "c", "()Ljava/lang/Boolean;", "", "a", "()Ljava/lang/Double;", "", "d", "()Ljava/lang/Integer;", "sessionConfigs", "Ll30/j0;", "e", "(Lzw/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lp30/h;", "Lww/w0;", "Landroidx/datastore/core/DataStore;", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicReference;", "sessionConfigsAtomicReference", "h", "()Lzw/h;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final p30.h backgroundDispatcher;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final w0 timeProvider;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final DataStore<SessionConfigs> sessionConfigsDataStore;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final AtomicReference<SessionConfigs> sessionConfigsAtomicReference;

    /* JADX INFO: compiled from: SettingsCache.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.google.firebase.sessions.settings.SettingsCacheImpl$1", f = "SettingsCache.kt", l = {R.styleable.AppCompatTheme_listChoiceBackgroundIndicator}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f93680a;

        /* JADX INFO: renamed from: zw.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SettingsCache.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        /* synthetic */ class C1364a implements i70.h, kotlin.jvm.internal.m {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ AtomicReference<SessionConfigs> f93682a;

            C1364a(AtomicReference<SessionConfigs> atomicReference) {
                this.f93682a = atomicReference;
            }

            @Override // kotlin.jvm.internal.m
            public final l30.i<?> c() {
                return new kotlin.jvm.internal.a(2, this.f93682a, AtomicReference.class, "set", "set(Ljava/lang/Object;)V", 4);
            }

            @Override // i70.h
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public final Object emit(SessionConfigs sessionConfigs, Continuation<? super j0> continuation) {
                Object objL = a.l(this.f93682a, sessionConfigs, continuation);
                return objL == q30.b.f() ? objL : j0.f45804a;
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof i70.h) && (obj instanceof kotlin.jvm.internal.m)) {
                    return s.e(c(), ((kotlin.jvm.internal.m) obj).c());
                }
                return false;
            }

            public final int hashCode() {
                return c().hashCode();
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ Object l(AtomicReference atomicReference, SessionConfigs sessionConfigs, Continuation continuation) {
            atomicReference.set(sessionConfigs);
            return j0.f45804a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return m.this.new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f93680a;
            if (i11 == 0) {
                v.b(obj);
                i70.g data = m.this.sessionConfigsDataStore.getData();
                C1364a c1364a = new C1364a(m.this.sessionConfigsAtomicReference);
                this.f93680a = 1;
                if (data.collect(c1364a, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: SettingsCache.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.google.firebase.sessions.settings.SettingsCacheImpl$sessionConfigs$1", f = "SettingsCache.kt", l = {64}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Lzw/h;", "<anonymous>", "(Lf70/o0;)Lzw/h;"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super SessionConfigs>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f93683a;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return m.this.new b(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super SessionConfigs> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f93683a;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            i70.g data = m.this.sessionConfigsDataStore.getData();
            this.f93683a = 1;
            Object objB = i70.i.B(data, this);
            return objB == objF ? objF : objB;
        }
    }

    /* JADX INFO: compiled from: SettingsCache.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.google.firebase.sessions.settings.SettingsCacheImpl", f = "SettingsCache.kt", l = {R.styleable.AppCompatTheme_selectableItemBackgroundBorderless}, m = "updateConfigs")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f93685a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f93687c;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f93685a = obj;
            this.f93687c |= Integer.MIN_VALUE;
            return m.this.e(null, this);
        }
    }

    /* JADX INFO: compiled from: SettingsCache.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.google.firebase.sessions.settings.SettingsCacheImpl$updateConfigs$2", f = "SettingsCache.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lzw/h;", "it", "<anonymous>", "(Lzw/h;)Lzw/h;"}, k = 3, mv = {2, 0, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements p<SessionConfigs, Continuation<? super SessionConfigs>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f93688a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SessionConfigs f93689b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(SessionConfigs sessionConfigs, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f93689b = sessionConfigs;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SessionConfigs sessionConfigs, Continuation<? super SessionConfigs> continuation) {
            return ((d) create(sessionConfigs, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new d(this.f93689b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f93688a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            return this.f93689b;
        }
    }

    @Inject
    public m(@du.a p30.h backgroundDispatcher, w0 timeProvider, DataStore<SessionConfigs> sessionConfigsDataStore) {
        s.i(backgroundDispatcher, "backgroundDispatcher");
        s.i(timeProvider, "timeProvider");
        s.i(sessionConfigsDataStore, "sessionConfigsDataStore");
        this.backgroundDispatcher = backgroundDispatcher;
        this.timeProvider = timeProvider;
        this.sessionConfigsDataStore = sessionConfigsDataStore;
        this.sessionConfigsAtomicReference = new AtomicReference<>();
        f70.k.d(p0.a(backgroundDispatcher), null, null, new a(null), 3, null);
    }

    private final SessionConfigs h() {
        if (this.sessionConfigsAtomicReference.get() == null) {
            androidx.camera.view.i.a(this.sessionConfigsAtomicReference, null, f70.j.b(null, new b(null), 1, null));
        }
        SessionConfigs sessionConfigs = this.sessionConfigsAtomicReference.get();
        s.h(sessionConfigs, "get(...)");
        return sessionConfigs;
    }

    @Override // zw.l
    public Double a() {
        return h().getSessionSamplingRate();
    }

    @Override // zw.l
    public boolean b() {
        Long cacheUpdatedTimeSeconds = h().getCacheUpdatedTimeSeconds();
        Integer cacheDurationSeconds = h().getCacheDurationSeconds();
        return cacheUpdatedTimeSeconds == null || cacheDurationSeconds == null || this.timeProvider.a().getSeconds() - cacheUpdatedTimeSeconds.longValue() >= ((long) cacheDurationSeconds.intValue());
    }

    @Override // zw.l
    public Boolean c() {
        return h().getSessionsEnabled();
    }

    @Override // zw.l
    public Integer d() {
        return h().getSessionTimeoutSeconds();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // zw.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object e(zw.SessionConfigs r6, kotlin.coroutines.Continuation<? super l30.j0> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof zw.m.c
            if (r0 == 0) goto L13
            r0 = r7
            zw.m$c r0 = (zw.m.c) r0
            int r1 = r0.f93687c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f93687c = r1
            goto L18
        L13:
            zw.m$c r0 = new zw.m$c
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f93685a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f93687c
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            l30.v.b(r7)     // Catch: java.io.IOException -> L29
            goto L5d
        L29:
            r6 = move-exception
            goto L47
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            l30.v.b(r7)
            androidx.datastore.core.DataStore<zw.h> r7 = r5.sessionConfigsDataStore     // Catch: java.io.IOException -> L29
            zw.m$d r2 = new zw.m$d     // Catch: java.io.IOException -> L29
            r4 = 0
            r2.<init>(r6, r4)     // Catch: java.io.IOException -> L29
            r0.f93687c = r3     // Catch: java.io.IOException -> L29
            java.lang.Object r6 = r7.updateData(r2, r0)     // Catch: java.io.IOException -> L29
            if (r6 != r1) goto L5d
            return r1
        L47:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r0 = "Failed to update config values: "
            r7.append(r0)
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            java.lang.String r7 = "FirebaseSessions"
            android.util.Log.w(r7, r6)
        L5d:
            l30.j0 r6 = l30.j0.f45804a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: zw.m.e(zw.h, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
