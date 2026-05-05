package v5;

import com.adyen.threeds2.R;
import f2.j0;
import f2.r;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l6.o;
import n5.j;
import n5.k;
import n5.n0;
import z30.l;

/* JADX INFO: compiled from: ThrottledCallbacks.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b*\b\u0001\u0018\u00002\u00020\u0001:\u0001:B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\u000e\u001a\u00020\r2\n\u0010\u0005\u001a\u00060\u0004R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJE\u0010\u0011\u001a\u00020\u000b2\n\u0010\u0005\u001a\u00060\u0004R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0014\u001a\u00020\u00132\n\u0010\u0005\u001a\u00060\u0004R\u00020\u0000H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J5\u0010\u001a\u001a\u00060\u0004R\u00020\u0000*\f\u0012\b\u0012\u00060\u0004R\u00020\u00000\u00162\u0006\u0010\u0018\u001a\u00020\u00172\n\u0010\u0019\u001a\u00060\u0004R\u00020\u0000H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ1\u0010\u001c\u001a\u00020\u0013*\f\u0012\b\u0012\u00060\u0004R\u00020\u00000\u00162\u0006\u0010\u0018\u001a\u00020\u00172\n\u0010\u0019\u001a\u00060\u0004R\u00020\u0000H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ7\u0010#\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\t2\u0006\u0010!\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\u0017¢\u0006\u0004\b#\u0010$JA\u0010.\u001a\u00020-2\u0006\u0010%\u001a\u00020\u00172\u0006\u0010&\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020(2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\r0*¢\u0006\u0004\b.\u0010/J-\u00102\u001a\u00020\r2\u0006\u0010%\u001a\u00020\u00172\u0006\u00100\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b2\u00103J\u0015\u00104\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b4\u00105J\u0015\u00106\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b6\u00105J\u0015\u00107\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b7\u00105J3\u00108\u001a\u00020\r2\n\u0010\u0005\u001a\u00060\u0004R\u00020\u00002\u0006\u00100\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b8\u00109R!\u0010>\u001a\f\u0012\b\u0012\u00060\u0004R\u00020\u00000\u00168\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R(\u0010E\u001a\b\u0018\u00010\u0004R\u00020\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010J\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u00105R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010F\u001a\u0004\bK\u0010H\"\u0004\bL\u00105R\"\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010F\u001a\u0004\bM\u0010H\"\u0004\bN\u00105R\"\u0010Q\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010F\u001a\u0004\bO\u0010H\"\u0004\bP\u00105R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010V¨\u0006W"}, d2 = {"Lv5/f;", "", "<init>", "()V", "Lv5/f$a;", "entry", "Ll6/o;", "windowOffset", "screenOffset", "Lv4/k3;", "viewToWindowMatrix", "", "currentMillis", "Ll30/j0;", "d", "(Lv5/f$a;JJ[FJ)V", "minDeadline", "c", "(Lv5/f$a;JJ[FJJ)J", "", "o", "(Lv5/f$a;)Z", "Lf2/j0;", "", "key", "value", "l", "(Lf2/j0;ILv5/f$a;)Lv5/f$a;", "m", "(Lf2/j0;ILv5/f$a;)Z", "screen", "window", "matrix", "windowWidth", "windowHeight", "q", "(JJ[FII)Z", "id", "throttleMillis", "debounceMillis", "Ln5/j;", "node", "Lkotlin/Function1;", "Lv5/e;", "callback", "Ln5/j$a;", "n", "(IJJLn5/j;Lz30/l;)Ln5/j$a;", "topLeft", "bottomRight", "g", "(IJJJ)V", "f", "(J)V", "e", "p", "h", "(Lv5/f$a;JJJ)V", "a", "Lf2/j0;", "j", "()Lf2/j0;", "rectChangedMap", "b", "Lv5/f$a;", "getGlobalChangeEntries", "()Lv5/f$a;", "setGlobalChangeEntries", "(Lv5/f$a;)V", "globalChangeEntries", "J", "i", "()J", "setMinDebounceDeadline", "minDebounceDeadline", "getWindowOffset-nOcc-ac", "setWindowOffset--gyyYBs", "getScreenOffset-nOcc-ac", "setScreenOffset--gyyYBs", "k", "setWindowSize", "windowSize", "[F", "getViewToWindowMatrix-3i98HWw", "()[F", "setViewToWindowMatrix-Q8lPUPs", "([F)V", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private a globalChangeEntries;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private long windowOffset;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private long screenOffset;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private long windowSize;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private float[] viewToWindowMatrix;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final j0<a> rectChangedMap = r.c();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private long minDebounceDeadline = -1;

    /* JADX INFO: compiled from: ThrottledCallbacks.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0086\u0004\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R#\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R(\u00100\u001a\b\u0018\u00010\u0000R\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u0010\u0011\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010\u001d\u001a\u0004\b1\u0010\u001f\"\u0004\b2\u00103R\"\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001d\u001a\u0004\b \u0010\u001f\"\u0004\b4\u00103R\"\u00106\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b%\u0010\u001f\"\u0004\b5\u00103R\"\u00108\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010\u001d\u001a\u0004\b*\u0010\u001f\"\u0004\b7\u00103¨\u00069"}, d2 = {"Lv5/f$a;", "Ln5/j$a;", "", "id", "", "throttleMillis", "debounceMillis", "Ln5/j;", "node", "Lkotlin/Function1;", "Lv5/e;", "Ll30/j0;", "callback", "<init>", "(Lv5/f;IJJLn5/j;Lz30/l;)V", "a", "()V", "topLeft", "bottomRight", "Ll6/o;", "windowOffset", "screenOffset", "Lv4/k3;", "viewToWindowMatrix", "b", "(JJJJ[F)V", "I", "getId", "()I", "J", "i", "()J", "c", "d", "Ln5/j;", "h", "()Ln5/j;", "e", "Lz30/l;", "getCallback", "()Lz30/l;", "Lv5/f;", "f", "Lv5/f$a;", "g", "()Lv5/f$a;", "n", "(Lv5/f$a;)V", "next", "j", "o", "(J)V", "k", "l", "lastInvokeMillis", "m", "lastUninvokedFireMillis", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public final class a implements j.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int id;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final long throttleMillis;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final long debounceMillis;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final j node;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final l<e, l30.j0> callback;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private a next;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private long topLeft;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private long bottomRight;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private long lastInvokeMillis = Long.MIN_VALUE;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        private long lastUninvokedFireMillis = -1;

        /* JADX WARN: Multi-variable type inference failed */
        public a(int i11, long j11, long j12, j jVar, l<? super e, l30.j0> lVar) {
            this.id = i11;
            this.throttleMillis = j11;
            this.debounceMillis = j12;
            this.node = jVar;
            this.callback = lVar;
        }

        @Override // n5.j.a
        public void a() {
            f fVar = f.this;
            if (fVar.m(fVar.j(), this.id, this)) {
                return;
            }
            f.this.o(this);
        }

        public final void b(long topLeft, long bottomRight, long windowOffset, long screenOffset, float[] viewToWindowMatrix) {
            e eVarA = g.a(this.node, topLeft, bottomRight, windowOffset, screenOffset, f.this.getWindowSize(), viewToWindowMatrix);
            if (eVarA == null) {
                return;
            }
            this.callback.invoke(eVarA);
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final long getBottomRight() {
            return this.bottomRight;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final long getDebounceMillis() {
            return this.debounceMillis;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final long getLastInvokeMillis() {
            return this.lastInvokeMillis;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final long getLastUninvokedFireMillis() {
            return this.lastUninvokedFireMillis;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final a getNext() {
            return this.next;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final j getNode() {
            return this.node;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final long getThrottleMillis() {
            return this.throttleMillis;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final long getTopLeft() {
            return this.topLeft;
        }

        public final void k(long j11) {
            this.bottomRight = j11;
        }

        public final void l(long j11) {
            this.lastInvokeMillis = j11;
        }

        public final void m(long j11) {
            this.lastUninvokedFireMillis = j11;
        }

        public final void n(a aVar) {
            this.next = aVar;
        }

        public final void o(long j11) {
            this.topLeft = j11;
        }
    }

    public f() {
        o.Companion companion = o.INSTANCE;
        this.windowOffset = companion.b();
        this.screenOffset = companion.b();
    }

    private final long c(a entry, long windowOffset, long screenOffset, float[] viewToWindowMatrix, long currentMillis, long minDeadline) {
        if (entry.getDebounceMillis() <= 0 || entry.getLastUninvokedFireMillis() <= 0) {
            return minDeadline;
        }
        if (currentMillis - entry.getLastUninvokedFireMillis() < entry.getDebounceMillis()) {
            return Math.min(minDeadline, entry.getLastUninvokedFireMillis() + entry.getDebounceMillis());
        }
        entry.l(currentMillis);
        entry.m(-1L);
        entry.b(entry.getTopLeft(), entry.getBottomRight(), windowOffset, screenOffset, viewToWindowMatrix);
        return minDeadline;
    }

    private final void d(a entry, long windowOffset, long screenOffset, float[] viewToWindowMatrix, long currentMillis) {
        long lastInvokeMillis = entry.getLastInvokeMillis();
        boolean z11 = currentMillis - lastInvokeMillis > entry.getThrottleMillis() || lastInvokeMillis == Long.MIN_VALUE;
        boolean z12 = entry.getDebounceMillis() == 0;
        entry.m(currentMillis);
        if (z11 && z12) {
            entry.l(currentMillis);
            entry.b(entry.getTopLeft(), entry.getBottomRight(), windowOffset, screenOffset, viewToWindowMatrix);
        }
        if (z12) {
            return;
        }
        long j11 = this.minDebounceDeadline;
        long debounceMillis = entry.getDebounceMillis() + currentMillis;
        if (j11 <= 0 || debounceMillis >= j11) {
            return;
        }
        this.minDebounceDeadline = j11;
    }

    private final a l(j0<a> j0Var, int i11, a aVar) {
        a aVarB = j0Var.b(i11);
        if (aVarB == null) {
            j0Var.r(i11, aVar);
            aVarB = aVar;
        }
        a next = aVarB;
        if (next != aVar) {
            while (next.getNext() != null) {
                next = next.getNext();
                s.f(next);
            }
            next.n(aVar);
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean m(j0<a> j0Var, int i11, a aVar) {
        a aVarO = j0Var.o(i11);
        if (aVarO == null) {
            return false;
        }
        if (s.e(aVarO, aVar)) {
            a next = aVar.getNext();
            aVar.n(null);
            if (next != null) {
                j0Var.n(i11, next);
            } else {
                n5.j0 j0VarQ = k.q(aVar.getNode().getNode());
                if (j0VarQ.getAddedToRectList()) {
                    n0.b(j0VarQ).getRectManager().t(j0VarQ);
                }
            }
            return true;
        }
        j0Var.n(i11, aVarO);
        while (true) {
            if (aVarO == null) {
                break;
            }
            a next2 = aVarO.getNext();
            if (next2 == null) {
                return false;
            }
            if (next2 == aVar) {
                aVarO.n(aVar.getNext());
                aVar.n(null);
                break;
            }
            aVarO = aVarO.getNext();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean o(a entry) {
        a aVar = this.globalChangeEntries;
        if (aVar == entry) {
            this.globalChangeEntries = aVar.getNext();
            entry.n(null);
            return true;
        }
        a next = aVar != null ? aVar.getNext() : null;
        while (true) {
            a aVar2 = next;
            a aVar3 = aVar;
            aVar = aVar2;
            if (aVar == null) {
                return false;
            }
            if (aVar == entry) {
                if (aVar3 != null) {
                    aVar3.n(aVar.getNext());
                }
                entry.n(null);
                return true;
            }
            next = aVar.getNext();
        }
    }

    public final void e(long currentMillis) {
        long j11 = this.windowOffset;
        long j12 = this.screenOffset;
        float[] fArr = this.viewToWindowMatrix;
        a aVar = this.globalChangeEntries;
        if (aVar != null) {
            for (a next = aVar; next != null; next = next.getNext()) {
                n5.j0 j0VarQ = k.q(next.getNode());
                long jD = n0.b(j0VarQ).getRectManager().d(j0VarQ);
                long lastSize = j0VarQ.getLastSize();
                next.o(jD);
                next.k((((long) (o.i(jD) + ((int) (lastSize >> 32)))) << 32) | (((long) (o.j(jD) + ((int) (lastSize & 4294967295L)))) & 4294967295L));
                d(next, j11, j12, fArr, currentMillis);
            }
        }
    }

    public final void f(long currentMillis) {
        f fVar = this;
        long j11 = fVar.windowOffset;
        long j12 = fVar.screenOffset;
        float[] fArr = fVar.viewToWindowMatrix;
        j0<a> j0Var = fVar.rectChangedMap;
        Object[] objArr = j0Var.values;
        long[] jArr = j0Var.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            long j13 = jArr[i11];
            if ((((~j13) << 7) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i12 = 8 - ((~(i11 - length)) >>> 31);
                long j14 = j13;
                int i13 = 0;
                while (i13 < i12) {
                    if ((j14 & 255) < 128) {
                        a next = (a) objArr[(i11 << 3) + i13];
                        while (next != null) {
                            int i14 = i13;
                            a aVar = next;
                            fVar.d(aVar, j11, j12, fArr, currentMillis);
                            next = aVar.getNext();
                            fVar = this;
                            i13 = i14;
                        }
                    }
                    j14 >>= 8;
                    i13++;
                    fVar = this;
                }
                if (i12 != 8) {
                    return;
                }
            }
            if (i11 == length) {
                return;
            }
            i11++;
            fVar = this;
        }
    }

    public final void g(int id2, long topLeft, long bottomRight, long currentMillis) {
        a aVarB = this.rectChangedMap.b(id2);
        while (true) {
            a aVar = aVarB;
            if (aVar == null) {
                return;
            }
            aVarB = aVar.getNext();
            h(aVar, topLeft, bottomRight, currentMillis);
        }
    }

    public final void h(a entry, long topLeft, long bottomRight, long currentMillis) {
        long lastInvokeMillis = entry.getLastInvokeMillis();
        long throttleMillis = entry.getThrottleMillis();
        long debounceMillis = entry.getDebounceMillis();
        boolean z11 = currentMillis - lastInvokeMillis >= throttleMillis || lastInvokeMillis == Long.MIN_VALUE;
        boolean z12 = debounceMillis == 0;
        boolean z13 = throttleMillis == 0;
        entry.o(topLeft);
        entry.k(bottomRight);
        boolean z14 = !(z12 || z13) || z12;
        if (z11 && z14) {
            entry.m(-1L);
            entry.l(currentMillis);
            entry.b(topLeft, bottomRight, this.windowOffset, this.screenOffset, this.viewToWindowMatrix);
        } else {
            if (z12) {
                return;
            }
            entry.m(currentMillis);
            long j11 = this.minDebounceDeadline;
            long j12 = currentMillis + debounceMillis;
            if (j11 <= 0 || j12 >= j11) {
                return;
            }
            this.minDebounceDeadline = j11;
        }
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final long getMinDebounceDeadline() {
        return this.minDebounceDeadline;
    }

    public final j0<a> j() {
        return this.rectChangedMap;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final long getWindowSize() {
        return this.windowSize;
    }

    public final j.a n(int id2, long throttleMillis, long debounceMillis, j node, l<? super e, l30.j0> callback) {
        return l(this.rectChangedMap, id2, new a(id2, throttleMillis, debounceMillis == 0 ? throttleMillis : debounceMillis, node, callback));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x008c A[LOOP:0: B:8:0x0023->B:25:0x008c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0096 A[EDGE_INSN: B:39:0x0096->B:27:0x0096 BREAK  A[LOOP:0: B:8:0x0023->B:25:0x008c], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p(long r27) {
        /*
            r26 = this;
            r0 = r26
            long r1 = r0.minDebounceDeadline
            int r1 = (r1 > r27 ? 1 : (r1 == r27 ? 0 : -1))
            if (r1 <= 0) goto L9
            return
        L9:
            long r2 = r0.windowOffset
            long r4 = r0.screenOffset
            float[] r6 = r0.viewToWindowMatrix
            f2.j0<v5.f$a> r1 = r0.rectChangedMap
            java.lang.Object[] r11 = r1.values
            long[] r12 = r1.metadata
            int r1 = r12.length
            int r13 = r1 + (-2)
            if (r13 < 0) goto L8f
            r16 = 0
            r1 = r16
            r7 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L23:
            r9 = r12[r1]
            r17 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            long r14 = ~r9
            r19 = 7
            long r14 = r14 << r19
            long r14 = r14 & r9
            r19 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r14 = r14 & r19
            int r14 = (r14 > r19 ? 1 : (r14 == r19 ? 0 : -1))
            if (r14 == 0) goto L8a
            int r14 = r1 - r13
            int r14 = ~r14
            int r14 = r14 >>> 31
            r15 = 8
            int r14 = 8 - r14
            r19 = r9
            r9 = r16
        L48:
            if (r9 >= r14) goto L84
            r21 = 255(0xff, double:1.26E-321)
            long r21 = r19 & r21
            r23 = 128(0x80, double:6.3E-322)
            int r10 = (r21 > r23 ? 1 : (r21 == r23 ? 0 : -1))
            if (r10 >= 0) goto L7a
            int r10 = r1 << 3
            int r10 = r10 + r9
            r10 = r11[r10]
            v5.f$a r10 = (v5.f.a) r10
        L5b:
            if (r10 == 0) goto L74
            r25 = r1
            r21 = r9
            r1 = r10
            r9 = r7
            r7 = r27
            long r9 = r0.c(r1, r2, r4, r6, r7, r9)
            v5.f$a r1 = r1.getNext()
            r7 = r9
            r9 = r21
            r10 = r1
            r1 = r25
            goto L5b
        L74:
            r21 = r9
            r9 = r7
        L77:
            r25 = r1
            goto L7d
        L7a:
            r21 = r9
            goto L77
        L7d:
            long r19 = r19 >> r15
            int r9 = r21 + 1
            r1 = r25
            goto L48
        L84:
            r25 = r1
            if (r14 != r15) goto L96
            r1 = r25
        L8a:
            if (r1 == r13) goto L96
            int r1 = r1 + 1
            goto L23
        L8f:
            r17 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r7 = r17
        L96:
            v5.f$a r1 = r0.globalChangeEntries
            if (r1 == 0) goto La9
            r9 = r7
        L9b:
            if (r1 == 0) goto La8
            r7 = r27
            long r9 = r0.c(r1, r2, r4, r6, r7, r9)
            v5.f$a r1 = r1.getNext()
            goto L9b
        La8:
            r7 = r9
        La9:
            int r1 = (r7 > r17 ? 1 : (r7 == r17 ? 0 : -1))
            if (r1 != 0) goto Laf
            r7 = -1
        Laf:
            r0.minDebounceDeadline = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: v5.f.p(long):void");
    }

    public final boolean q(long screen, long window, float[] matrix, int windowWidth, int windowHeight) {
        boolean z11;
        if (o.h(window, this.windowOffset)) {
            z11 = false;
        } else {
            this.windowOffset = window;
            z11 = true;
        }
        if (!o.h(screen, this.screenOffset)) {
            this.screenOffset = screen;
            z11 = true;
        }
        if (matrix != null) {
            this.viewToWindowMatrix = matrix;
            z11 = true;
        }
        long j11 = (((long) windowWidth) << 32) | (((long) windowHeight) & 4294967295L);
        if (j11 == this.windowSize) {
            return z11;
        }
        this.windowSize = j11;
        return true;
    }
}
