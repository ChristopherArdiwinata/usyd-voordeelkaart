package kotlin;

import com.adyen.threeds2.R;
import h4.b;
import h4.c;
import h4.e;
import kotlin.C3897p2;
import kotlin.Metadata;
import l30.j0;
import z30.l;

/* JADX INFO: renamed from: z3.p2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NextFrameEndCallbackQueue.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001:\u0001\u000eB\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0011\u0010\u001a\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0019¨\u0006\u001b"}, d2 = {"Lz3/p2;", "", "Lkotlin/Function0;", "Ll30/j0;", "onNewAwaiters", "<init>", "(Lz30/a;)V", "action", "Lz3/h;", "g", "(Lz30/a;)Lz3/h;", "d", "()V", "Lh4/b;", "a", "Lh4/c;", "isFrameOngoing", "Lh4/e;", "Lz3/p2$a;", "b", "Lh4/e;", "frameEndQueue", "c", "Lz30/a;", "", "()Z", "hasAwaiters", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3897p2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final c isFrameOngoing = b.b(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final e<a> frameEndQueue = new e<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final z30.a<j0> onNewAwaiters;

    public C3897p2(final z30.a<j0> aVar) {
        this.onNewAwaiters = new z30.a() { // from class: z3.o2
            @Override // z30.a
            public final Object invoke() {
                return C3897p2.f(this.f91637a, aVar);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(a aVar) {
        aVar.c();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f(C3897p2 c3897p2, z30.a aVar) {
        if (!b.c(c3897p2.isFrameOngoing)) {
            aVar.invoke();
        }
        return j0.f45804a;
    }

    public final boolean c() {
        return this.frameEndQueue.f();
    }

    public final void d() {
        b.e(this.isFrameOngoing, false);
        this.frameEndQueue.e(new l() { // from class: z3.n2
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C3897p2.e((C3897p2.a) obj);
            }
        });
    }

    public final InterfaceC3838h g(z30.a<j0> action) {
        return this.frameEndQueue.b(new a(action), this.onNewAwaiters);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z3.p2$a */
    /* JADX INFO: compiled from: NextFrameEndCallbackQueue.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u000e¨\u0006\u000f"}, d2 = {"Lz3/p2$a;", "Lh4/e$a;", "Lkotlin/Function0;", "Ll30/j0;", "onNextFrameEnd", "<init>", "(Lz30/a;)V", "a", "()V", "c", "", "exception", "b", "(Ljava/lang/Throwable;)V", "Lz30/a;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private z30.a<j0> onNextFrameEnd;

        public a(z30.a<j0> aVar) {
            this.onNextFrameEnd = aVar;
        }

        @Override // h4.e.a
        public void a() {
            this.onNextFrameEnd = null;
        }

        public final void c() {
            z30.a<j0> aVar = this.onNextFrameEnd;
            if (aVar != null) {
                aVar.invoke();
            }
        }

        @Override // h4.e.a
        public void b(Throwable exception) throws Throwable {
            throw exception;
        }
    }
}
