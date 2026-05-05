package l9;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import l9.l1;
import l9.r;

/* JADX INFO: compiled from: HintHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0018\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0013\u001a\u00060\u0010R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Ll9/r;", "", "<init>", "()V", "Ll9/y;", "loadType", "Li70/g;", "Ll9/l1;", "f", "(Ll9/y;)Li70/g;", "viewportHint", "Ll30/j0;", "c", "(Ll9/y;Ll9/l1;)V", "g", "(Ll9/l1;)V", "Ll9/r$b;", "a", "Ll9/r$b;", "state", "Ll9/l1$a;", "e", "()Ll9/l1$a;", "lastAccessHint", "b", "paging-common"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final b state = new b();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: HintHandler.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R.\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\rR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f8F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0010¨\u0006\u0012"}, d2 = {"Ll9/r$a;", "", "<init>", "(Ll9/r;)V", "Ll9/l1;", "value", "a", "Ll9/l1;", "b", "()Ll9/l1;", "c", "(Ll9/l1;)V", "Li70/a0;", "Li70/a0;", "_flow", "Li70/g;", "()Li70/g;", "flow", "paging-common"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private l1 value;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final i70.a0<l1> _flow = i70.h0.b(1, 0, h70.a.DROP_OLDEST, 2, null);

        public a() {
        }

        public final i70.g<l1> a() {
            return this._flow;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final l1 getValue() {
            return this.value;
        }

        public final void c(l1 l1Var) {
            this.value = l1Var;
            if (l1Var != null) {
                this._flow.a(l1Var);
            }
        }
    }

    /* JADX INFO: compiled from: HintHandler.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000b\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042 \u0010\n\u001a\u001c\u0012\b\u0012\u00060\u0007R\u00020\b\u0012\b\u0012\u00060\u0007R\u00020\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\u000f\u001a\u00060\u0007R\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\u0011\u001a\u00060\u0007R\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR(\u0010\u0016\u001a\u0004\u0018\u00010\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0010\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u001cR\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u001c¨\u0006\u001f"}, d2 = {"Ll9/r$b;", "", "<init>", "(Ll9/r;)V", "Ll9/l1$a;", "accessHint", "Lkotlin/Function2;", "Ll9/r$a;", "Ll9/r;", "Ll30/j0;", "block", "d", "(Ll9/l1$a;Lz30/p;)V", "a", "Ll9/r$a;", "prepend", "b", "append", "value", "c", "Ll9/l1$a;", "()Ll9/l1$a;", "lastAccessHint", "Ln9/b;", "Ln9/b;", "lock", "Li70/g;", "Ll9/l1;", "()Li70/g;", "prependFlow", "appendFlow", "paging-common"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final a prepend;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final a append;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private l1.a lastAccessHint;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final n9.b lock = new n9.b();

        public b() {
            this.prepend = r.this.new a();
            this.append = r.this.new a();
        }

        public final i70.g<l1> a() {
            return this.append.a();
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final l1.a getLastAccessHint() {
            return this.lastAccessHint;
        }

        public final i70.g<l1> c() {
            return this.prepend.a();
        }

        public final void d(l1.a accessHint, z30.p<? super a, ? super a, l30.j0> block) {
            kotlin.jvm.internal.s.i(block, "block");
            synchronized (this.lock) {
                if (accessHint != null) {
                    try {
                        this.lastAccessHint = accessHint;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                block.invoke(this.prepend, this.append);
                l30.j0 j0Var = l30.j0.f45804a;
            }
        }
    }

    /* JADX INFO: compiled from: HintHandler.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f46936a;

        static {
            int[] iArr = new int[y.values().length];
            try {
                iArr[y.PREPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[y.APPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f46936a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 d(y yVar, l1 l1Var, a prependHint, a appendHint) {
        kotlin.jvm.internal.s.i(prependHint, "prependHint");
        kotlin.jvm.internal.s.i(appendHint, "appendHint");
        if (yVar == y.PREPEND) {
            prependHint.c(l1Var);
        } else {
            appendHint.c(l1Var);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h(l1 l1Var, a prependHint, a appendHint) {
        kotlin.jvm.internal.s.i(prependHint, "prependHint");
        kotlin.jvm.internal.s.i(appendHint, "appendHint");
        if (s.a(l1Var, prependHint.getValue(), y.PREPEND)) {
            prependHint.c(l1Var);
        }
        if (s.a(l1Var, appendHint.getValue(), y.APPEND)) {
            appendHint.c(l1Var);
        }
        return l30.j0.f45804a;
    }

    public final void c(final y loadType, final l1 viewportHint) {
        kotlin.jvm.internal.s.i(loadType, "loadType");
        kotlin.jvm.internal.s.i(viewportHint, "viewportHint");
        if (loadType == y.PREPEND || loadType == y.APPEND) {
            this.state.d(null, new z30.p() { // from class: l9.q
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return r.d(loadType, viewportHint, (r.a) obj, (r.a) obj2);
                }
            });
            return;
        }
        throw new IllegalArgumentException(("invalid load type for reset: " + loadType).toString());
    }

    public final l1.a e() {
        return this.state.getLastAccessHint();
    }

    public final i70.g<l1> f(y loadType) {
        kotlin.jvm.internal.s.i(loadType, "loadType");
        int i11 = c.f46936a[loadType.ordinal()];
        if (i11 == 1) {
            return this.state.c();
        }
        if (i11 == 2) {
            return this.state.a();
        }
        throw new IllegalArgumentException("invalid load type for hints");
    }

    public final void g(final l1 viewportHint) {
        kotlin.jvm.internal.s.i(viewportHint, "viewportHint");
        this.state.d(viewportHint instanceof l1.a ? (l1.a) viewportHint : null, new z30.p() { // from class: l9.p
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return r.h(viewportHint, (r.a) obj, (r.a) obj2);
            }
        });
    }
}
