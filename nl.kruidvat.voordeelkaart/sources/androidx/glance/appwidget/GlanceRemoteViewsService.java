package androidx.glance.appwidget;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.widget.RemoteViews;
import android.widget.RemoteViewsService;
import com.adyen.threeds2.R;
import f70.b2;
import f70.j;
import f70.o0;
import java.lang.reflect.InvocationTargetException;
import kotlin.AbstractC1912e0;
import kotlin.AbstractC1924i0;
import kotlin.AppWidgetId;
import kotlin.C1959v0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import l30.j0;
import l30.v;
import o8.k;
import z30.p;

/* JADX INFO: compiled from: GlanceRemoteViewsService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0002\t\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Landroidx/glance/appwidget/GlanceRemoteViewsService;", "Landroid/widget/RemoteViewsService;", "<init>", "()V", "Landroid/content/Intent;", "intent", "Landroid/widget/RemoteViewsService$RemoteViewsFactory;", "onGetViewFactory", "(Landroid/content/Intent;)Landroid/widget/RemoteViewsService$RemoteViewsFactory;", "a", "b", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class GlanceRemoteViewsService extends RemoteViewsService {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final d f7279b = new d();

    /* JADX INFO: renamed from: androidx.glance.appwidget.GlanceRemoteViewsService$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: GlanceRemoteViewsService.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0013¨\u0006\u0019"}, d2 = {"Landroidx/glance/appwidget/GlanceRemoteViewsService$a;", "", "<init>", "()V", "", "appWidgetId", "viewId", "", "sizeInfo", "Landroidx/glance/appwidget/c;", "c", "(IILjava/lang/String;)Landroidx/glance/appwidget/c;", "Ll30/j0;", "d", "(IILjava/lang/String;)V", "remoteCollectionItems", "e", "(IILjava/lang/String;Landroidx/glance/appwidget/c;)V", "EXTRA_SIZE_INFO", "Ljava/lang/String;", "EXTRA_VIEW_ID", "Landroidx/glance/appwidget/d;", "InMemoryStore", "Landroidx/glance/appwidget/d;", "TAG", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final c c(int appWidgetId, int viewId, String sizeInfo) {
            c cVarA;
            synchronized (GlanceRemoteViewsService.f7279b) {
                cVarA = GlanceRemoteViewsService.f7279b.a(appWidgetId, viewId, sizeInfo);
            }
            return cVarA;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void d(int appWidgetId, int viewId, String sizeInfo) {
            synchronized (GlanceRemoteViewsService.f7279b) {
                GlanceRemoteViewsService.f7279b.c(appWidgetId, viewId, sizeInfo);
                j0 j0Var = j0.f45804a;
            }
        }

        public final void e(int appWidgetId, int viewId, String sizeInfo, c remoteCollectionItems) {
            synchronized (GlanceRemoteViewsService.f7279b) {
                GlanceRemoteViewsService.f7279b.d(appWidgetId, viewId, sizeInfo, remoteCollectionItems);
                j0 j0Var = j0.f45804a;
            }
        }

        private Companion() {
        }
    }

    @Override // android.widget.RemoteViewsService
    public RemoteViewsService.RemoteViewsFactory onGetViewFactory(Intent intent) {
        int intExtra = intent.getIntExtra("appWidgetId", -1);
        if (intExtra == -1) {
            throw new IllegalStateException("No app widget id was present in the intent");
        }
        int intExtra2 = intent.getIntExtra("androidx.glance.widget.extra.view_id", -1);
        if (intExtra2 == -1) {
            throw new IllegalStateException("No view id was present in the intent");
        }
        String stringExtra = intent.getStringExtra("androidx.glance.widget.extra.size_info");
        if (stringExtra == null || stringExtra.length() == 0) {
            throw new IllegalStateException("No size info was present in the intent");
        }
        return new b(this, intExtra, intExtra2, stringExtra);
    }

    /* JADX INFO: compiled from: GlanceRemoteViewsService.kt */
    @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\rJ\u000f\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0019\u0010\rJ\u000f\u0010\u001a\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\rJ\u000f\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0011\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0004H\u0016¢\u0006\u0004\b$\u0010\u001cJ\u0017\u0010&\u001a\u00020%2\u0006\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010.R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00100¨\u00061"}, d2 = {"Landroidx/glance/appwidget/GlanceRemoteViewsService$b;", "Landroid/widget/RemoteViewsService$RemoteViewsFactory;", "Landroid/content/Context;", "context", "", "appWidgetId", "viewId", "", "size", "<init>", "(Landroid/content/Context;IILjava/lang/String;)V", "Ll30/j0;", "g", "()V", "Lf8/c;", "glanceId", "h", "(Lf8/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lf8/e0;", "d", "()Lf8/e0;", "Landroidx/glance/appwidget/c;", "f", "()Landroidx/glance/appwidget/c;", "onCreate", "onDataSetChanged", "onDestroy", "getCount", "()I", "position", "Landroid/widget/RemoteViews;", "getViewAt", "(I)Landroid/widget/RemoteViews;", "", "e", "()Ljava/lang/Void;", "getViewTypeCount", "", "getItemId", "(I)J", "", "hasStableIds", "()Z", "a", "Landroid/content/Context;", "b", "I", "c", "Ljava/lang/String;", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements RemoteViewsService.RemoteViewsFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Context context;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final int appWidgetId;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final int viewId;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final String size;

        /* JADX INFO: compiled from: GlanceRemoteViewsService.kt */
        @f(c = "androidx.glance.appwidget.GlanceRemoteViewsService$GlanceRemoteViewsFactory$loadData$1", f = "GlanceRemoteViewsService.kt", l = {R.styleable.AppCompatTheme_tooltipForegroundColor}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "", "<anonymous>", "(Lf70/o0;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
        static final class a extends m implements p<o0, Continuation<? super Object>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f7284a;

            a(Continuation<? super a> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return b.this.new a(continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(o0 o0Var, Continuation<Object> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f7284a;
                try {
                    if (i11 == 0) {
                        v.b(obj);
                        AppWidgetId appWidgetId = new AppWidgetId(b.this.appWidgetId);
                        b bVar = b.this;
                        this.f7284a = 1;
                        if (bVar.h(appWidgetId, this) == objF) {
                            return objF;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        v.b(obj);
                    }
                    return j0.f45804a;
                } catch (ClosedSendChannelException e11) {
                    return kotlin.coroutines.jvm.internal.b.d(Log.e("GlanceRemoteViewService", "Error when trying to start session for list items", e11));
                }
            }

            @Override // z30.p
            public /* bridge */ /* synthetic */ Object invoke(o0 o0Var, Continuation<? super Object> continuation) {
                return invoke2(o0Var, (Continuation<Object>) continuation);
            }
        }

        /* JADX INFO: renamed from: androidx.glance.appwidget.GlanceRemoteViewsService$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: GlanceRemoteViewsService.kt */
        @f(c = "androidx.glance.appwidget.GlanceRemoteViewsService$GlanceRemoteViewsFactory", f = "GlanceRemoteViewsService.kt", l = {132, 142, 145}, m = "startSessionIfNeededAndWaitUntilReady")
        @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C0084b extends kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f7286a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f7287b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f7289d;

            C0084b(Continuation<? super C0084b> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f7287b = obj;
                this.f7289d |= Integer.MIN_VALUE;
                return b.this.h(null, this);
            }
        }

        /* JADX INFO: compiled from: GlanceRemoteViewsService.kt */
        @f(c = "androidx.glance.appwidget.GlanceRemoteViewsService$GlanceRemoteViewsFactory$startSessionIfNeededAndWaitUntilReady$job$1$1", f = "GlanceRemoteViewsService.kt", l = {133, 138, 140}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo8/k;", "Lf70/b2;", "<anonymous>", "(Lo8/k;)Lf70/b2;"}, k = 3, mv = {1, 8, 0})
        static final class c extends m implements p<k, Continuation<? super b2>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f7290a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f7291b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ AppWidgetId f7293d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ AbstractC1912e0 f7294e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(AppWidgetId appWidgetId, AbstractC1912e0 abstractC1912e0, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f7293d = appWidgetId;
                this.f7294e = abstractC1912e0;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(k kVar, Continuation<? super b2> continuation) {
                return ((c) create(kVar, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                c cVar = b.this.new c(this.f7293d, this.f7294e, continuation);
                cVar.f7291b = obj;
                return cVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:25:0x0099 A[RETURN] */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r19) {
                /*
                    r18 = this;
                    r0 = r18
                    java.lang.Object r1 = q30.b.f()
                    int r2 = r0.f7290a
                    r3 = 0
                    r4 = 3
                    r5 = 2
                    r6 = 1
                    if (r2 == 0) goto L32
                    if (r2 == r6) goto L28
                    if (r2 == r5) goto L20
                    if (r2 != r4) goto L18
                    l30.v.b(r19)
                    return r19
                L18:
                    java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                    java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                    r1.<init>(r2)
                    throw r1
                L20:
                    java.lang.Object r2 = r0.f7291b
                    o8.k r2 = (o8.k) r2
                    l30.v.b(r19)
                    goto L7d
                L28:
                    java.lang.Object r2 = r0.f7291b
                    o8.k r2 = (o8.k) r2
                    l30.v.b(r19)
                    r6 = r19
                    goto L50
                L32:
                    l30.v.b(r19)
                    java.lang.Object r2 = r0.f7291b
                    o8.k r2 = (o8.k) r2
                    androidx.glance.appwidget.GlanceRemoteViewsService$b r7 = androidx.glance.appwidget.GlanceRemoteViewsService.b.this
                    android.content.Context r7 = androidx.glance.appwidget.GlanceRemoteViewsService.b.b(r7)
                    f8.c r8 = r0.f7293d
                    java.lang.String r8 = kotlin.C1914f.q(r8)
                    r0.f7291b = r2
                    r0.f7290a = r6
                    java.lang.Object r6 = r2.d(r7, r8, r0)
                    if (r6 != r1) goto L50
                    goto L98
                L50:
                    java.lang.Boolean r6 = (java.lang.Boolean) r6
                    boolean r6 = r6.booleanValue()
                    if (r6 == 0) goto L59
                    return r3
                L59:
                    androidx.glance.appwidget.GlanceRemoteViewsService$b r6 = androidx.glance.appwidget.GlanceRemoteViewsService.b.this
                    android.content.Context r6 = androidx.glance.appwidget.GlanceRemoteViewsService.b.b(r6)
                    f8.e r7 = new f8.e
                    f8.e0 r8 = r0.f7294e
                    f8.c r9 = r0.f7293d
                    r16 = 252(0xfc, float:3.53E-43)
                    r17 = 0
                    r10 = 0
                    r11 = 0
                    r12 = 0
                    r13 = 0
                    r14 = 0
                    r15 = 0
                    r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
                    r0.f7291b = r2
                    r0.f7290a = r5
                    java.lang.Object r5 = r2.a(r6, r7, r0)
                    if (r5 != r1) goto L7d
                    goto L98
                L7d:
                    f8.c r5 = r0.f7293d
                    java.lang.String r5 = kotlin.C1914f.q(r5)
                    o8.g r2 = r2.c(r5)
                    java.lang.String r5 = "null cannot be cast to non-null type androidx.glance.appwidget.AppWidgetSession"
                    kotlin.jvm.internal.s.g(r2, r5)
                    f8.e r2 = (kotlin.C1911e) r2
                    r0.f7291b = r3
                    r0.f7290a = r4
                    java.lang.Object r2 = r2.D(r0)
                    if (r2 != r1) goto L99
                L98:
                    return r1
                L99:
                    return r2
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.glance.appwidget.GlanceRemoteViewsService.b.c.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public b(Context context, int i11, int i12, String str) {
            this.context = context;
            this.appWidgetId = i11;
            this.viewId = i12;
            this.size = str;
        }

        private final AbstractC1912e0 d() throws IllegalAccessException, InstantiationException, InvocationTargetException {
            ComponentName componentName;
            String className;
            AppWidgetProviderInfo appWidgetInfo = AppWidgetManager.getInstance(this.context).getAppWidgetInfo(this.appWidgetId);
            if (appWidgetInfo == null || (componentName = appWidgetInfo.provider) == null || (className = componentName.getClassName()) == null) {
                return null;
            }
            Object objNewInstance = Class.forName(className).getDeclaredConstructor(null).newInstance(null);
            s.g(objNewInstance, "null cannot be cast to non-null type androidx.glance.appwidget.GlanceAppWidgetReceiver");
            return ((AbstractC1924i0) objNewInstance).c();
        }

        private final androidx.glance.appwidget.c f() {
            return GlanceRemoteViewsService.INSTANCE.c(this.appWidgetId, this.viewId, this.size);
        }

        private final void g() throws InterruptedException {
            j.b(null, new a(null), 1, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0064, code lost:
        
            if (r10 == null) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x007a, code lost:
        
            if (r10 == r1) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x008b, code lost:
        
            if (r10.X0(r0) == r1) goto L38;
         */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0083  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0091  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object h(kotlin.AppWidgetId r9, kotlin.coroutines.Continuation<? super l30.j0> r10) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.reflect.InvocationTargetException {
            /*
                r8 = this;
                boolean r0 = r10 instanceof androidx.glance.appwidget.GlanceRemoteViewsService.b.C0084b
                if (r0 == 0) goto L13
                r0 = r10
                androidx.glance.appwidget.GlanceRemoteViewsService$b$b r0 = (androidx.glance.appwidget.GlanceRemoteViewsService.b.C0084b) r0
                int r1 = r0.f7289d
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f7289d = r1
                goto L18
            L13:
                androidx.glance.appwidget.GlanceRemoteViewsService$b$b r0 = new androidx.glance.appwidget.GlanceRemoteViewsService$b$b
                r0.<init>(r10)
            L18:
                java.lang.Object r10 = r0.f7287b
                java.lang.Object r1 = q30.b.f()
                int r2 = r0.f7289d
                r3 = 3
                r4 = 2
                r5 = 1
                r6 = 0
                if (r2 == 0) goto L44
                if (r2 == r5) goto L3c
                if (r2 == r4) goto L38
                if (r2 != r3) goto L30
                l30.v.b(r10)
                goto L8e
            L30:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L38:
                l30.v.b(r10)
                goto L7d
            L3c:
                java.lang.Object r9 = r0.f7286a
                androidx.glance.appwidget.GlanceRemoteViewsService$b r9 = (androidx.glance.appwidget.GlanceRemoteViewsService.b) r9
                l30.v.b(r10)
                goto L62
            L44:
                l30.v.b(r10)
                f8.e0 r10 = r8.d()
                if (r10 == 0) goto L67
                o8.h r2 = o8.j.a()
                androidx.glance.appwidget.GlanceRemoteViewsService$b$c r7 = new androidx.glance.appwidget.GlanceRemoteViewsService$b$c
                r7.<init>(r9, r10, r6)
                r0.f7286a = r8
                r0.f7289d = r5
                java.lang.Object r10 = r2.a(r7, r0)
                if (r10 != r1) goto L61
                goto L8d
            L61:
                r9 = r8
            L62:
                f70.b2 r10 = (f70.b2) r10
                if (r10 != 0) goto L81
                goto L68
            L67:
                r9 = r8
            L68:
                androidx.glance.appwidget.UnmanagedSessionReceiver$a r10 = androidx.glance.appwidget.UnmanagedSessionReceiver.INSTANCE
                int r9 = r9.appWidgetId
                f8.e r9 = r10.a(r9)
                if (r9 == 0) goto L80
                r0.f7286a = r6
                r0.f7289d = r4
                java.lang.Object r10 = r9.D(r0)
                if (r10 != r1) goto L7d
                goto L8d
            L7d:
                f70.b2 r10 = (f70.b2) r10
                goto L81
            L80:
                r10 = r6
            L81:
                if (r10 == 0) goto L91
                r0.f7286a = r6
                r0.f7289d = r3
                java.lang.Object r9 = r10.X0(r0)
                if (r9 != r1) goto L8e
            L8d:
                return r1
            L8e:
                l30.j0 r9 = l30.j0.f45804a
                return r9
            L91:
                l30.j0 r9 = l30.j0.f45804a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.glance.appwidget.GlanceRemoteViewsService.b.h(f8.c, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public Void e() {
            return null;
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public int getCount() {
            return f().b();
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public long getItemId(int position) {
            try {
                return f().c(position);
            } catch (ArrayIndexOutOfBoundsException unused) {
                return -1L;
            }
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public /* bridge */ /* synthetic */ RemoteViews getLoadingView() {
            return (RemoteViews) e();
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public RemoteViews getViewAt(int position) {
            try {
                return f().d(position);
            } catch (ArrayIndexOutOfBoundsException unused) {
                return new RemoteViews(this.context.getPackageName(), C1959v0.S4);
            }
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public int getViewTypeCount() {
            return f().get_viewTypeCount();
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public boolean hasStableIds() {
            return f().getHasStableIds();
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public void onDataSetChanged() throws InterruptedException {
            g();
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public void onDestroy() {
            GlanceRemoteViewsService.INSTANCE.d(this.appWidgetId, this.viewId, this.size);
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public void onCreate() {
        }
    }
}
