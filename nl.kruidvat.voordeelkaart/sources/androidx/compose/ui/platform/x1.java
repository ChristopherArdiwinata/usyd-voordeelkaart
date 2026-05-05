package androidx.compose.ui.platform;

import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidPlatformTextInputSession.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0014R\"\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0011\u0010 \u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001f¨\u0006!"}, d2 = {"Landroidx/compose/ui/platform/x1;", "", "Landroidx/compose/ui/platform/o2;", "request", "Lkotlin/Function0;", "Ll30/j0;", "onAllConnectionsClosed", "<init>", "(Landroidx/compose/ui/platform/o2;Lz30/a;)V", "Landroid/view/inputmethod/EditorInfo;", "outAttrs", "Landroid/view/inputmethod/InputConnection;", "c", "(Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection;", "d", "()V", "a", "Landroidx/compose/ui/platform/o2;", "b", "Lz30/a;", "Ljava/lang/Object;", "lock", "Lb4/c;", "Ln5/m2;", "Lc6/c0;", "Lb4/c;", "connections", "", "e", "Z", "disposed", "()Z", "isActive", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final o2 request;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final z30.a<l30.j0> onAllConnectionsClosed;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Object lock = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private b4.c<n5.m2<c6.c0>> connections = new b4.c<>(new n5.m2[16], 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean disposed;

    /* JADX INFO: compiled from: AndroidPlatformTextInputSession.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lc6/c0;", "closedConnection", "Ll30/j0;", "a", "(Lc6/c0;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.jvm.internal.u implements z30.l<c6.c0, l30.j0> {
        a() {
            super(1);
        }

        public final void a(c6.c0 c0Var) {
            c0Var.a();
            b4.c cVar = x1.this.connections;
            Object[] objArr = cVar.content;
            int size = cVar.getSize();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    i11 = -1;
                    break;
                } else if (kotlin.jvm.internal.s.e((n5.m2) objArr[i11], c0Var)) {
                    break;
                } else {
                    i11++;
                }
            }
            if (i11 >= 0) {
                x1.this.connections.r(i11);
            }
            if (x1.this.connections.getSize() == 0) {
                x1.this.onAllConnectionsClosed.invoke();
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(c6.c0 c0Var) {
            a(c0Var);
            return l30.j0.f45804a;
        }
    }

    public x1(o2 o2Var, z30.a<l30.j0> aVar) {
        this.request = o2Var;
        this.onAllConnectionsClosed = aVar;
    }

    public final InputConnection c(EditorInfo outAttrs) {
        synchronized (this.lock) {
            if (this.disposed) {
                return null;
            }
            c6.c0 c0VarA = c6.h0.a(this.request.a(outAttrs), new a());
            this.connections.b(new n5.m2<>(c0VarA));
            return c0VarA;
        }
    }

    public final void d() {
        synchronized (this.lock) {
            try {
                this.disposed = true;
                b4.c<n5.m2<c6.c0>> cVar = this.connections;
                n5.m2<c6.c0>[] m2VarArr = cVar.content;
                int size = cVar.getSize();
                for (int i11 = 0; i11 < size; i11++) {
                    c6.c0 c0Var = m2VarArr[i11].get();
                    if (c0Var != null) {
                        c0Var.a();
                    }
                }
                this.connections.h();
                l30.j0 j0Var = l30.j0.f45804a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean e() {
        return !this.disposed;
    }
}
