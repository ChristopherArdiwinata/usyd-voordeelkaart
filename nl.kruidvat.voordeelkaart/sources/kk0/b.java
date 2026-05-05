package kk0;

import android.app.Application;
import androidx.view.d1;
import androidx.view.e1;
import bz.GandalfUICMessage;
import com.adyen.threeds2.R;
import f70.b2;
import f70.k;
import f70.o0;
import i70.b0;
import i70.i;
import i70.p0;
import i70.r0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import nl.kruidvat.customer.app.core.KVApp;
import z30.p;

/* JADX INFO: compiled from: CommunicationMessagesViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J4\u0010\u000e\u001a\u00020\r2\"\u0010\f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\bH\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0019\u0010\"\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\t0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020\t0'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lkk0/b;", "Landroidx/lifecycle/d1;", "Landroid/app/Application;", "application", "Lgz/a;", "gandalfUIRepository", "<init>", "(Landroid/app/Application;Lgz/a;)V", "Lkotlin/Function2;", "Lkk0/a;", "Lkotlin/coroutines/Continuation;", "", "update", "Ll30/j0;", "v", "(Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "url", "w", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "Landroid/app/Application;", "getApplication", "()Landroid/app/Application;", "c", "Lgz/a;", "Lf70/b2;", "d", "Lf70/b2;", "job", "e", "Ljava/lang/String;", "getCMessagesUrl", "()Ljava/lang/String;", "cMessagesUrl", "Li70/b0;", "f", "Li70/b0;", "_messagesState", "Li70/p0;", "g", "Li70/p0;", "y", "()Li70/p0;", "messagesState", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b extends d1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Application application;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final gz.a gandalfUIRepository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private b2 job;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String cMessagesUrl;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final b0<CMessagesState> _messagesState;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final p0<CMessagesState> messagesState;

    /* JADX INFO: compiled from: CommunicationMessagesViewModel.kt */
    @f(c = "superdrug.com.beautycard.app.communicationmessages.CommunicationMessagesViewModel$1$1", f = "CommunicationMessagesViewModel.kt", l = {R.styleable.AppCompatTheme_buttonBarNeutralButtonStyle}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f44778a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f44780c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f44780c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return b.this.new a(this.f44780c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f44778a;
            if (i11 == 0) {
                v.b(obj);
                b bVar = b.this;
                String str = this.f44780c;
                this.f44778a = 1;
                if (bVar.w(str, this) == objF) {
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

    /* JADX INFO: renamed from: kk0.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CommunicationMessagesViewModel.kt */
    @f(c = "superdrug.com.beautycard.app.communicationmessages.CommunicationMessagesViewModel", f = "CommunicationMessagesViewModel.kt", l = {36, 36}, m = "emit", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class C0642b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f44781a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f44782b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f44783c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f44785e;

        C0642b(Continuation<? super C0642b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f44783c = obj;
            this.f44785e |= Integer.MIN_VALUE;
            return b.this.v(null, this);
        }
    }

    /* JADX INFO: compiled from: CommunicationMessagesViewModel.kt */
    @f(c = "superdrug.com.beautycard.app.communicationmessages.CommunicationMessagesViewModel", f = "CommunicationMessagesViewModel.kt", l = {R.styleable.AppCompatTheme_colorBackgroundFloating, R.styleable.AppCompatTheme_colorButtonNormal}, m = "getCommunicationMessages", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f44786a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f44787b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f44788c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f44790e;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f44788c = obj;
            this.f44790e |= Integer.MIN_VALUE;
            return b.this.w(null, this);
        }
    }

    /* JADX INFO: compiled from: CommunicationMessagesViewModel.kt */
    @f(c = "superdrug.com.beautycard.app.communicationmessages.CommunicationMessagesViewModel$getCommunicationMessages$2", f = "CommunicationMessagesViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkk0/a;", "it", "<anonymous>", "(Lkk0/a;)Lkk0/a;"}, k = 3, mv = {2, 2, 0})
    static final class d extends m implements p<CMessagesState, Continuation<? super CMessagesState>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f44791a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f44792b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a70.c<GandalfUICMessage> f44793c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(a70.c<GandalfUICMessage> cVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f44793c = cVar;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CMessagesState cMessagesState, Continuation<? super CMessagesState> continuation) {
            return ((d) create(cMessagesState, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f44793c, continuation);
            dVar.f44792b = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            CMessagesState cMessagesState = (CMessagesState) this.f44792b;
            q30.b.f();
            if (this.f44791a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            return cMessagesState.a(this.f44793c);
        }
    }

    public b(Application application, gz.a gandalfUIRepository) {
        s.i(application, "application");
        s.i(gandalfUIRepository, "gandalfUIRepository");
        this.application = application;
        this.gandalfUIRepository = gandalfUIRepository;
        String strJ = KVApp.INSTANCE.get().J(aa0.a.GandalfCommunicationMessagesUrl);
        this.cMessagesUrl = strJ;
        b0<CMessagesState> b0VarA = r0.a(new CMessagesState(null, 1, null));
        this._messagesState = b0VarA;
        this.messagesState = i.b(b0VarA);
        if (strJ == null || strJ.length() <= 0) {
            return;
        }
        this.job = k.d(e1.a(this), null, null, new a(strJ, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0071, code lost:
    
        if (r8.emit(r9, r0) == r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object v(z30.p<? super kk0.CMessagesState, ? super kotlin.coroutines.Continuation<? super kk0.CMessagesState>, ? extends java.lang.Object> r8, kotlin.coroutines.Continuation<? super l30.j0> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof kk0.b.C0642b
            if (r0 == 0) goto L13
            r0 = r9
            kk0.b$b r0 = (kk0.b.C0642b) r0
            int r1 = r0.f44785e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f44785e = r1
            goto L18
        L13:
            kk0.b$b r0 = new kk0.b$b
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f44783c
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f44785e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L44
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r8 = r0.f44781a
            z30.p r8 = (z30.p) r8
            l30.v.b(r9)
            goto L74
        L30:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L38:
            java.lang.Object r8 = r0.f44782b
            i70.b0 r8 = (i70.b0) r8
            java.lang.Object r2 = r0.f44781a
            z30.p r2 = (z30.p) r2
            l30.v.b(r9)
            goto L62
        L44:
            l30.v.b(r9)
            i70.b0<kk0.a> r9 = r7._messagesState
            java.lang.Object r2 = r9.getValue()
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.l.a(r8)
            r0.f44781a = r5
            r0.f44782b = r9
            r0.f44785e = r4
            java.lang.Object r2 = r8.invoke(r2, r0)
            if (r2 != r1) goto L5e
            goto L73
        L5e:
            r6 = r2
            r2 = r8
            r8 = r9
            r9 = r6
        L62:
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r2)
            r0.f44781a = r2
            r2 = 0
            r0.f44782b = r2
            r0.f44785e = r3
            java.lang.Object r8 = r8.emit(r9, r0)
            if (r8 != r1) goto L74
        L73:
            return r1
        L74:
            l30.j0 r8 = l30.j0.f45804a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kk0.b.v(z30.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object w(java.lang.String r9, kotlin.coroutines.Continuation<? super l30.j0> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof kk0.b.c
            if (r0 == 0) goto L14
            r0 = r10
            kk0.b$c r0 = (kk0.b.c) r0
            int r1 = r0.f44790e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f44790e = r1
        L12:
            r4 = r0
            goto L1a
        L14:
            kk0.b$c r0 = new kk0.b$c
            r0.<init>(r10)
            goto L12
        L1a:
            java.lang.Object r10 = r4.f44788c
            java.lang.Object r0 = q30.b.f()
            int r1 = r4.f44790e
            r7 = 2
            r2 = 1
            if (r1 == 0) goto L46
            if (r1 == r2) goto L3e
            if (r1 != r7) goto L36
            java.lang.Object r9 = r4.f44787b
            a70.c r9 = (a70.c) r9
            java.lang.Object r0 = r4.f44786a
            java.lang.String r0 = (java.lang.String) r0
            l30.v.b(r10)
            goto L79
        L36:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3e:
            java.lang.Object r9 = r4.f44786a
            java.lang.String r9 = (java.lang.String) r9
            l30.v.b(r10)
            goto L5f
        L46:
            l30.v.b(r10)
            gz.a r1 = r8.gandalfUIRepository
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.l.a(r9)
            r4.f44786a = r10
            r4.f44790e = r2
            r3 = 0
            r5 = 2
            r6 = 0
            r2 = r9
            java.lang.Object r10 = gz.a.c(r1, r2, r3, r4, r5, r6)
            if (r10 != r0) goto L5e
            goto L77
        L5e:
            r9 = r2
        L5f:
            a70.c r10 = (a70.c) r10
            kk0.b$d r1 = new kk0.b$d
            r2 = 0
            r1.<init>(r10, r2)
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.l.a(r9)
            r4.f44786a = r9
            r4.f44787b = r10
            r4.f44790e = r7
            java.lang.Object r9 = r8.v(r1, r4)
            if (r9 != r0) goto L78
        L77:
            return r0
        L78:
            r9 = r10
        L79:
            lk0.a$a r10 = lk0.a.INSTANCE
            java.lang.String r0 = "communicationMessages"
            lk0.a$b r10 = r10.h(r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Communication messages : "
            r0.append(r1)
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r10.a(r9, r0)
            l30.j0 r9 = l30.j0.f45804a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: kk0.b.w(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final p0<CMessagesState> y() {
        return this.messagesState;
    }
}
