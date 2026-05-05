package kotlin;

import android.content.Context;
import com.adyen.threeds2.R;
import d8.k;
import i8.e;
import i8.f;
import i8.g;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import l30.v;
import z30.p;

/* JADX INFO: renamed from: f8.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: WidgetLayout.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u0000 \u001e2\u00020\u0001:\u0001\u0016BU\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\n\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001aR\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001aR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001c¨\u0006\u001f"}, d2 = {"Lf8/l0;", "", "Landroid/content/Context;", "context", "", "Li8/g;", "", "layoutConfig", "nextIndex", "appWidgetId", "", "usedLayoutIds", "existingLayoutIds", "<init>", "(Landroid/content/Context;Ljava/util/Map;IILjava/util/Set;Ljava/util/Set;)V", "Ld8/k;", "layoutRoot", "c", "(Ld8/k;)I", "Ll30/j0;", "d", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Landroid/content/Context;", "b", "Ljava/util/Map;", "I", "e", "Ljava/util/Set;", "f", "g", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1933l0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f27821h = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Map<g, Integer> layoutConfig;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int nextIndex;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int appWidgetId;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Set<Integer> usedLayoutIds;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Set<Integer> existingLayoutIds;

    /* JADX INFO: renamed from: f8.l0$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: WidgetLayout.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0080@¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lf8/l0$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "appWidgetId", "Lf8/l0;", "a", "(Landroid/content/Context;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {

        /* JADX INFO: renamed from: f8.l0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: WidgetLayout.kt */
        @f(c = "androidx.glance.appwidget.LayoutConfiguration$Companion", f = "WidgetLayout.kt", l = {R.styleable.AppCompatTheme_selectableItemBackground}, m = "load$glance_appwidget_release")
        @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C0398a extends d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f27828a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f27829b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ Object f27830c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f27832e;

            C0398a(Continuation<? super C0398a> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f27830c = obj;
                this.f27832e |= Integer.MIN_VALUE;
                return Companion.this.a(null, 0, this);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object a(android.content.Context r10, int r11, kotlin.coroutines.Continuation<? super kotlin.C1933l0> r12) {
            /*
                Method dump skipped, instruction units count: 244
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C1933l0.Companion.a(android.content.Context, int, kotlin.coroutines.Continuation):java.lang.Object");
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: f8.l0$b */
    /* JADX INFO: compiled from: WidgetLayout.kt */
    @f(c = "androidx.glance.appwidget.LayoutConfiguration$save$2", f = "WidgetLayout.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Li8/e;", "config", "<anonymous>", "(Li8/e;)Li8/e;"}, k = 3, mv = {1, 8, 0})
    static final class b extends m implements p<e, Continuation<? super e>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f27833a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f27834b;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(e eVar, Continuation<? super e> continuation) {
            return ((b) create(eVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            b bVar = C1933l0.this.new b(continuation);
            bVar.f27834b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f27833a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            e.a builder = ((e) this.f27834b).toBuilder();
            C1933l0 c1933l0 = C1933l0.this;
            e.a aVar = builder;
            aVar.x(aVar.w());
            aVar.v();
            for (Map.Entry entry : c1933l0.layoutConfig.entrySet()) {
                g gVar = (g) entry.getKey();
                int iIntValue = ((Number) entry.getValue()).intValue();
                if (c1933l0.usedLayoutIds.contains(kotlin.coroutines.jvm.internal.b.d(iIntValue))) {
                    f.a aVarQ = i8.f.Q();
                    aVarQ.u(gVar);
                    aVarQ.v(iIntValue);
                    aVar.u(aVarQ);
                }
            }
            return aVar.build();
        }
    }

    private C1933l0(Context context, Map<g, Integer> map, int i11, int i12, Set<Integer> set, Set<Integer> set2) {
        this.context = context;
        this.layoutConfig = map;
        this.nextIndex = i11;
        this.appWidgetId = i12;
        this.usedLayoutIds = set;
        this.existingLayoutIds = set2;
    }

    public final int c(k layoutRoot) {
        g gVarB = C1949q1.b(this.context, layoutRoot);
        synchronized (this) {
            Integer num = this.layoutConfig.get(gVarB);
            if (num != null) {
                int iIntValue = num.intValue();
                this.usedLayoutIds.add(Integer.valueOf(iIntValue));
                return iIntValue;
            }
            int iB = this.nextIndex;
            while (this.existingLayoutIds.contains(Integer.valueOf(iB))) {
                iB = (iB + 1) % C1942o0.b();
                if (iB == this.nextIndex) {
                    throw new IllegalArgumentException("Cannot assign a valid layout index to the new layout: no free index left.");
                }
            }
            this.nextIndex = (iB + 1) % C1942o0.b();
            this.usedLayoutIds.add(Integer.valueOf(iB));
            this.existingLayoutIds.add(Integer.valueOf(iB));
            this.layoutConfig.put(gVarB, Integer.valueOf(iB));
            return iB;
        }
    }

    public final Object d(Continuation<? super j0> continuation) {
        Object objE = p8.b.f61098a.e(this.context, C1948q0.f27875a, C1949q1.f(this.appWidgetId), new b(null), continuation);
        return objE == q30.b.f() ? objE : j0.f45804a;
    }

    /* synthetic */ C1933l0(Context context, Map map, int i11, int i12, Set set, Set set2, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, map, i11, i12, (i13 & 16) != 0 ? new LinkedHashSet() : set, (i13 & 32) != 0 ? new LinkedHashSet() : set2);
    }
}
