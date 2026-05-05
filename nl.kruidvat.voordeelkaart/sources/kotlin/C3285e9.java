package kotlin;

import com.adyen.threeds2.R;
import f70.n;
import kotlin.C3886n5;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.s;
import l30.u;
import o70.g;

/* JADX INFO: renamed from: v3.e9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SnackbarHost.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0018\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R/\u0010\u001d\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00168F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lv3/e9;", "", "<init>", "()V", "", "message", "actionLabel", "", "withDismissAction", "Lv3/v8;", "duration", "Lv3/n9;", "d", "(Ljava/lang/String;Ljava/lang/String;ZLv3/v8;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lv3/o9;", "visuals", "e", "(Lv3/o9;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lo70/a;", "a", "Lo70/a;", "mutex", "Lv3/t8;", "<set-?>", "b", "Lz3/i2;", "()Lv3/t8;", "c", "(Lv3/t8;)V", "currentSnackbarData", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3285e9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final o70.a mutex = g.b(false, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 currentSnackbarData = C3886n5.e(null, null, 2, null);

    /* JADX INFO: renamed from: v3.e9$a */
    /* JADX INFO: compiled from: SnackbarHost.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0018¨\u0006\u0019"}, d2 = {"Lv3/e9$a;", "Lv3/t8;", "Lv3/o9;", "visuals", "Lf70/n;", "Lv3/n9;", "continuation", "<init>", "(Lv3/o9;Lf70/n;)V", "Ll30/j0;", "b", "()V", "dismiss", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Lv3/o9;", "()Lv3/o9;", "Lf70/n;", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a implements InterfaceC3509t8 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final InterfaceC3435o9 visuals;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final n<EnumC3420n9> continuation;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC3435o9 interfaceC3435o9, n<? super EnumC3420n9> nVar) {
            this.visuals = interfaceC3435o9;
            this.continuation = nVar;
        }

        @Override // kotlin.InterfaceC3509t8
        /* JADX INFO: renamed from: a, reason: from getter */
        public InterfaceC3435o9 getVisuals() {
            return this.visuals;
        }

        @Override // kotlin.InterfaceC3509t8
        public void b() {
            if (this.continuation.e()) {
                n<EnumC3420n9> nVar = this.continuation;
                u.Companion companion = u.INSTANCE;
                nVar.resumeWith(u.b(EnumC3420n9.ActionPerformed));
            }
        }

        @Override // kotlin.InterfaceC3509t8
        public void dismiss() {
            if (this.continuation.e()) {
                n<EnumC3420n9> nVar = this.continuation;
                u.Companion companion = u.INSTANCE;
                nVar.resumeWith(u.b(EnumC3420n9.Dismissed));
            }
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (other == null || a.class != other.getClass()) {
                return false;
            }
            a aVar = (a) other;
            return s.e(getVisuals(), aVar.getVisuals()) && s.e(this.continuation, aVar.continuation);
        }

        public int hashCode() {
            return (getVisuals().hashCode() * 31) + this.continuation.hashCode();
        }
    }

    /* JADX INFO: renamed from: v3.e9$b */
    /* JADX INFO: compiled from: SnackbarHost.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0016\u0010\u0019R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lv3/e9$b;", "Lv3/o9;", "", "message", "actionLabel", "", "withDismissAction", "Lv3/v8;", "duration", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLv3/v8;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "b", "c", "Z", "()Z", "d", "Lv3/v8;", "getDuration", "()Lv3/v8;", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class b implements InterfaceC3435o9 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final String message;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final String actionLabel;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final boolean withDismissAction;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final EnumC3537v8 duration;

        public b(String str, String str2, boolean z11, EnumC3537v8 enumC3537v8) {
            this.message = str;
            this.actionLabel = str2;
            this.withDismissAction = z11;
            this.duration = enumC3537v8;
        }

        @Override // kotlin.InterfaceC3435o9
        /* JADX INFO: renamed from: a, reason: from getter */
        public String getActionLabel() {
            return this.actionLabel;
        }

        @Override // kotlin.InterfaceC3435o9
        /* JADX INFO: renamed from: b, reason: from getter */
        public boolean getWithDismissAction() {
            return this.withDismissAction;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (other == null || b.class != other.getClass()) {
                return false;
            }
            b bVar = (b) other;
            return s.e(getMessage(), bVar.getMessage()) && s.e(getActionLabel(), bVar.getActionLabel()) && getWithDismissAction() == bVar.getWithDismissAction() && getDuration() == bVar.getDuration();
        }

        @Override // kotlin.InterfaceC3435o9
        public EnumC3537v8 getDuration() {
            return this.duration;
        }

        @Override // kotlin.InterfaceC3435o9
        public String getMessage() {
            return this.message;
        }

        public int hashCode() {
            int iHashCode = getMessage().hashCode() * 31;
            String actionLabel = getActionLabel();
            return ((((iHashCode + (actionLabel != null ? actionLabel.hashCode() : 0)) * 31) + Boolean.hashCode(getWithDismissAction())) * 31) + getDuration().hashCode();
        }
    }

    /* JADX INFO: renamed from: v3.e9$c */
    /* JADX INFO: compiled from: SnackbarHost.kt */
    @f(c = "androidx.compose.material3.SnackbarHostState", f = "SnackbarHost.kt", l = {428, 431}, m = "showSnackbar")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f77820a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f77821b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f77822c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f77823d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f77825f;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f77823d = obj;
            this.f77825f |= Integer.MIN_VALUE;
            return C3285e9.this.e(null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(InterfaceC3509t8 interfaceC3509t8) {
        this.currentSnackbarData.setValue(interfaceC3509t8);
    }

    public static /* synthetic */ Object f(C3285e9 c3285e9, String str, String str2, boolean z11, EnumC3537v8 enumC3537v8, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        String str3 = str2;
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        boolean z12 = z11;
        if ((i11 & 8) != 0) {
            enumC3537v8 = str3 == null ? EnumC3537v8.Short : EnumC3537v8.Indefinite;
        }
        return c3285e9.d(str, str3, z12, enumC3537v8, continuation);
    }

    public final InterfaceC3509t8 b() {
        return (InterfaceC3509t8) this.currentSnackbarData.getValue();
    }

    public final Object d(String str, String str2, boolean z11, EnumC3537v8 enumC3537v8, Continuation<? super EnumC3420n9> continuation) {
        return e(new b(str, str2, z11, enumC3537v8), continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(kotlin.InterfaceC3435o9 r8, kotlin.coroutines.Continuation<? super kotlin.EnumC3420n9> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof kotlin.C3285e9.c
            if (r0 == 0) goto L13
            r0 = r9
            v3.e9$c r0 = (kotlin.C3285e9.c) r0
            int r1 = r0.f77825f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f77825f = r1
            goto L18
        L13:
            v3.e9$c r0 = new v3.e9$c
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f77823d
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f77825f
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L52
            if (r2 == r4) goto L44
            if (r2 != r3) goto L3c
            java.lang.Object r8 = r0.f77822c
            v3.e9$c r8 = (kotlin.C3285e9.c) r8
            java.lang.Object r8 = r0.f77821b
            o70.a r8 = (o70.a) r8
            java.lang.Object r0 = r0.f77820a
            v3.o9 r0 = (kotlin.InterfaceC3435o9) r0
            l30.v.b(r9)     // Catch: java.lang.Throwable -> L39
            goto L99
        L39:
            r9 = move-exception
            goto La2
        L3c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L44:
            java.lang.Object r8 = r0.f77821b
            o70.a r8 = (o70.a) r8
            java.lang.Object r2 = r0.f77820a
            v3.o9 r2 = (kotlin.InterfaceC3435o9) r2
            l30.v.b(r9)
            r9 = r8
            r8 = r2
            goto L64
        L52:
            l30.v.b(r9)
            o70.a r9 = r7.mutex
            r0.f77820a = r8
            r0.f77821b = r9
            r0.f77825f = r4
            java.lang.Object r2 = r9.g(r5, r0)
            if (r2 != r1) goto L64
            goto L95
        L64:
            r0.f77820a = r8     // Catch: java.lang.Throwable -> L8e
            r0.f77821b = r9     // Catch: java.lang.Throwable -> L8e
            r0.f77822c = r0     // Catch: java.lang.Throwable -> L8e
            r0.f77825f = r3     // Catch: java.lang.Throwable -> L8e
            f70.p r2 = new f70.p     // Catch: java.lang.Throwable -> L8e
            kotlin.coroutines.Continuation r3 = q30.b.c(r0)     // Catch: java.lang.Throwable -> L8e
            r2.<init>(r3, r4)     // Catch: java.lang.Throwable -> L8e
            r2.B()     // Catch: java.lang.Throwable -> L8e
            v3.e9$a r3 = new v3.e9$a     // Catch: java.lang.Throwable -> L8e
            r3.<init>(r8, r2)     // Catch: java.lang.Throwable -> L8e
            a(r7, r3)     // Catch: java.lang.Throwable -> L8e
            java.lang.Object r8 = r2.u()     // Catch: java.lang.Throwable -> L8e
            java.lang.Object r2 = q30.b.f()     // Catch: java.lang.Throwable -> L8e
            if (r8 != r2) goto L93
            kotlin.coroutines.jvm.internal.h.c(r0)     // Catch: java.lang.Throwable -> L8e
            goto L93
        L8e:
            r8 = move-exception
            r6 = r9
            r9 = r8
            r8 = r6
            goto La2
        L93:
            if (r8 != r1) goto L96
        L95:
            return r1
        L96:
            r6 = r9
            r9 = r8
            r8 = r6
        L99:
            r7.c(r5)     // Catch: java.lang.Throwable -> La0
            r8.k(r5)
            return r9
        La0:
            r9 = move-exception
            goto La6
        La2:
            r7.c(r5)     // Catch: java.lang.Throwable -> La0
            throw r9     // Catch: java.lang.Throwable -> La0
        La6:
            r8.k(r5)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3285e9.e(v3.o9, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
