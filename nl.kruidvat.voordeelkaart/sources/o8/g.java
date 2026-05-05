package o8;

import android.content.Context;
import android.util.Log;
import com.adyen.threeds2.R;
import h70.x;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;

/* JADX INFO: compiled from: Session.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0006H¦@¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0014\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0001H¦@¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0001H\u0084@¢\u0006\u0004\b\u0016\u0010\u0017J,\u0010\u001a\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\f0\u0018H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ \u0010!\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u001fH\u0096@¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010#\u001a\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010'R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00010)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010*R\u0014\u0010.\u001a\u00020\u00108@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lo8/g;", "", "", "key", "<init>", "(Ljava/lang/String;)V", "Ld8/p;", "b", "()Ld8/p;", "Landroid/content/Context;", "context", "Lkotlin/Function0;", "Ll30/j0;", "j", "(Landroid/content/Context;)Lz30/p;", "root", "", "h", "(Landroid/content/Context;Ld8/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "event", "i", "(Landroid/content/Context;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "l", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "block", "k", "(Landroid/content/Context;Lz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "()V", "e", "", "throwable", "f", "(Landroid/content/Context;Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "_isOpen", "Lh70/g;", "Lh70/g;", "eventChannel", "d", "()Z", "isOpen", "glance_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String key;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final AtomicBoolean _isOpen = new AtomicBoolean(true);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final h70.g<Object> eventChannel = h70.j.b(Integer.MAX_VALUE, null, null, 6, null);

    /* JADX INFO: compiled from: Session.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.glance.session.Session", f = "Session.kt", l = {R.styleable.AppCompatTheme_panelMenuListTheme, R.styleable.AppCompatTheme_popupMenuStyle}, m = "receiveEvents")
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f56887a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f56888b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f56889c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f56890d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f56891e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f56893g;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f56891e = obj;
            this.f56893g |= Integer.MIN_VALUE;
            return g.this.k(null, null, this);
        }
    }

    public g(String str) {
        this.key = str;
    }

    static /* synthetic */ Object g(g gVar, Context context, Throwable th2, Continuation<? super j0> continuation) {
        Log.e("GlanceSession", "Error running composition", th2);
        return j0.f45804a;
    }

    public final void a() {
        x.a.a(this.eventChannel, null, 1, null);
        this._isOpen.set(false);
        e();
    }

    public abstract d8.p b();

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    public final boolean d() {
        return this._isOpen.get();
    }

    public Object f(Context context, Throwable th2, Continuation<? super j0> continuation) {
        return g(this, context, th2, continuation);
    }

    public abstract Object h(Context context, d8.p pVar, Continuation<? super Boolean> continuation);

    public abstract Object i(Context context, Object obj, Continuation<? super j0> continuation);

    public abstract z30.p<InterfaceC3901q, Integer, j0> j(Context context);

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0098, code lost:
    
        if (r5.i(r2, r10, r0) == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0083 A[Catch: ClosedReceiveChannelException -> 0x009b, TRY_LEAVE, TryCatch #0 {ClosedReceiveChannelException -> 0x009b, blocks: (B:13:0x0038, B:22:0x0065, B:26:0x007b, B:28:0x0083, B:18:0x0057, B:21:0x005e), top: B:34:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0098 -> B:14:0x003b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(android.content.Context r8, z30.l<java.lang.Object, l30.j0> r9, kotlin.coroutines.Continuation<? super l30.j0> r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof o8.g.a
            if (r0 == 0) goto L13
            r0 = r10
            o8.g$a r0 = (o8.g.a) r0
            int r1 = r0.f56893g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f56893g = r1
            goto L18
        L13:
            o8.g$a r0 = new o8.g$a
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f56891e
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f56893g
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L5b
            if (r2 == r4) goto L47
            if (r2 != r3) goto L3f
            java.lang.Object r8 = r0.f56890d
            h70.i r8 = (h70.i) r8
            java.lang.Object r9 = r0.f56889c
            z30.l r9 = (z30.l) r9
            java.lang.Object r2 = r0.f56888b
            android.content.Context r2 = (android.content.Context) r2
            java.lang.Object r5 = r0.f56887a
            o8.g r5 = (o8.g) r5
            l30.v.b(r10)     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L9b
        L3b:
            r10 = r8
            r8 = r2
            r2 = r5
            goto L65
        L3f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L47:
            java.lang.Object r8 = r0.f56890d
            h70.i r8 = (h70.i) r8
            java.lang.Object r9 = r0.f56889c
            z30.l r9 = (z30.l) r9
            java.lang.Object r2 = r0.f56888b
            android.content.Context r2 = (android.content.Context) r2
            java.lang.Object r5 = r0.f56887a
            o8.g r5 = (o8.g) r5
            l30.v.b(r10)     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L9b
            goto L7b
        L5b:
            l30.v.b(r10)
            h70.g<java.lang.Object> r10 = r7.eventChannel     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L9b
            h70.i r10 = r10.iterator()     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L9b
            r2 = r7
        L65:
            r0.f56887a = r2     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L9b
            r0.f56888b = r8     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L9b
            r0.f56889c = r9     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L9b
            r0.f56890d = r10     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L9b
            r0.f56893g = r4     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L9b
            java.lang.Object r5 = r10.a(r0)     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L9b
            if (r5 != r1) goto L76
            goto L9a
        L76:
            r6 = r2
            r2 = r8
            r8 = r10
            r10 = r5
            r5 = r6
        L7b:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L9b
            boolean r10 = r10.booleanValue()     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L9b
            if (r10 == 0) goto L9b
            java.lang.Object r10 = r8.next()     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L9b
            r9.invoke(r10)     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L9b
            r0.f56887a = r5     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L9b
            r0.f56888b = r2     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L9b
            r0.f56889c = r9     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L9b
            r0.f56890d = r8     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L9b
            r0.f56893g = r3     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L9b
            java.lang.Object r10 = r5.i(r2, r10, r0)     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L9b
            if (r10 != r1) goto L3b
        L9a:
            return r1
        L9b:
            l30.j0 r8 = l30.j0.f45804a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: o8.g.k(android.content.Context, z30.l, kotlin.coroutines.Continuation):java.lang.Object");
    }

    protected final Object l(Object obj, Continuation<? super j0> continuation) {
        Object objJ = this.eventChannel.j(obj, continuation);
        return objJ == q30.b.f() ? objJ : j0.f45804a;
    }

    public void e() {
    }
}
