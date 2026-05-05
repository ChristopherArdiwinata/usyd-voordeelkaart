package zw;

import android.util.Log;
import com.adyen.threeds2.R;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import org.json.JSONObject;
import ww.ApplicationInfo;
import ww.w0;
import y60.b;
import z30.p;

/* JADX INFO: compiled from: RemoteSettings.kt */
/* JADX INFO: loaded from: classes4.dex */
@Singleton
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\b\u0001\u0018\u0000 +2\u00020\u0001:\u0001\u0015B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001bR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u0004\u0018\u00010\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010#R\u0016\u0010'\u001a\u0004\u0018\u00010%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010&R\u0016\u0010*\u001a\u0004\u0018\u00010(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010)¨\u0006,"}, d2 = {"Lzw/d;", "Lzw/o;", "Lww/w0;", "timeProvider", "Lzv/e;", "firebaseInstallationsApi", "Lww/b;", "appInfo", "Lzw/a;", "configsFetcher", "Lzw/l;", "settingsCache", "<init>", "(Lww/w0;Lzv/e;Lww/b;Lzw/a;Lzw/l;)V", "", "s", "i", "(Ljava/lang/String;)Ljava/lang/String;", "Ll30/j0;", "d", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lww/w0;", "b", "Lzv/e;", "c", "Lww/b;", "Lzw/a;", "e", "Lzw/l;", "Lo70/a;", "f", "Lo70/a;", "fetchInProgress", "", "()Ljava/lang/Boolean;", "sessionEnabled", "Ly60/b;", "()Ly60/b;", "sessionRestartTimeout", "", "()Ljava/lang/Double;", "samplingRate", "g", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d implements o {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final a f93625g = new a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f93626h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final x60.o f93627i;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final w0 timeProvider;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final zv.e firebaseInstallationsApi;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ApplicationInfo appInfo;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final zw.a configsFetcher;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final l settingsCache;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final o70.a fetchInProgress;

    /* JADX INFO: compiled from: RemoteSettings.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lzw/d$a;", "", "<init>", "()V", "", "defaultCacheDuration", "I", "a", "()I", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return d.f93626h;
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: RemoteSettings.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.google.firebase.sessions.settings.RemoteSettings", f = "RemoteSettings.kt", l = {165, R.styleable.AppCompatTheme_listPopupWindowStyle, R.styleable.AppCompatTheme_searchViewStyle}, m = "updateSettings")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f93634a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f93635b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f93636c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f93638e;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f93636c = obj;
            this.f93638e |= Integer.MIN_VALUE;
            return d.this.d(this);
        }
    }

    /* JADX INFO: compiled from: RemoteSettings.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.google.firebase.sessions.settings.RemoteSettings$updateSettings$2$1", f = "RemoteSettings.kt", l = {R.styleable.AppCompatTheme_windowNoTitle}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lorg/json/JSONObject;", "it", "Ll30/j0;", "<anonymous>", "(Lorg/json/JSONObject;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements p<JSONObject, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f93639a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f93640b;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(JSONObject jSONObject, Continuation<? super j0> continuation) {
            return ((c) create(jSONObject, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            c cVar = d.this.new c(continuation);
            cVar.f93640b = obj;
            return cVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:44:0x00c0  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x00c5  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x00f0 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                Method dump skipped, instruction units count: 244
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: zw.d.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: zw.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RemoteSettings.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.google.firebase.sessions.settings.RemoteSettings$updateSettings$2$2", f = "RemoteSettings.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "msg", "Ll30/j0;", "<anonymous>", "(Ljava/lang/String;)V"}, k = 3, mv = {2, 0, 0})
    static final class C1363d extends kotlin.coroutines.jvm.internal.m implements p<String, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f93642a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f93643b;

        C1363d(Continuation<? super C1363d> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(String str, Continuation<? super j0> continuation) {
            return ((C1363d) create(str, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            C1363d c1363d = new C1363d(continuation);
            c1363d.f93643b = obj;
            return c1363d;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f93642a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.f93643b));
            return j0.f45804a;
        }
    }

    static {
        b.Companion companion = y60.b.INSTANCE;
        f93626h = (int) y60.b.z(y60.d.C(24, y60.e.HOURS));
        f93627i = new x60.o("/");
    }

    @Inject
    public d(w0 timeProvider, zv.e firebaseInstallationsApi, ApplicationInfo appInfo, zw.a configsFetcher, l settingsCache) {
        s.i(timeProvider, "timeProvider");
        s.i(firebaseInstallationsApi, "firebaseInstallationsApi");
        s.i(appInfo, "appInfo");
        s.i(configsFetcher, "configsFetcher");
        s.i(settingsCache, "settingsCache");
        this.timeProvider = timeProvider;
        this.firebaseInstallationsApi = firebaseInstallationsApi;
        this.appInfo = appInfo;
        this.configsFetcher = configsFetcher;
        this.settingsCache = settingsCache;
        this.fetchInProgress = o70.g.b(false, 1, null);
    }

    private final String i(String s11) {
        return f93627i.k(s11, "");
    }

    @Override // zw.o
    public Boolean a() {
        return this.settingsCache.c();
    }

    @Override // zw.o
    public y60.b b() {
        Integer numD = this.settingsCache.d();
        if (numD == null) {
            return null;
        }
        b.Companion companion = y60.b.INSTANCE;
        return y60.b.l(y60.d.C(numD.intValue(), y60.e.SECONDS));
    }

    @Override // zw.o
    public Double c() {
        return this.settingsCache.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00c4 A[Catch: all -> 0x004f, TRY_LEAVE, TryCatch #2 {all -> 0x004f, blocks: (B:21:0x004a, B:47:0x00b6, B:49:0x00c4, B:52:0x00cf), top: B:64:0x004a }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00cf A[Catch: all -> 0x004f, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x004f, blocks: (B:21:0x004a, B:47:0x00b6, B:49:0x00c4, B:52:0x00cf), top: B:64:0x004a }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // zw.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object d(kotlin.coroutines.Continuation<? super l30.j0> r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zw.d.d(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
