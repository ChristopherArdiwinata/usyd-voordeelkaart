package kotlin;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.compose.runtime.snapshots.g;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import d8.j;
import d8.s;
import e8.LambdaAction;
import f70.a0;
import f70.b2;
import f70.e2;
import i70.b0;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC3870l3;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3837g5;
import kotlin.C3877m3;
import kotlin.C3881n0;
import kotlin.C3886n5;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3856j3;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.u;
import l30.j0;
import l30.v;
import l6.l;
import z30.p;

/* JADX INFO: renamed from: f8.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppWidgetSession.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 ]2\u00020\u0001:\u0005^_`7*BY\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00180\u001e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001f\u0010 J \u0010#\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020!H\u0096@¢\u0006\u0004\b#\u0010$J \u0010%\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b%\u0010&J \u0010(\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0018H\u0016¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0018H\u0086@¢\u0006\u0004\b,\u0010-J\u0018\u0010/\u001a\u00020\u00182\u0006\u0010.\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b/\u00100J\u0018\u00103\u001a\u00020\u00182\u0006\u00102\u001a\u000201H\u0086@¢\u0006\u0004\b3\u00104J\u0010\u00106\u001a\u000205H\u0086@¢\u0006\u0004\b6\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u00109R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010:R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010=R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010>R/\u0010E\u001a\u0004\u0018\u00010\u00102\b\u0010?\u001a\u0004\u0018\u00010\u00108B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR/\u0010K\u001a\u0004\u0018\u00010\u00062\b\u0010?\u001a\u0004\u0018\u00010\u00068B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bF\u0010@\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR(\u0010Q\u001a\u0014\u0012\u0004\u0012\u000201\u0012\n\u0012\b\u0012\u0004\u0012\u00020N0M0L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010U\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\"\u0010\\\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010W0V8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[¨\u0006d²\u0006\u000e\u0010b\u001a\u00020a8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010c\u001a\u00020\u000e8\nX\u008a\u0084\u0002"}, d2 = {"Lf8/e;", "Lo8/g;", "Lf8/e0;", "widget", "Lf8/c;", "id", "Landroid/os/Bundle;", "initialOptions", "Lp8/a;", "configManager", "Landroid/content/ComponentName;", "lambdaReceiver", "Lf8/g1;", "sizeMode", "", "shouldPublish", "", "initialGlanceState", "<init>", "(Lf8/e0;Lf8/c;Landroid/os/Bundle;Lp8/a;Landroid/content/ComponentName;Lf8/g1;ZLjava/lang/Object;)V", "Landroid/content/Context;", "context", "", "throwable", "Ll30/j0;", "x", "(Landroid/content/Context;Ljava/lang/Throwable;)V", "Lf8/a1;", "u", "()Lf8/a1;", "Lkotlin/Function0;", "j", "(Landroid/content/Context;)Lz30/p;", "Ld8/p;", "root", "h", "(Landroid/content/Context;Ld8/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "(Landroid/content/Context;Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "event", "i", "(Landroid/content/Context;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "()V", "C", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "newOptions", "B", "(Landroid/os/Bundle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "key", "y", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lf70/b2;", m20.a.f49006c, "d", "Lf8/e0;", "Lf8/c;", "Lp8/a;", "g", "Landroid/content/ComponentName;", "Lf8/g1;", "Z", "<set-?>", "Lz3/i2;", "v", "()Ljava/lang/Object;", "z", "(Ljava/lang/Object;)V", "glanceState", "k", "w", "()Landroid/os/Bundle;", "A", "(Landroid/os/Bundle;)V", "options", "", "", "Le8/f;", "l", "Ljava/util/Map;", "lambdas", "Lf70/a0;", "m", "Lf70/a0;", "parentJob", "Li70/b0;", "Landroid/widget/RemoteViews;", "n", "Li70/b0;", "getLastRemoteViews$glance_appwidget_release", "()Li70/b0;", "lastRemoteViews", "o", "a", "b", "c", "Ll6/l;", "minSize", "configIsReady", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1911e extends o8.g {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final a f27602o = new a(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f27603p = 8;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final AbstractC1912e0 widget;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final AppWidgetId id;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final p8.a configManager;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final ComponentName lambdaReceiver;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC1919g1 sizeMode;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final boolean shouldPublish;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 glanceState;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 options;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private Map<String, ? extends List<LambdaAction>> lambdas;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final a0 parentJob;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final b0<RemoteViews> lastRemoteViews;

    /* JADX INFO: renamed from: f8.e$a */
    /* JADX INFO: compiled from: AppWidgetSession.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lf8/e$a;", "", "<init>", "()V", "", "DEBUG", "Z", "", "TAG", "Ljava/lang/String;", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: f8.e$b */
    /* JADX INFO: compiled from: AppWidgetSession.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lf8/e$b;", "", "", "key", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final String key;

        public b(String str) {
            this.key = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getKey() {
            return this.key;
        }
    }

    /* JADX INFO: renamed from: f8.e$c */
    /* JADX INFO: compiled from: AppWidgetSession.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lf8/e$c;", "", "Landroid/os/Bundle;", "newOptions", "<init>", "(Landroid/os/Bundle;)V", "a", "Landroid/os/Bundle;", "()Landroid/os/Bundle;", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Bundle newOptions;

        public c(Bundle bundle) {
            this.newOptions = bundle;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Bundle getNewOptions() {
            return this.newOptions;
        }
    }

    /* JADX INFO: renamed from: f8.e$d */
    /* JADX INFO: compiled from: AppWidgetSession.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lf8/e$d;", "", "<init>", "()V", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f27617a = new d();

        private d() {
        }
    }

    /* JADX INFO: renamed from: f8.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AppWidgetSession.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lf8/e$e;", "", "Lf70/a0;", "job", "<init>", "(Lf70/a0;)V", "a", "Lf70/a0;", "()Lf70/a0;", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class C0393e {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final a0 job;

        public C0393e(a0 a0Var) {
            this.job = a0Var;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a0 getJob() {
            return this.job;
        }
    }

    /* JADX INFO: renamed from: f8.e$f */
    /* JADX INFO: compiled from: AppWidgetSession.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.glance.appwidget.AppWidgetSession", f = "AppWidgetSession.kt", l = {165, 192, 192, 192, 192}, m = "processEmittableTree")
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f27619a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f27620b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f27621c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f27622d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f27624f;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f27622d = obj;
            this.f27624f |= Integer.MIN_VALUE;
            return C1911e.this.h(null, null, this);
        }
    }

    /* JADX INFO: renamed from: f8.e$g */
    /* JADX INFO: compiled from: AppWidgetSession.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.glance.appwidget.AppWidgetSession", f = "AppWidgetSession.kt", l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SYNC_FAILED}, m = "processEvent")
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class g extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f27625a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f27626b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f27628d;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f27626b = obj;
            this.f27628d |= Integer.MIN_VALUE;
            return C1911e.this.i(null, null, this);
        }
    }

    /* JADX INFO: renamed from: f8.e$h */
    /* JADX INFO: compiled from: AppWidgetSession.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "(Lz3/q;I)V"}, k = 3, mv = {1, 8, 0})
    static final class h extends u implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f27629b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C1911e f27630c;

        /* JADX INFO: renamed from: f8.e$h$a */
        /* JADX INFO: compiled from: AppWidgetSession.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "b", "(Lz3/q;I)V"}, k = 3, mv = {1, 8, 0})
        static final class a extends u implements p<InterfaceC3901q, Integer, j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C1911e f27631b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Context f27632c;

            /* JADX INFO: renamed from: f8.e$h$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AppWidgetSession.kt */
            @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {1, 8, 0})
            static final class C0394a extends u implements z30.a<j0> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ C1911e f27633b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0394a(C1911e c1911e) {
                    super(0);
                    this.f27633b = c1911e;
                }

                public final void a() {
                    this.f27633b.v();
                }

                @Override // z30.a
                public /* bridge */ /* synthetic */ j0 invoke() {
                    a();
                    return j0.f45804a;
                }
            }

            /* JADX INFO: renamed from: f8.e$h$a$b */
            /* JADX INFO: compiled from: AppWidgetSession.kt */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.glance.appwidget.AppWidgetSession$provideGlance$1$1$configIsReady$2$1", f = "AppWidgetSession.kt", l = {R.styleable.AppCompatTheme_windowFixedWidthMinor}, m = "invokeSuspend")
            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lz3/j3;", "", "Ll30/j0;", "<anonymous>", "(Lz3/j3;)V"}, k = 3, mv = {1, 8, 0})
            static final class b extends m implements p<InterfaceC3856j3<Boolean>, Continuation<? super j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f27634a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private /* synthetic */ Object f27635b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ C1911e f27636c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ Context f27637d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ InterfaceC3848i2<l> f27638e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(C1911e c1911e, Context context, InterfaceC3848i2<l> interfaceC3848i2, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f27636c = c1911e;
                    this.f27637d = context;
                    this.f27638e = interfaceC3848i2;
                }

                @Override // z30.p
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public final Object invoke(InterfaceC3856j3<Boolean> interfaceC3856j3, Continuation<? super j0> continuation) {
                    return ((b) create(interfaceC3856j3, continuation)).invokeSuspend(j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                    b bVar = new b(this.f27636c, this.f27637d, this.f27638e, continuation);
                    bVar.f27635b = obj;
                    return bVar;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    InterfaceC3856j3 interfaceC3856j3;
                    p8.c<?> cVarE;
                    Object objF = q30.b.f();
                    int i11 = this.f27634a;
                    if (i11 == 0) {
                        v.b(obj);
                        InterfaceC3856j3 interfaceC3856j32 = (InterfaceC3856j3) this.f27635b;
                        if (this.f27636c.v() != null || (cVarE = this.f27636c.widget.e()) == null) {
                            interfaceC3856j3 = interfaceC3856j32;
                            obj = null;
                        } else {
                            C1911e c1911e = this.f27636c;
                            Context context = this.f27637d;
                            p8.a aVar = c1911e.configManager;
                            String key = c1911e.getKey();
                            this.f27635b = interfaceC3856j32;
                            this.f27634a = 1;
                            Object objA = aVar.a(context, cVarE, key, this);
                            if (objA == objF) {
                                return objF;
                            }
                            interfaceC3856j3 = interfaceC3856j32;
                            obj = objA;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        interfaceC3856j3 = (InterfaceC3856j3) this.f27635b;
                        v.b(obj);
                    }
                    g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
                    C1911e c1911e2 = this.f27636c;
                    Context context2 = this.f27637d;
                    InterfaceC3848i2<l> interfaceC3848i2 = this.f27638e;
                    androidx.compose.runtime.snapshots.b bVarO = g.Companion.o(companion, null, null, 3, null);
                    try {
                        androidx.compose.runtime.snapshots.g gVarL = bVarO.l();
                        try {
                            if (C1914f.l(c1911e2.id)) {
                                AppWidgetManager appWidgetManagerJ = C1914f.j(context2);
                                a.d(interfaceC3848i2, C1914f.a(context2.getResources().getDisplayMetrics(), appWidgetManagerJ, c1911e2.id.getAppWidgetId()));
                                if (c1911e2.w() == null) {
                                    c1911e2.A(appWidgetManagerJ.getAppWidgetOptions(c1911e2.id.getAppWidgetId()));
                                }
                            }
                            if (obj != null) {
                                c1911e2.z(obj);
                            }
                            interfaceC3856j3.setValue(kotlin.coroutines.jvm.internal.b.a(true));
                            j0 j0Var = j0.f45804a;
                            bVarO.s(gVarL);
                            bVarO.C().a();
                            bVarO.d();
                            return j0.f45804a;
                        } catch (Throwable th2) {
                            bVarO.s(gVarL);
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        bVarO.d();
                        throw th3;
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C1911e c1911e, Context context) {
                super(2);
                this.f27631b = c1911e;
                this.f27632c = context;
            }

            private static final long c(InterfaceC3848i2<l> interfaceC3848i2) {
                return interfaceC3848i2.getValue().getPackedValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void d(InterfaceC3848i2<l> interfaceC3848i2, long j11) {
                interfaceC3848i2.setValue(l.c(j11));
            }

            private static final boolean e(InterfaceC3928t5<Boolean> interfaceC3928t5) {
                return interfaceC3928t5.getValue().booleanValue();
            }

            public final void b(InterfaceC3901q interfaceC3901q, int i11) {
                InterfaceC3901q interfaceC3901q2;
                if ((i11 & 3) == 2 && interfaceC3901q.k()) {
                    interfaceC3901q.N();
                    return;
                }
                if (C3804c0.m()) {
                    C3804c0.q(1688971311, i11, -1, "androidx.glance.appwidget.AppWidgetSession.provideGlance.<anonymous>.<anonymous> (AppWidgetSession.kt:116)");
                }
                interfaceC3901q.D(1881995740);
                Object objE = interfaceC3901q.E();
                InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
                j0 j0Var = null;
                if (objE == companion.a()) {
                    objE = C3886n5.e(l.c(l.INSTANCE.b()), null, 2, null);
                    interfaceC3901q.w(objE);
                }
                InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
                interfaceC3901q.W();
                Boolean bool = Boolean.FALSE;
                interfaceC3901q.D(1881999935);
                boolean zX = interfaceC3901q.X(this.f27631b) | interfaceC3901q.X(this.f27632c) | interfaceC3901q.X(interfaceC3848i2);
                C1911e c1911e = this.f27631b;
                Context context = this.f27632c;
                Object objE2 = interfaceC3901q.E();
                if (zX || objE2 == companion.a()) {
                    objE2 = new b(c1911e, context, interfaceC3848i2, null);
                    interfaceC3901q.w(objE2);
                }
                interfaceC3901q.W();
                if (e(C3837g5.m(bool, (p) objE2, interfaceC3901q, 6))) {
                    interfaceC3901q.D(-1786326291);
                    interfaceC3901q.D(1882039614);
                    C1911e c1911e2 = this.f27631b;
                    Context context2 = this.f27632c;
                    Object objE3 = interfaceC3901q.E();
                    if (objE3 == companion.a()) {
                        objE3 = C1914f.n(c1911e2.widget, context2, c1911e2.id);
                        interfaceC3901q.w(objE3);
                    }
                    interfaceC3901q.W();
                    interfaceC3901q2 = interfaceC3901q;
                    p pVar = (p) C3837g5.a((i70.g) objE3, null, null, interfaceC3901q, 48, 2).getValue();
                    interfaceC3901q2.D(1882043230);
                    if (pVar != null) {
                        C1916f1.a(this.f27631b.sizeMode, c(interfaceC3848i2), pVar, interfaceC3901q2, 0);
                        j0Var = j0.f45804a;
                    }
                    interfaceC3901q2.W();
                    if (j0Var == null) {
                        C1927j0.a(interfaceC3901q2, 0);
                    }
                    interfaceC3901q2.W();
                } else {
                    interfaceC3901q2 = interfaceC3901q;
                    interfaceC3901q2.D(-1786102688);
                    C1927j0.a(interfaceC3901q2, 0);
                    interfaceC3901q2.W();
                }
                interfaceC3901q2.D(1882053955);
                boolean zX2 = interfaceC3901q2.X(this.f27631b);
                C1911e c1911e3 = this.f27631b;
                Object objE4 = interfaceC3901q2.E();
                if (zX2 || objE4 == companion.a()) {
                    objE4 = new C0394a(c1911e3);
                    interfaceC3901q2.w(objE4);
                }
                interfaceC3901q2.W();
                C3833g1.h((z30.a) objE4, interfaceC3901q2, 0);
                if (C3804c0.m()) {
                    C3804c0.p();
                }
            }

            @Override // z30.p
            public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
                b(interfaceC3901q, num.intValue());
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(Context context, C1911e c1911e) {
            super(2);
            this.f27629b = context;
            this.f27630c = c1911e;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if ((i11 & 3) == 2 && interfaceC3901q.k()) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-1784282257, i11, -1, "androidx.glance.appwidget.AppWidgetSession.provideGlance.<anonymous> (AppWidgetSession.kt:110)");
            }
            C3877m3<Context> c3877m3D = j.a().d(this.f27629b);
            C3877m3<s> c3877m3D2 = j.b().d(this.f27630c.id);
            AbstractC3870l3<Bundle> abstractC3870l3A = C1932l.a();
            Bundle bundleW = this.f27630c.w();
            if (bundleW == null) {
                bundleW = Bundle.EMPTY;
            }
            C3881n0.d(new C3877m3[]{c3877m3D, c3877m3D2, abstractC3870l3A.d(bundleW), j.d().d(this.f27630c.v())}, h4.m.b(interfaceC3901q, 1688971311, true, new a(this.f27630c, this.f27629b)), interfaceC3901q, 48);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: f8.e$i */
    /* JADX INFO: compiled from: AppWidgetSession.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.glance.appwidget.AppWidgetSession", f = "AppWidgetSession.kt", l = {273}, m = "waitForReady")
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class i extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f27639a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f27640b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f27642d;

        i(Continuation<? super i> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f27640b = obj;
            this.f27642d |= Integer.MIN_VALUE;
            return C1911e.this.D(this);
        }
    }

    public /* synthetic */ C1911e(AbstractC1912e0 abstractC1912e0, AppWidgetId appWidgetId, Bundle bundle, p8.a aVar, ComponentName componentName, InterfaceC1919g1 interfaceC1919g1, boolean z11, Object obj, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC1912e0, appWidgetId, (i11 & 4) != 0 ? null : bundle, (i11 & 8) != 0 ? p8.b.f61098a : aVar, (i11 & 16) != 0 ? null : componentName, (i11 & 32) != 0 ? abstractC1912e0.getSizeMode() : interfaceC1919g1, (i11 & 64) != 0 ? true : z11, (i11 & 128) != 0 ? null : obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(Bundle bundle) {
        this.options.setValue(bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object v() {
        return this.glanceState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final Bundle w() {
        return (Bundle) this.options.getValue();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void x(Context context, Throwable throwable) throws Throwable {
        C1914f.m(throwable);
        if (!this.shouldPublish) {
            throw throwable;
        }
        AbstractC1912e0 abstractC1912e0 = this.widget;
        AppWidgetId appWidgetId = this.id;
        abstractC1912e0.f(context, appWidgetId, appWidgetId.getAppWidgetId(), throwable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z(Object obj) {
        this.glanceState.setValue(obj);
    }

    public final Object B(Bundle bundle, Continuation<? super j0> continuation) {
        Object objL = l(new c(bundle), continuation);
        return objL == q30.b.f() ? objL : j0.f45804a;
    }

    public final Object C(Continuation<? super j0> continuation) {
        Object objL = l(d.f27617a, continuation);
        return objL == q30.b.f() ? objL : j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object D(kotlin.coroutines.Continuation<? super f70.b2> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof kotlin.C1911e.i
            if (r0 == 0) goto L13
            r0 = r5
            f8.e$i r0 = (kotlin.C1911e.i) r0
            int r1 = r0.f27642d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f27642d = r1
            goto L18
        L13:
            f8.e$i r0 = new f8.e$i
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f27640b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f27642d
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r0 = r0.f27639a
            f8.e$e r0 = (kotlin.C1911e.C0393e) r0
            l30.v.b(r5)
            goto L4f
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L35:
            l30.v.b(r5)
            f8.e$e r5 = new f8.e$e
            f70.a0 r2 = r4.parentJob
            f70.a0 r2 = f70.d2.a(r2)
            r5.<init>(r2)
            r0.f27639a = r5
            r0.f27642d = r3
            java.lang.Object r0 = r4.l(r5, r0)
            if (r0 != r1) goto L4e
            return r1
        L4e:
            r0 = r5
        L4f:
            f70.a0 r5 = r0.getJob()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C1911e.D(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // o8.g
    public void e() {
        b2.a.a(this.parentJob, null, 1, null);
    }

    @Override // o8.g
    public Object f(Context context, Throwable th2, Continuation<? super j0> continuation) throws Throwable {
        x(context, th2);
        return j0.f45804a;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:0|2|(2:4|(1:6)(1:7))(0)|8|(1:(1:(4:18|46|60|61)(1:(2:15|16)(3:17|55|56)))(1:19))(2:20|(2:22|23)(3:24|(1:27)|59))|28|64|29|(2:31|(1:33)(2:37|38))|34|39|(1:41)|42|43|(3:(0)|(0)|(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00af, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0113, code lost:
    
        if (r15.d(r4) == r5) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x011c, code lost:
    
        r6.x(r12, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x011f, code lost:
    
        r4.f27619a = null;
        r4.f27620b = null;
        r4.f27621c = null;
        r4.f27624f = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x012b, code lost:
    
        if (r15.d(r4) != r5) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x012e, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x012f, code lost:
    
        r4.f27619a = r0;
        r4.f27620b = null;
        r4.f27621c = null;
        r4.f27624f = 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x013b, code lost:
    
        if (r15.d(r4) != r5) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0144, code lost:
    
        r4.f27619a = null;
        r4.f27620b = null;
        r4.f27621c = null;
        r4.f27624f = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0150, code lost:
    
        if (r15.d(r4) != r5) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    @Override // o8.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object h(android.content.Context r21, d8.p r22, kotlin.coroutines.Continuation<? super java.lang.Boolean> r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C1911e.h(android.content.Context, d8.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // o8.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object i(android.content.Context r7, java.lang.Object r8, kotlin.coroutines.Continuation<? super l30.j0> r9) {
        /*
            Method dump skipped, instruction units count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C1911e.i(android.content.Context, java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // o8.g
    public p<InterfaceC3901q, Integer, j0> j(Context context) {
        return h4.m.c(-1784282257, true, new h(context, this));
    }

    @Override // o8.g
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public RemoteViewsRoot b() {
        return new RemoteViewsRoot(50);
    }

    public final Object y(String str, Continuation<? super j0> continuation) {
        Object objL = l(new b(str), continuation);
        return objL == q30.b.f() ? objL : j0.f45804a;
    }

    public C1911e(AbstractC1912e0 abstractC1912e0, AppWidgetId appWidgetId, Bundle bundle, p8.a aVar, ComponentName componentName, InterfaceC1919g1 interfaceC1919g1, boolean z11, Object obj) {
        super(C1914f.q(appWidgetId));
        this.widget = abstractC1912e0;
        this.id = appWidgetId;
        this.configManager = aVar;
        this.lambdaReceiver = componentName;
        this.sizeMode = interfaceC1919g1;
        this.shouldPublish = z11;
        if (C1914f.k(appWidgetId)) {
            if (componentName == null) {
                throw new IllegalArgumentException("If the AppWidgetSession is not created for a bound widget, you must provide a lambda action receiver");
            }
            if (z11) {
                throw new IllegalArgumentException("Cannot publish RemoteViews to AppWidgetManager since we are not running for a bound widget");
            }
        }
        this.glanceState = C3837g5.i(obj, C3837g5.k());
        this.options = C3837g5.i(bundle, C3837g5.k());
        this.lambdas = r0.i();
        this.parentJob = e2.b(null, 1, null);
        this.lastRemoteViews = i70.r0.a(null);
    }
}
