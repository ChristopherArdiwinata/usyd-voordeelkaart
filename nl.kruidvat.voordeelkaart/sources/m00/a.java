package m00;

import android.content.Context;
import android.os.Build;
import com.adyen.threeds2.R;
import f70.b2;
import f70.e1;
import f70.k;
import f70.o0;
import gk0.y;
import i70.b0;
import i70.i;
import i70.p0;
import i70.r0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import o00.ConfigResponse;
import x60.r;
import z30.p;

/* JADX INFO: compiled from: ConfigurationManager.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u0010\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001(BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u0004\u0018\u00010\u0004*\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u000eH\u0086@¢\u0006\u0004\b\u0019\u0010\u0010J#\u0010\u001c\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001a\u001a\u00020\u00042\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001c\u0010\u0012J/\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001d2\u0006\u0010\u001a\u001a\u00020\u00042\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010!\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010 2\u0006\u0010\u001a\u001a\u00020\u00042\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b!\u0010\"J-\u0010&\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010 \"\u000e\b\u0001\u0010$*\b\u0012\u0004\u0012\u00028\u00010#2\u0006\u0010%\u001a\u00028\u0001¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010+R\u0016\u0010\n\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010+R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010;\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010C\u001a\u0004\u0018\u00010@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR$\u0010K\u001a\u0004\u0018\u00010D8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR$\u0010O\u001a\u0004\u0018\u00010D8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010F\u001a\u0004\bM\u0010H\"\u0004\bN\u0010JR\u001a\u0010T\u001a\b\u0012\u0004\u0012\u00020Q0P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u001d\u0010Y\u001a\b\u0012\u0004\u0012\u00020Q0U8\u0006¢\u0006\f\n\u0004\b\u0017\u0010V\u001a\u0004\bW\u0010XR\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020Q0P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010SR\u001d\u0010\\\u001a\b\u0012\u0004\u0012\u00020Q0U8\u0006¢\u0006\f\n\u0004\b\u001e\u0010V\u001a\u0004\b[\u0010X¨\u0006]"}, d2 = {"Lm00/a;", "", "Landroid/content/Context;", "context", "", "encryptionKey", "pathLocalConfiguration", "", "buildVersion", "buildName", "prefix", "userAgent", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Ll30/j0;", "y", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "B", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "versionConfigurationUrl", "z", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lf70/b2;", "n", "()Lf70/b2;", "A", "key", "subTree", "r", "", "p", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "T", "u", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;", "", "E", "configKey", "t", "(Ljava/lang/Enum;)Ljava/lang/Object;", "a", "Landroid/content/Context;", "b", "Ljava/lang/String;", "c", "I", "d", "e", "Lf70/o0;", "f", "Lf70/o0;", "scope", "Lo00/a;", "g", "Lo00/a;", "service", "Lp00/c;", "h", "Lp00/c;", "cryptoUtils", "Lp00/e;", "i", "Lp00/e;", "encryptConfig", "Lm00/b;", "j", "Lm00/b;", "storage", "Lp00/b;", "k", "Lp00/b;", "o", "()Lp00/b;", "C", "(Lp00/b;)V", "currentConfig", "l", "w", m20.a.f49006c, "versionConfig", "Li70/b0;", "Lm00/a$a;", "m", "Li70/b0;", "_state", "Li70/p0;", "Li70/p0;", "q", "()Li70/p0;", "state", "_versionState", "x", "versionState", "config_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String pathLocalConfiguration;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int buildVersion;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String buildName;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String prefix;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final o0 scope;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final o00.a service;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final p00.c cryptoUtils;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final p00.e encryptConfig;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final m00.b storage;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private p00.b currentConfig;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private p00.b versionConfig;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final b0<AbstractC0717a> _state;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final p0<AbstractC0717a> state;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final b0<AbstractC0717a> _versionState;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final p0<AbstractC0717a> versionState;

    /* JADX INFO: renamed from: m00.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConfigurationManager.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lm00/a$a;", "", "<init>", "()V", "c", "b", "a", "Lm00/a$a$a;", "Lm00/a$a$b;", "Lm00/a$a$c;", "config_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static abstract class AbstractC0717a {

        /* JADX INFO: renamed from: m00.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ConfigurationManager.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lm00/a$a$a;", "Lm00/a$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "config_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final /* data */ class C0718a extends AbstractC0717a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0718a f48937a = new C0718a();

            private C0718a() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof C0718a);
            }

            public int hashCode() {
                return -712655482;
            }

            public String toString() {
                return "Loaded";
            }
        }

        /* JADX INFO: renamed from: m00.a$a$b */
        /* JADX INFO: compiled from: ConfigurationManager.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lm00/a$a$b;", "Lm00/a$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "config_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final /* data */ class b extends AbstractC0717a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final b f48938a = new b();

            private b() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return -380410575;
            }

            public String toString() {
                return "Readable";
            }
        }

        /* JADX INFO: renamed from: m00.a$a$c */
        /* JADX INFO: compiled from: ConfigurationManager.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lm00/a$a$c;", "Lm00/a$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "config_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final /* data */ class c extends AbstractC0717a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final c f48939a = new c();

            private c() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof c);
            }

            public int hashCode() {
                return 855842298;
            }

            public String toString() {
                return "Uninitialized";
            }
        }

        public /* synthetic */ AbstractC0717a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private AbstractC0717a() {
        }
    }

    /* JADX INFO: compiled from: ConfigurationManager.kt */
    @f(c = "com.ovolab.common.config.ConfigurationManager$firstInit$1", f = "ConfigurationManager.kt", l = {R.styleable.AppCompatTheme_colorSwitchThumbNormal}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 1, 0})
    static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f48940a;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return a.this.new b(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f48940a;
            if (i11 == 0) {
                v.b(obj);
                a aVar = a.this;
                this.f48940a = 1;
                if (aVar.y(this) == objF) {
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

    /* JADX INFO: compiled from: ConfigurationManager.kt */
    @f(c = "com.ovolab.common.config.ConfigurationManager$load$2", f = "ConfigurationManager.kt", l = {R.styleable.AppCompatTheme_listPreferredItemPaddingLeft, R.styleable.AppCompatTheme_panelMenuListTheme}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 1, 0})
    static final class c extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f48942a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f48943b;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return a.this.new c(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:43:0x0121, code lost:
        
            if (r12 == r0) goto L44;
         */
        /* JADX WARN: Removed duplicated region for block: B:53:0x0146  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.io.IOException {
            /*
                Method dump skipped, instruction units count: 368
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: m00.a.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: ConfigurationManager.kt */
    @f(c = "com.ovolab.common.config.ConfigurationManager$loadVersion$2", f = "ConfigurationManager.kt", l = {111}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 1, 0})
    static final class d extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f48945a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f48947c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f48947c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return a.this.new d(this.f48947c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            ConfigResponse configResponse;
            Object value;
            Object value2;
            Object objF = q30.b.f();
            int i11 = this.f48945a;
            try {
                if (i11 == 0) {
                    v.b(obj);
                    b0 b0Var = a.this._versionState;
                    do {
                        value2 = b0Var.getValue();
                    } while (!b0Var.d(value2, AbstractC0717a.c.f48939a));
                    o00.a aVar = a.this.service;
                    String str = this.f48947c;
                    this.f48945a = 1;
                    obj = aVar.a(str, this);
                    if (obj == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    v.b(obj);
                }
                configResponse = (ConfigResponse) ((y) obj).a();
            } catch (Exception unused) {
                configResponse = null;
            }
            if (configResponse != null) {
                a aVar2 = a.this;
                aVar2.D(new p00.b(configResponse, aVar2.cryptoUtils, a.this.prefix));
                lk0.a.INSTANCE.a("Completed versionConfig", new Object[0]);
            }
            b0 b0Var2 = a.this._versionState;
            do {
                value = b0Var2.getValue();
            } while (!b0Var2.d(value, AbstractC0717a.C0718a.f48937a));
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConfigurationManager.kt */
    @f(c = "com.ovolab.common.config.ConfigurationManager$reloadVersion$2", f = "ConfigurationManager.kt", l = {R.styleable.AppCompatTheme_windowMinWidthMinor}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 1, 0})
    static final class e extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f48948a;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return a.this.new e(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f48948a;
            if (i11 == 0) {
                v.b(obj);
                p00.b currentConfig = a.this.getCurrentConfig();
                String strK = currentConfig != null ? p00.b.k(currentConfig, p00.d.VersionConfigurationURL, null, 2, null) : null;
                lk0.a.INSTANCE.a("Called reload version url: " + strK, new Object[0]);
                if (strK == null) {
                    return null;
                }
                a aVar = a.this;
                this.f48948a = 1;
                if (aVar.z(strK, this) == objF) {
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

    public a(Context context, String encryptionKey, String pathLocalConfiguration, int i11, String buildName, String str, String str2) {
        s.i(context, "context");
        s.i(encryptionKey, "encryptionKey");
        s.i(pathLocalConfiguration, "pathLocalConfiguration");
        s.i(buildName, "buildName");
        this.context = context;
        this.pathLocalConfiguration = pathLocalConfiguration;
        this.buildVersion = i11;
        this.buildName = buildName;
        this.prefix = str;
        this.scope = f70.p0.b();
        this.service = new o00.b(str2).getService();
        p00.c cVar = new p00.c(encryptionKey, Build.VERSION.SDK_INT >= 26 ? "AES_128/CBC/PKCS5PADDING" : "AES/CBC/PKCS5PADDING");
        this.cryptoUtils = cVar;
        m00.b bVar = null;
        this.encryptConfig = new p00.e(cVar, null, 2, null);
        try {
            bVar = new m00.b(context);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        this.storage = bVar;
        AbstractC0717a.c cVar2 = AbstractC0717a.c.f48939a;
        b0<AbstractC0717a> b0VarA = r0.a(cVar2);
        this._state = b0VarA;
        this.state = i.b(b0VarA);
        b0<AbstractC0717a> b0VarA2 = r0.a(cVar2);
        this._versionState = b0VarA2;
        this.versionState = i.b(b0VarA2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String B(String str, String str2) {
        if (str != null) {
            return r.P(str, "{config-version-name}", str2, false, 4, null);
        }
        return null;
    }

    public static /* synthetic */ String s(a aVar, String str, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        return aVar.r(str, str2);
    }

    public static /* synthetic */ Object v(a aVar, String str, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        return aVar.u(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object y(Continuation<? super j0> continuation) {
        Object objG = f70.i.g(e1.b(), new c(null), continuation);
        return objG == q30.b.f() ? objG : j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object z(String str, Continuation<? super j0> continuation) {
        Object objG = f70.i.g(e1.b(), new d(str, null), continuation);
        return objG == q30.b.f() ? objG : j0.f45804a;
    }

    public final Object A(Continuation<? super j0> continuation) {
        return f70.i.g(e1.b(), new e(null), continuation);
    }

    public final void C(p00.b bVar) {
        this.currentConfig = bVar;
    }

    public final void D(p00.b bVar) {
        this.versionConfig = bVar;
    }

    public final b2 n() {
        return k.d(this.scope, e1.b(), null, new b(null), 2, null);
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final p00.b getCurrentConfig() {
        return this.currentConfig;
    }

    public final Map<String, Object> p(String key, String subTree) {
        s.i(key, "key");
        p00.b bVar = this.currentConfig;
        if (bVar != null) {
            return bVar.d(key, subTree);
        }
        return null;
    }

    public final p0<AbstractC0717a> q() {
        return this.state;
    }

    public final String r(String key, String subTree) {
        s.i(key, "key");
        p00.b bVar = this.currentConfig;
        if (bVar != null) {
            return bVar.g(key, subTree);
        }
        return null;
    }

    public final <T, E extends Enum<E>> T t(E configKey) {
        s.i(configKey, "configKey");
        p00.b bVar = this.currentConfig;
        if (bVar != null) {
            return (T) p00.b.n(bVar, configKey.name(), null, 2, null);
        }
        return null;
    }

    public final <T> T u(String key, String subTree) {
        s.i(key, "key");
        p00.b bVar = this.currentConfig;
        if (bVar != null) {
            return (T) bVar.l(key, subTree);
        }
        return null;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final p00.b getVersionConfig() {
        return this.versionConfig;
    }

    public final p0<AbstractC0717a> x() {
        return this.versionState;
    }
}
