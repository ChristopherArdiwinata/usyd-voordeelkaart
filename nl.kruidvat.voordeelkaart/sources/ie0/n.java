package ie0;

import com.adyen.threeds2.R;
import f70.b2;
import f70.e1;
import j$.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: CountdownUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001f\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00188\u0006¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lie0/n;", "", "Lcom/ovolab/aswgandalf/model/GandalfCountdownComponent;", "component", "<init>", "(Lcom/ovolab/aswgandalf/model/GandalfCountdownComponent;)V", "Lf70/o0;", "coroutineScope", "Ll30/j0;", "d", "(Lf70/o0;)V", "j$/time/LocalDateTime", "a", "Lj$/time/LocalDateTime;", "endDateTime", "Lie0/m;", "b", "Lie0/m;", "type", "Li70/b0;", "Lie0/k;", "c", "Li70/b0;", "_state", "Li70/p0;", "Li70/p0;", "()Li70/p0;", "state", "Lf70/b2;", "e", "Lf70/b2;", "job", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LocalDateTime endDateTime;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final m type;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<Countdown> _state;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final i70.p0<Countdown> state;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private b2 job;

    /* JADX INFO: compiled from: CountdownUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.usecase.CountdownUseCase$start$1", f = "CountdownUseCase.kt", l = {R.styleable.AppCompatTheme_listPopupWindowStyle}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f38273a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f38274b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f38275c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f38276d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f38277e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f38278f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f38279g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        long f38280h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f38281i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.n0<LocalDateTime> f38282j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ n f38283k;

        /* JADX INFO: renamed from: ie0.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CountdownUseCase.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final /* synthetic */ class C0546a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f38284a;

            static {
                int[] iArr = new int[m.values().length];
                try {
                    iArr[m.ONCE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[m.WEEKLY.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[m.MONTHLY.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[m.YEARLY.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f38284a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(kotlin.jvm.internal.n0<LocalDateTime> n0Var, n nVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f38282j = n0Var;
            this.f38283k = nVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f38282j, this.f38283k, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x003d, code lost:
        
            r4 = r2.until(r19.f38282j.f45123a, j$.time.temporal.ChronoUnit.DAYS);
            r6 = r19.f38282j.f45123a.minusDays(r4);
            r7 = r2.until(r6, j$.time.temporal.ChronoUnit.HOURS);
            r9 = r6.minusHours(r7);
            r10 = r2.until(r9, j$.time.temporal.ChronoUnit.MINUTES);
            r12 = r9.minusMinutes(r10);
            r13 = r2.until(r12, j$.time.temporal.ChronoUnit.SECONDS);
            r19.f38283k._state.setValue(new ie0.Countdown(new ie0.CountdownPeriod(r4), new ie0.CountdownPeriod(r7), new ie0.CountdownPeriod(r10), new ie0.CountdownPeriod(r13)));
            r19.f38273a = kotlin.coroutines.jvm.internal.l.a(r2);
            r19.f38274b = kotlin.coroutines.jvm.internal.l.a(r6);
            r19.f38275c = kotlin.coroutines.jvm.internal.l.a(r9);
            r19.f38276d = kotlin.coroutines.jvm.internal.l.a(r12);
            r19.f38277e = r4;
            r19.f38278f = r7;
            r19.f38279g = r10;
            r19.f38280h = r13;
            r19.f38281i = 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x00c0, code lost:
        
            if (f70.y0.b(1000, r19) != r1) goto L14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x00c2, code lost:
        
            return r1;
         */
        /* JADX WARN: Removed duplicated region for block: B:15:0x00c6  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x003d A[EDGE_INSN: B:38:0x003d->B:11:0x003d BREAK  A[LOOP:0: B:9:0x002d->B:45:0x002d], SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r5v4, types: [T, j$.time.LocalDateTime, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r6v8, types: [T, j$.time.LocalDateTime, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r8v3, types: [T, j$.time.LocalDateTime, java.lang.Object] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x00c0 -> B:14:0x00c3). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                Method dump skipped, instruction units count: 345
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ie0.n.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public n(com.ovolab.aswgandalf.model.GandalfCountdownComponent r4) {
        /*
            r3 = this;
            java.lang.String r0 = "component"
            kotlin.jvm.internal.s.i(r4, r0)
            r3.<init>()
            java.lang.String r0 = r4.getGandalfTimingEnd()
            r1 = 0
            if (r0 == 0) goto L14
            j$.time.LocalDateTime r0 = lc0.i3.b(r0)
            goto L15
        L14:
            r0 = r1
        L15:
            r3.endDateTime = r0
            java.lang.String r4 = r4.getGandalfReschedule()
            if (r4 == 0) goto L54
            int r0 = r4.hashCode()
            r2 = -791707519(0xffffffffd0cf8081, float:-2.7850443E10)
            if (r0 == r2) goto L49
            r2 = -734561654(0xffffffffd4377a8a, float:-3.1521395E12)
            if (r0 == r2) goto L3d
            r2 = 1236635661(0x49b5900d, float:1487361.6)
            if (r0 == r2) goto L31
            goto L54
        L31:
            java.lang.String r0 = "monthly"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L3a
            goto L54
        L3a:
            ie0.m r4 = ie0.m.MONTHLY
            goto L56
        L3d:
            java.lang.String r0 = "yearly"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L46
            goto L54
        L46:
            ie0.m r4 = ie0.m.YEARLY
            goto L56
        L49:
            java.lang.String r0 = "weekly"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L54
            ie0.m r4 = ie0.m.WEEKLY
            goto L56
        L54:
            ie0.m r4 = ie0.m.ONCE
        L56:
            r3.type = r4
            i70.b0 r4 = i70.r0.a(r1)
            r3._state = r4
            i70.p0 r4 = i70.i.b(r4)
            r3.state = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ie0.n.<init>(com.ovolab.aswgandalf.model.GandalfCountdownComponent):void");
    }

    public final i70.p0<Countdown> c() {
        return this.state;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [T, j$.time.LocalDateTime] */
    public final void d(f70.o0 coroutineScope) {
        kotlin.jvm.internal.s.i(coroutineScope, "coroutineScope");
        b2 b2Var = this.job;
        if (b2Var != null) {
            b2.a.a(b2Var, null, 1, null);
        }
        this._state.setValue(null);
        kotlin.jvm.internal.n0 n0Var = new kotlin.jvm.internal.n0();
        ?? r22 = this.endDateTime;
        if (r22 == 0) {
            return;
        }
        n0Var.f45123a = r22;
        this.job = f70.k.d(coroutineScope, e1.a(), null, new a(n0Var, this, null), 2, null);
    }
}
