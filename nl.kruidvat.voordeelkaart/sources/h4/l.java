package h4;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.C3905q3;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3884n3;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.u0;
import l30.j0;

/* JADX INFO: compiled from: ComposableLambda.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\"\u0010\u0015\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J,\u0010\u0018\u001a\u0004\u0018\u00010\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J6\u0010\u001b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ@\u0010\u001e\u001a\u0004\u0018\u00010\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u001e\u0010\u001fJJ\u0010!\u001a\u0004\u0018\u00010\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u00062\b\u0010 \u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b!\u0010\"J^\u0010%\u001a\u0004\u0018\u00010\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u00062\b\u0010 \u001a\u0004\u0018\u00010\u00062\b\u0010#\u001a\u0004\u0018\u00010\u00062\b\u0010$\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010.\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u001e\u00106\u001a\n\u0012\u0004\u0012\u00020/\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00067"}, d2 = {"Lh4/l;", "Lh4/f;", "", "key", "", "tracked", "", "block", "<init>", "(IZLjava/lang/Object;)V", "Ll30/j0;", "w", "()V", "Lz3/q;", "composer", "v", "(Lz3/q;)V", "A", "(Ljava/lang/Object;)V", "c", "changed", "p", "(Lz3/q;I)Ljava/lang/Object;", "p1", "o", "(Ljava/lang/Object;Lz3/q;I)Ljava/lang/Object;", "p2", "n", "(Ljava/lang/Object;Ljava/lang/Object;Lz3/q;I)Ljava/lang/Object;", "p3", "m", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lz3/q;I)Ljava/lang/Object;", "p4", "l", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lz3/q;I)Ljava/lang/Object;", "p5", "p6", "h", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lz3/q;I)Ljava/lang/Object;", "a", "I", "getKey", "()I", "b", "Z", "Ljava/lang/Object;", "_block", "Lz3/n3;", "d", "Lz3/n3;", "scope", "", "e", "Ljava/util/List;", "scopes", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int key;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean tracked;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Object _block;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private InterfaceC3884n3 scope;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private List<InterfaceC3884n3> scopes;

    /* JADX INFO: compiled from: ComposableLambda.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class a extends kotlin.jvm.internal.a implements z30.p<InterfaceC3901q, Integer, j0> {
        a(Object obj) {
            super(2, obj, l.class, "invoke", "invoke(Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;", 8);
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            ((l) this.f45098a).p(interfaceC3901q, i11);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    public l(int i11, boolean z11, Object obj) {
        this.key = i11;
        this.tracked = z11;
        this._block = obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q(l lVar, Object obj, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        lVar.o(obj, interfaceC3901q, C3905q3.a(i11) | 1);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r(l lVar, Object obj, Object obj2, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        lVar.n(obj, obj2, interfaceC3901q, C3905q3.a(i11) | 1);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s(l lVar, Object obj, Object obj2, Object obj3, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        lVar.m(obj, obj2, obj3, interfaceC3901q, C3905q3.a(i11) | 1);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t(l lVar, Object obj, Object obj2, Object obj3, Object obj4, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        lVar.l(obj, obj2, obj3, obj4, interfaceC3901q, C3905q3.a(i11) | 1);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u(l lVar, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        lVar.h(obj, obj2, obj3, obj4, obj5, obj6, interfaceC3901q, C3905q3.a(i11) | 1);
        return j0.f45804a;
    }

    private final void v(InterfaceC3901q composer) {
        InterfaceC3884n3 interfaceC3884n3B;
        if (!this.tracked || (interfaceC3884n3B = composer.B()) == null) {
            return;
        }
        composer.v(interfaceC3884n3B);
        if (m.f(this.scope, interfaceC3884n3B)) {
            this.scope = interfaceC3884n3B;
            return;
        }
        List<InterfaceC3884n3> list = this.scopes;
        if (list == null) {
            ArrayList arrayList = new ArrayList();
            this.scopes = arrayList;
            arrayList.add(interfaceC3884n3B);
            return;
        }
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (m.f(list.get(i11), interfaceC3884n3B)) {
                list.set(i11, interfaceC3884n3B);
                return;
            }
        }
        list.add(interfaceC3884n3B);
    }

    private final void w() {
        if (this.tracked) {
            InterfaceC3884n3 interfaceC3884n3 = this.scope;
            if (interfaceC3884n3 != null) {
                interfaceC3884n3.invalidate();
                this.scope = null;
            }
            List<InterfaceC3884n3> list = this.scopes;
            if (list != null) {
                int size = list.size();
                for (int i11 = 0; i11 < size; i11++) {
                    list.get(i11).invalidate();
                }
                list.clear();
            }
        }
    }

    public final void A(Object block) {
        if (kotlin.jvm.internal.s.e(this._block, block)) {
            return;
        }
        boolean z11 = this._block == null;
        this._block = block;
        if (z11) {
            return;
        }
        w();
    }

    @Override // z30.r
    public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2, InterfaceC3901q interfaceC3901q, Integer num) {
        return n(obj, obj2, interfaceC3901q, num.intValue());
    }

    @Override // z30.v
    public /* bridge */ /* synthetic */ Object g(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, InterfaceC3901q interfaceC3901q, Integer num) {
        return h(obj, obj2, obj3, obj4, obj5, obj6, interfaceC3901q, num.intValue());
    }

    public Object h(final Object p12, final Object p22, final Object p32, final Object p42, final Object p52, final Object p62, InterfaceC3901q c11, final int changed) {
        InterfaceC3901q interfaceC3901qJ = c11.j(this.key);
        v(interfaceC3901qJ);
        int iD = interfaceC3901qJ.X(this) ? m.d(6) : m.g(6);
        Object obj = this._block;
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.Function8<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"p2\")] kotlin.Any?, @[ParameterName(name = \"p3\")] kotlin.Any?, @[ParameterName(name = \"p4\")] kotlin.Any?, @[ParameterName(name = \"p5\")] kotlin.Any?, @[ParameterName(name = \"p6\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        Object objG = ((z30.v) u0.f(obj, 8)).g(p12, p22, p32, p42, p52, p62, interfaceC3901qJ, Integer.valueOf(changed | iD));
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: h4.j
                @Override // z30.p
                public final Object invoke(Object obj2, Object obj3) {
                    return l.u(this.f34279a, p12, p22, p32, p42, p52, p62, changed, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            });
        }
        return objG;
    }

    @Override // z30.p
    public /* bridge */ /* synthetic */ Object invoke(InterfaceC3901q interfaceC3901q, Integer num) {
        return p(interfaceC3901q, num.intValue());
    }

    @Override // z30.t
    public /* bridge */ /* synthetic */ Object j(Object obj, Object obj2, Object obj3, Object obj4, InterfaceC3901q interfaceC3901q, Integer num) {
        return l(obj, obj2, obj3, obj4, interfaceC3901q, num.intValue());
    }

    public Object l(final Object p12, final Object p22, final Object p32, final Object p42, InterfaceC3901q c11, final int changed) {
        InterfaceC3901q interfaceC3901qJ = c11.j(this.key);
        v(interfaceC3901qJ);
        int iD = interfaceC3901qJ.X(this) ? m.d(4) : m.g(4);
        Object obj = this._block;
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.Function6<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"p2\")] kotlin.Any?, @[ParameterName(name = \"p3\")] kotlin.Any?, @[ParameterName(name = \"p4\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        Object objJ = ((z30.t) u0.f(obj, 6)).j(p12, p22, p32, p42, interfaceC3901qJ, Integer.valueOf(iD | changed));
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: h4.i
                @Override // z30.p
                public final Object invoke(Object obj2, Object obj3) {
                    return l.t(this.f34273a, p12, p22, p32, p42, changed, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            });
        }
        return objJ;
    }

    public Object m(final Object p12, final Object p22, final Object p32, InterfaceC3901q c11, final int changed) {
        InterfaceC3901q interfaceC3901qJ = c11.j(this.key);
        v(interfaceC3901qJ);
        int iD = interfaceC3901qJ.X(this) ? m.d(3) : m.g(3);
        Object obj = this._block;
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.Function5<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"p2\")] kotlin.Any?, @[ParameterName(name = \"p3\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        Object objY = ((z30.s) u0.f(obj, 5)).y(p12, p22, p32, interfaceC3901qJ, Integer.valueOf(iD | changed));
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: h4.k
                @Override // z30.p
                public final Object invoke(Object obj2, Object obj3) {
                    return l.s(this.f34287a, p12, p22, p32, changed, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            });
        }
        return objY;
    }

    public Object n(final Object p12, final Object p22, InterfaceC3901q c11, final int changed) {
        InterfaceC3901q interfaceC3901qJ = c11.j(this.key);
        v(interfaceC3901qJ);
        int iD = interfaceC3901qJ.X(this) ? m.d(2) : m.g(2);
        Object obj = this._block;
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.Function4<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"p2\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        Object objF = ((z30.r) u0.f(obj, 4)).f(p12, p22, interfaceC3901qJ, Integer.valueOf(iD | changed));
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: h4.g
                @Override // z30.p
                public final Object invoke(Object obj2, Object obj3) {
                    return l.r(this.f34266a, p12, p22, changed, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            });
        }
        return objF;
    }

    public Object o(final Object p12, InterfaceC3901q c11, final int changed) {
        InterfaceC3901q interfaceC3901qJ = c11.j(this.key);
        v(interfaceC3901qJ);
        int iD = interfaceC3901qJ.X(this) ? m.d(1) : m.g(1);
        Object obj = this._block;
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        Object objInvoke = ((z30.q) u0.f(obj, 3)).invoke(p12, interfaceC3901qJ, Integer.valueOf(iD | changed));
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: h4.h
                @Override // z30.p
                public final Object invoke(Object obj2, Object obj3) {
                    return l.q(this.f34270a, p12, changed, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            });
        }
        return objInvoke;
    }

    public Object p(InterfaceC3901q c11, int changed) {
        InterfaceC3901q interfaceC3901qJ = c11.j(this.key);
        v(interfaceC3901qJ);
        int iD = changed | (interfaceC3901qJ.X(this) ? m.d(0) : m.g(0));
        Object obj = this._block;
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.Function2<@[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        Object objInvoke = ((z30.p) u0.f(obj, 2)).invoke(interfaceC3901qJ, Integer.valueOf(iD));
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new a(this));
        }
        return objInvoke;
    }

    @Override // z30.s
    public /* bridge */ /* synthetic */ Object y(Object obj, Object obj2, Object obj3, InterfaceC3901q interfaceC3901q, Integer num) {
        return m(obj, obj2, obj3, interfaceC3901q, num.intValue());
    }

    @Override // z30.q
    public /* bridge */ /* synthetic */ Object invoke(Object obj, InterfaceC3901q interfaceC3901q, Integer num) {
        return o(obj, interfaceC3901q, num.intValue());
    }
}
