package f80;

import android.app.Application;
import com.adyen.threeds2.R;
import f70.b2;
import f70.e1;
import f70.k;
import f70.l0;
import f70.o0;
import f70.p0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.coroutines.jvm.internal.m;
import l30.j0;
import l30.s;
import l30.v;
import lk0.a;
import nl.kruidvat.customer.app.core.KVApp;
import p30.h;
import x60.r;
import z30.p;
import zm.BrPixel;
import zm.g;
import zm.i;

/* JADX INFO: compiled from: BloomreachRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ+\u0010\r\u001a\u0004\u0018\u00010\u000b*\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R$\u0010\u0019\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001b¨\u0006\u001d"}, d2 = {"Lf80/b;", "", "Landroid/app/Application;", "app", "<init>", "(Landroid/app/Application;)V", "Lf70/b2;", "h", "()Lf70/b2;", "f", "", "", "key", "e", "(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;", "a", "Landroid/app/Application;", "c", "()Landroid/app/Application;", "b", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "g", "(Ljava/lang/String;)V", "currentBaseUrl", "Lf70/o0;", "Lf70/o0;", "mainScope", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Application app;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String currentBaseUrl;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final o0 mainScope;

    /* JADX INFO: compiled from: BloomreachRepository.kt */
    @f(c = "nl.kruidvat.customer.app.analytics.bloomreach.BloomreachRepository$init$1", f = "BloomreachRepository.kt", l = {R.styleable.AppCompatTheme_editTextColor}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f28292a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f28293b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f28294c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f28295d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f28296e;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return b.this.new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            String strE;
            Object objB;
            String str;
            String str2;
            String strE2;
            Object objF = q30.b.f();
            int i11 = this.f28296e;
            if (i11 == 0) {
                v.b(obj);
                Map map = (Map) KVApp.INSTANCE.get().E(aa0.a.Bloomreach);
                String strP = null;
                Map map2 = map != null ? (Map) map.get(nl.kruidvat.customer.app.core.b.c()) : null;
                strE = map2 != null ? b.this.e(map2, "AccountId") : null;
                String strE3 = map2 != null ? b.this.e(map2, "DomainKey") : null;
                if (map2 != null && (strE2 = b.this.e(map2, "BaseUrl")) != null) {
                    strP = r.P(strE2, "{{app-version}}", "6.7.0", false, 4, null);
                }
                if (strE == null || r.q0(strE) || strE3 == null || r.q0(strE3) || strP == null || r.q0(strP)) {
                    a.Companion companion = lk0.a.INSTANCE;
                    companion.b("Error loading Bloomreach configuration.", new Object[0]);
                    companion.b("accountId: " + strE, new Object[0]);
                    companion.b("domainKey: " + strE3, new Object[0]);
                    companion.b("baseUrl: " + strP, new Object[0]);
                    return j0.f45804a;
                }
                f80.c cVar = f80.c.f28311a;
                Application app2 = b.this.getApp();
                this.f28292a = l.a(map2);
                this.f28293b = strE;
                this.f28294c = strE3;
                this.f28295d = strP;
                this.f28296e = 1;
                objB = cVar.b(app2, this);
                if (objB == objF) {
                    return objF;
                }
                str = strP;
                str2 = strE3;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str3 = (String) this.f28295d;
                String str4 = (String) this.f28294c;
                String str5 = (String) this.f28293b;
                v.b(obj);
                str = str3;
                str2 = str4;
                strE = str5;
                objB = obj;
            }
            s sVar = (s) objB;
            String str6 = (String) sVar.a();
            i iVar = (i) sVar.b();
            b.this.g(str);
            ym.a.f90898a.f(new BrPixel(strE, str6, iVar, str, str2, null, false, null, g.EU.getUrl(), null, null, null, null, null, !aa0.f.f1293a.e(), null, 48864, null));
            lk0.a.INSTANCE.a("Bloomreach initialized!", new Object[0]);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: f80.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"f80/b$b", "Lp30/a;", "Lf70/l0;", "Lp30/h;", "context", "", "exception", "Ll30/j0;", "handleException", "(Lp30/h;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class C0400b extends p30.a implements l0 {
        public C0400b(l0.Companion companion) {
            super(companion);
        }

        @Override // f70.l0
        public void handleException(h context, Throwable exception) {
            lk0.a.INSTANCE.c(exception);
            ou.h.a(com.google.firebase.c.f18974a).e(exception);
        }
    }

    /* JADX INFO: compiled from: BloomreachRepository.kt */
    @f(c = "nl.kruidvat.customer.app.analytics.bloomreach.BloomreachRepository$waitForConfigurationCompleted$1", f = "BloomreachRepository.kt", l = {R.styleable.AppCompatTheme_buttonBarNeutralButtonStyle}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f28298a;

        /* JADX INFO: compiled from: BloomreachRepository.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ b f28300a;

            a(b bVar) {
                this.f28300a = bVar;
            }

            @Override // i70.h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(aa0.c cVar, Continuation<? super j0> continuation) {
                this.f28300a.f();
                return j0.f45804a;
            }
        }

        /* JADX INFO: renamed from: f80.b$c$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class C0401b implements i70.g<aa0.c> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i70.g f28301a;

            /* JADX INFO: renamed from: f80.b$c$b$a */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class a<T> implements i70.h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ i70.h f28302a;

                /* JADX INFO: renamed from: f80.b$c$b$a$a, reason: collision with other inner class name */
                @f(c = "nl.kruidvat.customer.app.analytics.bloomreach.BloomreachRepository$waitForConfigurationCompleted$1$invokeSuspend$$inlined$filter$1$2", f = "BloomreachRepository.kt", l = {50}, m = "emit", v = 1)
                @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
                public static final class C0402a extends d {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    /* synthetic */ Object f28303a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    int f28304b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    Object f28305c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    Object f28306d;

                    /* JADX INFO: renamed from: f, reason: collision with root package name */
                    Object f28308f;

                    /* JADX INFO: renamed from: g, reason: collision with root package name */
                    Object f28309g;

                    /* JADX INFO: renamed from: h, reason: collision with root package name */
                    int f28310h;

                    public C0402a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f28303a = obj;
                        this.f28304b |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(i70.h hVar) {
                    this.f28302a = hVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // i70.h
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof f80.b.c.C0401b.a.C0402a
                        if (r0 == 0) goto L13
                        r0 = r7
                        f80.b$c$b$a$a r0 = (f80.b.c.C0401b.a.C0402a) r0
                        int r1 = r0.f28304b
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f28304b = r1
                        goto L18
                    L13:
                        f80.b$c$b$a$a r0 = new f80.b$c$b$a$a
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.f28303a
                        java.lang.Object r1 = q30.b.f()
                        int r2 = r0.f28304b
                        r3 = 1
                        if (r2 == 0) goto L39
                        if (r2 != r3) goto L31
                        java.lang.Object r6 = r0.f28309g
                        i70.h r6 = (i70.h) r6
                        java.lang.Object r6 = r0.f28306d
                        f80.b$c$b$a$a r6 = (f80.b.c.C0401b.a.C0402a) r6
                        l30.v.b(r7)
                        goto L69
                    L31:
                        java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                        java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                        r6.<init>(r7)
                        throw r6
                    L39:
                        l30.v.b(r7)
                        i70.h r7 = r5.f28302a
                        r2 = r6
                        aa0.c r2 = (aa0.c) r2
                        aa0.c r4 = aa0.c.LOADED
                        if (r2 != r4) goto L69
                        java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r6)
                        r0.f28305c = r2
                        java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r0)
                        r0.f28306d = r2
                        java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r6)
                        r0.f28308f = r2
                        java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r7)
                        r0.f28309g = r2
                        r2 = 0
                        r0.f28310h = r2
                        r0.f28304b = r3
                        java.lang.Object r6 = r7.emit(r6, r0)
                        if (r6 != r1) goto L69
                        return r1
                    L69:
                        l30.j0 r6 = l30.j0.f45804a
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: f80.b.c.C0401b.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public C0401b(i70.g gVar) {
                this.f28301a = gVar;
            }

            @Override // i70.g
            public Object collect(i70.h<? super aa0.c> hVar, Continuation continuation) {
                Object objCollect = this.f28301a.collect(new a(hVar), continuation);
                return objCollect == q30.b.f() ? objCollect : j0.f45804a;
            }
        }

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return b.this.new c(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f28298a;
            if (i11 == 0) {
                v.b(obj);
                C0401b c0401b = new C0401b(aa0.b.f1289a.b());
                a aVar = new a(b.this);
                this.f28298a = 1;
                if (c0401b.collect(aVar, this) == objF) {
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

    public b(Application app2) {
        kotlin.jvm.internal.s.i(app2, "app");
        this.app = app2;
        this.mainScope = p0.a(e1.b().plus(new C0400b(l0.INSTANCE)));
        h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String e(Map<String, ? extends Object> map, String str) {
        Object objJ = r0.j(map, str);
        if (objJ != null) {
            return objJ.toString();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final b2 f() {
        return k.d(this.mainScope, null, null, new a(null), 3, null);
    }

    private final b2 h() {
        return k.d(this.mainScope, null, null, new c(null), 3, null);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Application getApp() {
        return this.app;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getCurrentBaseUrl() {
        return this.currentBaseUrl;
    }

    public final void g(String str) {
        this.currentBaseUrl = str;
    }
}
