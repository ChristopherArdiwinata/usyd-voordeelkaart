package com.ovolab.waiting_room.manager;

import android.util.Log;
import com.adyen.threeds2.R;
import com.ovolab.waiting_room.manager.WaitingRoomManagerState;
import f10.WaitingRoomConfiguration;
import f70.k;
import f70.o0;
import gk0.y;
import i70.b0;
import i70.i;
import i70.p0;
import i70.r0;
import k10.CheckQueueData;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import q30.b;
import z30.p;

/* JADX INFO: compiled from: WaitingRoomManager.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0017J\r\u0010\u0019\u001a\u00020\n¢\u0006\u0004\b\u0019\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020$0(8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00062"}, d2 = {"Lcom/ovolab/waiting_room/manager/a;", "", "Li10/a;", "repo", "<init>", "(Li10/a;)V", "", "timeoutMillis", "", "suppressRecheck", "Ll30/j0;", "n", "(JZ)V", "Lf10/a;", "configuration", "Lf70/o0;", "externalScope", "l", "(Lf10/a;Lf70/o0;)V", "", "g", "()Ljava/lang/String;", "i", "()V", "m", "h", "lobbyPageURL", "j", "(Ljava/lang/String;)Ljava/lang/String;", "a", "Li10/a;", "b", "Lf10/a;", "c", "Lf70/o0;", "Li70/b0;", "Lcom/ovolab/waiting_room/manager/WaitingRoomManagerState;", "d", "Li70/b0;", "_managerState", "Li70/p0;", "e", "Li70/p0;", "k", "()Li70/p0;", "managerState", "Ll10/a;", "f", "Ll10/a;", "appBackgroundTimer", "waiting-room_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final i10.a repo;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private WaitingRoomConfiguration configuration;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private o0 externalScope;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final b0<WaitingRoomManagerState> _managerState;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final p0<WaitingRoomManagerState> managerState;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private l10.a appBackgroundTimer;

    /* JADX INFO: renamed from: com.ovolab.waiting_room.manager.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: WaitingRoomManager.kt */
    @f(c = "com.ovolab.waiting_room.manager.WaitingRoomManager$checkQueueAndObserve$1", f = "WaitingRoomManager.kt", l = {49}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class C0295a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f21580a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f21581b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f21582c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f21583d;

        C0295a(Continuation<? super C0295a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return a.this.new C0295a(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((C0295a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.f21583d;
            String str = "";
            try {
                if (i11 == 0) {
                    v.b(obj);
                    String strG = a.this.g();
                    WaitingRoomConfiguration waitingRoomConfiguration = a.this.configuration;
                    String siteID = waitingRoomConfiguration != null ? waitingRoomConfiguration.getSiteID() : null;
                    if (siteID == null) {
                        siteID = "";
                    }
                    WaitingRoomConfiguration waitingRoomConfiguration2 = a.this.configuration;
                    String language = waitingRoomConfiguration2 != null ? waitingRoomConfiguration2.getLanguage() : null;
                    if (language == null) {
                        language = "";
                    }
                    Log.d("MANAGER", "  ↳ calling repo.checkQueue(baseUrl=" + strG + ", siteId=" + siteID + ", language=" + language + ")");
                    i10.a aVar = a.this.repo;
                    this.f21580a = l.a(strG);
                    this.f21581b = l.a(siteID);
                    this.f21582c = l.a(language);
                    this.f21583d = 1;
                    obj = aVar.a(strG, siteID, language, this);
                    if (obj == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    v.b(obj);
                }
                y yVar = (y) obj;
                Log.d("MANAGER", "  ↳ response received: isSuccessful=" + yVar.g() + ", code=" + yVar.b() + ", body=" + yVar.a());
                if (!yVar.g() || yVar.a() == null) {
                    String str2 = "HTTP Error: " + yVar.b();
                    Log.e("MANAGER", "  ↳ unsuccessful response → " + str2);
                    a.this._managerState.setValue(new WaitingRoomManagerState.Error(str2));
                } else {
                    CheckQueueData checkQueueData = (CheckQueueData) yVar.a();
                    Log.d("MANAGER", "  ↳ wrEnabled=" + (checkQueueData != null ? checkQueueData.getWrEnabled() : null) + ", status=" + (checkQueueData != null ? checkQueueData.getStatus() : null) + ", token=" + (checkQueueData != null ? checkQueueData.getToken() : null) + ", lobbyPageURL=" + (checkQueueData != null ? checkQueueData.getLobbyPageURL() : null));
                    if (!(checkQueueData != null ? s.e(checkQueueData.getWrEnabled(), kotlin.coroutines.jvm.internal.b.a(true)) : false)) {
                        Log.d("MANAGER", "  ↳ wrEnabled=false → setting state to Proceed");
                        a.this._managerState.setValue(WaitingRoomManagerState.d.f21570a);
                        a.this.h();
                    } else if (checkQueueData.getStatus() == k10.b.WAITING) {
                        boolean z11 = a.this._managerState.getValue() instanceof WaitingRoomManagerState.Waiting;
                        Log.d("MANAGER", "  ↳ status=WAITING, isAlreadyOnWaitingRoom=" + z11);
                        String strJ = a.this.j(checkQueueData.getLobbyPageURL());
                        String token = checkQueueData.getToken();
                        if (token != null) {
                            str = token;
                        }
                        Log.d("MANAGER", "  ↳ setting state to Waiting(lobbyUrl=" + strJ + ", token=" + str + ")");
                        a.this._managerState.setValue(new WaitingRoomManagerState.Waiting(strJ, str));
                        WaitingRoomConfiguration waitingRoomConfiguration3 = a.this.configuration;
                        Log.d("MANAGER", "  ↳ starting session timer with delay=" + (waitingRoomConfiguration3 != null ? kotlin.coroutines.jvm.internal.b.e(waitingRoomConfiguration3.getDelay()) : null) + ", suppressRecheck=" + z11);
                        a aVar2 = a.this;
                        WaitingRoomConfiguration waitingRoomConfiguration4 = aVar2.configuration;
                        aVar2.n(waitingRoomConfiguration4 != null ? waitingRoomConfiguration4.getDelay() : 0L, z11);
                    } else {
                        Log.d("MANAGER", "  ↳ status=" + checkQueueData.getStatus() + " (not WAITING) → setting state to Proceed");
                        a.this._managerState.setValue(WaitingRoomManagerState.d.f21570a);
                        a.this.h();
                    }
                }
            } catch (Exception e11) {
                Log.e("MANAGER", "  ↳ exception in checkQueueAndObserve: " + e11.getMessage(), e11);
                b0 b0Var = a.this._managerState;
                String message = e11.getMessage();
                if (message == null) {
                    message = "An unknown error occurred";
                }
                b0Var.setValue(new WaitingRoomManagerState.Error(message));
            }
            return j0.f45804a;
        }
    }

    public a(i10.a repo) {
        s.i(repo, "repo");
        this.repo = repo;
        b0<WaitingRoomManagerState> b0VarA = r0.a(WaitingRoomManagerState.c.f21569a);
        this._managerState = b0VarA;
        this.managerState = i.b(b0VarA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n(long timeoutMillis, final boolean suppressRecheck) {
        l10.a aVar = this.appBackgroundTimer;
        if (aVar != null) {
            aVar.a();
        }
        l10.a aVar2 = new l10.a(new z30.a() { // from class: h10.a
            @Override // z30.a
            public final Object invoke() {
                return com.ovolab.waiting_room.manager.a.o(suppressRecheck, this);
            }
        }, new z30.l() { // from class: h10.b
            @Override // z30.l
            public final Object invoke(Object obj) {
                return com.ovolab.waiting_room.manager.a.p(suppressRecheck, this, ((Boolean) obj).booleanValue());
            }
        });
        aVar2.b(timeoutMillis);
        this.appBackgroundTimer = aVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o(boolean z11, a aVar) {
        if (!z11) {
            aVar._managerState.setValue(WaitingRoomManagerState.c.f21569a);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(boolean z11, a aVar, boolean z12) {
        if (z12 && !z11) {
            aVar.i();
        }
        return j0.f45804a;
    }

    public final String g() {
        WaitingRoomConfiguration waitingRoomConfiguration = this.configuration;
        return String.valueOf(waitingRoomConfiguration != null ? waitingRoomConfiguration.getApiBaseUrl() : null);
    }

    public final void h() {
        l10.a aVar = this.appBackgroundTimer;
        if (aVar != null) {
            aVar.a();
        }
        this.appBackgroundTimer = null;
    }

    public final void i() {
        Log.d("MANAGER", "checkQueueAndObserve() called");
        Log.d("MANAGER", "  ↳ current state: " + this._managerState.getValue());
        Log.d("MANAGER", "  ↳ externalScope is null: " + (this.externalScope == null));
        Log.d("MANAGER", "  ↳ configuration is null: " + (this.configuration == null));
        this._managerState.setValue(WaitingRoomManagerState.a.f21567a);
        Log.d("MANAGER", "  ↳ state set to Checking");
        o0 o0Var = this.externalScope;
        if (o0Var == null || k.d(o0Var, null, null, new C0295a(null), 3, null) == null) {
            Log.e("MANAGER", "  ↳ externalScope is null — coroutine NOT launched!");
        }
    }

    public final String j(String lobbyPageURL) {
        WaitingRoomConfiguration waitingRoomConfiguration = this.configuration;
        return "https://" + (waitingRoomConfiguration != null ? waitingRoomConfiguration.getWebBaseUrl() : null) + lobbyPageURL;
    }

    public final p0<WaitingRoomManagerState> k() {
        return this.managerState;
    }

    public final void l(WaitingRoomConfiguration configuration, o0 externalScope) {
        s.i(configuration, "configuration");
        s.i(externalScope, "externalScope");
        this.configuration = configuration;
        this.externalScope = externalScope;
    }

    public final void m() {
        this._managerState.setValue(WaitingRoomManagerState.d.f21570a);
        h();
    }
}
